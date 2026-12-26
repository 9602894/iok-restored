package org.eclipse.jetty.util.component;

/* JADX INFO: loaded from: classes2.dex */
public interface O_0008 {
    boolean isRunning();

    boolean isStarted();

    boolean isStarting();

    boolean isStopped();

    boolean isStopping();

    void start() throws Exception;

    void stop() throws Exception;
}
