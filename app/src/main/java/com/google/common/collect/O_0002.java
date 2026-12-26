package com.google.common.collect;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 {
    public static final O_0002 DONE;
    public static final O_0002 FAILED;
    public static final O_0002 NOT_READY;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0002[] f3386O_0001;
    public static final O_0002 READY;

    static {
        O_0002 o_0002 = new O_0002("READY", 0);
        READY = o_0002;
        O_0002 o_00022 = new O_0002("NOT_READY", 1);
        NOT_READY = o_00022;
        O_0002 o_00023 = new O_0002("DONE", 2);
        DONE = o_00023;
        O_0002 o_00024 = new O_0002(org.eclipse.jetty.util.component.O_0001.FAILED, 3);
        FAILED = o_00024;
        f3386O_0001 = new O_0002[]{o_0002, o_00022, o_00023, o_00024};
    }

    public static O_0002 valueOf(String str) {
        return (O_0002) Enum.valueOf(O_0002.class, str);
    }

    public static O_0002[] values() {
        return (O_0002[]) f3386O_0001.clone();
    }
}
