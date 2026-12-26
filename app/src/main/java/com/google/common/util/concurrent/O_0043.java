package com.google.common.util.concurrent;

import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0043 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f3779O_0001 = new Object();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f3780O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile Logger f3781O_0003;

    public O_0043(Class cls) {
        this.f3780O_0002 = cls.getName();
    }

    public final Logger O_0001() {
        Logger logger = this.f3781O_0003;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f3779O_0001) {
            try {
                Logger logger2 = this.f3781O_0003;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f3780O_0002);
                this.f3781O_0003 = logger3;
                return logger3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
