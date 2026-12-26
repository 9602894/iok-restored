package kotlin.text;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 implements kotlin.sequences.O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f4052O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f4053O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f4054O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0012 f4055O_0006;

    public O_0003(String str, int i, int i2, O_0012 o_0012) {
        this.f4052O_0001 = str;
        this.f4053O_0002 = i;
        this.f4054O_0003 = i2;
        this.f4055O_0006 = o_0012;
    }

    @Override // kotlin.sequences.O_0009
    public final Iterator iterator() {
        return new O_0002(this);
    }
}
