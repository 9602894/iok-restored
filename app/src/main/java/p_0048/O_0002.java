package p_0048;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 implements O_0003, Serializable {
    private final Object value;

    public O_0002(Object obj) {
        this.value = obj;
    }

    @Override // p_0048.O_0003
    public Object getValue() {
        return this.value;
    }

    public boolean isInitialized() {
        return true;
    }

    public String toString() {
        return String.valueOf(getValue());
    }
}
