package io.jenkins.plugins.buildvalue;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.util.Locale;
import org.junit.jupiter.api.Test;

class LanguageFilterTest {
    @Test
    void supportedLanguagesMapToLocales() {
        // Primary languages
        assertEquals(Locale.ENGLISH, LanguageFilter.localeOf("en"));
        assertEquals(Locale.SIMPLIFIED_CHINESE, LanguageFilter.localeOf("zh_CN"));
        assertEquals(Locale.TRADITIONAL_CHINESE, LanguageFilter.localeOf("zh_TW"));
        assertEquals(Locale.JAPANESE, LanguageFilter.localeOf("ja"));
        assertEquals(Locale.KOREAN, LanguageFilter.localeOf("ko"));
        assertEquals(Locale.GERMAN, LanguageFilter.localeOf("de"));
        assertEquals(Locale.FRENCH, LanguageFilter.localeOf("fr"));
        assertEquals(Locale.ITALIAN, LanguageFilter.localeOf("it"));

        // Languages requiring Locale.of
        assertEquals(Locale.of("es"), LanguageFilter.localeOf("es"));
        assertEquals(Locale.of("pt", "BR"), LanguageFilter.localeOf("pt_BR"));
        assertEquals(Locale.of("ru"), LanguageFilter.localeOf("ru"));
        assertEquals(Locale.of("nl"), LanguageFilter.localeOf("nl"));
        assertEquals(Locale.of("pl"), LanguageFilter.localeOf("pl"));
        assertEquals(Locale.of("tr"), LanguageFilter.localeOf("tr"));

        // Legacy cookie value
        assertEquals(Locale.SIMPLIFIED_CHINESE, LanguageFilter.localeOf("zh"));

        // Invalid values
        assertNull(LanguageFilter.localeOf(null));
        assertNull(LanguageFilter.localeOf(""));
        assertNull(LanguageFilter.localeOf("xx"));
    }
}
