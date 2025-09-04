package io.github.aliabbosashurov.cors;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.web.cors.CorsConfiguration;

/**
 * @author Aliabbos Ashurov
 * @since 2025-09-04
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CorsConfigurationFactory {

    public static @NonNull CorsConfiguration buildFrom(@NonNull CorsProperties props) {
        final var config = new CorsConfiguration();
        config.setAllowedHeaders(props.getAllowedHeaders());
        config.setAllowedOrigins(props.getAllowedOrigins());
        config.setAllowedMethods(props.getAllowedMethods());
        config.setAllowCredentials(props.getAllowCredentials());
        config.setExposedHeaders(props.getExposedHeaders());
        config.setAllowPrivateNetwork(props.getAllowPrivateNetwork());
        config.setMaxAge(props.getMaxAge());
        return config;
    }
}

