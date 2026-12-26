package kotlin.collections;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0012 extends com.bumptech.glide.O_0006 {
    public static void O_0015(int i, int i2, int i3, int[] iArr, int[] destination) {
        kotlin.jvm.internal.O_0007.O_0005(iArr, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(destination, "destination");
        System.arraycopy(iArr, i2, destination, i, i3 - i2);
    }

    public static void O_0016(float[] fArr, float[] destination, int i, int i2, int i3) {
        kotlin.jvm.internal.O_0007.O_0005(fArr, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(destination, "destination");
        System.arraycopy(fArr, i2, destination, i, i3 - i2);
    }

    public static void O_0017(long[] jArr, long[] destination, int i, int i2, int i3) {
        kotlin.jvm.internal.O_0007.O_0005(jArr, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(destination, "destination");
        System.arraycopy(jArr, i2, destination, i, i3 - i2);
    }

    public static void O_0022(Object[] objArr, int i, Object[] destination, int i2, int i3) {
        kotlin.jvm.internal.O_0007.O_0005(objArr, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(destination, "destination");
        System.arraycopy(objArr, i2, destination, i, i3 - i2);
    }

    public static /* synthetic */ void O_0018(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 8) != 0) {
            i2 = iArr.length;
        }
        O_0015(i, 0, i2, iArr, iArr2);
    }

    public static /* synthetic */ void O_0021(Object[] objArr, Object[] objArr2, int i, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i = 0;
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = objArr.length;
        }
        O_0022(objArr, i, objArr2, i2, i3);
    }

    public static void O_0019(Object[] objArr, int i, int i2) {
        kotlin.jvm.internal.O_0007.O_0005(objArr, "<this>");
        Arrays.fill(objArr, i, i2, (Object) null);
    }

    public static void O_0020(long[] jArr) {
        int length = jArr.length;
        kotlin.jvm.internal.O_0007.O_0005(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static int O_0025(Object[] objArr, Object obj) {
        kotlin.jvm.internal.O_0007.O_0005(objArr, "<this>");
        int i = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i < length) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i < length2) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }
}
