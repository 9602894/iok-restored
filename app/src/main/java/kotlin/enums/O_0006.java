package kotlin.enums;

import java.io.Serializable;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006<E extends Enum<E>> implements Serializable {
    private static final long serialVersionUID = 0;
    private final Class<E> c;

    public O_0006(E[] entries) {
        O_0007.O_0005(entries, "entries");
        Class componentType = entries.getClass().getComponentType();
        O_0007.O_0002(componentType);
        this.c = (Class<E>) componentType;
    }

    private final Object readResolve() {
        E[] enumConstants = this.c.getEnumConstants();
        O_0007.O_0006(enumConstants, "c.enumConstants");
        O_0003<E> o_0003 = new O_0003<>(new O_0002<>(enumConstants));
        o_0003.size();
        return o_0003;
    }
}
