package io.github.aliabbosashurov.cors;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.web.cors.CorsConfiguration;

/// Factory class for creating [CorsConfiguration] instances from [CorsProperties].¬
///
/// All methods are static and the class cannot be instantiated.
///
/// @author Aliabbos Ashurov
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CorsConfigurationFactory {

    /// Builds a [CorsConfiguration] instance based on the provided [CorsProperties].
    ///
    /// @param props the CORS properties to use for configuration
    ///
    /// @return a fully configured [CorsConfiguration] instance
    public static CorsConfiguration buildFrom(CorsProperties props) {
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

