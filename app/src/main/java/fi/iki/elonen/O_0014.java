package fi.iki.elonen;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0014 extends Exception {
    private static final long serialVersionUID = 6569838532917408380L;
    private final O_0007 status;

    public O_0014(O_0007 o_0007, String str) {
        super(str);
        this.status = o_0007;
    }

    public O_0007 getStatus() {
        return this.status;
    }

    public O_0014(O_0007 o_0007, String str, Exception exc) {
        super(str, exc);
        this.status = o_0007;
    }
}
