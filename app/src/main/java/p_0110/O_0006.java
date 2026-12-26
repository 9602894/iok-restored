package p_0110;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 implements Serializable {
    public static final O_0006 INSTANCE = new O_0006();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return O_0009.Default;
    }
}
