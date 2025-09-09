package io.github.aliabbosashurov.cors;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.web.cors.CorsConfiguration;

/**
 * Factory class for creating {@link CorsConfiguration} instances from {@link CorsProperties}.¬
 * <p>
 * All methods are static and the class cannot be instantiated.
 *
 * @author Aliabbos Ashurov
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CorsConfigurationFactory {

    /**
     * Builds a {@link CorsConfiguration} instance based on the provided {@link CorsProperties}.
     *
     * @param props the CORS properties to use for configuration
     * @return a fully configured {@link CorsConfiguration} instance
     */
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

