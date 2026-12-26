package kotlin.collections;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0007 extends AbstractList implements List, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final Object[] f4011O_0006 = new Object[0];

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f4012O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object[] f4013O_0002 = f4011O_0006;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f4014O_0003;

    public final void O_0001(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f4013O_0002.length;
        while (i < length && it.hasNext()) {
            this.f4013O_0002[i] = it.next();
            i++;
        }
        int i2 = this.f4012O_0001;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.f4013O_0002[i3] = it.next();
        }
        this.f4014O_0003 = collection.size() + this.f4014O_0003;
    }

    public final void O_0002(int i) {
        if (i < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f4013O_0002;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == f4011O_0006) {
            if (i < 10) {
                i = 10;
            }
            this.f4013O_0002 = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        O_0012.O_0022(objArr, 0, objArr2, this.f4012O_0001, objArr.length);
        Object[] objArr3 = this.f4013O_0002;
        int length2 = objArr3.length;
        int i3 = this.f4012O_0001;
        O_0012.O_0022(objArr3, length2 - i3, objArr2, 0, i3);
        this.f4012O_0001 = 0;
        this.f4013O_0002 = objArr2;
    }

    public final int O_0003(int i) {
        Object[] objArr = this.f4013O_0002;
        kotlin.jvm.internal.O_0007.O_0005(objArr, "<this>");
        if (i == objArr.length - 1) {
            return 0;
        }
        return i + 1;
    }

    public final int O_0006(int i) {
        Object[] objArr = this.f4013O_0002;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection elements) {
        kotlin.jvm.internal.O_0007.O_0005(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        O_0002(elements.size() + this.f4014O_0003);
        O_0001(O_0006(this.f4012O_0001 + this.f4014O_0003), elements);
        return true;
    }

    public final void addFirst(Object obj) {
        O_0002(this.f4014O_0003 + 1);
        int length = this.f4012O_0001;
        if (length == 0) {
            Object[] objArr = this.f4013O_0002;
            kotlin.jvm.internal.O_0007.O_0005(objArr, "<this>");
            length = objArr.length;
        }
        int i = length - 1;
        this.f4012O_0001 = i;
        this.f4013O_0002[i] = obj;
        this.f4014O_0003++;
    }

    public final void addLast(Object obj) {
        O_0002(this.f4014O_0003 + 1);
        this.f4013O_0002[O_0006(this.f4012O_0001 + this.f4014O_0003)] = obj;
        this.f4014O_0003++;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        int iO_0006 = O_0006(this.f4012O_0001 + this.f4014O_0003);
        int i = this.f4012O_0001;
        if (i < iO_0006) {
            O_0012.O_0019(this.f4013O_0002, i, iO_0006);
        } else if (!isEmpty()) {
            Object[] objArr = this.f4013O_0002;
            O_0012.O_0019(objArr, this.f4012O_0001, objArr.length);
            O_0012.O_0019(this.f4013O_0002, 0, iO_0006);
        }
        this.f4012O_0001 = 0;
        this.f4014O_0003 = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        O_0003 o_0003 = O_0008.Companion;
        int i2 = this.f4014O_0003;
        o_0003.getClass();
        O_0003.O_0001(i, i2);
        return this.f4013O_0002[O_0006(this.f4012O_0001 + i)];
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int iO_0006 = O_0006(this.f4012O_0001 + this.f4014O_0003);
        int length = this.f4012O_0001;
        if (length < iO_0006) {
            while (length < iO_0006) {
                if (kotlin.jvm.internal.O_0007.O_0001(obj, this.f4013O_0002[length])) {
                    i = this.f4012O_0001;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iO_0006) {
            return -1;
        }
        int length2 = this.f4013O_0002.length;
        while (length < length2) {
            if (kotlin.jvm.internal.O_0007.O_0001(obj, this.f4013O_0002[length])) {
                i = this.f4012O_0001;
            } else {
                length++;
            }
        }
        for (int i2 = 0; i2 < iO_0006; i2++) {
            if (kotlin.jvm.internal.O_0007.O_0001(obj, this.f4013O_0002[i2])) {
                length = i2 + this.f4013O_0002.length;
                i = this.f4012O_0001;
            }
        }
        return -1;
        return length - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.f4014O_0003 == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int iO_0006 = O_0006(this.f4012O_0001 + this.f4014O_0003);
        int i2 = this.f4012O_0001;
        if (i2 < iO_0006) {
            length = iO_0006 - 1;
            if (i2 <= length) {
                while (!kotlin.jvm.internal.O_0007.O_0001(obj, this.f4013O_0002[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.f4012O_0001;
                return length - i;
            }
            return -1;
        }
        if (i2 > iO_0006) {
            for (int i3 = iO_0006 - 1; -1 < i3; i3--) {
                if (kotlin.jvm.internal.O_0007.O_0001(obj, this.f4013O_0002[i3])) {
                    length = i3 + this.f4013O_0002.length;
                    i = this.f4012O_0001;
                    return length - i;
                }
            }
            Object[] objArr = this.f4013O_0002;
            kotlin.jvm.internal.O_0007.O_0005(objArr, "<this>");
            length = objArr.length - 1;
            int i4 = this.f4012O_0001;
            if (i4 <= length) {
                while (!kotlin.jvm.internal.O_0007.O_0001(obj, this.f4013O_0002[length])) {
                    if (length != i4) {
                        length--;
                    }
                }
                i = this.f4012O_0001;
                return length - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection elements) {
        int iO_0006;
        kotlin.jvm.internal.O_0007.O_0005(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f4013O_0002.length != 0) {
            int iO_00062 = O_0006(this.f4012O_0001 + this.f4014O_0003);
            int i = this.f4012O_0001;
            if (i < iO_00062) {
                iO_0006 = i;
                while (i < iO_00062) {
                    Object obj = this.f4013O_0002[i];
                    if (elements.contains(obj)) {
                        z = true;
                    } else {
                        this.f4013O_0002[iO_0006] = obj;
                        iO_0006++;
                    }
                    i++;
                }
                O_0012.O_0019(this.f4013O_0002, iO_0006, iO_00062);
            } else {
                int length = this.f4013O_0002.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.f4013O_0002;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (elements.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.f4013O_0002[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                iO_0006 = O_0006(i2);
                for (int i3 = 0; i3 < iO_00062; i3++) {
                    Object[] objArr2 = this.f4013O_0002;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (elements.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.f4013O_0002[iO_0006] = obj3;
                        iO_0006 = O_0003(iO_0006);
                    }
                }
                z = z2;
            }
            if (z) {
                int length2 = iO_0006 - this.f4012O_0001;
                if (length2 < 0) {
                    length2 += this.f4013O_0002.length;
                }
                this.f4014O_0003 = length2;
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.f4013O_0002;
        int i = this.f4012O_0001;
        Object obj = objArr[i];
        objArr[i] = null;
        this.f4012O_0001 = O_0003(i);
        this.f4014O_0003--;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iO_0006 = O_0006(O_0004.O_0035(this) + this.f4012O_0001);
        Object[] objArr = this.f4013O_0002;
        Object obj = objArr[iO_0006];
        objArr[iO_0006] = null;
        this.f4014O_0003--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection elements) {
        int iO_0006;
        kotlin.jvm.internal.O_0007.O_0005(elements, "elements");
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.f4013O_0002.length != 0) {
            int iO_00062 = O_0006(this.f4012O_0001 + this.f4014O_0003);
            int i = this.f4012O_0001;
            if (i < iO_00062) {
                iO_0006 = i;
                while (i < iO_00062) {
                    Object obj = this.f4013O_0002[i];
                    if (elements.contains(obj)) {
                        this.f4013O_0002[iO_0006] = obj;
                        iO_0006++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                O_0012.O_0019(this.f4013O_0002, iO_0006, iO_00062);
            } else {
                int length = this.f4013O_0002.length;
                int i2 = i;
                boolean z2 = false;
                while (i < length) {
                    Object[] objArr = this.f4013O_0002;
                    Object obj2 = objArr[i];
                    objArr[i] = null;
                    if (elements.contains(obj2)) {
                        this.f4013O_0002[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                iO_0006 = O_0006(i2);
                for (int i3 = 0; i3 < iO_00062; i3++) {
                    Object[] objArr2 = this.f4013O_0002;
                    Object obj3 = objArr2[i3];
                    objArr2[i3] = null;
                    if (elements.contains(obj3)) {
                        this.f4013O_0002[iO_0006] = obj3;
                        iO_0006 = O_0003(iO_0006);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                int length2 = iO_0006 - this.f4012O_0001;
                if (length2 < 0) {
                    length2 += this.f4013O_0002.length;
                }
                this.f4014O_0003 = length2;
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        O_0003 o_0003 = O_0008.Companion;
        int i2 = this.f4014O_0003;
        o_0003.getClass();
        O_0003.O_0001(i, i2);
        int iO_0006 = O_0006(this.f4012O_0001 + i);
        Object[] objArr = this.f4013O_0002;
        Object obj2 = objArr[iO_0006];
        objArr[iO_0006] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f4014O_0003;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[this.f4014O_0003]);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int length;
        O_0003 o_0003 = O_0008.Companion;
        int i2 = this.f4014O_0003;
        o_0003.getClass();
        O_0003.O_0002(i, i2);
        int i3 = this.f4014O_0003;
        if (i == i3) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        O_0002(i3 + 1);
        int iO_0006 = O_0006(this.f4012O_0001 + i);
        int i4 = this.f4014O_0003;
        if (i < ((i4 + 1) >> 1)) {
            if (iO_0006 == 0) {
                Object[] objArr = this.f4013O_0002;
                kotlin.jvm.internal.O_0007.O_0005(objArr, "<this>");
                iO_0006 = objArr.length;
            }
            int i5 = iO_0006 - 1;
            int i6 = this.f4012O_0001;
            if (i6 == 0) {
                Object[] objArr2 = this.f4013O_0002;
                kotlin.jvm.internal.O_0007.O_0005(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i6 - 1;
            }
            int i7 = this.f4012O_0001;
            if (i5 >= i7) {
                Object[] objArr3 = this.f4013O_0002;
                objArr3[length] = objArr3[i7];
                O_0012.O_0022(objArr3, i7, objArr3, i7 + 1, i5 + 1);
            } else {
                Object[] objArr4 = this.f4013O_0002;
                O_0012.O_0022(objArr4, i7 - 1, objArr4, i7, objArr4.length);
                Object[] objArr5 = this.f4013O_0002;
                objArr5[objArr5.length - 1] = objArr5[0];
                O_0012.O_0022(objArr5, 0, objArr5, 1, i5 + 1);
            }
            this.f4013O_0002[i5] = obj;
            this.f4012O_0001 = length;
        } else {
            int iO_00062 = O_0006(this.f4012O_0001 + i4);
            if (iO_0006 < iO_00062) {
                Object[] objArr6 = this.f4013O_0002;
                O_0012.O_0022(objArr6, iO_0006 + 1, objArr6, iO_0006, iO_00062);
            } else {
                Object[] objArr7 = this.f4013O_0002;
                O_0012.O_0022(objArr7, 1, objArr7, 0, iO_00062);
                Object[] objArr8 = this.f4013O_0002;
                objArr8[0] = objArr8[objArr8.length - 1];
                O_0012.O_0022(objArr8, iO_0006 + 1, objArr8, iO_0006, objArr8.length - 1);
            }
            this.f4013O_0002[iO_0006] = obj;
        }
        this.f4014O_0003++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        O_0003 o_0003 = O_0008.Companion;
        int i2 = this.f4014O_0003;
        o_0003.getClass();
        O_0003.O_0001(i, i2);
        if (i == O_0004.O_0035(this)) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        int iO_0006 = O_0006(this.f4012O_0001 + i);
        Object[] objArr = this.f4013O_0002;
        Object obj = objArr[iO_0006];
        if (i < (this.f4014O_0003 >> 1)) {
            int i3 = this.f4012O_0001;
            if (iO_0006 >= i3) {
                O_0012.O_0022(objArr, i3 + 1, objArr, i3, iO_0006);
            } else {
                O_0012.O_0022(objArr, 1, objArr, 0, iO_0006);
                Object[] objArr2 = this.f4013O_0002;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i4 = this.f4012O_0001;
                O_0012.O_0022(objArr2, i4 + 1, objArr2, i4, objArr2.length - 1);
            }
            Object[] objArr3 = this.f4013O_0002;
            int i5 = this.f4012O_0001;
            objArr3[i5] = null;
            this.f4012O_0001 = O_0003(i5);
        } else {
            int iO_00062 = O_0006(O_0004.O_0035(this) + this.f4012O_0001);
            if (iO_0006 <= iO_00062) {
                Object[] objArr4 = this.f4013O_0002;
                O_0012.O_0022(objArr4, iO_0006, objArr4, iO_0006 + 1, iO_00062 + 1);
            } else {
                Object[] objArr5 = this.f4013O_0002;
                O_0012.O_0022(objArr5, iO_0006, objArr5, iO_0006 + 1, objArr5.length);
                Object[] objArr6 = this.f4013O_0002;
                objArr6[objArr6.length - 1] = objArr6[0];
                O_0012.O_0022(objArr6, 0, objArr6, 1, iO_00062 + 1);
            }
            this.f4013O_0002[iO_00062] = null;
        }
        this.f4014O_0003--;
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        kotlin.jvm.internal.O_0007.O_0005(array, "array");
        int length = array.length;
        int i = this.f4014O_0003;
        if (length < i) {
            Object objNewInstance = Array.newInstance(array.getClass().getComponentType(), i);
            kotlin.jvm.internal.O_0007.O_0003(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            array = (Object[]) objNewInstance;
        }
        int iO_0006 = O_0006(this.f4012O_0001 + this.f4014O_0003);
        int i2 = this.f4012O_0001;
        if (i2 < iO_0006) {
            O_0012.O_0021(this.f4013O_0002, array, 0, i2, iO_0006, 2);
        } else if (!isEmpty()) {
            Object[] objArr = this.f4013O_0002;
            O_0012.O_0022(objArr, 0, array, this.f4012O_0001, objArr.length);
            Object[] objArr2 = this.f4013O_0002;
            O_0012.O_0022(objArr2, objArr2.length - this.f4012O_0001, array, 0, iO_0006);
        }
        int length2 = array.length;
        int i3 = this.f4014O_0003;
        if (length2 > i3) {
            array[i3] = null;
        }
        return array;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection elements) {
        kotlin.jvm.internal.O_0007.O_0005(elements, "elements");
        O_0003 o_0003 = O_0008.Companion;
        int i2 = this.f4014O_0003;
        o_0003.getClass();
        O_0003.O_0002(i, i2);
        if (elements.isEmpty()) {
            return false;
        }
        int i3 = this.f4014O_0003;
        if (i == i3) {
            return addAll(elements);
        }
        O_0002(elements.size() + i3);
        int iO_0006 = O_0006(this.f4012O_0001 + this.f4014O_0003);
        int iO_00062 = O_0006(this.f4012O_0001 + i);
        int size = elements.size();
        if (i < ((this.f4014O_0003 + 1) >> 1)) {
            int i4 = this.f4012O_0001;
            int length = i4 - size;
            if (iO_00062 < i4) {
                Object[] objArr = this.f4013O_0002;
                O_0012.O_0022(objArr, length, objArr, i4, objArr.length);
                if (size >= iO_00062) {
                    Object[] objArr2 = this.f4013O_0002;
                    O_0012.O_0022(objArr2, objArr2.length - size, objArr2, 0, iO_00062);
                } else {
                    Object[] objArr3 = this.f4013O_0002;
                    O_0012.O_0022(objArr3, objArr3.length - size, objArr3, 0, size);
                    Object[] objArr4 = this.f4013O_0002;
                    O_0012.O_0022(objArr4, 0, objArr4, size, iO_00062);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f4013O_0002;
                O_0012.O_0022(objArr5, length, objArr5, i4, iO_00062);
            } else {
                Object[] objArr6 = this.f4013O_0002;
                length += objArr6.length;
                int i5 = iO_00062 - i4;
                int length2 = objArr6.length - length;
                if (length2 >= i5) {
                    O_0012.O_0022(objArr6, length, objArr6, i4, iO_00062);
                } else {
                    O_0012.O_0022(objArr6, length, objArr6, i4, i4 + length2);
                    Object[] objArr7 = this.f4013O_0002;
                    O_0012.O_0022(objArr7, 0, objArr7, this.f4012O_0001 + length2, iO_00062);
                }
            }
            this.f4012O_0001 = length;
            int length3 = iO_00062 - size;
            if (length3 < 0) {
                length3 += this.f4013O_0002.length;
            }
            O_0001(length3, elements);
        } else {
            int i6 = iO_00062 + size;
            if (iO_00062 < iO_0006) {
                int i7 = size + iO_0006;
                Object[] objArr8 = this.f4013O_0002;
                if (i7 <= objArr8.length) {
                    O_0012.O_0022(objArr8, i6, objArr8, iO_00062, iO_0006);
                } else if (i6 >= objArr8.length) {
                    O_0012.O_0022(objArr8, i6 - objArr8.length, objArr8, iO_00062, iO_0006);
                } else {
                    int length4 = iO_0006 - (i7 - objArr8.length);
                    O_0012.O_0022(objArr8, 0, objArr8, length4, iO_0006);
                    Object[] objArr9 = this.f4013O_0002;
                    O_0012.O_0022(objArr9, i6, objArr9, iO_00062, length4);
                }
            } else {
                Object[] objArr10 = this.f4013O_0002;
                O_0012.O_0022(objArr10, size, objArr10, 0, iO_0006);
                Object[] objArr11 = this.f4013O_0002;
                if (i6 >= objArr11.length) {
                    O_0012.O_0022(objArr11, i6 - objArr11.length, objArr11, iO_00062, objArr11.length);
                } else {
                    O_0012.O_0022(objArr11, 0, objArr11, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f4013O_0002;
                    O_0012.O_0022(objArr12, i6, objArr12, iO_00062, objArr12.length - size);
                }
            }
            O_0001(iO_00062, elements);
        }
        return true;
    }
}
