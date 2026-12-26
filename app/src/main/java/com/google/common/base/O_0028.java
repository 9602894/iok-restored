package com.google.common.base;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public final class O_0028 implements O_0026, Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient Object f3379O_0001 = new Object();
    final O_0026 delegate;
    volatile transient boolean initialized;

    @CheckForNull
    transient Object value;

    public O_0028(O_0026 o_0026) {
        o_0026.getClass();
        this.delegate = o_0026;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f3379O_0001 = new Object();
    }

    @Override // com.google.common.base.O_0026
    public Object get() {
        if (!this.initialized) {
            synchronized (this.f3379O_0001) {
                try {
                    if (!this.initialized) {
                        Object obj = this.delegate.get();
                        this.value = obj;
                        this.initialized = true;
                        return obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.value;
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder("Suppliers.memoize(");
        if (this.initialized) {
            obj = "<supplier that returned " + this.value + ">";
        } else {
            obj = this.delegate;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
