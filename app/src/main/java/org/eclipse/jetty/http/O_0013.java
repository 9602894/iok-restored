package org.eclipse.jetty.http;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 extends p_0015.O_0008 {
    public O_0013(int arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0013 f4329O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0024.O_0010 f4330O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final p_0024.O_0010 f4331O_0008;

    static {
        O_0013 o_0013 = new O_0013(10);
        f4329O_0005 = o_0013;
        f4330O_0009 = o_0013.O_0013(1, p_0074.O_0001.HEAD_VALUE_CONNECTION_CLOSE);
        o_0013.O_0013(2, "chunked");
        o_0013.O_0013(3, "gzip");
        o_0013.O_0013(4, "identity");
        f4331O_0008 = o_0013.O_0013(5, p_0074.O_0001.HEAD_VALUE_CONNECTION_KEEP_ALIVE);
        o_0013.O_0013(6, "100-continue");
        o_0013.O_0013(7, "102-processing");
        o_0013.O_0013(8, "TE");
        o_0013.O_0013(9, "bytes");
        o_0013.O_0013(10, "no-cache");
        o_0013.O_0013(11, "Upgrade");
    }
}
