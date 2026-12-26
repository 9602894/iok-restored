package com.google.common.collect;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0165 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f3551O_0001 = new ArrayList();

    public final O_0111 O_0001() {
        ArrayList arrayList = this.f3551O_0001;
        int size = arrayList.size();
        O_0039.O_0009(size, "initialCapacity");
        Object[] objArrCopyOf = new Object[size];
        Collections.sort(arrayList, O_0036.rangeLexOrdering());
        O_0153 o_0153O_0029 = O_0039.O_0029(arrayList.iterator());
        int i = 0;
        while (o_0153O_0029.hasNext()) {
            O_0036 o_0036Span = (O_0036) o_0153O_0029.next();
            while (o_0153O_0029.hasNext()) {
                O_0036 o_0036 = (O_0036) o_0153O_0029.O_0001();
                if (!o_0036Span.isConnected(o_0036)) {
                    break;
                }
                org.eclipse.jetty.util.O_0007.O_0009(o_0036Span.intersection(o_0036).isEmpty(), "Overlapping ranges not permitted but found %s overlapping %s", o_0036Span, o_0036);
                o_0036Span = o_0036Span.span((O_0036) o_0153O_0029.next());
            }
            o_0036Span.getClass();
            int i2 = i + 1;
            int iO_0003 = O_0128.O_0003(objArrCopyOf.length, i2);
            if (iO_0003 > objArrCopyOf.length) {
                objArrCopyOf = Arrays.copyOf(objArrCopyOf, iO_0003);
            }
            objArrCopyOf[i] = o_0036Span;
            i = i2;
        }
        O_0027 o_0027AsImmutableList = O_0027.asImmutableList(objArrCopyOf, i);
        if (o_0027AsImmutableList.isEmpty()) {
            return O_0111.of();
        }
        return (o_0027AsImmutableList.size() == 1 && ((O_0036) O_0039.O_0021(o_0027AsImmutableList)).equals(O_0036.all())) ? O_0111.all() : new O_0111(o_0027AsImmutableList);
    }
}
