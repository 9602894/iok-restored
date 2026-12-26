package com.quickjs;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 implements O_0040 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final QuickJS f3848O_0001;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Handler f3850O_0003;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final p_0080.O_0010 f3852O_0005;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0040 f3849O_0002 = new QuickJSNativeImpl();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Thread f3851O_0006 = Thread.currentThread();

    public O_0015(QuickJS quickJS) {
        this.f3848O_0001 = quickJS;
        this.f3850O_0003 = Looper.myLooper() != null ? new Handler(Looper.myLooper()) : null;
        p_0080.O_0010 o_0010 = new p_0080.O_0010(11, false);
        synchronized (o_0010) {
            try {
                Thread thread = (Thread) o_0010.f2103O_0002;
                if (thread != null && thread != Thread.currentThread()) {
                    throw new Error("All QuickJS methods must be called on the same thread. Invalid QuickJS thread access: current thread is " + Thread.currentThread() + " while the locker has thread " + ((Thread) o_0010.f2103O_0002));
                }
                if (((Thread) o_0010.f2103O_0002) != Thread.currentThread()) {
                    o_0010.f2103O_0002 = Thread.currentThread();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f3852O_0005 = o_0010;
    }

    public final Object O_0001(O_0011 o_0011) {
        if (this.f3848O_0001.f3867O_0001) {
            Log.e("QuickJS", "QuickJS is released");
            return null;
        }
        if (Thread.currentThread() == this.f3851O_0006) {
            return o_0011.run();
        }
        Handler handler = this.f3850O_0003;
        if (handler == null) {
            this.f3852O_0005.O_0002();
            return o_0011.run();
        }
        Object[] objArr = new Object[2];
        RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
        handler.post(new p_0007.O_0012(objArr, 11, o_0011, runtimeExceptionArr));
        synchronized (objArr) {
            try {
                if (objArr[1] == null) {
                    objArr.wait();
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        RuntimeException runtimeException = runtimeExceptionArr[0];
        if (runtimeException == null) {
            return objArr[0];
        }
        throw runtimeException;
    }

    public final void O_0002(final boolean z, final Runnable runnable) {
        if (this.f3848O_0001.f3867O_0001) {
            Log.e("QuickJS", "QuickJS is released");
            return;
        }
        if (Thread.currentThread() == this.f3851O_0006) {
            runnable.run();
            return;
        }
        Handler handler = this.f3850O_0003;
        if (handler == null) {
            this.f3852O_0005.O_0002();
            runnable.run();
            return;
        }
        final Object[] objArr = new Object[2];
        final RuntimeException[] runtimeExceptionArr = new RuntimeException[1];
        handler.post(new Runnable() { // from class: com.quickjs.O_0013
            @Override // java.lang.Runnable
            public final void run() {
                O_0015 o_0015 = this.f3839O_0001;
                Runnable runnable2 = runnable;
                RuntimeException[] runtimeExceptionArr2 = runtimeExceptionArr;
                boolean z2 = z;
                Object[] objArr2 = objArr;
                o_0015.getClass();
                try {
                    if (!o_0015.f3848O_0001.f3867O_0001) {
                        runnable2.run();
                    }
                } catch (RuntimeException e) {
                    runtimeExceptionArr2[0] = e;
                }
                if (z2) {
                    synchronized (objArr2) {
                        objArr2[1] = Boolean.TRUE;
                        objArr2.notifyAll();
                    }
                }
            }
        });
        if (z) {
            synchronized (objArr) {
                try {
                    if (objArr[1] == null) {
                        objArr.wait();
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            RuntimeException runtimeException = runtimeExceptionArr[0];
            if (runtimeException != null) {
                throw runtimeException;
            }
        }
    }

    @Override // com.quickjs.O_0040
    public final JSValue _Undefined(long j) {
        return (JSValue) O_0001(new O_0002(this, j, 4));
    }

    @Override // com.quickjs.O_0040
    public final void _arrayAdd(final long j, JSValue jSValue, final Object obj) {
        final JSArray jSArray = (JSArray) jSValue;
        O_0002(true, new Runnable() { // from class: com.quickjs.O_0008
            @Override // java.lang.Runnable
            public final void run() {
                this.f3814O_0001.f3849O_0002._arrayAdd(j, jSArray, obj);
            }
        });
    }

    @Override // com.quickjs.O_0040
    public final Object _arrayGet(final long j, final int i, JSValue jSValue, final int i2) {
        final JSArray jSArray = (JSArray) jSValue;
        return O_0001(new O_0011() { // from class: com.quickjs.O_0005
            @Override // com.quickjs.O_0011
            public final Object run() {
                return this.f3805O_0001.f3849O_0002._arrayGet(j, i, jSArray, i2);
            }
        });
    }

    @Override // com.quickjs.O_0040
    public final boolean _contains(long j, JSValue jSValue, String str) {
        return ((Boolean) O_0001(new O_0009(this, j, (JSObject) jSValue, 0))).booleanValue();
    }

    @Override // com.quickjs.O_0040
    public final long _createContext(long j) {
        throw null;
    }

    @Override // com.quickjs.O_0040
    public final Object _executeScript(long j, int i, String str, String str2, int i2) {
        return O_0001(new O_0003(this, j, i, str, str2));
    }

    @Override // com.quickjs.O_0040
    public final Object _get(long j, int i, JSValue jSValue, String str) {
        return O_0001(new O_0003(this, j, i, (JSObject) jSValue, str));
    }

    @Override // com.quickjs.O_0040
    public final String[] _getException(long j) {
        return (String[]) O_0001(new O_0002(this, j, 1));
    }

    @Override // com.quickjs.O_0040
    public final JSObject _getGlobalObject(long j) {
        return (JSObject) O_0001(new O_0002(this, j, 3));
    }

    @Override // com.quickjs.O_0040
    public final String[] _getKeys(long j, JSValue jSValue) {
        return (String[]) O_0001(new O_0009(this, j, (JSObject) jSValue, 1));
    }

    @Override // com.quickjs.O_0040
    public final int _getObjectType(long j, JSValue jSValue) {
        return ((Integer) O_0001(new O_0012(this, j, jSValue, 0))).intValue();
    }

    @Override // com.quickjs.O_0040
    public final JSArray _initNewJSArray(long j) {
        return (JSArray) O_0001(new O_0002(this, j, 2));
    }

    @Override // com.quickjs.O_0040
    public final JSFunction _initNewJSFunction(final long j, final int i, final boolean z) {
        return (JSFunction) O_0001(new O_0011() { // from class: com.quickjs.O_0004
            @Override // com.quickjs.O_0011
            public final Object run() {
                return this.f3844O_0001.f3849O_0002._initNewJSFunction(j, i, z);
            }
        });
    }

    @Override // com.quickjs.O_0040
    public final JSObject _initNewJSObject(long j) {
        return (JSObject) O_0001(new O_0002(this, j, 0));
    }

    @Override // com.quickjs.O_0040
    public final boolean _isUndefined(long j, JSValue jSValue) {
        return ((Boolean) O_0001(new O_0012(this, j, jSValue, 1))).booleanValue();
    }

    @Override // com.quickjs.O_0040
    public final JSFunction _registerJavaMethod(final long j, JSValue jSValue, final String str, final int i, final boolean z) {
        final JSObject jSObject = (JSObject) jSValue;
        return (JSFunction) O_0001(new O_0011() { // from class: com.quickjs.O_0010
            @Override // com.quickjs.O_0011
            public final Object run() {
                return this.f3818O_0001.f3849O_0002._registerJavaMethod(j, jSObject, str, i, z);
            }
        });
    }

    @Override // com.quickjs.O_0040
    public final void _releaseContext(long j) {
        O_0002(true, new O_0006(this, j, 1));
    }

    @Override // com.quickjs.O_0040
    public final void _releasePtr(final long j, final long j2, final int i, final double d, final long j3) {
        O_0002(true, new Runnable() { // from class: com.quickjs.O_0007
            @Override // java.lang.Runnable
            public final void run() {
                this.f3824O_0001.f3849O_0002._releasePtr(j, j2, i, d, j3);
            }
        });
    }

    @Override // com.quickjs.O_0040
    public final void _releaseRuntime(long j) {
        O_0002(true, new O_0006(this, j, 0));
    }

    @Override // com.quickjs.O_0040
    public final void _set(final long j, JSValue jSValue, final String str, final Object obj) {
        final JSObject jSObject = (JSObject) jSValue;
        O_0002(true, new Runnable() { // from class: com.quickjs.O_0014
            @Override // java.lang.Runnable
            public final void run() {
                this.f3834O_0001.f3849O_0002._set(j, jSObject, str, obj);
            }
        });
    }
}
