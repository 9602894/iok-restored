package p_0015;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class O_0012 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f235O_0001 = new ArrayList();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ArrayList f236O_0002 = new ArrayList();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.bumptech.glide.O_0005 f237O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Object f238O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f239O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f240O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public Class f241O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public O_0020 f242O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public p_0004.O_0013 f243O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public p_0032.O_0006 f244O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public Class f245O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public boolean f246O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public boolean f247O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public p_0004.O_0010 f248O_0011;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public com.bumptech.glide.O_0008 f249O_0015;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public O_0017 f250O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public boolean f251O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public boolean f252O_0022;

    public final ArrayList O_0001() {
        boolean z = this.f247O_0004;
        ArrayList arrayList = this.f236O_0002;
        if (!z) {
            this.f247O_0004 = true;
            arrayList.clear();
            ArrayList arrayListO_0002 = O_0002();
            int size = arrayListO_0002.size();
            for (int i = 0; i < size; i++) {
                p_0018.O_0018 o_0018 = (p_0018.O_0018) arrayListO_0002.get(i);
                if (!arrayList.contains(o_0018.f512O_0001)) {
                    arrayList.add(o_0018.f512O_0001);
                }
                int i2 = 0;
                while (true) {
                    List list = o_0018.f513O_0002;
                    if (i2 < list.size()) {
                        if (!arrayList.contains(list.get(i2))) {
                            arrayList.add(list.get(i2));
                        }
                        i2++;
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList O_0002() {
        boolean z = this.f246O_0013;
        ArrayList arrayList = this.f235O_0001;
        if (!z) {
            this.f246O_0013 = true;
            arrayList.clear();
            List listO_0008 = this.f237O_0003.O_0002().O_0008(this.f238O_0006);
            int size = listO_0008.size();
            for (int i = 0; i < size; i++) {
                p_0018.O_0018 o_0018O_0002 = ((p_0018.O_0021) listO_0008.get(i)).O_0002(this.f238O_0006, this.f239O_0005, this.f240O_0009, this.f243O_0007);
                if (o_0018O_0002 != null) {
                    arrayList.add(o_0018O_0002);
                }
            }
        }
        return arrayList;
    }

    public final O_0043 O_0003(Class cls) {
        O_0043 o_0043;
        com.bumptech.glide.O_0004 o_0004O_0002 = this.f237O_0003.O_0002();
        Class cls2 = this.f241O_0008;
        Class cls3 = this.f245O_0014;
        p_0030.O_0002 o_0002 = o_0004O_0002.f2863O_0007;
        p_0032.O_0011 o_0011 = (p_0032.O_0011) o_0002.f713O_0002.getAndSet(null);
        if (o_0011 == null) {
            o_0011 = new p_0032.O_0011(cls, cls2, cls3);
        }
        o_0011.f827O_0001 = cls;
        o_0011.f828O_0002 = cls2;
        o_0011.f829O_0003 = cls3;
        synchronized (o_0002.f712O_0001) {
            o_0043 = (O_0043) o_0002.f712O_0001.get(o_0011);
        }
        o_0002.f713O_0002.set(o_0011);
        o_0004O_0002.f2863O_0007.getClass();
        if (p_0030.O_0002.f711O_0003.equals(o_0043)) {
            return null;
        }
        if (o_0043 != null) {
            return o_0043;
        }
        ArrayList arrayListO_0005 = o_0004O_0002.O_0005(cls, cls2, cls3);
        O_0043 o_00432 = arrayListO_0005.isEmpty() ? null : new O_0043(cls, cls2, cls3, arrayListO_0005, o_0004O_0002.f2864O_0012);
        o_0004O_0002.f2863O_0007.O_0001(cls, cls2, cls3, o_00432);
        return o_00432;
    }

    public final p_0004.O_0006 O_0006(Object obj) {
        p_0004.O_0006 o_0006;
        p_0042.O_0001 o_0001 = this.f237O_0003.O_0002().f2856O_0002;
        Class<?> cls = obj.getClass();
        synchronized (o_0001) {
            for (p_0030.O_0001 o_00012 : (Iterable<p_0030.O_0001>) (Iterable) ((ArrayList) o_0001.f1055O_0002)) {
                if (o_00012.f709O_0001.isAssignableFrom(cls)) {
                    o_0006 = o_00012.f710O_0002;
                }
            }
            o_0006 = null;
        }
        if (o_0006 != null) {
            return o_0006;
        }
        throw new com.bumptech.glide.O_0013(obj.getClass());
    }

    public final p_0004.O_0016 O_0005(Class cls) {
        p_0004.O_0016 o_0016 = (p_0004.O_0016) this.f244O_0012.get(cls);
        if (o_0016 == null) {
            Iterator it = this.f244O_0012.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    o_0016 = (p_0004.O_0016) entry.getValue();
                    break;
                }
            }
        }
        if (o_0016 != null) {
            return o_0016;
        }
        if (!this.f244O_0012.isEmpty() || !this.f251O_0017) {
            return p_0019.O_0006.f573O_0002;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
