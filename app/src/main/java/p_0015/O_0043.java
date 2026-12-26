package p_0015;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0043 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0035.O_0006 f370O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final List f371O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final String f372O_0003;

    public O_0043(Class cls, Class cls2, Class cls3, List list, p_0035.O_0006 o_0006) {
        this.f370O_0001 = o_0006;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f371O_0002 = list;
        this.f372O_0003 = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final O_0035 O_0001(int i, int i2, p_0007.O_0009 o_0009, p_0004.O_0013 o_0013, com.bumptech.glide.load.data.O_0008 o_0008) {
        p_0035.O_0006 o_0006 = this.f370O_0001;
        List list = (List) o_0006.acquire();
        try {
            List list2 = this.f371O_0002;
            int size = list2.size();
            O_0035 o_0035O_0001 = null;
            for (int i3 = 0; i3 < size; i3++) {
                try {
                    o_0035O_0001 = ((O_0016) list2.get(i3)).O_0001(i, i2, o_0009, o_0013, o_0008);
                } catch (Exception e) {
                    list.add(e);
                }
                if (o_0035O_0001 != null) {
                    break;
                }
            }
            if (o_0035O_0001 != null) {
                o_0006.release(list);
                return o_0035O_0001;
            }
            throw new O_0041(this.f372O_0003, new ArrayList(list));
        } catch (Throwable th) {
            o_0006.release(list);
            try { throw th; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f371O_0002.toArray()) + '}';
    }
}
