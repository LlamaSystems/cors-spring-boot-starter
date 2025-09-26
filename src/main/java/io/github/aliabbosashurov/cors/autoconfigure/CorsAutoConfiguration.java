package io.github.aliabbosashurov.cors.autoconfigure;

import io.github.aliabbosashurov.cors.CorsConfigurationFactory;
import io.github.aliabbosashurov.cors.CorsProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/// Auto-configuration for enabling Cross-Origin Resource Sharing (CORS)
///
/// - Registers and configures a [`CorsConfigurationSource`](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/cors/CorsConfigurationSource.html)
///   bean based on [io.github.aliabbosashurov.cors.CorsProperties].
/// - Activated automatically when:
///   ```properties
///   app.security.cors.enabled=true
///```
///   (default is `true`).
/// - Logs effective CORS settings on startup.
///
/// @author Aliabbos Ashurov
@Slf4j
@AutoConfiguration(after = SecurityAutoConfiguration.class)
@ConditionalOnClass(CorsConfigurationSource.class)
@EnableConfigurationProperties(CorsProperties.class)
@RequiredArgsConstructor
public class CorsAutoConfiguration {

    private final CorsProperties corsProperties;

    /// Provides a [CorsConfigurationSource] bean based on [CorsProperties].
    /// This bean is only created if CORS is enabled via properties.
    ///
    /// @return the configured [CorsConfigurationSource]
    @Bean
    @ConditionalOnProperty(prefix = "app.security.cors", name = "enabled", havingValue = "true", matchIfMissing = true)
    public CorsConfigurationSource corsConfigurationSource() {

        final var corsConfiguration = CorsConfigurationFactory.buildFrom(corsProperties);
        final var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration(corsProperties.getUrlPattern(), corsConfiguration);

        log.info("CORS enabled on pattern={} origins={} methods={}",
                 corsProperties.getUrlPattern(),
                 corsConfiguration.getAllowedOrigins(),
                 corsConfiguration.getAllowedMethods());

        return source;
    }
}

