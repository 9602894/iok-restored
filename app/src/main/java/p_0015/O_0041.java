package p_0015;

import android.util.Log;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0041 extends Exception {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final StackTraceElement[] f369O_0001 = new StackTraceElement[0];
    private static final long serialVersionUID = 1;
    private final List<Throwable> causes;
    private Class<?> dataClass;
    private p_0004.O_0001 dataSource;
    private String detailMessage;

    @Nullable
    private Exception exception;
    private p_0004.O_0010 key;

    public O_0041(String str) {
        this(str, (List<Throwable>) Collections.emptyList());
    }

    public static void O_0001(Throwable th, ArrayList arrayList) {
        if (!(th instanceof O_0041)) {
            arrayList.add(th);
            return;
        }
        Iterator<Throwable> it = ((O_0041) th).getCauses().iterator();
        while (it.hasNext()) {
            O_0001(it.next(), arrayList);
        }
    }

    public static void O_0002(List list, O_0038 o_0038) {
        try {
            O_0003(list, o_0038);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void O_0003(List list, O_0038 o_0038) throws IOException {
        int size = list.size();
        int i = 0;
        while (i < size) {
            o_0038.append("Cause (");
            int i2 = i + 1;
            o_0038.append(String.valueOf(i2));
            o_0038.append(" of ");
            o_0038.append(String.valueOf(size));
            o_0038.append("): ");
            Throwable th = (Throwable) list.get(i);
            if (th instanceof O_0041) {
                O_0041 o_0041 = (O_0041) th;
                o_0041.getClass();
                O_0006(o_0041, o_0038);
                O_0002(o_0041.getCauses(), new O_0038(o_0038));
            } else {
                O_0006(th, o_0038);
            }
            i = i2;
        }
    }

    public static void O_0006(Throwable th, Appendable appendable) {
        try {
            appendable.append(th.getClass().toString()).append(": ").append(th.getMessage()).append('\n');
        } catch (IOException unused) {
            throw new RuntimeException(th);
        }
    }

    public List<Throwable> getCauses() {
        return this.causes;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = new StringBuilder(71);
        sb.append(this.detailMessage);
        sb.append(this.dataClass != null ? ", " + this.dataClass : "");
        sb.append(this.dataSource != null ? ", " + this.dataSource : "");
        sb.append(this.key != null ? ", " + this.key : "");
        List<Throwable> rootCauses = getRootCauses();
        if (rootCauses.isEmpty()) {
            return sb.toString();
        }
        if (rootCauses.size() == 1) {
            sb.append("\nThere was 1 root cause:");
        } else {
            sb.append("\nThere were ");
            sb.append(rootCauses.size());
            sb.append(" root causes:");
        }
        for (Throwable th : rootCauses) {
            sb.append('\n');
            sb.append(th.getClass().getName());
            sb.append('(');
            sb.append(th.getMessage());
            sb.append(')');
        }
        sb.append("\n call GlideException#logRootCauses(String) for more detail");
        return sb.toString();
    }

    @Nullable
    public Exception getOrigin() {
        return this.exception;
    }

    public List<Throwable> getRootCauses() {
        ArrayList arrayList = new ArrayList();
        O_0001(this, arrayList);
        return arrayList;
    }

    public void logRootCauses(String str) {
        List<Throwable> rootCauses = getRootCauses();
        int size = rootCauses.size();
        int i = 0;
        while (i < size) {
            StringBuilder sb = new StringBuilder("Root cause (");
            int i2 = i + 1;
            sb.append(i2);
            sb.append(" of ");
            sb.append(size);
            sb.append(")");
            Log.i(str, sb.toString(), rootCauses.get(i));
            i = i2;
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        printStackTrace(System.err);
    }

    public void setLoggingDetails(p_0004.O_0010 o_0010, p_0004.O_0001 o_0001) {
        setLoggingDetails(o_0010, o_0001, null);
    }

    public void setOrigin(@Nullable Exception exc) {
        this.exception = exc;
    }

    public O_0041(String str, Throwable th) {
        this(str, (List<Throwable>) Collections.singletonList(th));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        O_0006(this, printStream);
        O_0002(getCauses(), new O_0038(printStream));
    }

    public void setLoggingDetails(p_0004.O_0010 o_0010, p_0004.O_0001 o_0001, Class<?> cls) {
        this.key = o_0010;
        this.dataSource = o_0001;
        this.dataClass = cls;
    }

    public O_0041(String str, List<Throwable> list) {
        this.detailMessage = str;
        setStackTrace(f369O_0001);
        this.causes = list;
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        O_0006(this, printWriter);
        O_0002(getCauses(), new O_0038(printWriter));
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        return this;
    }
}
