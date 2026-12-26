package com.google.common.collect;

import java.util.Collection;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0219 extends O_0031 {
    public O_0219(int i) {
        super(i);
    }

    public static <E> O_0219 create() {
        return create(3);
    }





    @Override // com.google.common.collect.O_0031
    public O_0079 newBackingMap(int i) {
        return new O_0350(i);
    }

    public static <E> O_0219 create(int i) {
        return new O_0219(i);
    }

    public static <E> O_0219 create(Iterable<? extends E> iterable) {
        O_0219 o_0219Create = create(iterable instanceof O_0098 ? ((O_0098) iterable).elementSet().size() : 11);
        if (iterable instanceof Collection) {
            o_0219Create.addAll((Collection) iterable);
        } else {
            iterable.getClass();
            O_0039.O_0001(o_0219Create, iterable.iterator());
        }
        return o_0219Create;
    }
}
