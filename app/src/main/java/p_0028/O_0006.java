package p_0028;

import p_0004.O_0015;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f706O_0001;

    public O_0006(int i) {
        switch (i) {
            case 1:
                this.f706O_0001 = new ArrayList();
                break;
            default:
                this.f706O_0001 = new ArrayList();
                break;
        }
    }

    public synchronized O_0015 O_0001(Class cls) {
        int size = this.f706O_0001.size();
        for (int i = 0; i < size; i++) {
            p_0030.O_0006 o_0006 = (p_0030.O_0006) this.f706O_0001.get(i);
            if (o_0006.f717O_0001.isAssignableFrom(cls)) {
                return o_0006.f718O_0002;
            }
        }
        return null;
    }

    public synchronized O_0002 O_0002(Class cls, Class cls2) {
        if (cls2.isAssignableFrom(cls)) {
            return O_0005.f707O_0002;
        }
        for (O_0003 o_0003 : (Iterable<O_0003>) (Iterable) (this.f706O_0001)) {
            if (o_0003.f703O_0001.isAssignableFrom(cls) && cls2.isAssignableFrom(o_0003.f704O_0002)) {
                return o_0003.f705O_0003;
            }
        }
        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls + " to " + cls2);
    }

    public synchronized ArrayList O_0003(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (O_0003 o_0003 : (Iterable<O_0003>) (Iterable) (this.f706O_0001)) {
            if ((o_0003.f703O_0001.isAssignableFrom(cls) && cls2.isAssignableFrom(o_0003.f704O_0002)) && !arrayList.contains(o_0003.f704O_0002)) {
                arrayList.add(o_0003.f704O_0002);
            }
        }
        return arrayList;
    }
}
