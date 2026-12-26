package com.google.common.collect;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public class O_0034 extends O_0112 implements O_0252 {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public transient O_0034 f3514O_0009;

    public O_0034(O_0049 o_0049, int i) {
        super(o_0049, i);
    }

    public static <K, V> O_0095 builder() {
        return new O_0095();
    }

    public static <K, V> O_0095 builderWithExpectedKeys(int i) {
        O_0039.O_0009(i, "expectedKeys");
        return new O_0095(i);
    }

    public static <K, V> O_0034 copyOf(O_0088 o_0088) {
        if (o_0088.isEmpty()) {
            return of();
        }
        if (o_0088 instanceof O_0034) {
            O_0034 o_0034 = (O_0034) o_0088;
            if (!o_0034.isPartialView()) {
                return o_0034;
            }
        }
        return fromMapEntries(o_0088.asMap().entrySet(), null);
    }

    public static <T, K, V> Collector<T, ?, O_0034> flatteningToImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends Stream<? extends V>> function2) {
        int i = 3;
        Collector collector = O_0063.f3458O_0001;
        function.getClass();
        function2.getClass();
        O_0051 o_0051 = new O_0051(function, 0);
        O_0051 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01 = new O_0051(function2, 1);
        O_0039.O_0009(8, "expectedKeys");
        O_0146 o_0146 = new O_0146(6);
        O_0039.O_0009(2, "expectedValuesPerKey");
        return Collectors.collectingAndThen(Collector.of(new O_0033(new O_0271(o_0146), i), new O_0071(o_0051, o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01, 4), new O_0084(9), new Collector.Characteristics[0]), new O_0075(i));
    }

    public static <K, V> O_0034 fromMapBuilderEntries(Collection<? extends Map.Entry<K, O_0128>> collection, @CheckForNull Comparator<? super V> comparator) {
        O_0027 o_0027AsImmutableList;
        if (collection.isEmpty()) {
            return of();
        }
        O_0093 o_0093 = new O_0093(collection.size());
        int size = 0;
        for (Map.Entry<K, O_0128> entry : collection) {
            K key = entry.getKey();
            O_0066 o_0066 = (O_0066) entry.getValue();
            if (comparator == null) {
                o_0027AsImmutableList = o_0066.O_0002();
            } else {
                o_0066.f3510O_0003 = true;
                Arrays.sort(o_0066.f3508O_0001, 0, o_0066.f3509O_0002, comparator);
                o_0027AsImmutableList = O_0027.asImmutableList(o_0066.f3508O_0001, o_0066.f3509O_0002);
            }
            o_0093.O_0003(key, o_0027AsImmutableList);
            size += o_0027AsImmutableList.size();
        }
        return new O_0034(o_0093.O_0001(), size);
    }

    public static <K, V> O_0034 fromMapEntries(Collection<? extends Map.Entry<? extends K, ? extends Collection<? extends V>>> collection, @CheckForNull Comparator<? super V> comparator) {
        if (collection.isEmpty()) {
            return of();
        }
        O_0093 o_0093 = new O_0093(collection.size());
        int size = 0;
        for (Map.Entry<? extends K, ? extends Collection<? extends V>> entry : collection) {
            K key = entry.getKey();
            Collection<? extends V> value = entry.getValue();
            O_0027 o_0027CopyOf = comparator == null ? O_0027.copyOf((Collection) value) : O_0027.sortedCopyOf(comparator, value);
            if (!o_0027CopyOf.isEmpty()) {
                o_0093.O_0003(key, o_0027CopyOf);
                size = o_0027CopyOf.size() + size;
            }
        }
        return new O_0034(o_0093.O_0001(), size);
    }

    public static <K, V> O_0034 of() {
        return O_0048.INSTANCE;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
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
            O_0066 o_0066Builder = O_0027.builder();
            for (int i5 = 0; i5 < i4; i5++) {
                Object object2 = objectInputStream.readObject();
                Objects.requireNonNull(object2);
                o_0066Builder.O_0006(object2);
            }
            o_0093Builder.O_0003(object, o_0066Builder.O_0002());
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
                } catch (IllegalAccessException e) {
                    throw new AssertionError(e);
                }
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        } catch (IllegalArgumentException e3) {
            throw ((InvalidObjectException) new InvalidObjectException(e3.getMessage()).initCause(e3));
        }
    }

    public static <T, K, V> Collector<T, ?, O_0034> toImmutableListMultimap(Function<? super T, ? extends K> function, Function<? super T, ? extends V> function2) {
        Collector collector = O_0063.f3458O_0001;
        org.eclipse.jetty.util.O_0007.O_0010(function, "keyFunction");
        org.eclipse.jetty.util.O_0007.O_0010(function2, "valueFunction");
        return Collector.of(new androidx.emoji2.text.flatbuffer.O_0002(7), new O_0071(function, function2, 1), new O_0084(6), new O_0075(8), new Collector.Characteristics[0]);
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        O_0039.O_0070(this, objectOutputStream);
    }


    public static <K, V> O_0034 of(K k, V v) {
        O_0095 o_0095Builder = builder();
        o_0095Builder.O_0010(k, v);
        return o_0095Builder.O_0008();
    }

    @Override // com.google.common.collect.O_0112
    public O_0034 inverse() {
        O_0034 o_0034 = this.f3514O_0009;
        if (o_0034 != null) {
            return o_0034;
        }
        O_0095 o_0095Builder = builder();
        O_0078 it = entries().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            o_0095Builder.O_0010(entry.getValue(), entry.getKey());
        }
        O_0034 o_0034O_0008 = o_0095Builder.O_0008();
        o_0034O_0008.f3514O_0009 = this;
        this.f3514O_0009 = o_0034O_0008;
        return o_0034O_0008;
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
    public O_0027 get(Object obj) {
        O_0027 o_0027 = (O_0027) this.map.get(obj);
        return o_0027 == null ? O_0027.of() : o_0027;
    }

    @Override // com.google.common.collect.O_0112
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    /* JADX INFO: renamed from: removeAll, reason: merged with bridge method [inline-methods] */
    public final O_0027 mo737removeAll(@CheckForNull Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.O_0112
    @CanIgnoreReturnValue
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public final O_0027 replaceValues(Object obj, Iterable<Object> iterable) {
        throw new UnsupportedOperationException();
    }

    public static <K, V> O_0034 of(K k, V v, K k2, V v2) {
        O_0095 o_0095Builder = builder();
        o_0095Builder.O_0010(k, v);
        o_0095Builder.O_0010(k2, v2);
        return o_0095Builder.O_0008();
    }

    public static <K, V> O_0034 copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        O_0095 o_0095 = new O_0095();
        Iterator<? extends Map.Entry<? extends K, ? extends V>> it = iterable.iterator();
        while (it.hasNext()) {
            o_0095.O_0005(it.next());
        }
        return o_0095.O_0008();
    }

    public static <K, V> O_0034 of(K k, V v, K k2, V v2, K k3, V v3) {
        O_0095 o_0095Builder = builder();
        o_0095Builder.O_0010(k, v);
        o_0095Builder.O_0010(k2, v2);
        o_0095Builder.O_0010(k3, v3);
        return o_0095Builder.O_0008();
    }

    public static <K, V> O_0034 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4) {
        O_0095 o_0095Builder = builder();
        o_0095Builder.O_0010(k, v);
        o_0095Builder.O_0010(k2, v2);
        o_0095Builder.O_0010(k3, v3);
        o_0095Builder.O_0010(k4, v4);
        return o_0095Builder.O_0008();
    }

    public static <K, V> O_0034 of(K k, V v, K k2, V v2, K k3, V v3, K k4, V v4, K k5, V v5) {
        O_0095 o_0095Builder = builder();
        o_0095Builder.O_0010(k, v);
        o_0095Builder.O_0010(k2, v2);
        o_0095Builder.O_0010(k3, v3);
        o_0095Builder.O_0010(k4, v4);
        o_0095Builder.O_0010(k5, v5);
        return o_0095Builder.O_0008();
    }
}
