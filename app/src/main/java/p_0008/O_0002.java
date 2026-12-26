package p_0008;

import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f50O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f51O_0002;

    public /* synthetic */ O_0002(String str, int i) {
        this.f50O_0001 = i;
        this.f51O_0002 = str;
    }

    public static void O_0002(O_0002 o_0002, String message) {
        o_0002.getClass();
        O_0007.O_0005(message, "message");
        O_0001.O_0038(30, o_0002.O_0001(), message, null);
    }

    public static void O_0003(O_0002 o_0002, String message) {
        o_0002.getClass();
        O_0007.O_0005(message, "message");
        O_0001.O_0038(40, o_0002.O_0001(), message, null);
    }

    public String O_0001() {
        return O_0001.O_0015(new StringBuilder("DLNA_"), this.f51O_0002, "");
    }

    public String toString() {
        switch (this.f50O_0001) {
            case 1:
                return "<" + this.f51O_0002 + '>';
            default:
                return super.toString();
        }
    }
}
