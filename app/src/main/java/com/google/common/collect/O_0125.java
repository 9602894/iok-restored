package com.google.common.collect;

import androidx.exifinterface.media.ExifInterface;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.CompatibleWith;
import com.google.errorprone.annotations.DoNotCall;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Collector;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0125 extends O_0348 implements O_0098 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final /* synthetic */ int f3543O_0006 = 0;
    private static final long serialVersionUID = 912559;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient O_0027 f3544O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public transient O_0058 f3545O_0003;

    public static O_0125 O_0001(Object... objArr) {
        O_0079 o_0079 = new O_0079(4);
        for (Object obj : objArr) {
            Objects.requireNonNull(o_0079);
            obj.getClass();
            o_0079.O_0013(o_0079.O_0006(obj) + 1, obj);
        }
        Objects.requireNonNull(o_0079);
        return o_0079.f3650O_0003 == 0 ? of() : new O_0181(o_0079);
    }

    public static <E> O_0151 builder() {
        return new O_0151(4);
    }

    public static <E> O_0125 copyFromEntries(Collection<? extends O_0097> collection) {
        O_0079 o_0079 = new O_0079(collection.size());
        for (O_0097 o_0097 : collection) {
            Object element = o_0097.getElement();
            int count = o_0097.getCount();
            if (count != 0) {
                element.getClass();
                o_0079.O_0013(o_0079.O_0006(element) + count, element);
            }
        }
        return o_0079.f3650O_0003 == 0 ? of() : new O_0181(o_0079);
    }

    public static <E> O_0125 copyOf(Iterator<? extends E> it) {
        O_0079 o_0079 = new O_0079(4);
        while (it.hasNext()) {
            E next = it.next();
            Objects.requireNonNull(o_0079);
            next.getClass();
            o_0079.O_0013(o_0079.O_0006(next) + 1, next);
        }
        Objects.requireNonNull(o_0079);
        return o_0079.f3650O_0003 == 0 ? of() : new O_0181(o_0079);
    }

    public static <E> O_0125 of() {
        return O_0181.EMPTY;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static <E> Collector<E, ?, O_0125> toImmutableMultiset() {
        return O_0063.O_0001(Function.identity(), new O_0347());
    }

    @Override // com.google.common.collect.O_0098
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final int add(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O_0062
    public O_0027 asList() {
        O_0027 o_0027 = this.f3544O_0002;
        if (o_0027 != null) {
            return o_0027;
        }
        O_0027 o_0027AsList = super.asList();
        this.f3544O_0002 = o_0027AsList;
        return o_0027AsList;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(@CheckForNull Object obj) {
        return count(obj) > 0;
    }

    @Override // com.google.common.collect.O_0062
    public int copyIntoArray(Object[] objArr, int i) {
        O_0078 it = entrySet().iterator();
        while (it.hasNext()) {
            O_0097 o_0097 = (O_0097) it.next();
            Arrays.fill(objArr, i, o_0097.getCount() + i, o_0097.getElement());
            i += o_0097.getCount();
        }
        return i;
    }

    public abstract /* synthetic */ int count(@CheckForNull @CompatibleWith(ExifInterface.LONGITUDE_EAST) Object obj);

    @Override // com.google.common.collect.O_0098
    public abstract O_0058 elementSet();

    @Override // java.util.Collection
    public boolean equals(@CheckForNull Object obj) {
        return O_0039.O_0004(this, obj);
    }

    public abstract O_0097 getEntry(int i);

    @Override // java.util.Collection
    public int hashCode() {
        return O_0039.O_0020(entrySet());
    }

    @Override // com.google.common.collect.O_0098
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final int remove(@CheckForNull Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O_0098
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final int setCount(Object obj, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return entrySet().toString();
    }

    @Override // com.google.common.collect.O_0062
    public abstract Object writeReplace();

    public static <E> O_0125 of(E e) {
        return O_0001(e);
    }

    public static <T, E> Collector<T, ?, O_0125> toImmutableMultiset(Function<? super T, ? extends E> function, ToIntFunction<? super T> toIntFunction) {
        return O_0063.O_0001(function, toIntFunction);
    }

    @Override // com.google.common.collect.O_0098
    public O_0058 entrySet() {
        O_0058 o_0058Of = this.f3545O_0003;
        if (o_0058Of == null) {
            o_0058Of = isEmpty() ? O_0058.of() : new O_0316(this, null);
            this.f3545O_0003 = o_0058Of;
        }
        return o_0058Of;
    }

    @Override // com.google.common.collect.O_0062, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public O_0078 iterator() {
        return new O_0258(entrySet().iterator());
    }

    @Override // com.google.common.collect.O_0098
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final boolean setCount(Object obj, int i, int i2) {
        throw new UnsupportedOperationException();
    }

    public static <E> O_0125 of(E e, E e2) {
        return O_0001(e, e2);
    }

    public static <E> O_0125 of(E e, E e2, E e3) {
        return O_0001(e, e2, e3);
    }

    public static <E> O_0125 of(E e, E e2, E e3, E e4) {
        return O_0001(e, e2, e3, e4);
    }

    public static <E> O_0125 of(E e, E e2, E e3, E e4, E e5) {
        return O_0001(e, e2, e3, e4, e5);
    }

    public static <E> O_0125 of(E e, E e2, E e3, E e4, E e5, E e6, E... eArr) {
        O_0151 o_0151 = new O_0151(4);
        o_0151.O_0006(1, e);
        o_0151.O_0006(1, e2);
        o_0151.O_0006(1, e3);
        o_0151.O_0006(1, e4);
        o_0151.O_0006(1, e5);
        o_0151.O_0006(1, e6);
        for (E e7 : eArr) {
            o_0151.O_0006(1, e7);
        }
        return o_0151.O_0002();
    }

    public static <E> O_0125 copyOf(E[] eArr) {
        return O_0001(eArr);
    }

    public static <E> O_0125 copyOf(Iterable<? extends E> iterable) {
        O_0079 o_0079;
        if (iterable instanceof O_0125) {
            O_0125 o_0125 = (O_0125) iterable;
            if (!o_0125.isPartialView()) {
                return o_0125;
            }
        }
        boolean z = iterable instanceof O_0098;
        O_0151 o_0151 = new O_0151(z ? ((O_0098) iterable).elementSet().size() : 11);
        Objects.requireNonNull(o_0151.f3541O_0001);
        if (z) {
            O_0098 o_0098 = (O_0098) iterable;
            if (o_0098 instanceof O_0181) {
                o_0079 = ((O_0181) o_0098).contents;
            } else {
                o_0079 = o_0098 instanceof O_0031 ? ((O_0031) o_0098).backingMap : null;
            }
            if (o_0079 != null) {
                O_0079 o_00792 = o_0151.f3541O_0001;
                o_00792.O_0002(Math.max(o_00792.f3650O_0003, o_0079.f3650O_0003));
                for (int iO_0003 = o_0079.O_0003(); iO_0003 >= 0; iO_0003 = o_0079.O_0012(iO_0003)) {
                    org.eclipse.jetty.util.O_0007.O_0008(iO_0003, o_0079.f3650O_0003);
                    o_0151.O_0006(o_0079.O_0005(iO_0003), o_0079.f3648O_0001[iO_0003]);
                }
            } else {
                Set setEntrySet = o_0098.entrySet();
                O_0079 o_00793 = o_0151.f3541O_0001;
                o_00793.O_0002(Math.max(o_00793.f3650O_0003, setEntrySet.size()));
                for (O_0097 o_0097 : (Iterable<O_0097>) o_0098.entrySet()) {
                    o_0151.O_0006(o_0097.getCount(), o_0097.getElement());
                }
            }
        } else {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                o_0151.O_0001(it.next());
            }
        }
        return o_0151.O_0002();
    }
}
