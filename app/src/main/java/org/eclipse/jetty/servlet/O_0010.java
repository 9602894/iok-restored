package org.eclipse.jetty.servlet;

import p_0087.O_0021;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0010 extends p_0095.O_0003 {
    public final ArrayList O_0040 = new ArrayList();

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public O_0012 f4420O_0026;

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public p_0095.O_0009 f4421O_0028;

    public O_0010() {
        this.f1965O_0007 = new O_0008(this);
        this.f4420O_0026 = null;
    }

    @Override // p_0095.O_0003
    public final void O_0019() {
        p_0095.O_0009 o_0009;
        if (this.f4420O_0026 == null && !isStarted()) {
            this.f4420O_0026 = new O_0012();
        }
        O_0012 o_0012 = this.f4420O_0026;
        this.f4421O_0028 = this;
        while (true) {
            o_0009 = this.f4421O_0028;
            if (o_0009 == o_0012) {
                break;
            }
            p_0087.O_0004 o_0004 = o_0009.f1979O_0005;
            if (!(o_0004 instanceof p_0095.O_0009)) {
                break;
            } else {
                this.f4421O_0028 = (p_0095.O_0009) o_0004;
            }
        }
        if (o_0009 != o_0012) {
            if (o_0009.f1979O_0005 != null) {
                throw new IllegalStateException("!ScopedHandler");
            }
            o_0009.O_0015(o_0012);
        }
        super.O_0019();
        O_0012 o_00122 = this.f4420O_0026;
        if (o_00122 == null || !o_00122.isStarted()) {
            return;
        }
        ArrayList arrayList = this.O_0040;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) != null) {
                throw new ClassCastException();
            }
            O_0012 o_00123 = this.f4420O_0026;
            O_0001[] o_0001Arr = o_00123.f4426O_0014;
            if (o_0001Arr != null && o_0001Arr.length > 0) {
                O_0001 o_0001 = o_0001Arr[0];
                throw null;
            }
            O_0004[] o_0004Arr = o_00123.f4429O_0011;
            if (o_0004Arr != null && o_0004Arr.length > 0) {
                O_0004 o_00042 = o_0004Arr[0];
                throw null;
            }
        }
        try {
            this.f4420O_0026.O_0021();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public final void O_0020(O_0004 o_0004) {
        if (this.f4420O_0026 == null && !isStarted()) {
            this.f4420O_0026 = new O_0012();
        }
        O_0012 o_0012 = this.f4420O_0026;
        O_0004[] o_0004Arr = o_0012.f4429O_0011;
        if (o_0004Arr != null) {
            o_0004Arr = (O_0004[]) o_0004Arr.clone();
        }
        O_0004[] o_0004Arr2 = o_0004Arr;
        try {
            o_0012.O_0025((O_0004[]) org.eclipse.jetty.util.O_0010.addToArray(o_0004Arr2, o_0004, O_0004.class));
            O_0011 o_0011 = new O_0011();
            o_0011.f4449O_0002 = o_0004.f4416O_0008;
            o_0011.f4448O_0001 = new String[]{"/*"};
            O_0011[] o_0011Arr = (O_0011[]) org.eclipse.jetty.util.O_0010.addToArray(o_0012.f4430O_0015, o_0011, O_0011.class);
            O_0021 o_0021 = o_0012.f1962O_0003;
            if (o_0021 != null) {
                o_0021.f1941O_0009.O_0009(o_0012, o_0012.f4430O_0015, o_0011Arr, "servletMapping", true);
            }
            o_0012.f4430O_0015 = o_0011Arr;
            o_0012.O_0031();
            o_0012.O_0019();
        } catch (Exception e) {
            o_0012.O_0025(o_0004Arr2);
            if (!(e instanceof RuntimeException)) {
                throw new RuntimeException(e);
            }
            throw ((RuntimeException) e);
        }
    }

    @Override // p_0095.O_0003, p_0095.O_0009, p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final void doStop() {
        super.doStop();
        ArrayList arrayList = this.O_0040;
        if (arrayList != null) {
            arrayList.clear();
        }
        p_0095.O_0009 o_0009 = this.f4421O_0028;
        if (o_0009 != null) {
            o_0009.O_0015(null);
        }
    }
}
