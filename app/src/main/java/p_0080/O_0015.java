package p_0080;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final com.github.tvbox.osc.ui.dialog.O_0003 f2125O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0013 f2126O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile boolean f2127O_0003 = true;

    public O_0015(com.github.tvbox.osc.ui.dialog.O_0003 o_0003, O_0013 o_0013) {
        this.f2125O_0001 = o_0003;
        this.f2126O_0002 = o_0013;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0015)) {
            return false;
        }
        O_0015 o_0015 = (O_0015) obj;
        return this.f2125O_0001 == o_0015.f2125O_0001 && this.f2126O_0002.equals(o_0015.f2126O_0002);
    }

    public final int hashCode() {
        return this.f2126O_0002.f2116O_0009.hashCode() + this.f2125O_0001.hashCode();
    }
}
