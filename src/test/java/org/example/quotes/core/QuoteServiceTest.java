package org.example.quotes.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class QuoteServiceTest {

    private QuoteRepository repo;
    private QuoteService service;

    @BeforeEach
    void setUp() {
        repo = new QuoteRepository();
        service = new QuoteService(repo);
    }

    @Test
    void listReturnsPagedResults() {
        for (int i = 0; i < 10; i++) {
            repo.add(new Quote(0, "text" + i, "author" + i));
        }
        List<Quote> page0 = service.list(0, 3);
        List<Quote> page1 = service.list(1, 3);

        assertEquals(3, page0.size());
        assertEquals(3, page1.size());
        assertNotEquals(page0.get(0).getId(), page1.get(0).getId());
    }

    @Test
    void listReturnsSortedById() {
        repo.add(new Quote(0, "c", "C"));
        repo.add(new Quote(0, "a", "A"));
        repo.add(new Quote(0, "b", "B"));

        List<Quote> result = service.list(0, 10);
        for (int i = 1; i < result.size(); i++) {
            assertTrue(result.get(i).getId() > result.get(i - 1).getId());
        }
    }

    @Test
    void listThrowsOnNegativePage() {
        assertThrows(IllegalArgumentException.class, () -> service.list(-1, 10));
    }

    @Test
    void listThrowsOnZeroSize() {
        assertThrows(IllegalArgumentException.class, () -> service.list(0, 0));
    }

    @Test
    void listThrowsOnSizeExceeding500() {
        assertThrows(IllegalArgumentException.class, () -> service.list(0, 501));
    }

    @Test
    void getReturnsQuoteById() {
        Quote added = repo.add(new Quote(0, "find me", "author"));
        Quote found = service.get(added.getId());

        assertEquals(added.getId(), found.getId());
        assertEquals("find me", found.getText());
    }

    @Test
    void getThrowsWhenNotFound() {
        NoSuchElementException ex = assertThrows(NoSuchElementException.class,
                () -> service.get(999));
        assertTrue(ex.getMessage().contains("999"));
    }

    @Test
    void randomReturnsQuoteFromRepo() {
        repo.add(new Quote(0, "only one", "author"));
        Quote q = service.random();
        assertEquals("only one", q.getText());
    }

    @Test
    void randomThrowsWhenEmpty() {
        assertThrows(NoSuchElementException.class, () -> service.random());
    }

    @Test
    void createAddsQuoteWithTrimmedFields() {
        Quote q = service.create("  hello  ", "  world  ");

        assertEquals("hello", q.getText());
        assertEquals("world", q.getAuthor());
        assertTrue(q.getId() > 0);
    }

    @Test
    void createDefaultsAuthorToUnknownWhenNull() {
        Quote q = service.create("text", null);
        assertEquals("Unknown", q.getAuthor());
    }

    @Test
    void createDefaultsAuthorToUnknownWhenBlank() {
        Quote q = service.create("text", "   ");
        assertEquals("Unknown", q.getAuthor());
    }

    @Test
    void createThrowsWhenTextIsNull() {
        assertThrows(IllegalArgumentException.class, () -> service.create(null, "author"));
    }

    @Test
    void createThrowsWhenTextIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> service.create("   ", "author"));
    }

    @Test
    void deleteRemovesExistingQuote() {
        Quote added = repo.add(new Quote(0, "delete me", "author"));
        service.delete(added.getId());
        assertTrue(repo.findById(added.getId()).isEmpty());
    }

    @Test
    void deleteThrowsWhenNotFound() {
        NoSuchElementException ex = assertThrows(NoSuchElementException.class,
                () -> service.delete(999));
        assertTrue(ex.getMessage().contains("999"));
    }
}
