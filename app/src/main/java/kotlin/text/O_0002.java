package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 implements Iterator, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f4046O_0001 = -1;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f4047O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f4048O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public p_0123.O_0006 f4049O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f4050O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ O_0003 f4051O_0009;

    public O_0002(O_0003 o_0003) {
        this.f4051O_0009 = o_0003;
        int i = o_0003.f4053O_0002;
        int length = o_0003.f4052O_0001.length();
        if (length < 0) {
            throw new IllegalArgumentException(p_0008.O_0001.O_0009(length, "Cannot coerce value to an empty range: maximum ", " is less than minimum 0."));
        }
        if (i < 0) {
            i = 0;
        } else if (i > length) {
            i = length;
        }
        this.f4047O_0002 = i;
        this.f4048O_0003 = i;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    public final void O_0001() {
        p_0048.O_0005 o_0005 = null;
        int i = this.f4048O_0003;
        if (i < 0) {
            this.f4046O_0001 = 0;
            this.f4049O_0006 = null;
            return;
        }
        O_0003 o_0003 = this.f4051O_0009;
        int i2 = o_0003.f4054O_0003;
        String str = o_0003.f4052O_0001;
        if (i2 > 0) {
            int i3 = this.f4050O_0005 + 1;
            this.f4050O_0005 = i3;
            if (i3 >= i2) {
                this.f4049O_0006 = new p_0123.O_0006(this.f4047O_0002, O_0014.O_0020(str), 1);
                this.f4048O_0003 = -1;
            } else if (i > str.length() && (o_0005 = (p_0048.O_0005) o_0003.f4055O_0006.invoke(str, Integer.valueOf(this.f4048O_0003))) != null) {
                int iIntValue = ((Number) o_0005.component1()).intValue();
                int iIntValue2 = ((Number) o_0005.component2()).intValue();
                this.f4049O_0006 = org.eclipse.jetty.util.O_0007.O_0032(this.f4047O_0002, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.f4047O_0002 = i4;
                this.f4048O_0003 = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f4049O_0006 = new p_0123.O_0006(this.f4047O_0002, O_0014.O_0020(str), 1);
                this.f4048O_0003 = -1;
            }
        } else if (i > str.length()) {
            this.f4049O_0006 = new p_0123.O_0006(this.f4047O_0002, O_0014.O_0020(str), 1);
            this.f4048O_0003 = -1;
        } else {
            int iIntValue3 = ((Number) o_0005.component1()).intValue();
            int iIntValue4 = ((Number) o_0005.component2()).intValue();
            this.f4049O_0006 = org.eclipse.jetty.util.O_0007.O_0032(this.f4047O_0002, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.f4047O_0002 = i5;
            this.f4048O_0003 = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f4046O_0001 = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f4046O_0001 == -1) {
            O_0001();
        }
        return this.f4046O_0001 == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f4046O_0001 == -1) {
            O_0001();
        }
        if (this.f4046O_0001 == 0) {
            throw new NoSuchElementException();
        }
        p_0123.O_0006 o_0006 = this.f4049O_0006;
        kotlin.jvm.internal.O_0007.O_0003(o_0006, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f4049O_0006 = null;
        this.f4046O_0001 = -1;
        return o_0006;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
