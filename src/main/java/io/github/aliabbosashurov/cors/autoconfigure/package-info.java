/// Auto-configuration for CORS integration in Spring Boot applications.
///
/// - Provides a `CorsConfigurationSource` bean if
///   `app.security.cors.enabled=true`.
/// - Registers configuration from [io.github.aliabbosashurov.cors.CorsProperties].
/// - Applies settings automatically after Spring Security auto-configuration.
///
/// This package is [org.jspecify.annotations.NullMarked] by default.
@NullMarked
package io.github.aliabbosashurov.cors.autoconfigure;

import org.jspecify.annotations.NullMarked;
