package p_0070;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0001 f868O_0006 = new O_0001();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public boolean f869O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f870O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile UnsatisfiedLinkError f871O_0003;

    public final synchronized void O_0001() {
        if (!O_0002()) {
            try { throw new p_0045.O_0001(this.f871O_0003); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public final synchronized boolean O_0002() {
        if (!this.f869O_0001) {
            return this.f870O_0002;
        }
        try {
            Iterator it = f868O_0006.iterator();
            while (it.hasNext()) {
                System.loadLibrary((String) it.next());
            }
            this.f870O_0002 = true;
        } catch (UnsatisfiedLinkError e) {
            this.f871O_0003 = e;
            this.f870O_0002 = false;
        }
        this.f869O_0001 = false;
        return this.f870O_0002;
    }
}
