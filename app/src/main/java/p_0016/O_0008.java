package p_0016;

import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.NavigableMap;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0007.O_0009 f416O_0001 = new p_0007.O_0009(3);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0009 f417O_0002 = new O_0009(0);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final HashMap f418O_0003 = new HashMap();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final HashMap f419O_0006 = new HashMap();

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final int f420O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f421O_0009;

    public O_0008(int i) {
        this.f420O_0005 = i;
    }

    public final synchronized void O_0001() {
        O_0003(0);
    }

    public final void O_0002(int i, Class cls) {
        NavigableMap navigableMapO_0008 = O_0008(cls);
        Integer num = (Integer) navigableMapO_0008.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapO_0008.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapO_0008.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public final void O_0003(int i) {
        while (this.f421O_0009 > i) {
            Object objO_0031 = this.f416O_0001.O_0031();
            p_0032.O_0010.O_0002(objO_0031);
            O_0003 o_0003O_0005 = O_0005(objO_0031.getClass());
            this.f421O_0009 -= o_0003O_0005.O_0002() * o_0003O_0005.O_0001(objO_0031);
            O_0002(o_0003O_0005.O_0001(objO_0031), objO_0031.getClass());
            if (Log.isLoggable(o_0003O_0005.O_0003(), 2)) {
                Log.v(o_0003O_0005.O_0003(), "evicted: " + o_0003O_0005.O_0001(objO_0031));
            }
        }
    }

    public final synchronized Object O_0006(int i, Class cls) {
        O_0005 o_0005;
        int i2;
        try {
            Integer num = (Integer) O_0008(cls).ceilingKey(Integer.valueOf(i));
            if (num == null || ((i2 = this.f421O_0009) != 0 && this.f420O_0005 / i2 < 2 && num.intValue() > i * 8)) {
                O_0009 o_0009 = this.f417O_0002;
                O_0007 o_0007O_0006 = (O_0007) ((ArrayDeque) o_0009.f406O_0001).poll();
                if (o_0007O_0006 == null) {
                    o_0007O_0006 = o_0009.O_0006();
                }
                o_0005 = (O_0005) o_0007O_0006;
                o_0005.f413O_0002 = i;
                o_0005.f414O_0003 = cls;
            } else {
                O_0009 o_00092 = this.f417O_0002;
                int iIntValue = num.intValue();
                O_0007 o_0007O_00062 = (O_0007) ((ArrayDeque) o_00092.f406O_0001).poll();
                if (o_0007O_00062 == null) {
                    o_0007O_00062 = o_00092.O_0006();
                }
                o_0005 = (O_0005) o_0007O_00062;
                o_0005.f413O_0002 = iIntValue;
                o_0005.f414O_0003 = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return O_0009(o_0005, cls);
    }

    public final O_0003 O_0005(Class cls) {
        HashMap map = this.f419O_0006;
        O_0003 o_0003 = (O_0003) map.get(cls);
        if (o_0003 == null) {
            if (cls.equals(int[].class)) {
                o_0003 = new O_0003(1);
            } else {
                if (!cls.equals(byte[].class)) {
                    throw new IllegalArgumentException("No array pool found for: ".concat(cls.getSimpleName()));
                }
                o_0003 = new O_0003(0);
            }
            map.put(cls, o_0003);
        }
        return o_0003;
    }

    public final Object O_0009(O_0005 o_0005, Class cls) {
        Object obj;
        O_0003 o_0003O_0005 = O_0005(cls);
        Object objO_0015 = this.f416O_0001.O_0015(o_0005);
        if (objO_0015 != null) {
            this.f421O_0009 -= o_0003O_0005.O_0002() * o_0003O_0005.O_0001(objO_0015);
            O_0002(o_0003O_0005.O_0001(objO_0015), cls);
        }
        if (objO_0015 != null) {
            return objO_0015;
        }
        if (Log.isLoggable(o_0003O_0005.O_0003(), 2)) {
            Log.v(o_0003O_0005.O_0003(), "Allocated " + o_0005.f413O_0002 + " bytes");
        }
        int i = o_0005.f413O_0002;
        switch (o_0003O_0005.f407O_0001) {
            case 0:
                obj = new byte[i];
                break;
            default:
                obj = new int[i];
                break;
        }
        return obj;
    }

    public final NavigableMap O_0008(Class cls) {
        HashMap map = this.f418O_0003;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public final synchronized void O_0010(Object obj) {
        Class<?> cls = obj.getClass();
        O_0003 o_0003O_0005 = O_0005(cls);
        int iO_0001 = o_0003O_0005.O_0001(obj);
        int iO_0002 = o_0003O_0005.O_0002() * iO_0001;
        if (iO_0002 <= this.f420O_0005 / 2) {
            O_0009 o_0009 = this.f417O_0002;
            O_0007 o_0007O_0006 = (O_0007) ((ArrayDeque) o_0009.f406O_0001).poll();
            if (o_0007O_0006 == null) {
                o_0007O_0006 = o_0009.O_0006();
            }
            O_0005 o_0005 = (O_0005) o_0007O_0006;
            o_0005.f413O_0002 = iO_0001;
            o_0005.f414O_0003 = cls;
            this.f416O_0001.O_0019(o_0005, obj);
            NavigableMap navigableMapO_0008 = O_0008(cls);
            Integer num = (Integer) navigableMapO_0008.get(Integer.valueOf(o_0005.f413O_0002));
            Integer numValueOf = Integer.valueOf(o_0005.f413O_0002);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapO_0008.put(numValueOf, Integer.valueOf(iIntValue));
            this.f421O_0009 += iO_0002;
            O_0003(this.f420O_0005);
        }
    }

    public final synchronized void O_0007(int i) {
        try {
            if (i >= 40) {
                O_0001();
            } else if (i >= 20 || i == 15) {
                O_0003(this.f420O_0005 / 2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
