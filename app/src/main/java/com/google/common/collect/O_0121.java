package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class O_0121 extends O_0112 implements O_0269 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final transient O_0058 f3561O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public transient O_0121 f3562O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public transient O_0222 f3563O_0010;

    public O_0121(O_0049 o_0049, int i, @CheckForNull Comparator<Object> comparator) {
        super(o_0049, i);
        this.f3561O_0009 = comparator == null ? O_0058.of() : O_0072.emptySet(comparator);
    }

    public static <K, V> O_0152 builder() {
        return new O_0152();
    }

    public static <K, V> O_0152 builderWithExpectedKeys(int i) {
        O_0039.O_0009(i, "expectedKeys");
        return new O_0152(i);
    }

    public static <K, V> O_0121 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        O_0152 o_0152 = new O_0152();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            o_0152.O_0005(it.next());
        }
        return o_0152.O_0008();
    }

    public static <T, K, V> Collector<T, ?, O_0121> flatteningToImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        Collector collector = O_0063.f3458O_0001;
        function.getClass();
        function2.getClass();
        O_0051 o_0051 = new O_0051(function, 2);
        O_0051 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01 = new O_0051(function2, 3);
        O_0039.O_0009(8, "expectedKeys");
        new O_0146(6);
        O_0039.O_0009(2, "expectedValuesPerKey");
        return Collectors.collectingAndThen(Collector.of(new androidx.emoji2.text.flatbuffer.O_0002(new O_0251()), new O_0071(o_0051, o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01, 4), new O_0084(9), new Collector.Characteristics[0]), new O_0075(5));
    }

    public static <K, V> O_0121 fromMapBuilderEntries(Collection<? extends Map.Entry<K, O_0128>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        O_0093 o_0093 = new O_0093(collection.size());
        int size = 0;
        for (Map.Entry<K, O_0128> entry : collection) {
            K key = entry.getKey();
            O_0058 o_0058O_0013 = ((O_0108) entry.getValue()).O_0002();
            AbstractCollection abstractCollectionCopyOf = comparator == null ? O_0058.copyOf((Collection) o_0058O_0013) : O_0072.copyOf((Comparator) comparator, (Collection) o_0058O_0013);
            if (!abstractCollectionCopyOf.isEmpty()) {
                o_0093.O_0003(key, abstractCollectionCopyOf);
                size = abstractCollectionCopyOf.size() + size;
            }
        }
        return new O_0121(o_0093.O_0001(), size, comparator);
    }

    public static <K, V> O_0121 fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        O_0093 o_0093 = new O_0093(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            AbstractCollection abstractCollectionCopyOf = comparator == null ? O_0058.copyOf((Collection) value) : O_0072.copyOf((Comparator) comparator, (Collection) value);
            if (!abstractCollectionCopyOf.isEmpty()) {
                o_0093.O_0003(key, abstractCollectionCopyOf);
                size = abstractCollectionCopyOf.size() + size;
            }
        }
        return new O_0121(o_0093.O_0001(), size, comparator);
    }

    public static <K, V> O_0121 of() {
        return O_0081.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        Comparator comparator = (Comparator) objectInputStream.readObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(p_0008.O_0001.O_0005(i, "Invalid key count "));
        }
        O_0093 o_0093Builder = O_0049.builder();
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object object = objectInputStream.readObject();
            Objects.requireNonNull(object);
            int i4 = objectInputStream.readInt();
            if (i4 <= 0) {
                throw new InvalidObjectException(p_0008.O_0001.O_0005(i4, "Invalid value count "));
            }
            O_0108 o_0108 = comparator == null ? new O_0108(4) : new O_0140(comparator);
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                o_0108.O_0001(object2);
            }
            O_0058 o_0058O_0013 = o_0108.O_0002();
            if (o_0058O_0013.size() != i4) {
                throw new InvalidObjectException("Duplicate key-value pairs exist for key " + object);
            }
            o_0093Builder.O_0003(object, o_0058O_0013);
            i2 += i4;
        }
        try {
            O_0049 o_0049O_0001 = o_0093Builder.O_0001();
            p_0050.O_0001 o_0001 = O_0256.f3535O_0001;
            o_0001.getClass();
            try {
                ((Field) o_0001.f841O_0002).set(this, o_0049O_0001);
                p_0050.O_0001 o_00012 = O_0256.f3536O_0002;
                o_00012.getClass();
                try {
                    ((Field) o_00012.f841O_0002).set(this, Integer.valueOf(i2));
                    p_0050.O_0001 o_00013 = O_0349.f3560O_0001;
                    Object objOf = comparator == null ? O_0058.of() : O_0072.emptySet(comparator);
                    o_00013.getClass();
                    try {
                        ((Field) o_00013.f841O_0002).set(this, objOf);
                    } catch (IllegalAccessException e) {
                        throw new AssertionError(e);
                    }
                } catch (IllegalAccessException e2) {
                    throw new AssertionError(e2);
                }
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            }
        } catch (IllegalArgumentException e4) {
            throw ((InvalidObjectException) new InvalidObjectException(e4.getMessage()).initCause(e4));
        }
    }

    public static <T, K, V> Collector<T, ?, O_0121> toImmutableSetMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = O_0063.f3458O_0001;
        org.eclipse.jetty.util.O_0007.O_0010(function, "keyFunction");
        org.eclipse.jetty.util.O_0007.O_0010(function2, "valueFunction");
        return Collector.of(new androidx.emoji2.text.flatbuffer.O_0002(8), new O_0071(function, function2, 2), new O_0084(7), new O_0075(9), new Collector.Characteristics[0]);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(valueComparator());
        O_0039.O_0070(this, objectOutputStream);
    }


    @CheckForNull
    public Comparator<Object> valueComparator() {
        O_0058 o_0058 = this.f3561O_0009;
        if (o_0058 instanceof O_0072) {
            return ((O_0072) o_0058).comparator();
        }
        return null;
    }

    public static <K, V> O_0121 of(K k, V v) {
        O_0152 o_0152Builder = builder();
        o_0152Builder.O_0010(k, v);
        return o_0152Builder.O_0008();
    }

    @Override // com.google.common.collect.O_0112
    public O_0121 inverse() {
        O_0121 o_0121 = this.f3562O_0008;
        if (o_0121 != null) {
            return o_0121;
        }
        O_0152 o_0152Builder = builder();
        O_0078 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            o_0152Builder.O_0010(entry.getValue(), entry.getKey());
        }
        O_0121 o_0121O_0008 = o_0152Builder.O_0008();
        o_0121O_0008.f3562O_0008 = this;
        this.f3562O_0008 = o_0121O_0008;
        return o_0121O_0008;
    }

    @Override // com.google.common.collect.O_0112
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */

    @Override // com.google.common.collect.O_0112
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    /* JADX INFO: renamed from: replaceValues */

    @Override // com.google.common.collect.O_0112, com.google.common.collect.O_0088
    public O_0058 entries() {
        O_0222 o_0222 = this.f3563O_0010;
        if (o_0222 != null) {
            return o_0222;
        }
        O_0222 o_02222 = new O_0222(this);
        this.f3563O_0010 = o_02222;
        return o_02222;
    }

    @Override // com.google.common.collect.O_0112, com.google.common.collect.O_0088
    public O_0058 get(Object obj) {
        return (O_0058) com.bumptech.glide.O_0003.O_0006((O_0058) this.map.get(obj), this.f3561O_0009);
    }

    @Override // com.google.common.collect.O_0112
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    /* JADX INFO: renamed from: removeAll */
    public final O_0058 mo737removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O_0112
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final O_0058 replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> O_0121 of(K k, V v, K k2, V v2) {
        O_0152 o_0152Builder = builder();
        o_0152Builder.O_0010(k, v);
        o_0152Builder.O_0010(k2, v2);
        return o_0152Builder.O_0008();
    }

    public static <K, V> O_0121 copyOf(O_0088 o_0088) {
        o_0088.getClass();
        if (o_0088.isEmpty()) {
            return of();
        }
        if (o_0088 instanceof O_0121) {
            O_0121 o_0121 = (O_0121) o_0088;
            if (!o_0121.isPartialView()) {
                return o_0121;
            }
        }
        return fromMapEntries(o_0088.asMap().entrySet(), null);
    }

    public static <K, V> O_0121 of(K k, V v, K k2, V v2, K k3, V v3) {
        O_0152 o_0152Builder = builder();
        o_0152Builder.O_0010(k, v);
        o_0152Builder.O_0010(k2, v2);
        o_0152Builder.O_0010(k3, v3);
        return o_0152Builder.O_0008();
    }

    public static <K, V> O_0121 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        O_0152 o_0152Builder = builder();
        o_0152Builder.O_0010(k, v);
        o_0152Builder.O_0010(k2, v2);
        o_0152Builder.O_0010(k3, v3);
        o_0152Builder.O_0010(k4, v4);
        return o_0152Builder.O_0008();
    }

    public static <K, V> O_0121 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        O_0152 o_0152Builder = builder();
        o_0152Builder.O_0010(k, v);
        o_0152Builder.O_0010(k2, v2);
        o_0152Builder.O_0010(k3, v3);
        o_0152Builder.O_0010(k4, v4);
        o_0152Builder.O_0010(k5, v5);
        return o_0152Builder.O_0008();
    }
}
