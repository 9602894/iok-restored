package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public interface O_0032<V> extends Future<V> {
    void addListener(Runnable runnable, Executor executor);
}
