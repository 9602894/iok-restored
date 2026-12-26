package kotlin.collections;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 {
    public static void O_0001(int i, int i2) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
    }

    public static void O_0002(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException("index: " + i + ", size: " + i2);
        }
    }

    public static void O_0003(int i, int i2, int i3) {
        if (i < 0 || i2 > i3) {
            StringBuilder sbO_0016 = p_0008.O_0001.O_0016(i, i2, "fromIndex: ", ", toIndex: ", ", size: ");
            sbO_0016.append(i3);
            throw new IndexOutOfBoundsException(sbO_0016.toString());
        }
        if (i <= i2) {
            return;
        }
        throw new IllegalArgumentException("fromIndex: " + i + " > toIndex: " + i2);
    }
}
