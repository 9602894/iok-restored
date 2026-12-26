package org.seamless.swing.logging;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0022 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Level f4522O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Long f4523O_0002 = Long.valueOf(new Date().getTime());

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final String f4524O_0003 = Thread.currentThread().getName();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final String f4525O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final String f4526O_0005;

    public O_0022(Level level, String str, String str2) {
        this.f4522O_0001 = level;
        this.f4525O_0006 = str;
        this.f4526O_0005 = str2;
    }

    public final Long O_0001() {
        return this.f4523O_0002;
    }

    public final Level O_0002() {
        return this.f4522O_0001;
    }

    public final String O_0003() {
        return this.f4526O_0005;
    }

    public final String O_0006() {
        return this.f4525O_0006;
    }

    public final String O_0005() {
        return this.f4524O_0003;
    }

    public final String toString() {
        return this.f4522O_0001 + " - " + new SimpleDateFormat("HH:mm:ss:SSS").format(new Date(this.f4523O_0002.longValue())) + " - " + this.f4524O_0003 + " : " + this.f4525O_0006 + " : " + this.f4526O_0005;
    }
}
