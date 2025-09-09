package io.github.aliabbosashurov.cors;

import lombok.Getter;
import lombok.Setter;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.util.List;

/**
 * Configuration properties for Cross-Origin Resource Sharing.
 *
 * @author Aliabbos Ashurov
 */
@Getter
@Setter
@ConfigurationProperties(prefix = "app.security.cors")
public class CorsProperties {

    /**
     * Configuration properties for Cross-Origin Resource Sharing settings.
     */
    private @NonNull Boolean enabled = true;

    /**
     * Headers clients are allowed to send in cross-origin requests.
     */
    private @NonNull List<String> allowedHeaders = List.of("Authorization", "Content-Type", "Accept");

    /**
     * List of allowed origins for CORS requests.
     */
    private @Nullable List<String> allowedOrigins;

    /**
     * HTTP methods permitted for CORS requests.
     */
    private @NonNull List<String> allowedMethods = List.of("GET", "POST", "PUT", "DELETE");

    /**
     * Headers the browser is allowed to read from cross-origin responses.
     */
    private @Nullable List<String> exposedHeaders;

    /**
     * URL path pattern to which the CORS configuration applies.
     */
    private @NonNull String urlPattern = "/**";

    /**
     * Whether requests from private networks are allowed (for PNA preflight).
     */
    private @NonNull Boolean allowPrivateNetwork = false;

    /**
     * Whether CORS requests can include credentials like cookies or HTTP authentication.
     */
    private @NonNull Boolean allowCredentials = false;

    /**
     * Duration for which preflight OPTIONS requests can be cached by the browser. If a duration suffix is not specified, seconds will be used.
     */
    private @NonNull Duration maxAge = Duration.ofSeconds(3600);
}
