package fi.iki.elonen;

import androidx.media3.exoplayer.hls.playlist.HlsMediaPlaylist;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 implements Comparable<O_0009>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0009(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0009 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0009 CONNECT;
    public static final O_0009 COPY;
    public static final O_0009 DELETE;
    public static final O_0009 GET;
    public static final O_0009 HEAD;
    public static final O_0009 LOCK;
    public static final O_0009 MKCOL;
    public static final O_0009 MOVE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0009[] f3979O_0001;
    public static final O_0009 OPTIONS;
    public static final O_0009 PATCH;
    public static final O_0009 POST;
    public static final O_0009 PROPFIND;
    public static final O_0009 PROPPATCH;
    public static final O_0009 PUT;
    public static final O_0009 TRACE;
    public static final O_0009 UNLOCK;

    static {
        O_0009 o_0009 = new O_0009("GET", 0);
        GET = o_0009;
        O_0009 o_00092 = new O_0009("PUT", 1);
        PUT = o_00092;
        O_0009 o_00093 = new O_0009(HlsMediaPlaylist.Interstitial.CUE_TRIGGER_POST, 2);
        POST = o_00093;
        O_0009 o_00094 = new O_0009("DELETE", 3);
        DELETE = o_00094;
        O_0009 o_00095 = new O_0009("HEAD", 4);
        HEAD = o_00095;
        O_0009 o_00096 = new O_0009("OPTIONS", 5);
        OPTIONS = o_00096;
        O_0009 o_00097 = new O_0009("TRACE", 6);
        TRACE = o_00097;
        O_0009 o_00098 = new O_0009("CONNECT", 7);
        CONNECT = o_00098;
        O_0009 o_00099 = new O_0009("PATCH", 8);
        PATCH = o_00099;
        O_0009 o_000910 = new O_0009("PROPFIND", 9);
        PROPFIND = o_000910;
        O_0009 o_000911 = new O_0009("PROPPATCH", 10);
        PROPPATCH = o_000911;
        O_0009 o_000912 = new O_0009("MKCOL", 11);
        MKCOL = o_000912;
        O_0009 o_000913 = new O_0009("MOVE", 12);
        MOVE = o_000913;
        O_0009 o_000914 = new O_0009("COPY", 13);
        COPY = o_000914;
        O_0009 o_000915 = new O_0009("LOCK", 14);
        LOCK = o_000915;
        O_0009 o_000916 = new O_0009("UNLOCK", 15);
        UNLOCK = o_000916;
        f3979O_0001 = new O_0009[]{o_0009, o_00092, o_00093, o_00094, o_00095, o_00096, o_00097, o_00098, o_00099, o_000910, o_000911, o_000912, o_000913, o_000914, o_000915, o_000916};
    }

    public static O_0009 lookup(String str) {
        if (str == null) {
            return null;
        }
        try {
            return valueOf(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static O_0009 valueOf(String str) {
        for (O_0009 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0009[] values() {
        return (O_0009[]) f3979O_0001.clone();
    }
}
