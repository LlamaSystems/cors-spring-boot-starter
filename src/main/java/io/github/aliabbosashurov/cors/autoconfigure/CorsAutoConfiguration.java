package io.github.aliabbosashurov.cors.autoconfigure;

import io.github.aliabbosashurov.cors.CorsConfigurationFactory;
import io.github.aliabbosashurov.cors.CorsProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Primary;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

/// Auto-configuration for enabling Cross-Origin Resource Sharing (CORS)
///
/// - Registers and configures a [`CorsConfigurationSource`](https://docs.spring.io/spring-framework/docs/current/javadoc-api/org/springframework/web/cors/CorsConfigurationSource.html)
///   bean based on [io.github.aliabbosashurov.cors.CorsProperties].
/// - Activated automatically when:
///   ```properties
///   app.security.cors.enabled=true
///   ```
///   (default is `true`).
/// - Logs effective CORS settings on startup.
///
/// @author Aliabbos Ashurov
@AutoConfiguration
@ConditionalOnClass(CorsConfigurationSource.class)
@EnableConfigurationProperties(CorsProperties.class)
public class CorsAutoConfiguration {

    private static final Logger log = LoggerFactory.getLogger(CorsAutoConfiguration.class);

    private final CorsProperties corsProperties;

    public CorsAutoConfiguration(CorsProperties corsProperties) {
        this.corsProperties = corsProperties;
    }

    /// Provides a [CorsConfigurationSource] bean based on [CorsProperties].
    /// This bean is only created if CORS is enabled via properties.
    ///
    /// @return the configured [CorsConfigurationSource]
    @Bean
    @Primary
    @ConditionalOnProperty(
            prefix = "app.security.cors",
            name = "enabled",
            havingValue = "true",
            matchIfMissing = true)
    public CorsConfigurationSource corsConfigurationSource() {

        var corsConfiguration = CorsConfigurationFactory.buildFrom(corsProperties);
        var source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration(corsProperties.urlPattern(), corsConfiguration);

        log.info("CORS enabled on pattern={} origins={} methods={}",
                corsProperties.urlPattern(),
                corsConfiguration.getAllowedOrigins(),
                corsConfiguration.getAllowedMethods());

        return source;
    }
}

