package io.github.aliabbosashurov.cors.autoconfigure;

import io.github.aliabbosashurov.cors.CorsConfigurationFactory;
import io.github.aliabbosashurov.cors.CorsProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/**
 * @author Aliabbos Ashurov
 * @since 2025-09-04
 */
@Slf4j
@AutoConfiguration(after = SecurityAutoConfiguration.class)
@ConditionalOnClass(CorsConfigurationSource.class)
@EnableConfigurationProperties(CorsProperties.class)
@RequiredArgsConstructor
public class CorsAutoConfiguration {

    private final @NonNull CorsProperties corsProperties;

    @Bean
    @ConditionalOnProperty(prefix = "app.security.cors", name = "enabled", havingValue = "true", matchIfMissing = true)
    public @NonNull CorsConfigurationSource corsConfigurationSource() {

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

