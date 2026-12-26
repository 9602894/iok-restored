package p_0020;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class O_0016 {
    public static final O_0016 MEMORY;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ O_0016[] f603O_0001;
    public static final O_0016 QUALITY;

    static {
        O_0016 o_0016 = new O_0016("MEMORY", 0);
        MEMORY = o_0016;
        O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = new O_0016("QUALITY", 1);
        QUALITY = o00000OOoOOO00O00o0ooooooooO000ooooO0001;
        f603O_0001 = new O_0016[]{o_0016, o00000OOoOOO00O00o0ooooooooO000ooooO0001};
    }

    public static O_0016 valueOf(String str) {
        return (O_0016) Enum.valueOf(O_0016.class, str);
    }

    public static O_0016[] values() {
        return (O_0016[]) f603O_0001.clone();
    }
}
