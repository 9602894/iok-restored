package kotlin.collections;

import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0009 extends O_0008 implements RandomAccess {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0008 f4007O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f4008O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f4009O_0003;

    public O_0009(O_0008 list, int i, int i2) {
        kotlin.jvm.internal.O_0007.O_0005(list, "list");
        this.f4007O_0001 = list;
        this.f4008O_0002 = i;
        O_0003 o_0003 = O_0008.Companion;
        int size = list.size();
        o_0003.getClass();
        O_0003.O_0003(i, i2, size);
        this.f4009O_0003 = i2 - i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        O_0003 o_0003 = O_0008.Companion;
        int i2 = this.f4009O_0003;
        o_0003.getClass();
        O_0003.O_0001(i, i2);
        return this.f4007O_0001.get(this.f4008O_0002 + i);
    }

    @Override // kotlin.collections.O_0002
    public final int getSize() {
        return this.f4009O_0003;
    }
}
