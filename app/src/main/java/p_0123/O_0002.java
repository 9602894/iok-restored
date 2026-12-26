package p_0123;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class O_0002 implements Iterable, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f1692O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f1693O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f1694O_0003;

    public O_0002(int i, int i2, int i3) {
        if (i3 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i3 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f1692O_0001 = i;
        if (i3 > 0) {
            if (i < i2) {
                int i4 = i2 % i3;
                int i5 = i % i3;
                int i6 = ((i4 < 0 ? i4 + i3 : i4) - (i5 < 0 ? i5 + i3 : i5)) % i3;
                i2 -= i6 < 0 ? i6 + i3 : i6;
            }
        } else {
            if (i3 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i > i2) {
                int i7 = -i3;
                int i8 = i % i7;
                int i9 = i2 % i7;
                int i10 = ((i8 < 0 ? i8 + i7 : i8) - (i9 < 0 ? i9 + i7 : i9)) % i7;
                i2 += i10 < 0 ? i10 + i7 : i10;
            }
        }
        this.f1693O_0002 = i2;
        this.f1694O_0003 = i3;
    }

    public boolean equals(Object obj) {
        if (obj instanceof O_0002) {
            if (!isEmpty() || !((O_0002) obj).isEmpty()) {
                O_0002 o_0002 = (O_0002) obj;
                if (this.f1692O_0001 != o_0002.f1692O_0001 || this.f1693O_0002 != o_0002.f1693O_0002 || this.f1694O_0003 != o_0002.f1694O_0003) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f1692O_0001 * 31) + this.f1693O_0002) * 31) + this.f1694O_0003;
    }

    public boolean isEmpty() {
        int i = this.f1694O_0003;
        int i2 = this.f1693O_0002;
        int i3 = this.f1692O_0001;
        if (i > 0) {
            if (i3 <= i2) {
                return false;
            }
        } else if (i3 >= i2) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new O_0003(this.f1692O_0001, this.f1693O_0002, this.f1694O_0003);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.f1693O_0002;
        int i2 = this.f1692O_0001;
        int i3 = this.f1694O_0003;
        if (i3 > 0) {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i3);
        } else {
            sb = new StringBuilder();
            sb.append(i2);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i3);
        }
        return sb.toString();
    }
}
