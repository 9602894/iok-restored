package org.eclipse.jetty.util;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 extends Exception {
    private Object nested;

    public O_0012() {
        super("Multiple exceptions");
    }

    public void add(Throwable th) {
        if (!(th instanceof O_0012)) {
            this.nested = O_0010.add(this.nested, th);
            return;
        }
        O_0012 o_0012 = (O_0012) th;
        for (int i = 0; i < O_0010.size(o_0012.nested); i++) {
            this.nested = O_0010.add(this.nested, O_0010.get(o_0012.nested, i));
        }
    }

    public Throwable getThrowable(int i) {
        return (Throwable) O_0010.get(this.nested, i);
    }

    public List<Throwable> getThrowables() {
        return O_0010.getList(this.nested);
    }

    public void ifExceptionThrow() throws Exception {
        int size = O_0010.size(this.nested);
        if (size != 0) {
            if (size != 1) {
                throw this;
            }
            Throwable th = (Throwable) O_0010.get(this.nested, 0);
            if (th instanceof Error) {
                throw ((Error) th);
            }
            if (!(th instanceof Exception)) {
                throw this;
            }
            throw ((Exception) th);
        }
    }

    public void ifExceptionThrowMulti() throws O_0012 {
        if (O_0010.size(this.nested) > 0) {
            throw this;
        }
    }

    public void ifExceptionThrowRuntime() {
        int size = O_0010.size(this.nested);
        if (size != 0) {
            if (size != 1) {
                throw new RuntimeException(this);
            }
            Throwable th = (Throwable) O_0010.get(this.nested, 0);
            if (th instanceof Error) {
                throw ((Error) th);
            }
            if (!(th instanceof RuntimeException)) {
                throw new RuntimeException(th);
            }
            throw ((RuntimeException) th);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        super.printStackTrace();
        for (int i = 0; i < O_0010.size(this.nested); i++) {
            ((Throwable) O_0010.get(this.nested, i)).printStackTrace();
        }
    }

    public int size() {
        return O_0010.size(this.nested);
    }

    @Override // java.lang.Throwable
    public String toString() {
        if (O_0010.size(this.nested) <= 0) {
            return O_0012.class.getSimpleName().concat("[]");
        }
        return O_0012.class.getSimpleName() + O_0010.getList(this.nested);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        for (int i = 0; i < O_0010.size(this.nested); i++) {
            ((Throwable) O_0010.get(this.nested, i)).printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        for (int i = 0; i < O_0010.size(this.nested); i++) {
            ((Throwable) O_0010.get(this.nested, i)).printStackTrace(printWriter);
        }
    }
}
