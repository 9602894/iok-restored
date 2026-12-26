package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0040 implements Executor {
    public static final O_0040 INSTANCE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0040[] f3771O_0001;

    static {
        O_0040 o_0040 = new O_0040("INSTANCE", 0);
        INSTANCE = o_0040;
        f3771O_0001 = new O_0040[]{o_0040};
    }

    public static O_0040 valueOf(String str) {
        return (O_0040) Enum.valueOf(O_0040.class, str);
    }

    public static O_0040[] values() {
        return (O_0040[]) f3771O_0001.clone();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
