package p_0012;

import org.fourthline.cling.support.model.TransportState;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O_0009 implements Comparable<O_0009>, java.io.Serializable {
    private final String name;
    private final int ordinal;
    private O_0009(String str, int i) { this.name = str; this.ordinal = i; }
    public final String name() { return this.name; }
    public final int ordinal() { return this.ordinal; }
    public int compareTo(O_0009 other) { return Integer.compare(this.ordinal, other.ordinal); }
    public String toString() { return this.name; }
    public static final O_0009 ERROR;
    public static final O_0009 IDLE;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0009[] f104O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.O_0001 f105O_0002;
    public static final O_0009 PAUSED;
    public static final O_0009 PLAYING;
    public static final O_0009 PREPARING;
    public static final O_0009 STOPPED;

    static {
        O_0009 o_0009 = new O_0009("IDLE", 0);
        IDLE = o_0009;
        O_0009 o_00092 = new O_0009("PREPARING", 1);
        PREPARING = o_00092;
        O_0009 o_00093 = new O_0009("PLAYING", 2);
        PLAYING = o_00093;
        O_0009 o_00094 = new O_0009("PAUSED", 3);
        PAUSED = o_00094;
        O_0009 o_00095 = new O_0009(org.eclipse.jetty.util.component.O_0001.STOPPED, 4);
        STOPPED = o_00095;
        O_0009 o_00096 = new O_0009("ERROR", 5);
        ERROR = o_00096;
        O_0009[] o_0009Arr = {o_0009, o_00092, o_00093, o_00094, o_00095, o_00096};
        f104O_0001 = o_0009Arr;
        f105O_0002 = new Entries(o_0009Arr);
    }

    public static kotlin.enums.O_0001 getEntries() {
        return f105O_0002;
    }

    public static O_0009 valueOf(String str) {
        for (O_0009 v : values()) { if (v.name().equals(str)) return v; } throw new IllegalArgumentException(str);
    }

    public static O_0009[] values() {
        return (O_0009[]) f104O_0001.clone();
    }

    public final TransportState toTransportState() {
        int i = O_0005.f103O_0001[ordinal()];
        if (i == 1 || i == 2) {
            return TransportState.PLAYING;
        }
        if (i != 3) {
            return (i == 4 || i == 5) ? TransportState.STOPPED : TransportState.NO_MEDIA_PRESENT;
        }
        return TransportState.PAUSED_PLAYBACK;
    }

    private static final class Entries extends java.util.AbstractList<O_0009> implements kotlin.enums.O_0001<O_0009> {
        private final O_0009[] entries;

        Entries(O_0009[] entries) {
            this.entries = entries;
        }

        @Override // java.util.AbstractList, java.util.List
        public O_0009 get(int i) {
            return this.entries[i];
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.entries.length;
        }
    }
}
