package p_0080;

import android.os.Looper;
import com.google.common.util.concurrent.O_0028;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.logging.Level;
import org.greenrobot.eventbus.android.AndroidComponentsImpl;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 {

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public static volatile O_0006 f2076O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public static final O_0005 f2077O_0022;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public static final HashMap f2078O_0018;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final HashMap f2079O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final HashMap f2080O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ConcurrentHashMap f2081O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0110.O_0002 f2082O_0006 = new p_0110.O_0002(2);

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final p_0004.O_0007 f2083O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0008 f2084O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final O_0001 f2085O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final O_0028 f2086O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final O_0011 f2087O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final ExecutorService f2088O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public final boolean f2089O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final boolean f2090O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final boolean f2091O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final boolean f2092O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public final boolean f2093O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public final p_0004.O_0007 f2094O_0016;

    static {
        O_0005 o_0005 = new O_0005();
        o_0005.f2096O_0001 = O_0005.f2095O_0002;
        f2077O_0022 = o_0005;
        f2078O_0018 = new HashMap();
    }

    public O_0006() {
        f2077O_0022.getClass();
        AndroidComponentsImpl androidComponentsImpl = AndroidComponentsImpl.f4509O_0003;
        this.f2094O_0016 = androidComponentsImpl != null ? androidComponentsImpl.f4510O_0001 : new p_0004.O_0007(25);
        this.f2079O_0001 = new HashMap();
        this.f2080O_0002 = new HashMap();
        this.f2081O_0003 = new ConcurrentHashMap();
        p_0004.O_0007 o_0007 = androidComponentsImpl != null ? androidComponentsImpl.f4511O_0002 : null;
        this.f2083O_0005 = o_0007;
        this.f2084O_0009 = o_0007 != null ? new O_0008(this, Looper.getMainLooper()) : null;
        this.f2085O_0008 = new O_0001(this);
        this.f2086O_0010 = new O_0028(this);
        this.f2087O_0007 = new O_0011();
        this.f2089O_0014 = true;
        this.f2090O_0013 = true;
        this.f2091O_0004 = true;
        this.f2092O_0011 = true;
        this.f2093O_0015 = true;
        this.f2088O_0012 = O_0005.f2095O_0002;
    }

    public static void O_0001(ArrayList arrayList, Class[] clsArr) {
        for (Class cls : clsArr) {
            if (!arrayList.contains(cls)) {
                arrayList.add(cls);
                O_0001(arrayList, cls.getInterfaces());
            }
        }
    }

    public static O_0006 O_0002() {
        O_0006 o_0006 = f2076O_0017;
        if (o_0006 == null) {
            synchronized (O_0006.class) {
                try {
                    o_0006 = f2076O_0017;
                    if (o_0006 == null) {
                        o_0006 = new O_0006();
                        f2076O_0017 = o_0006;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return o_0006;
    }

    public final void O_0003(O_0007 o_0007) {
        Object obj = o_0007.f2105O_0001;
        O_0015 o_0015 = o_0007.f2106O_0002;
        o_0007.f2105O_0001 = null;
        o_0007.f2106O_0002 = null;
        o_0007.f2107O_0003 = null;
        ArrayList arrayList = O_0007.f2104O_0006;
        synchronized (arrayList) {
            if (arrayList.size() < 10000) {
                arrayList.add(o_0007);
            }
        }
        if (o_0015.f2127O_0003) {
            O_0006(o_0015, obj);
        }
    }

    public final void O_0006(O_0015 o_0015, Object obj) {
        try {
            o_0015.f2126O_0002.f2111O_0001.invoke(o_0015.f2125O_0001, obj);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("Unexpected exception", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            boolean z = obj instanceof O_0014;
            boolean z2 = this.f2089O_0014;
            p_0004.O_0007 o_0007 = this.f2094O_0016;
            if (!z) {
                if (z2) {
                    o_0007.O_0022(Level.SEVERE, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + o_0015.f2125O_0001.getClass(), cause);
                }
                if (this.f2091O_0004) {
                    O_0009(new O_0014(cause, obj, o_0015.f2125O_0001));
                    return;
                }
                return;
            }
            if (z2) {
                Level level = Level.SEVERE;
                o_0007.O_0022(level, "SubscriberExceptionEvent subscriber " + o_0015.f2125O_0001.getClass() + " threw an exception", cause);
                O_0014 o_0014 = (O_0014) obj;
                o_0007.O_0022(level, "Initial event " + o_0014.f2109O_0002 + " caused exception in " + o_0014.f2110O_0003, o_0014.f2108O_0001);
            }
        }
    }

    public final synchronized boolean O_0005(com.github.tvbox.osc.ui.dialog.O_0003 o_0003) {
        return this.f2080O_0002.containsKey(o_0003);
    }

    public final void O_0009(Object obj) {
        O_0003 o_0003 = (O_0003) this.f2082O_0006.get();
        ArrayList arrayList = o_0003.f2072O_0001;
        arrayList.add(obj);
        if (o_0003.f2073O_0002) {
            return;
        }
        o_0003.f2074O_0003 = this.f2083O_0005 == null || Looper.getMainLooper() == Looper.myLooper();
        o_0003.f2073O_0002 = true;
        while (!arrayList.isEmpty()) {
            try {
                O_0008(arrayList.remove(0), o_0003);
            } catch (Throwable th) {
                o_0003.f2073O_0002 = false;
                o_0003.f2074O_0003 = false;
                throw th;
            }
        }
        o_0003.f2073O_0002 = false;
        o_0003.f2074O_0003 = false;
    }

    public final void O_0008(Object obj, O_0003 o_0003) {
        boolean zO_0010;
        List list;
        Class<?> cls = obj.getClass();
        if (this.f2093O_0015) {
            HashMap map = f2078O_0018;
            synchronized (map) {
                try {
                    List list2 = (List) map.get(cls);
                    list = list2;
                    if (list2 == null) {
                        ArrayList arrayList = new ArrayList();
                        for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                            arrayList.add(superclass);
                            O_0001(arrayList, superclass.getInterfaces());
                        }
                        f2078O_0018.put(cls, arrayList);
                        list = arrayList;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int size = list.size();
            zO_0010 = false;
            for (int i = 0; i < size; i++) {
                zO_0010 |= O_0010(obj, o_0003, (Class) list.get(i));
            }
        } else {
            zO_0010 = O_0010(obj, o_0003, cls);
        }
        if (zO_0010) {
            return;
        }
        if (this.f2090O_0013) {
            this.f2094O_0016.O_0017(Level.FINE, "No subscribers registered for event " + cls);
        }
        if (!this.f2092O_0011 || cls == O_0010.class || cls == O_0014.class) {
            return;
        }
        O_0009(new O_0010(obj, 0));
    }

    public final boolean O_0010(Object obj, O_0003 o_0003, Class cls) {
        CopyOnWriteArrayList<O_0015> copyOnWriteArrayList;
        synchronized (this) {
            copyOnWriteArrayList = (CopyOnWriteArrayList) this.f2079O_0001.get(cls);
        }
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        for (O_0015 o_0015 : copyOnWriteArrayList) {
            o_0003.f2075O_0006 = obj;
            O_0007(o_0015, obj, o_0003.f2074O_0003);
        }
        return true;
    }

    public final void O_0007(O_0015 o_0015, Object obj, boolean z) {
        int i = O_0002.f2071O_0001[o_0015.f2126O_0002.f2112O_0002.ordinal()];
        if (i == 1) {
            O_0006(o_0015, obj);
            return;
        }
        O_0008 o_0008 = this.f2084O_0009;
        if (i == 2) {
            if (z) {
                O_0006(o_0015, obj);
                return;
            } else {
                o_0008.O_0001(o_0015, obj);
                return;
            }
        }
        if (i == 3) {
            if (o_0008 != null) {
                o_0008.O_0001(o_0015, obj);
                return;
            } else {
                O_0006(o_0015, obj);
                return;
            }
        }
        if (i != 4) {
            if (i != 5) {
                throw new IllegalStateException("Unknown thread mode: " + o_0015.f2126O_0002.f2112O_0002);
            }
            O_0028 o_0028 = this.f2086O_0010;
            o_0028.getClass();
            ((p_0007.O_0009) o_0028.f3773O_0002).O_0011(O_0007.O_0001(o_0015, obj));
            ((O_0006) o_0028.f3774O_0003).getClass();
            O_0005.f2095O_0002.execute(o_0028);
            return;
        }
        if (!z) {
            O_0006(o_0015, obj);
            return;
        }
        O_0001 o_0001 = this.f2085O_0008;
        o_0001.getClass();
        O_0007 o_0007O_0001 = O_0007.O_0001(o_0015, obj);
        synchronized (o_0001) {
            try {
                o_0001.f2068O_0001.O_0011(o_0007O_0001);
                if (!o_0001.f2070O_0003) {
                    o_0001.f2070O_0003 = true;
                    o_0001.f2069O_0002.getClass();
                    O_0005.f2095O_0002.execute(o_0001);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0012(com.github.tvbox.osc.ui.dialog.O_0003 o_0003) {
        Method[] methods;
        O_0012 o_0012;
        boolean zO_0001;
        if (com.bumptech.glide.O_0003.O_0013()) {
            try {
                AndroidComponentsImpl androidComponentsImpl = AndroidComponentsImpl.f4509O_0003;
            } catch (Exception unused) {
                throw new RuntimeException("It looks like you are using EventBus on Android, make sure to add the \"eventbus\" Android library to your dependencies.");
            }
        }
        Class<?> cls = o_0003.getClass();
        this.f2087O_0007.getClass();
        ConcurrentHashMap concurrentHashMap = O_0011.f2123O_0001;
        List list = (List) concurrentHashMap.get(cls);
        List list2 = list;
        if (list == null) {
            O_0004 o_0004O_0002 = O_0011.O_0002();
            o_0004O_0002.f2121O_0005 = cls;
            char c = 0;
            o_0004O_0002.f2122O_0009 = false;
            while (true) {
                Class cls2 = o_0004O_0002.f2121O_0005;
                if (cls2 == null) {
                    ArrayList arrayListO_0001 = O_0011.O_0001(o_0004O_0002);
                    if (!arrayListO_0001.isEmpty()) {
                        concurrentHashMap.put(cls, arrayListO_0001);
                        list2 = arrayListO_0001;
                        break;
                    } else {
                        throw new O_0009("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
                    }
                }
                try {
                    try {
                        methods = cls2.getDeclaredMethods();
                    } catch (LinkageError e) {
                        throw new O_0009(p_0008.O_0001.O_0012("Could not inspect methods of ".concat(o_0004O_0002.f2121O_0005.getName()), ". Please make this class visible to EventBus annotation processor to avoid reflection."), e);
                    }
                } catch (Throwable unused2) {
                    methods = o_0004O_0002.f2121O_0005.getMethods();
                    o_0004O_0002.f2122O_0009 = true;
                }
                int length = methods.length;
                int i = 0;
                while (i < length) {
                    Method method = methods[i];
                    int modifiers = method.getModifiers();
                    if ((modifiers & 1) != 0 && (modifiers & 5192) == 0) {
                        Class<?>[] parameterTypes = method.getParameterTypes();
                        if (parameterTypes.length == 1 && (o_0012 = (O_0012) method.getAnnotation(O_0012.class)) != null) {
                            Class<?> cls3 = parameterTypes[c];
                            HashMap map = o_0004O_0002.f2118O_0002;
                            Object objPut = map.put(cls3, method);
                            if (objPut == null) {
                                zO_0001 = true;
                            } else {
                                if (objPut instanceof Method) {
                                    if (!o_0004O_0002.O_0001((Method) objPut, cls3)) {
                                        throw new IllegalStateException();
                                    }
                                    map.put(cls3, o_0004O_0002);
                                }
                                zO_0001 = o_0004O_0002.O_0001(method, cls3);
                            }
                            if (zO_0001) {
                                o_0004O_0002.f2117O_0001.add(new O_0013(method, cls3, o_0012.threadMode(), o_0012.priority(), o_0012.sticky()));
                            }
                        }
                    }
                    i++;
                    c = 0;
                }
                if (o_0004O_0002.f2122O_0009) {
                    o_0004O_0002.f2121O_0005 = null;
                } else {
                    Class superclass = o_0004O_0002.f2121O_0005.getSuperclass();
                    o_0004O_0002.f2121O_0005 = superclass;
                    String name = superclass.getName();
                    if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                        o_0004O_0002.f2121O_0005 = null;
                    }
                }
                c = 0;
            }
        }
        synchronized (this) {
            try {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    O_0014(o_0003, (O_0013) it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0014(com.github.tvbox.osc.ui.dialog.O_0003 o_0003, O_0013 o_0013) {
        Object value;
        Class cls = o_0013.f2113O_0003;
        O_0015 o_0015 = new O_0015(o_0003, o_0013);
        HashMap map = this.f2079O_0001;
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) map.get(cls);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            map.put(cls, copyOnWriteArrayList);
        } else if (copyOnWriteArrayList.contains(o_0015)) {
            throw new O_0009("Subscriber " + o_0003.getClass() + " already registered to event " + cls);
        }
        int size = copyOnWriteArrayList.size();
        for (int i = 0; i <= size; i++) {
            if (i != size) {
                if (o_0013.f2114O_0006 <= ((O_0015) copyOnWriteArrayList.get(i)).f2126O_0002.f2114O_0006) {
                }
            }
            copyOnWriteArrayList.add(i, o_0015);
            break;
        }
        HashMap map2 = this.f2080O_0002;
        List arrayList = (List) map2.get(o_0003);
        if (arrayList == null) {
            arrayList = new ArrayList();
            map2.put(o_0003, arrayList);
        }
        arrayList.add(cls);
        if (o_0013.f2115O_0005) {
            ConcurrentHashMap concurrentHashMap = this.f2081O_0003;
            p_0004.O_0007 o_0007 = this.f2083O_0005;
            if (!this.f2093O_0015) {
                Object obj = concurrentHashMap.get(cls);
                if (obj != null) {
                    O_0007(o_0015, obj, o_0007 == null || Looper.getMainLooper() == Looper.myLooper());
                    return;
                }
                return;
            }
            for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (concurrentHashMap.entrySet())) {
                if (cls.isAssignableFrom((Class) entry.getKey()) && (value = entry.getValue()) != null) {
                    O_0007(o_0015, value, o_0007 == null || Looper.getMainLooper() == Looper.myLooper());
                }
            }
        }
    }

    public final String toString() {
        return "EventBus[indexCount=0, eventInheritance=" + this.f2093O_0015 + "]";
    }
}
