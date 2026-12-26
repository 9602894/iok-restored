package p_0018;

import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class O_0029 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0028 f530O_0005 = new O_0028();

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final O_0055 f531O_0009 = new O_0055(2);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f532O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0028 f533O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final HashSet f534O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0035.O_0006 f535O_0006;

    public O_0029(p_0035.O_0006 o_0006) {
        O_0028 o_0028 = f530O_0005;
        this.f532O_0001 = new ArrayList();
        this.f534O_0003 = new HashSet();
        this.f535O_0006 = o_0006;
        this.f533O_0002 = o_0028;
    }

    public final synchronized void O_0001(Class cls, Class cls2, O_0019 o_0019) {
        O_0026 o_0026 = new O_0026(cls, cls2, o_0019);
        ArrayList arrayList = this.f532O_0001;
        arrayList.add(arrayList.size(), o_0026);
    }

    public final synchronized O_0021 O_0002(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z = false;
            for (O_0026 o_0026 : (Iterable<O_0026>) (Iterable) (this.f532O_0001)) {
                if (this.f534O_0003.contains(o_0026)) {
                    z = true;
                } else if (o_0026.f527O_0001.isAssignableFrom(cls) && o_0026.f528O_0002.isAssignableFrom(cls2)) {
                    this.f534O_0003.add(o_0026);
                    arrayList.add(o_0026.f529O_0003.O_0011(this));
                    this.f534O_0003.remove(o_0026);
                }
            }
            if (arrayList.size() > 1) {
                O_0028 o_0028 = this.f533O_0002;
                p_0035.O_0006 o_0006 = this.f535O_0006;
                o_0028.getClass();
                return new O_0040(arrayList, o_0006);
            }
            if (arrayList.size() == 1) {
                return (O_0021) arrayList.get(0);
            }
            if (!z) {
                throw new com.bumptech.glide.O_0012((Class<?>) cls, (Class<?>) cls2);
            }
            return f531O_0009;
        } catch (Throwable th) {
            this.f534O_0003.clear();
            throw th;
        }
    }

    public final synchronized ArrayList O_0003(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (O_0026 o_0026 : (Iterable<O_0026>) (Iterable) (this.f532O_0001)) {
                if (!this.f534O_0003.contains(o_0026) && o_0026.f527O_0001.isAssignableFrom(cls)) {
                    this.f534O_0003.add(o_0026);
                    arrayList.add(o_0026.f529O_0003.O_0011(this));
                    this.f534O_0003.remove(o_0026);
                }
            }
        } catch (Throwable th) {
            this.f534O_0003.clear();
            throw th;
        }
        return arrayList;
    }

    public final synchronized ArrayList O_0006(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (O_0026 o_0026 : (Iterable<O_0026>) (Iterable) (this.f532O_0001)) {
            if (!arrayList.contains(o_0026.f528O_0002) && o_0026.f527O_0001.isAssignableFrom(cls)) {
                arrayList.add(o_0026.f528O_0002);
            }
        }
        return arrayList;
    }
}
