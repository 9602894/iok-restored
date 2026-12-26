package kotlin.enums;

import java.io.Serializable;
import kotlin.collections.O_0008;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003<E extends Enum<E>> extends O_0008<E> implements O_0001<E>, Serializable {
    private volatile E[] _entries;
    private final Function0<E[]> entriesProvider;

    public O_0003(Function0<E[]> entriesProvider) {
        O_0007.O_0005(entriesProvider, "entriesProvider");
        this.entriesProvider = entriesProvider;
    }

    private final Object writeReplace() {
        return new O_0006<>(O_0001());
    }

    public final E[] O_0001() {
        E[] enumArr = this._entries;
        if (enumArr != null) {
            return enumArr;
        }
        E[] enumArrInvoke = this.entriesProvider.invoke();
        this._entries = enumArrInvoke;
        return enumArrInvoke;
    }


    @Override // kotlin.collections.O_0002
    public int getSize() {
        return O_0001().length;
    }



    public boolean contains(E element) {
        O_0007.O_0005(element, "element");
        E[] enumArrO_0001 = O_0001();
        int iOrdinal = element.ordinal();
        O_0007.O_0005(enumArrO_0001, "<this>");
        return ((iOrdinal < 0 || iOrdinal > enumArrO_0001.length - 1) ? null : enumArrO_0001[iOrdinal]) == element;
    }

    @Override // java.util.List
    public E get(int i) {
        E[] enumArrO_0001 = O_0001();
        kotlin.collections.O_0003 o_0003 = O_0008.Companion;
        int length = enumArrO_0001.length;
        o_0003.getClass();
        kotlin.collections.O_0003.O_0001(i, length);
        return enumArrO_0001[i];
    }

    public int indexOf(E element) {
        O_0007.O_0005(element, "element");
        int iOrdinal = element.ordinal();
        E[] enumArrO_0001 = O_0001();
        O_0007.O_0005(enumArrO_0001, "<this>");
        if (((iOrdinal < 0 || iOrdinal > enumArrO_0001.length + (-1)) ? null : enumArrO_0001[iOrdinal]) == element) {
            return iOrdinal;
        }
        return -1;
    }

    public int lastIndexOf(E element) {
        O_0007.O_0005(element, "element");
        return indexOf(element);
    }
}
