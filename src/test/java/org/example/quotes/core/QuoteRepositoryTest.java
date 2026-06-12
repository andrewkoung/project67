package org.example.quotes.core;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class QuoteRepositoryTest {

    private QuoteRepository repo;

    @BeforeEach
    void setUp() {
        repo = new QuoteRepository();
    }

    @Test
    void addAssignsIncrementingIds() {
        Quote q1 = repo.add(new Quote(0, "text1", "author1"));
        Quote q2 = repo.add(new Quote(0, "text2", "author2"));

        assertEquals(1, q1.getId());
        assertEquals(2, q2.getId());
        assertEquals("text1", q1.getText());
        assertEquals("author2", q2.getAuthor());
    }

    @Test
    void findByIdReturnsQuoteWhenPresent() {
        Quote added = repo.add(new Quote(0, "hello", "world"));
        Optional<Quote> found = repo.findById(added.getId());

        assertTrue(found.isPresent());
        assertEquals("hello", found.get().getText());
    }

    @Test
    void findByIdReturnsEmptyWhenAbsent() {
        Optional<Quote> found = repo.findById(999);
        assertTrue(found.isEmpty());
    }

    @Test
    void findAllReturnsAllQuotes() {
        repo.add(new Quote(0, "a", "A"));
        repo.add(new Quote(0, "b", "B"));
        repo.add(new Quote(0, "c", "C"));

        List<Quote> all = repo.findAll();
        assertEquals(3, all.size());
    }

    @Test
    void findAllReturnsUnmodifiableList() {
        repo.add(new Quote(0, "a", "A"));
        List<Quote> all = repo.findAll();
        assertThrows(UnsupportedOperationException.class, () -> all.add(new Quote(0, "x", "X")));
    }

    @Test
    void deleteRemovesQuote() {
        Quote added = repo.add(new Quote(0, "delete me", "author"));
        assertTrue(repo.delete(added.getId()));
        assertTrue(repo.findById(added.getId()).isEmpty());
    }

    @Test
    void deleteReturnsFalseForNonexistentId() {
        assertFalse(repo.delete(999));
    }

    @Test
    void randomReturnsEmptyWhenNoQuotes() {
        Optional<Quote> result = repo.random();
        assertTrue(result.isEmpty());
    }

    @Test
    void randomReturnsQuoteWhenPopulated() {
        repo.add(new Quote(0, "only one", "author"));
        Optional<Quote> result = repo.random();
        assertTrue(result.isPresent());
        assertEquals("only one", result.get().getText());
    }

    @Test
    void sizeReflectsStoreCount() {
        assertEquals(0, repo.size());
        repo.add(new Quote(0, "a", "A"));
        assertEquals(1, repo.size());
        repo.add(new Quote(0, "b", "B"));
        assertEquals(2, repo.size());
    }

    @Test
    void clearRemovesAllAndResetsIdSequence() {
        repo.add(new Quote(0, "a", "A"));
        repo.add(new Quote(0, "b", "B"));
        repo.clear();

        assertEquals(0, repo.size());
        Quote afterClear = repo.add(new Quote(0, "new", "N"));
        assertEquals(1, afterClear.getId());
    }

    @Test
    void seedDefaultPopulatesWithKnownQuotes() {
        repo.seedDefault();
        assertEquals(8, repo.size());
    }

    @Test
    void seedFromFileIfPresentLoadsValidFile(@TempDir Path tempDir) throws IOException {
        String json = """
                [
                  {"id": 0, "text": "File quote 1", "author": "Auth1"},
                  {"id": 0, "text": "File quote 2", "author": "Auth2"}
                ]
                """;
        Path seedFile = tempDir.resolve("seed.json");
        Files.writeString(seedFile, json);

        repo.seedFromFileIfPresent(seedFile.toString());
        assertEquals(2, repo.size());
    }

    @Test
    void seedFromFileIfPresentIgnoresNullPath() {
        repo.seedFromFileIfPresent(null);
        assertEquals(0, repo.size());
    }

    @Test
    void seedFromFileIfPresentIgnoresBlankPath() {
        repo.seedFromFileIfPresent("   ");
        assertEquals(0, repo.size());
    }

    @Test
    void seedFromFileIfPresentIgnoresNonexistentFile() {
        repo.seedFromFileIfPresent("/no/such/file.json");
        assertEquals(0, repo.size());
    }

    @Test
    void seedFromFileIfPresentIgnoresInvalidJson(@TempDir Path tempDir) throws IOException {
        Path seedFile = tempDir.resolve("bad.json");
        Files.writeString(seedFile, "not valid json");

        repo.seedFromFileIfPresent(seedFile.toString());
        assertEquals(0, repo.size());
    }
}
