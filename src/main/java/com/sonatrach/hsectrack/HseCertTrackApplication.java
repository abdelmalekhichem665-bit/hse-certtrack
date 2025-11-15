package com.sonatrach.hsectrack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import java.util.Locale;

@SpringBootApplication
public class HseCertTrackApplication {

    public static void main(String[] args) {
        SpringApplication.run(HseCertTrackApplication.class, args);
    }

    /**
     * Configuration for Internationalization (i18n)
     * Sets the default locale to Arabic (ar)
     */
    @Bean
    public LocaleResolver localeResolver() {
        SessionLocaleResolver slr = new SessionLocaleResolver();
        slr.setDefaultLocale(new Locale("ar")); // Default to Arabic
        return slr;
    }
}
