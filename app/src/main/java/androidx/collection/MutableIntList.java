package androidx.collection;

import p_0008.O_0001;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import java.util.Arrays;
import kotlin.collections.O_0003;
import kotlin.collections.O_0008;
import kotlin.collections.O_0012;
import kotlin.jvm.internal.O_0005;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class MutableIntList extends IntList {
    public MutableIntList() {
        this(0, 1, null);
    }

    public static /* synthetic */ void trim$default(MutableIntList mutableIntList, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = mutableIntList._size;
        }
        mutableIntList.trim(i);
    }

    public final boolean add(int i) {
        ensureCapacity(this._size + 1);
        int[] iArr = this.content;
        int i2 = this._size;
        iArr[i2] = i;
        this._size = i2 + 1;
        return true;
    }

    public final boolean addAll(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, int[] elements) {
        int i2;
        O_0007.O_0005(elements, "elements");
        if (i < 0 || i > (i2 = this._size)) {
            StringBuilder sbO_0017 = O_0001.O_0017(i, "Index ", " must be in 0..");
            sbO_0017.append(this._size);
            throw new IndexOutOfBoundsException(sbO_0017.toString());
        }
        if (elements.length == 0) {
            return false;
        }
        ensureCapacity(i2 + elements.length);
        int[] iArr = this.content;
        int i3 = this._size;
        if (i != i3) {
            O_0012.O_0015(elements.length + i, i, i3, iArr, iArr);
        }
        O_0012.O_0018(i, 0, 12, elements, iArr);
        this._size += elements.length;
        return true;
    }

    public final void clear() {
        this._size = 0;
    }

    public final void ensureCapacity(int i) {
        int[] iArr = this.content;
        if (iArr.length < i) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i, (iArr.length * 3) / 2));
            O_0007.O_0006(iArrCopyOf, "copyOf(this, newSize)");
            this.content = iArrCopyOf;
        }
    }

    public final int getCapacity() {
        return this.content.length;
    }

    public final void minusAssign(int i) {
        remove(i);
    }

    public final void plusAssign(IntList elements) {
        O_0007.O_0005(elements, "elements");
        addAll(this._size, elements);
    }

    public final boolean remove(int i) {
        int iIndexOf = indexOf(i);
        if (iIndexOf < 0) {
            return false;
        }
        removeAt(iIndexOf);
        return true;
    }

    public final boolean removeAll(int[] elements) {
        O_0007.O_0005(elements, "elements");
        int i = this._size;
        for (int i2 : elements) {
            remove(i2);
        }
        return i != this._size;
    }

    public final int removeAt(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
        int i2;
        if (i < 0 || i >= (i2 = this._size)) {
            StringBuilder sbO_0017 = O_0001.O_0017(i, "Index ", " must be in 0..");
            sbO_0017.append(this._size - 1);
            throw new IndexOutOfBoundsException(sbO_0017.toString());
        }
        int[] iArr = this.content;
        int i3 = iArr[i];
        if (i != i2 - 1) {
            O_0012.O_0015(i, i + 1, i2, iArr, iArr);
        }
        this._size--;
        return i3;
    }

    public final void removeRange(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i2) {
        int i3;
        if (i < 0 || i > (i3 = this._size) || i2 < 0 || i2 > i3) {
            StringBuilder sbO_0016 = O_0001.O_0016(i, i2, "Start (", ") and end (", ") must be in 0..");
            sbO_0016.append(this._size);
            throw new IndexOutOfBoundsException(sbO_0016.toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException("Start (" + i + ") is more than end (" + i2 + ')');
        }
        if (i2 != i) {
            if (i2 < i3) {
                int[] iArr = this.content;
                O_0012.O_0015(i, i2, i3, iArr, iArr);
            }
            this._size -= i2 - i;
        }
    }

    public final boolean retainAll(int[] elements) {
        O_0007.O_0005(elements, "elements");
        int i = this._size;
        int[] iArr = this.content;
        int i2 = i - 1;
        while (true) {
            int i3 = -1;
            if (-1 >= i2) {
                break;
            }
            int i4 = iArr[i2];
            int length = elements.length;
            for (int i5 = 0; i5 < length; i5++) {
                if (elements[i5] == i4) {
                    i3 = i5;
                    break;
                }
            }
            if (i3 < 0) {
                removeAt(i2);
            }
            i2--;
        }
        return i != this._size;
    }

    public final int set(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, int i2) {
        if (i < 0 || i >= this._size) {
            StringBuilder sbO_0017 = O_0001.O_0017(i, "set index ", " must be between 0 .. ");
            sbO_0017.append(this._size - 1);
            throw new IndexOutOfBoundsException(sbO_0017.toString());
        }
        int[] iArr = this.content;
        int i3 = iArr[i];
        iArr[i] = i2;
        return i3;
    }

    public final void sort() {
        int[] iArr = this.content;
        int i = this._size;
        O_0007.O_0005(iArr, "<this>");
        Arrays.sort(iArr, 0, i);
    }

    public final void sortDescending() {
        int[] iArr = this.content;
        int i = this._size;
        O_0007.O_0005(iArr, "<this>");
        Arrays.sort(iArr, 0, i);
        O_0003 o_0003 = O_0008.Companion;
        int length = iArr.length;
        o_0003.getClass();
        O_0003.O_0003(0, i, length);
        int i2 = i / 2;
        if (i2 == 0) {
            return;
        }
        int i3 = i - 1;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = iArr[i4];
            iArr[i4] = iArr[i3];
            iArr[i3] = i5;
            i3--;
        }
    }

    public final void trim(int i) {
        int iMax = Math.max(i, this._size);
        int[] iArr = this.content;
        if (iArr.length > iMax) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            O_0007.O_0006(iArrCopyOf, "copyOf(this, newSize)");
            this.content = iArrCopyOf;
        }
    }

    public /* synthetic */ MutableIntList(int i, int i2, O_0005 o_0005) {
        this((i2 & 1) != 0 ? 16 : i);
    }

    public final void minusAssign(int[] elements) {
        O_0007.O_0005(elements, "elements");
        for (int i : elements) {
            remove(i);
        }
    }

    public final void plusAssign(int[] elements) {
        O_0007.O_0005(elements, "elements");
        addAll(this._size, elements);
    }

    public MutableIntList(int i) {
        super(i, null);
    }

    public final void plusAssign(int i) {
        add(i);
    }

    public final void add(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, int i2) {
        int i3;
        if (i >= 0 && i <= (i3 = this._size)) {
            ensureCapacity(i3 + 1);
            int[] iArr = this.content;
            int i4 = this._size;
            if (i != i4) {
                O_0012.O_0015(i + 1, i, i4, iArr, iArr);
            }
            iArr[i] = i2;
            this._size++;
            return;
        }
        StringBuilder sbO_0017 = O_0001.O_0017(i, "Index ", " must be in 0..");
        sbO_0017.append(this._size);
        throw new IndexOutOfBoundsException(sbO_0017.toString());
    }

    public final void minusAssign(IntList elements) {
        O_0007.O_0005(elements, "elements");
        int[] iArr = elements.content;
        int i = elements._size;
        for (int i2 = 0; i2 < i; i2++) {
            remove(iArr[i2]);
        }
    }

    public final boolean removeAll(IntList elements) {
        O_0007.O_0005(elements, "elements");
        int i = this._size;
        int i2 = elements._size - 1;
        if (i2 >= 0) {
            int i3 = 0;
            while (true) {
                remove(elements.get(i3));
                if (i3 == i2) {
                    break;
                }
                i3++;
            }
        }
        return i != this._size;
    }

    public final boolean retainAll(IntList elements) {
        O_0007.O_0005(elements, "elements");
        int i = this._size;
        int[] iArr = this.content;
        for (int i2 = i - 1; -1 < i2; i2--) {
            if (!elements.contains(iArr[i2])) {
                removeAt(i2);
            }
        }
        return i != this._size;
    }

    public final boolean addAll(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, IntList elements) {
        O_0007.O_0005(elements, "elements");
        if (i >= 0 && i <= this._size) {
            if (elements.isEmpty()) {
                return false;
            }
            ensureCapacity(this._size + elements._size);
            int[] iArr = this.content;
            int i2 = this._size;
            if (i != i2) {
                O_0012.O_0015(elements._size + i, i, i2, iArr, iArr);
            }
            O_0012.O_0015(i, 0, elements._size, elements.content, iArr);
            this._size += elements._size;
            return true;
        }
        StringBuilder sbO_0017 = O_0001.O_0017(i, "Index ", " must be in 0..");
        sbO_0017.append(this._size);
        throw new IndexOutOfBoundsException(sbO_0017.toString());
    }

    public final boolean addAll(IntList elements) {
        O_0007.O_0005(elements, "elements");
        return addAll(this._size, elements);
    }

    public final boolean addAll(int[] elements) {
        O_0007.O_0005(elements, "elements");
        return addAll(this._size, elements);
    }
}
