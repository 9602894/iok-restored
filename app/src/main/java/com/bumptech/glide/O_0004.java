package com.bumptech.glide;

import p_0018.O_0021;
import p_0018.O_0019;
import p_0018.O_0020;
import p_0018.O_0025;
import androidx.core.util.Pools;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0025 f2855O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0042.O_0001 f2856O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0007.O_0009 f2857O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0028.O_0006 f2858O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final com.bumptech.glide.load.data.O_0010 f2859O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final p_0028.O_0006 f2860O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final p_0080.O_0010 f2861O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final p_0007.O_0009 f2862O_0010 = new p_0007.O_0009(9);

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final p_0030.O_0002 f2863O_0007 = new p_0030.O_0002();

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public final p_0035.O_0006 f2864O_0012;

    public O_0004() {
        p_0035.O_0006 o_0006 = new p_0035.O_0006(new Pools.SynchronizedPool(20), new p_0035.O_0001(), new p_0035.O_0002());
        this.f2864O_0012 = o_0006;
        this.f2855O_0001 = new O_0025(o_0006);
        this.f2856O_0002 = new p_0042.O_0001(7);
        this.f2857O_0003 = new p_0007.O_0009(10);
        this.f2858O_0006 = new p_0028.O_0006(1);
        this.f2859O_0005 = new com.bumptech.glide.load.data.O_0010();
        this.f2860O_0009 = new p_0028.O_0006(0);
        this.f2861O_0008 = new p_0080.O_0010(6);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        p_0007.O_0009 o_0009 = this.f2857O_0003;
        synchronized (o_0009) {
            try {
                ArrayList<String> arrayList2 = new ArrayList((ArrayList) o_0009.f82O_0002);
                ((ArrayList) o_0009.f82O_0002).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ArrayList) o_0009.f82O_0002).add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        ((ArrayList) o_0009.f82O_0002).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void O_0001(Class cls, p_0004.O_0006 o_0006) {
        p_0042.O_0001 o_0001 = this.f2856O_0002;
        synchronized (o_0001) {
            ((ArrayList) o_0001.f1055O_0002).add(new p_0030.O_0001(cls, o_0006));
        }
    }

    public final void O_0002(Class cls, p_0004.O_0015 o_0015) {
        p_0028.O_0006 o_0006 = this.f2858O_0006;
        synchronized (o_0006) {
            o_0006.f706O_0001.add(new p_0030.O_0006(cls, o_0015));
        }
    }

    public final void O_0003(Class cls, Class cls2, O_0019 o_0019) {
        O_0025 o_0025 = this.f2855O_0001;
        synchronized (o_0025) {
            o_0025.f516O_0001.O_0001(cls, cls2, o_0019);
            ((HashMap) o_0025.f517O_0002.f841O_0002).clear();
        }
    }

    public final void O_0006(String str, Class cls, Class cls2, p_0004.O_0011 o_0011) {
        p_0007.O_0009 o_0009 = this.f2857O_0003;
        synchronized (o_0009) {
            o_0009.O_0017(str).add(new p_0030.O_0003(cls, cls2, o_0011));
        }
    }

    public final ArrayList O_0005(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Class cls4 : (Iterable<Class>) (Iterable) (this.f2857O_0003.O_0022(cls, cls2))) {
            for (Class cls5 : (Iterable<Class>) (Iterable) (this.f2860O_0009.O_0003(cls4, cls3))) {
                p_0007.O_0009 o_0009 = this.f2857O_0003;
                synchronized (o_0009) {
                    arrayList = new ArrayList();
                    Iterator it = ((ArrayList) o_0009.f82O_0002).iterator();
                    while (it.hasNext()) {
                        List<p_0030.O_0003> list = (List) ((HashMap) o_0009.f83O_0003).get((String) it.next());
                        if (list != null) {
                            for (p_0030.O_0003 o_0003 : list) {
                                if (o_0003.f714O_0001.isAssignableFrom(cls) && cls4.isAssignableFrom(o_0003.f715O_0002)) {
                                    arrayList.add(o_0003.f716O_0003);
                                }
                            }
                        }
                    }
                }
                arrayList2.add(new p_0015.O_0016(cls, cls4, cls5, arrayList, this.f2860O_0009.O_0002(cls4, cls5), this.f2864O_0012));
            }
        }
        return arrayList2;
    }

    public final ArrayList O_0009() {
        ArrayList arrayList;
        p_0080.O_0010 o_0010 = this.f2861O_0008;
        synchronized (o_0010) {
            arrayList = (ArrayList) o_0010.f2103O_0002;
        }
        if (arrayList.isEmpty()) {
            throw new O_0007();
        }
        return arrayList;
    }

    public final List O_0008(Object obj) {
        List listUnmodifiableList;
        O_0025 o_0025 = this.f2855O_0001;
        o_0025.getClass();
        Class<?> cls = obj.getClass();
        synchronized (o_0025) {
            O_0020 o_0020 = (O_0020) ((HashMap) o_0025.f517O_0002.f841O_0002).get(cls);
            listUnmodifiableList = o_0020 == null ? null : o_0020.f515O_0001;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(o_0025.f516O_0001.O_0003(cls));
                if (((O_0020) ((HashMap) o_0025.f517O_0002.f841O_0002).put(cls, new O_0020(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new O_0012(obj);
        }
        int size = listUnmodifiableList.size();
        List listEmptyList = Collections.emptyList();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            O_0021 o_0021 = (O_0021) listUnmodifiableList.get(i);
            if (o_0021.O_0001(obj)) {
                if (z) {
                    listEmptyList = new ArrayList(size - i);
                    z = false;
                }
                listEmptyList.add(o_0021);
            }
        }
        if (listEmptyList.isEmpty()) {
            throw new O_0012(obj, (List<O_0021>) listUnmodifiableList);
        }
        return listEmptyList;
    }

    public final com.bumptech.glide.load.data.O_0008 O_0010(Object obj) {
        com.bumptech.glide.load.data.O_0008 o_0008O_0002;
        com.bumptech.glide.load.data.O_0010 o_0010 = this.f2859O_0005;
        synchronized (o_0010) {
            try {
                p_0032.O_0010.O_0002(obj);
                com.bumptech.glide.load.data.O_0009 o_0009 = (com.bumptech.glide.load.data.O_0009) ((HashMap) o_0010.f2901O_0002).get(obj.getClass());
                if (o_0009 == null) {
                    for (com.bumptech.glide.load.data.O_0009 o_00092 : (Iterable<com.bumptech.glide.load.data.O_0009>) (Iterable) (((HashMap) o_0010.f2901O_0002).values())) {
                        if (o_00092.O_0001().isAssignableFrom(obj.getClass())) {
                            o_0009 = o_00092;
                            break;
                        }
                    }
                }
                if (o_0009 == null) {
                    o_0009 = com.bumptech.glide.load.data.O_0010.f2899O_0003;
                }
                o_0008O_0002 = o_0009.O_0002(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return o_0008O_0002;
    }

    public final void O_0007(p_0004.O_0008 o_0008) {
        p_0080.O_0010 o_0010 = this.f2861O_0008;
        synchronized (o_0010) {
            ((ArrayList) o_0010.f2103O_0002).add(o_0008);
        }
    }

    public final void O_0012(com.bumptech.glide.load.data.O_0009 o_0009) {
        com.bumptech.glide.load.data.O_0010 o_0010 = this.f2859O_0005;
        synchronized (o_0010) {
            ((HashMap) o_0010.f2901O_0002).put(o_0009.O_0001(), o_0009);
        }
    }

    public final void O_0014(Class cls, Class cls2, p_0028.O_0002 o_0002) {
        p_0028.O_0006 o_0006 = this.f2860O_0009;
        synchronized (o_0006) {
            o_0006.f706O_0001.add(new p_0028.O_0003(cls, cls2, o_0002));
        }
    }
}
