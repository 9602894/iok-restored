package p_0200;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 implements InvocationHandler {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final Logger f2128O_0003 = Logger.getLogger(O_0001.class.getName());

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ConcurrentHashMap f2129O_0001 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f2130O_0002;

    public O_0001(List list, Class cls, Class[] clsArr, Object[] objArr) {
        f2128O_0003.fine("Creating state machine with initial state: " + cls);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Class cls2 = (Class) it.next();
            try {
                Object objNewInstance = cls2.getConstructor(clsArr).newInstance(objArr);
                f2128O_0003.fine("Adding state instance: " + objNewInstance.getClass().getName());
                this.f2129O_0001.put(cls2, objNewInstance);
            } catch (NoSuchMethodException e) {
                throw new RuntimeException("State " + cls2.getName() + " has the wrong constructor: " + e, e);
            } catch (Exception e2) {
                throw new RuntimeException("State " + cls2.getName() + " can't be instantiated: " + e2, e2);
            }
        }
        if (!this.f2129O_0001.containsKey(cls)) {
            throw new RuntimeException(p_0008.O_0001.O_0008(cls, "Initial state not in list of states: "));
        }
        this.f2130O_0002 = this.f2129O_0001.get(cls);
        synchronized (this) {
            O_0002(this.f2130O_0002);
        }
    }

    public static void O_0002(Object obj) {
        String strConcat = "Trying to invoke entry method of state: ".concat(obj.getClass().getName());
        Logger logger = f2128O_0003;
        logger.fine(strConcat);
        try {
            obj.getClass().getMethod("onEntry", null).invoke(obj, null);
        } catch (NoSuchMethodException unused) {
            logger.finer("No entry method found on state: ".concat(obj.getClass().getName()));
        } catch (Exception e) {
            throw new O_0003("State '" + obj.getClass().getName() + "' entry method threw exception: " + e, e);
        }
    }

    public static void O_0003(Object obj) {
        String strConcat = "Trying to invoking exit method of state: ".concat(obj.getClass().getName());
        Logger logger = f2128O_0003;
        logger.finer(strConcat);
        try {
            obj.getClass().getMethod("onExit", null).invoke(obj, null);
        } catch (NoSuchMethodException unused) {
            logger.finer("No exit method found on state: ".concat(obj.getClass().getName()));
        } catch (Exception e) {
            throw new O_0003("State '" + obj.getClass().getName() + "' exit method threw exception: " + e, e);
        }
    }

    public final Method O_0001(Method method) {
        try {
            return this.f2130O_0002.getClass().getMethod(method.getName(), method.getParameterTypes());
        } catch (NoSuchMethodException unused) {
            throw new O_0003("State '" + this.f2130O_0002.getClass().getName() + "' doesn't support signal '" + method.getName() + "'");
        }
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        Object obj2;
        synchronized (this) {
            try {
                if ("getCurrentState".equals(method.getName()) && method.getParameterTypes().length == 0) {
                    return this.f2130O_0002;
                }
                if ("forceState".equals(method.getName()) && method.getParameterTypes().length == 1 && objArr.length == 1 && (obj2 = objArr[0]) != null && (obj2 instanceof Class)) {
                    Object obj3 = this.f2129O_0001.get((Class) obj2);
                    if (obj3 == null) {
                        throw new O_0003("Can't force to invalid state: " + objArr[0]);
                    }
                    f2128O_0003.finer("Forcing state machine into state: ".concat(obj3.getClass().getName()));
                    O_0003(this.f2130O_0002);
                    this.f2130O_0002 = obj3;
                    O_0002(obj3);
                    return null;
                }
                Method methodO_0001 = O_0001(method);
                Logger logger = f2128O_0003;
                logger.fine("Invoking signal method of current state: " + methodO_0001.toString());
                Object objInvoke = methodO_0001.invoke(this.f2130O_0002, objArr);
                if (objInvoke != null && (objInvoke instanceof Class)) {
                    Class cls = (Class) objInvoke;
                    if (this.f2129O_0001.containsKey(cls)) {
                        logger.fine("Executing transition to next state: ".concat(cls.getName()));
                        O_0003(this.f2130O_0002);
                        Object obj4 = this.f2129O_0001.get(cls);
                        this.f2130O_0002 = obj4;
                        O_0002(obj4);
                    }
                }
                return objInvoke;
            } catch (Throwable th) {
                try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
    }
}
