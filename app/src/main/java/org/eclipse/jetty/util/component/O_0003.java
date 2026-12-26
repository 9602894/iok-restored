package org.eclipse.jetty.util.component;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Properties;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0003 extends O_0001 implements O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final CopyOnWriteArrayList f4504O_0001 = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f4505O_0002 = false;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        p_0034.O_0003.O_0001(O_0003.class.getName());
    }

    public boolean O_0014(Object obj) {
        return O_0013(obj, ((obj instanceof O_0008) && ((O_0008) obj).isStarted()) ? false : true);
    }

    public final boolean O_0013(Object obj, boolean z) {
        Iterator it = this.f4504O_0001.iterator();
        while (it.hasNext()) {
            if (((O_0002) it.next()).f4502O_0001 == obj) {
                return false;
            }
        }
        O_0002 o_0002 = new O_0002(obj);
        o_0002.f4503O_0002 = z;
        this.f4504O_0001.add(o_0002);
        if (!(obj instanceof O_0008)) {
            return true;
        }
        O_0008 o_0008 = (O_0008) obj;
        if (!z || !this.f4505O_0002) {
            return true;
        }
        try {
            o_0008.start();
            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public boolean O_0004(Object obj) {
        CopyOnWriteArrayList<O_0002> copyOnWriteArrayList = this.f4504O_0001;
        for (O_0002 o_0002 : copyOnWriteArrayList) {
            if (o_0002.f4502O_0001 == obj) {
                copyOnWriteArrayList.remove(o_0002);
                return true;
            }
        }
        return false;
    }

    public void destroy() {
        ArrayList<O_0002> arrayList = new ArrayList(this.f4504O_0001);
        Collections.reverse(arrayList);
        for (O_0002 o_0002 : arrayList) {
            if ((o_0002.f4502O_0001 instanceof O_0005) && o_0002.f4503O_0002) {
                ((O_0005) o_0002.f4502O_0001).destroy();
            }
        }
        this.f4504O_0001.clear();
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public void doStart() throws Exception {
        for (O_0002 o_0002 : (Iterable<O_0002>) (Iterable) (this.f4504O_0001)) {
            if (o_0002.f4503O_0002) {
                Object obj = o_0002.f4502O_0001;
                if (obj instanceof O_0008) {
                    O_0008 o_0008 = (O_0008) obj;
                    if (!o_0008.isRunning()) {
                        o_0008.start();
                    }
                }
            }
        }
        this.f4505O_0002 = true;
        super.doStart();
    }

    @Override // org.eclipse.jetty.util.component.O_0001
    public void doStop() throws Exception {
        this.f4505O_0002 = false;
        ArrayList<O_0002> arrayList = new ArrayList(this.f4504O_0001);
        Collections.reverse(arrayList);
        for (O_0002 o_0002 : arrayList) {
            if (o_0002.f4503O_0002) {
                Object obj = o_0002.f4502O_0001;
                if (obj instanceof O_0008) {
                    O_0008 o_0008 = (O_0008) obj;
                    if (o_0008.isRunning()) {
                        o_0008.stop();
                    }
                }
            }
        }
    }
}
