package kotlin.sequences;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.O_0021;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0007 extends O_0014 {
    public static Object O_0035(O_0006 o_0006) {
        O_0003 o_0003 = new O_0003(o_0006);
        if (o_0003.hasNext()) {
            return o_0003.next();
        }
        return null;
    }

    public static O_0009 O_0053(Object obj, Function1 nextFunction) {
        kotlin.jvm.internal.O_0007.O_0005(nextFunction, "nextFunction");
        return obj == null ? O_0002.f4025O_0001 : new O_0006(new O_0013(obj), nextFunction);
    }

    public static O_0006 O_0050(O_0009 o_0009, Function1 transform) {
        kotlin.jvm.internal.O_0007.O_0005(transform, "transform");
        O_0006 o_0006 = new O_0006(o_0009, transform);
        O_0011 predicate = O_0011.INSTANCE;
        kotlin.jvm.internal.O_0007.O_0005(predicate, "predicate");
        return new O_0006(o_0006, predicate);
    }

    public static List O_0061(O_0009 o_0009) {
        ArrayList arrayList = new ArrayList();
        Iterator it = o_0009.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        int size = arrayList.size();
        if (size != 0) {
            return size != 1 ? arrayList : org.eclipse.jetty.util.O_0007.O_0026(arrayList.get(0));
        }
        return O_0021.INSTANCE;
    }
}
