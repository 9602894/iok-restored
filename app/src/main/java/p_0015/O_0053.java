package p_0015;

import androidx.collection.ArrayMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class O_0053 implements O_0007, com.bumptech.glide.load.data.O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0015 f378O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0012 f379O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f380O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f381O_0006 = -1;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public p_0004.O_0010 f382O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public List f383O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f384O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public volatile p_0018.O_0018 f385O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public File f386O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public O_0050 f387O_0012;

    public O_0053(O_0012 o_0012, O_0015 o_0015) {
        this.f379O_0002 = o_0012;
        this.f378O_0001 = o_0015;
    }

    @Override // p_0015.O_0007
    public final boolean O_0002() {
        List list;
        ArrayList arrayListO_0001 = this.f379O_0002.O_0001();
        boolean z = false;
        if (arrayListO_0001.isEmpty()) {
            return false;
        }
        O_0012 o_0012 = this.f379O_0002;
        com.bumptech.glide.O_0004 o_0004O_0002 = o_0012.f237O_0003.O_0002();
        Class<?> cls = o_0012.f238O_0006.getClass();
        Class cls2 = o_0012.f241O_0008;
        Class cls3 = o_0012.f245O_0014;
        p_0007.O_0009 o_0009 = o_0004O_0002.f2862O_0010;
        p_0032.O_0011 o_0011 = (p_0032.O_0011) ((AtomicReference) o_0009.f82O_0002).getAndSet(null);
        if (o_0011 == null) {
            o_0011 = new p_0032.O_0011(cls, cls2, cls3);
        } else {
            o_0011.f827O_0001 = cls;
            o_0011.f828O_0002 = cls2;
            o_0011.f829O_0003 = cls3;
        }
        synchronized (((ArrayMap) o_0009.f83O_0003)) {
            list = (List) ((ArrayMap) o_0009.f83O_0003).get(o_0011);
        }
        ((AtomicReference) o_0009.f82O_0002).set(o_0011);
        List list2 = list;
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = o_0004O_0002.f2855O_0001.O_0001(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : (Iterable<Class>) (Iterable) (o_0004O_0002.f2857O_0003.O_0022((Class) it.next(), cls2))) {
                    if (!o_0004O_0002.f2860O_0009.O_0003(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            o_0004O_0002.f2862O_0010.O_0020(cls, cls2, cls3, Collections.unmodifiableList(arrayList));
            list2 = arrayList;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.f379O_0002.f245O_0014)) {
                return false;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.f379O_0002.f238O_0006.getClass() + " to " + this.f379O_0002.f245O_0014);
        }
        while (true) {
            List list3 = this.f383O_0009;
            if (list3 != null && this.f384O_0008 < list3.size()) {
                this.f385O_0010 = null;
                while (!z && this.f384O_0008 < this.f383O_0009.size()) {
                    List list4 = this.f383O_0009;
                    int i = this.f384O_0008;
                    this.f384O_0008 = i + 1;
                    p_0018.O_0021 o_0021 = (p_0018.O_0021) list4.get(i);
                    File file = this.f386O_0007;
                    O_0012 o_00122 = this.f379O_0002;
                    this.f385O_0010 = o_0021.O_0002(file, o_00122.f239O_0005, o_00122.f240O_0009, o_00122.f243O_0007);
                    if (this.f385O_0010 != null && this.f379O_0002.O_0003(this.f385O_0010.f514O_0003.O_0001()) != null) {
                        try { this.f385O_0010.f514O_0003.O_0006(this.f379O_0002.f249O_0015, this); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f381O_0006 + 1;
            this.f381O_0006 = i2;
            if (i2 >= list2.size()) {
                int i3 = this.f380O_0003 + 1;
                this.f380O_0003 = i3;
                if (i3 >= arrayListO_0001.size()) {
                    return false;
                }
                this.f381O_0006 = 0;
            }
            p_0004.O_0010 o_0010 = (p_0004.O_0010) arrayListO_0001.get(this.f380O_0003);
            Class cls5 = (Class) list2.get(this.f381O_0006);
            p_0004.O_0016 o_0016O_0005 = this.f379O_0002.O_0005(cls5);
            O_0012 o_00123 = this.f379O_0002;
            this.f387O_0012 = new O_0050(o_00123.f237O_0003.f2842O_0001, o_0010, o_00123.f248O_0011, o_00123.f239O_0005, o_00123.f240O_0009, o_0016O_0005, cls5, o_00123.f243O_0007);
            File fileO_0009 = o_00123.f242O_0010.O_0001().O_0009(this.f387O_0012);
            this.f386O_0007 = fileO_0009;
            if (fileO_0009 != null) {
                this.f382O_0005 = o_0010;
                this.f383O_0009 = this.f379O_0002.f237O_0003.O_0002().O_0008(fileO_0009);
                this.f384O_0008 = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.O_0006
    public final void O_0003(Exception exc) {
        this.f378O_0001.O_0001(this.f387O_0012, exc, this.f385O_0010.f514O_0003, p_0004.O_0001.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.data.O_0006
    public final void O_0009(Object obj) {
        this.f378O_0001.O_0003(this.f382O_0005, obj, this.f385O_0010.f514O_0003, p_0004.O_0001.RESOURCE_DISK_CACHE, this.f387O_0012);
    }

    @Override // p_0015.O_0007
    public final void cancel() {
        p_0018.O_0018 o_0018 = this.f385O_0010;
        if (o_0018 != null) {
            o_0018.f514O_0003.cancel();
        }
    }
}
