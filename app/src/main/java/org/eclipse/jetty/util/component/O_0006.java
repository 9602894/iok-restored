package org.eclipse.jetty.util.component;

import java.lang.ref.WeakReference;
import java.util.Properties;
import java.util.concurrent.CopyOnWriteArrayList;
import org.eclipse.jetty.util.O_0010;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final p_0034.O_0006 f4506O_0002;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final CopyOnWriteArrayList f4507O_0001 = new CopyOnWriteArrayList();

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        f4506O_0002 = p_0034.O_0003.O_0001(O_0006.class.getName());
    }

    public final void O_0001(p_0095.O_0009 o_0009, Object obj, String str) {
        p_0034.O_0005 o_0005 = (p_0034.O_0005) f4506O_0002;
        if (o_0005.O_0004()) {
            o_0005.O_0006("Container " + o_0009 + " + " + obj + " as " + str, new Object[0]);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f4507O_0001;
        if (copyOnWriteArrayList != null) {
            new WeakReference(o_0009);
            new WeakReference(obj);
            if (O_0010.size(copyOnWriteArrayList) <= 0) {
                return;
            }
            O_0010.get(copyOnWriteArrayList, 0).getClass();
            throw new ClassCastException();
        }
    }

    public final void O_0002() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f4507O_0001;
        if (copyOnWriteArrayList == null || O_0010.size(copyOnWriteArrayList) <= 0) {
            return;
        }
        O_0010.get(copyOnWriteArrayList, 0).getClass();
        throw new ClassCastException();
    }

    public final void O_0003(p_0095.O_0009 o_0009, Object obj, String str) {
        p_0034.O_0005 o_0005 = (p_0034.O_0005) f4506O_0002;
        if (o_0005.O_0004()) {
            o_0005.O_0006("Container " + o_0009 + " - " + obj + " as " + str, new Object[0]);
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f4507O_0001;
        if (copyOnWriteArrayList != null) {
            new WeakReference(o_0009);
            new WeakReference(obj);
            if (O_0010.size(copyOnWriteArrayList) <= 0) {
                return;
            }
            O_0010.get(copyOnWriteArrayList, 0).getClass();
            throw new ClassCastException();
        }
    }

    public final void O_0006() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f4507O_0001;
        if (copyOnWriteArrayList == null || O_0010.size(copyOnWriteArrayList) <= 0) {
            return;
        }
        O_0010.get(copyOnWriteArrayList, 0).getClass();
        throw new ClassCastException();
    }

    public final void O_0005(p_0095.O_0009 o_0009, Object obj, Object obj2, String str, boolean z) {
        if (obj != null && !obj.equals(obj2)) {
            O_0003(o_0009, obj, str);
            if (z) {
                O_0006();
            }
        }
        if (obj2 == null || obj2.equals(obj)) {
            return;
        }
        if (z) {
            O_0002();
        }
        O_0001(o_0009, obj2, str);
    }

    public final void O_0009(p_0095.O_0009 o_0009, Object[] objArr, Object[] objArr2, String str, boolean z) {
        Object[] objArr3 = null;
        if (objArr2 != null) {
            Object[] objArr4 = new Object[objArr2.length];
            int length = objArr2.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    break;
                }
                boolean z2 = true;
                if (objArr != null) {
                    int length2 = objArr.length;
                    while (true) {
                        length2--;
                        if (length2 <= 0) {
                            break;
                        }
                        Object obj = objArr2[i];
                        if (obj != null && obj.equals(objArr[length2])) {
                            objArr[length2] = null;
                            z2 = false;
                        }
                    }
                }
                if (z2) {
                    objArr4[i] = objArr2[i];
                }
                length = i;
            }
            objArr3 = objArr4;
        }
        if (objArr != null) {
            int length3 = objArr.length;
            while (true) {
                int i2 = length3 - 1;
                if (length3 <= 0) {
                    break;
                }
                Object obj2 = objArr[i2];
                if (obj2 != null) {
                    O_0003(o_0009, obj2, str);
                    if (z) {
                        Object obj3 = objArr[i2];
                        O_0006();
                    }
                }
                length3 = i2;
            }
        }
        if (objArr3 != null) {
            for (int i3 = 0; i3 < objArr3.length; i3++) {
                if (objArr3[i3] != null) {
                    if (z) {
                        O_0002();
                    }
                    O_0001(o_0009, objArr3[i3], str);
                }
            }
        }
    }
}
