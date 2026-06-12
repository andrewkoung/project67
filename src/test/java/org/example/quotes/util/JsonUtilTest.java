package org.example.quotes.util;

import org.example.quotes.core.Quote;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class JsonUtilTest {

    @Test
    void toJsonSerializesObject() {
        Quote q = new Quote(1, "hello", "world");
        String json = JsonUtil.toJson(q);

        assertTrue(json.contains("\"id\":1"));
        assertTrue(json.contains("\"text\":\"hello\""));
        assertTrue(json.contains("\"author\":\"world\""));
    }

    @Test
    void toJsonSerializesMap() {
        Map<String, String> data = Map.of("key", "value");
        String json = JsonUtil.toJson(data);
        assertTrue(json.contains("\"key\":\"value\""));
    }

    @Test
    void fromJsonDeserializesQuote() {
        String json = "{\"id\":5,\"text\":\"foo\",\"author\":\"bar\"}";
        Quote q = JsonUtil.fromJson(json, Quote.class);

        assertEquals(5, q.getId());
        assertEquals("foo", q.getText());
        assertEquals("bar", q.getAuthor());
    }

    @Test
    void fromJsonIgnoresUnknownProperties() {
        String json = "{\"id\":1,\"text\":\"a\",\"author\":\"b\",\"extra\":\"ignored\"}";
        Quote q = JsonUtil.fromJson(json, Quote.class);

        assertEquals(1, q.getId());
        assertEquals("a", q.getText());
        assertEquals("b", q.getAuthor());
    }

    @Test
    void fromJsonThrowsOnInvalidJson() {
        assertThrows(RuntimeException.class, () -> JsonUtil.fromJson("not json", Quote.class));
    }

    @Test
    void toJsonAndFromJsonRoundTrip() {
        Quote original = new Quote(10, "Round trip", "Test");
        String json = JsonUtil.toJson(original);
        Quote deserialized = JsonUtil.fromJson(json, Quote.class);

        assertEquals(original, deserialized);
    }
}
