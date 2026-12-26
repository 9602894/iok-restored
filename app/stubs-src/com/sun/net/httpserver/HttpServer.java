package com.sun.net.httpserver;

import java.io.IOException;
import java.net.InetSocketAddress;

/** Compile-time stub only (see app/stubs-src/README.md). */
public abstract class HttpServer {

    public static HttpServer create(InetSocketAddress address, int backlog)
            throws IOException {
        throw new UnsupportedOperationException("compile-time stub");
    }

    public abstract HttpContext createContext(String path, HttpHandler handler);

    public abstract InetSocketAddress getAddress();

    public abstract void start();

    public abstract void stop(int delay);
}
