package p_0065;

/* JADX INFO: loaded from: classes2.dex */
public class O_0007 extends Exception {
    private Throwable rootCause;

    public O_0007() {
    }

    public Throwable getRootCause() {
        return this.rootCause;
    }

    public O_0007(String str) {
        super(str);
    }

    public O_0007(String str, Throwable th) {
        super(str, th);
        this.rootCause = th;
    }

    public O_0007(Throwable th) {
        super(th);
        this.rootCause = th;
    }
}
