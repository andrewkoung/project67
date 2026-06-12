package org.example.quotes.config;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AppConfigTest {

    @Test
    void defaultPortIs8080() {
        AppConfig cfg = new AppConfig();
        assertEquals(8080, cfg.getPort());
    }

    @Test
    void defaultContextPathIsSlash() {
        AppConfig cfg = new AppConfig();
        assertEquals("/", cfg.getContextPath());
    }

    @Test
    void defaultPrometheusEnabled() {
        AppConfig cfg = new AppConfig();
        assertTrue(cfg.isPrometheusEnabled());
    }

    @Test
    void defaultReadinessDelayIsZero() {
        AppConfig cfg = new AppConfig();
        assertEquals(0L, cfg.getReadinessDelayMs());
    }

    @Test
    void defaultCorsOriginsIsStar() {
        AppConfig cfg = new AppConfig();
        assertEquals("*", cfg.getCorsOrigins());
    }

    @Test
    void defaultSeedFileIsEmpty() {
        AppConfig cfg = new AppConfig();
        assertEquals("", cfg.getSeedFile());
    }

    @Test
    void portFromSystemProperty() {
        System.setProperty("APP_PORT", "9090");
        try {
            AppConfig cfg = new AppConfig();
            assertEquals(9090, cfg.getPort());
        } finally {
            System.clearProperty("APP_PORT");
        }
    }

    @Test
    void contextPathFromSystemProperty() {
        System.setProperty("APP_CONTEXT_PATH", "/api");
        try {
            AppConfig cfg = new AppConfig();
            assertEquals("/api", cfg.getContextPath());
        } finally {
            System.clearProperty("APP_CONTEXT_PATH");
        }
    }

    @Test
    void prometheusDisabledViaProperty() {
        System.setProperty("ENABLE_PROMETHEUS", "false");
        try {
            AppConfig cfg = new AppConfig();
            assertFalse(cfg.isPrometheusEnabled());
        } finally {
            System.clearProperty("ENABLE_PROMETHEUS");
        }
    }

    @Test
    void readinessDelayFromProperty() {
        System.setProperty("STARTUP_READY_DELAY_MS", "5000");
        try {
            AppConfig cfg = new AppConfig();
            assertEquals(5000L, cfg.getReadinessDelayMs());
        } finally {
            System.clearProperty("STARTUP_READY_DELAY_MS");
        }
    }

    @Test
    void invalidPortFallsBackToDefault() {
        System.setProperty("APP_PORT", "not_a_number");
        try {
            AppConfig cfg = new AppConfig();
            assertEquals(8080, cfg.getPort());
        } finally {
            System.clearProperty("APP_PORT");
        }
    }

    @Test
    void invalidDelayFallsBackToDefault() {
        System.setProperty("STARTUP_READY_DELAY_MS", "abc");
        try {
            AppConfig cfg = new AppConfig();
            assertEquals(0L, cfg.getReadinessDelayMs());
        } finally {
            System.clearProperty("STARTUP_READY_DELAY_MS");
        }
    }
}
