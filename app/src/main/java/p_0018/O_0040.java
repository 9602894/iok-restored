package p_0018;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0040 implements O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f525O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0035.O_0006 f526O_0002;

    public O_0040(ArrayList arrayList, p_0035.O_0006 o_0006) {
        this.f525O_0001 = arrayList;
        this.f526O_0002 = o_0006;
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        Iterator it = this.f525O_0001.iterator();
        while (it.hasNext()) {
            if (((O_0021) it.next()).O_0001(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        O_0018 o_0018O_0002;
        ArrayList arrayList = this.f525O_0001;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        p_0004.O_0010 o_0010 = null;
        for (int i3 = 0; i3 < size; i3++) {
            O_0021 o_0021 = (O_0021) arrayList.get(i3);
            if (o_0021.O_0001(obj) && (o_0018O_0002 = o_0021.O_0002(obj, i, i2, o_0013)) != null) {
                arrayList2.add(o_0018O_0002.f514O_0003);
                o_0010 = o_0018O_0002.f512O_0001;
            }
        }
        if (arrayList2.isEmpty() || o_0010 == null) {
            return null;
        }
        return new O_0018(o_0010, new O_0031(arrayList2, this.f526O_0002));
    }

    public final String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f525O_0001.toArray()) + '}';
    }
}
