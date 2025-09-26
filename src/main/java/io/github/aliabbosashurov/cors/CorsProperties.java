package io.github.aliabbosashurov.cors;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;
import java.util.List;

/// Configuration properties for Cross-Origin Resource Sharing.
///
/// @author Aliabbos Ashurov
@Getter
@Setter
@ConfigurationProperties(prefix = "app.security.cors")
public class CorsProperties {

    /// Configuration properties for Cross-Origin Resource Sharing settings.
    private Boolean enabled = true;

    /// Headers clients are allowed to send in cross-origin requests.
    private List<String> allowedHeaders = List.of("Authorization", "Content-Type", "Accept");

    /// List of allowed origins for CORS requests.
    private List<String> allowedOrigins;

    /// HTTP methods permitted for CORS requests.
    private List<String> allowedMethods = List.of("GET", "POST", "PUT", "DELETE");

    /// Headers the browser is allowed to read from cross-origin responses.
    private List<String> exposedHeaders;

    /// URL path pattern to which the CORS configuration applies.
    private String urlPattern = "/**";

    /// Whether requests from private networks are allowed (for PNA preflight).
    private Boolean allowPrivateNetwork = false;

    /// Whether CORS requests can include credentials like cookies or HTTP authentication.
    private Boolean allowCredentials = false;

    /// Duration for which preflight OPTIONS requests can be cached by the browser.
    private Duration maxAge = Duration.ofSeconds(3600);
}
