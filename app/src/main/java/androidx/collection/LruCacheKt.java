package androidx.collection;

import p_0048.O_0013;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.O_0007;
import kotlin.jvm.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class LruCacheKt {

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$1, reason: invalid class name */
    public static final class AnonymousClass1 extends O_0012 implements Function2 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Integer invoke(Object obj, Object obj2) {
            O_0007.O_0005(obj, "<anonymous parameter 0>");
            O_0007.O_0005(obj2, "<anonymous parameter 1>");
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$2, reason: invalid class name */
    public static final class AnonymousClass2 extends O_0012 implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object it) {
            O_0007.O_0005(it, "it");
            return null;
        }
    }

    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$3, reason: invalid class name */
    public static final class AnonymousClass3 extends O_0012 implements Function4 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(4);
        }

        @Override // kotlin.jvm.functions.Function4
        public final O_0013 invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            O_0007.O_0005(obj2, "<anonymous parameter 1>");
            O_0007.O_0005(obj3, "<anonymous parameter 2>");
            return O_0013.f1681O_0001;
        }

    }

    /* JADX INFO: Add missing generic type declarations: [V, K] */
    /* JADX INFO: renamed from: androidx.collection.LruCacheKt$lruCache$4, reason: invalid class name */
    public static final class AnonymousClass4<K, V> extends LruCache<K, V> {
        final /* synthetic */ Function1<K, V> $create;
        final /* synthetic */ Function4<Boolean, K, V, V, O_0013> $onEntryRemoved;
        final /* synthetic */ Function2<K, V, Integer> $sizeOf;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass4(int i, Function2<? super K, ? super V, Integer> function2, Function1<? super K, ? extends V> function1, Function4<? super Boolean, ? super K, ? super V, ? super V, O_0013> function4) {
            super(i);
            this.$sizeOf = (Function2) function2;
            this.$create = (Function1) function1;
            this.$onEntryRemoved = (Function4) function4;
        }

        @Override // androidx.collection.LruCache
        public V create(K key) {
            O_0007.O_0005(key, "key");
            return this.$create.invoke(key);
        }

        @Override // androidx.collection.LruCache
        public void entryRemoved(boolean z, K key, V oldValue, V v) {
            O_0007.O_0005(key, "key");
            O_0007.O_0005(oldValue, "oldValue");
            this.$onEntryRemoved.invoke(Boolean.valueOf(z), key, oldValue, v);
        }

        @Override // androidx.collection.LruCache
        public int sizeOf(K key, V value) {
            O_0007.O_0005(key, "key");
            O_0007.O_0005(value, "value");
            return this.$sizeOf.invoke(key, value).intValue();
        }
    }

    public static final <K, V> LruCache<K, V> lruCache(int i, Function2<? super K, ? super V, Integer> sizeOf, Function1<? super K, ? extends V> create, Function4<? super Boolean, ? super K, ? super V, ? super V, O_0013> onEntryRemoved) {
        O_0007.O_0005(sizeOf, "sizeOf");
        O_0007.O_0005(create, "create");
        O_0007.O_0005(onEntryRemoved, "onEntryRemoved");
        return new AnonymousClass4(i, sizeOf, create, onEntryRemoved);
    }

    public static /* synthetic */ LruCache lruCache$default(int i, Function2 sizeOf, Function1 create, Function4 onEntryRemoved, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            sizeOf = AnonymousClass1.INSTANCE;
        }
        if ((i2 & 4) != 0) {
            create = AnonymousClass2.INSTANCE;
        }
        if ((i2 & 8) != 0) {
            onEntryRemoved = AnonymousClass3.INSTANCE;
        }
        O_0007.O_0005(sizeOf, "sizeOf");
        O_0007.O_0005(create, "create");
        O_0007.O_0005(onEntryRemoved, "onEntryRemoved");
        return new AnonymousClass4(i, sizeOf, create, onEntryRemoved);
    }
}
