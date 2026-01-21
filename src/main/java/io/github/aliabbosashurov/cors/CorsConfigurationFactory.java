package io.github.aliabbosashurov.cors;

import org.springframework.web.cors.CorsConfiguration;

/// Factory class for creating [CorsConfiguration] instances from [CorsProperties].¬
///
/// All methods are static and the class cannot be instantiated.
///
/// @author Aliabbos Ashurov
public final class CorsConfigurationFactory {

    private CorsConfigurationFactory() {
    }

    /// Builds a [CorsConfiguration] instance based on the provided [CorsProperties].
    ///
    /// @param props the CORS properties to use for configuration
    /// @return a fully configured [CorsConfiguration] instance
    public static CorsConfiguration buildFrom(CorsProperties props) {
        final var config = new CorsConfiguration();
        config.setAllowedHeaders(props.allowedHeaders());
        config.setAllowedOrigins(props.allowedOrigins());
        config.setAllowedMethods(props.allowedMethods());
        config.setAllowCredentials(props.allowCredentials());
        config.setExposedHeaders(props.exposedHeaders());
        config.setAllowPrivateNetwork(props.allowPrivateNetwork());
        config.setMaxAge(props.maxAge());
        return config;
    }
}

