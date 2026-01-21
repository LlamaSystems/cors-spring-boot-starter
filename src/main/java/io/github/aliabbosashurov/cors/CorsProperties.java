package io.github.aliabbosashurov.cors;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.bind.DefaultValue;

import java.time.Duration;
import java.util.List;

/// Configuration properties for Cross-Origin Resource Sharing.
///
/// @author Aliabbos Ashurov
@ConfigurationProperties(prefix = "app.security.cors")
public record CorsProperties(

        /// Whether CORS configuration is enabled. Default is true.
        @DefaultValue("true")
        boolean enabled,

        /// Headers clients are allowed to send in cross-origin requests.
        /// Default is "Authorization,Content-Type,Accept".
        @DefaultValue("Authorization,Content-Type,Accept")
        List<String> allowedHeaders,

        /// List of allowed origins for CORS requests. No default (must be configured if needed).
        List<String> allowedOrigins,

        /// HTTP methods permitted for CORS requests. Default is GET, POST, PUT, DELETE.
        @DefaultValue("GET,POST,PUT,DELETE")
        List<String> allowedMethods,

        /// Headers the browser is allowed to read from cross-origin responses. No default.
        List<String> exposedHeaders,

        /// URL path pattern to which the CORS configuration applies. Default is /**.
        @DefaultValue("/**")
        String urlPattern,

        /// Whether requests from private networks are allowed (for PNA preflight). Default is false.
        @DefaultValue("false")
        boolean allowPrivateNetwork,

        /// Whether CORS requests can include credentials like cookies or HTTP authentication. Default is false.
        @DefaultValue("false")
        boolean allowCredentials,

        /// Duration for which preflight OPTIONS requests can be cached by the browser.
        /// Default is 3600 seconds (1 hour).
        @DefaultValue("3600s")
        Duration maxAge
) {}
