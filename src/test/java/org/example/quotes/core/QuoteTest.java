package org.example.quotes.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuoteTest {

    @Test
    void constructorAndGetters() {
        Quote q = new Quote(42, "Be yourself", "Oscar Wilde");
        assertEquals(42, q.getId());
        assertEquals("Be yourself", q.getText());
        assertEquals("Oscar Wilde", q.getAuthor());
    }

    @Test
    void withIdCreatesNewQuoteWithDifferentId() {
        Quote original = new Quote(1, "text", "author");
        Quote copy = original.withId(99);

        assertEquals(99, copy.getId());
        assertEquals("text", copy.getText());
        assertEquals("author", copy.getAuthor());
        assertNotEquals(original, copy);
    }

    @Test
    void equalsReturnsTrueForSameFields() {
        Quote a = new Quote(1, "hello", "world");
        Quote b = new Quote(1, "hello", "world");
        assertEquals(a, b);
    }

    @Test
    void equalsReturnsFalseForDifferentId() {
        Quote a = new Quote(1, "hello", "world");
        Quote b = new Quote(2, "hello", "world");
        assertNotEquals(a, b);
    }

    @Test
    void equalsReturnsFalseForDifferentText() {
        Quote a = new Quote(1, "hello", "world");
        Quote b = new Quote(1, "goodbye", "world");
        assertNotEquals(a, b);
    }

    @Test
    void equalsReturnsFalseForDifferentAuthor() {
        Quote a = new Quote(1, "hello", "world");
        Quote b = new Quote(1, "hello", "universe");
        assertNotEquals(a, b);
    }

    @Test
    void equalsReturnsTrueForSameInstance() {
        Quote q = new Quote(1, "text", "author");
        assertEquals(q, q);
    }

    @Test
    void equalsReturnsFalseForNull() {
        Quote q = new Quote(1, "text", "author");
        assertNotEquals(q, null);
    }

    @Test
    void equalsReturnsFalseForDifferentType() {
        Quote q = new Quote(1, "text", "author");
        assertNotEquals(q, "not a quote");
    }

    @Test
    void hashCodeConsistentWithEquals() {
        Quote a = new Quote(1, "hello", "world");
        Quote b = new Quote(1, "hello", "world");
        assertEquals(a.hashCode(), b.hashCode());
    }

    @Test
    void hashCodeDiffersForDifferentQuotes() {
        Quote a = new Quote(1, "hello", "world");
        Quote b = new Quote(2, "goodbye", "universe");
        assertNotEquals(a.hashCode(), b.hashCode());
    }
}
