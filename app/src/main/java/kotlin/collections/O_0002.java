package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0002<E> implements Collection<E>, p_0119.O_0001 {
    @Override // java.util.Collection
    public boolean add(E obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    // java.util.Collection
    public boolean addAll(Collection<? extends E> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        if (isEmpty()) {
            return false;
        }
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (kotlin.jvm.internal.O_0007.O_0001(it.next(), obj)) {
                return true;
            }
        }
        return false;
    }

    // java.util.Collection
    public boolean containsAll(Collection<?> elements) {
        kotlin.jvm.internal.O_0007.O_0005(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        Iterator<?> it = elements.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract int getSize();

    @Override // java.util.Collection
    public final int size() {
        return getSize();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    // java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    // java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }


    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.O_0007.O_0007(this);
    }

    public String toString() {
        O_0001 o_0001 = new O_0001(this);
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int i = 0;
        for (E obj : this) {
            i++;
            if (i > 1) {
                sb.append((CharSequence) ", ");
            }
            sb.append((CharSequence) o_0001.invoke(obj));
        }
        sb.append((CharSequence) "]");
        String string = sb.toString();
        kotlin.jvm.internal.O_0007.O_0006(string, "joinTo(StringBuilder(), …ed, transform).toString()");
        return string;
    }

    // java.util.Collection
    public <T> T[] toArray(T[] array) {
        kotlin.jvm.internal.O_0007.O_0005(array, "array");
        return (T[]) kotlin.jvm.internal.O_0007.O_0012(this, array);
    }
}
