package p_0065;

/* JADX INFO: loaded from: classes2.dex */
public class O_0015 extends O_0007 {
    private boolean permanent;
    private int seconds;
    private O_0009 servlet;

    public O_0015(O_0009 o_0009, String str) {
        super(str);
        this.servlet = o_0009;
        this.permanent = true;
    }

    public O_0009 getServlet() {
        return this.servlet;
    }

    public int getUnavailableSeconds() {
        if (this.permanent) {
            return -1;
        }
        return this.seconds;
    }

    public boolean isPermanent() {
        return this.permanent;
    }

    public O_0015(int i, O_0009 o_0009, String str) {
        super(str);
        this.servlet = o_0009;
        if (i <= 0) {
            this.seconds = -1;
        } else {
            this.seconds = i;
        }
        this.permanent = false;
    }

    public O_0015(String str) {
        super(str);
        this.permanent = true;
    }

    public O_0015(String str, int i) {
        super(str);
        if (i <= 0) {
            this.seconds = -1;
        } else {
            this.seconds = i;
        }
        this.permanent = false;
    }
}
