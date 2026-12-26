package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0029 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int f4093O_0001 = 0;

    static {
        String property;
        int i = kotlinx.coroutines.internal.O_0015.f4155O_0001;
        try {
            property = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            property = null;
        }
        if (!(property != null ? Boolean.parseBoolean(property) : false)) {
            O_0028 o_0028 = O_0028.f4091O_0005;
            return;
        }
        kotlinx.coroutines.scheduling.O_0009 o_0009 = O_0043.f4096O_0001;
        p_0147.O_0003 o_0003 = kotlinx.coroutines.internal.O_0012.f4152O_0001;
        p_0147.O_0003 o_00032 = o_0003.f1704O_0006;
        if (o_0003 instanceof O_0030) {
            return;
        }
        O_0028 o00000oo000ooOo0oO0ooOo000oo0Oo0o00000O1 = O_0028.f4091O_0005;
    }
}
