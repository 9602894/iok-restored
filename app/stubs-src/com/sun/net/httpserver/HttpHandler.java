package com.sun.net.httpserver;

import java.io.IOException;

/**
 * Compile-time stub only (see app/stubs-src/README.md). The desktop JDK
 * HTTP server is referenced by Cling's {@code StreamServerImpl}; on Android
 * {@code AndroidUpnpServiceConfiguration} overrides {@code createStreamServer}
 * and never uses it. Declared {@code compileOnly}, never packaged.
 */
public interface HttpHandler {
    void handle(HttpExchange exchange) throws IOException;
}
