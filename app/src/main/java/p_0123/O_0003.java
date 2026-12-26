package p_0123;

import java.util.NoSuchElementException;
import kotlin.collections.O_0025;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 extends O_0025 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f1695O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f1696O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f1697O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1698O_0006;

    public O_0003(int i, int i2, int i3) {
        this.f1695O_0001 = i3;
        this.f1696O_0002 = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.f1697O_0003 = z;
        this.f1698O_0006 = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1697O_0003;
    }

    @Override // kotlin.collections.O_0025
    public final int nextInt() {
        int i = this.f1698O_0006;
        if (i != this.f1696O_0002) {
            this.f1698O_0006 = this.f1695O_0001 + i;
        } else {
            if (!this.f1697O_0003) {
                throw new NoSuchElementException();
            }
            this.f1697O_0003 = false;
        }
        return i;
    }
}
