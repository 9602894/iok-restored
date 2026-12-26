package p_0030;

import p_0015.O_0016;
import p_0015.O_0043;
import p_0028.O_0005;
import p_0032.O_0011;
import androidx.collection.ArrayMap;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0043 f711O_0003 = new O_0043(Object.class, Object.class, Object.class, Collections.singletonList(new O_0016(Object.class, Object.class, Object.class, Collections.emptyList(), new O_0005(0), null)), null);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayMap f712O_0001 = new ArrayMap();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final AtomicReference f713O_0002 = new AtomicReference();

    public final void O_0001(Class cls, Class cls2, Class cls3, O_0043 o_0043) {
        synchronized (this.f712O_0001) {
            ArrayMap arrayMap = this.f712O_0001;
            O_0011 o_0011 = new O_0011(cls, cls2, cls3);
            if (o_0043 == null) {
                o_0043 = f711O_0003;
            }
            arrayMap.put(o_0011, o_0043);
        }
    }
}
