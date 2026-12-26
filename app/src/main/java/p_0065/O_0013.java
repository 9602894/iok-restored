package p_0065;

import java.util.EventObject;

/* JADX INFO: loaded from: classes2.dex */
public class O_0013 extends EventObject {
    private static final long serialVersionUID = -7467864054698729101L;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final transient O_0014 f1674O_0001;

    public O_0013(O_0010 o_0010, O_0014 o_0014) {
        super(o_0010);
        this.f1674O_0001 = o_0014;
    }

    public O_0010 getServletContext() {
        return (O_0010) super.getSource();
    }

    public O_0014 getServletRequest() {
        return this.f1674O_0001;
    }
}
