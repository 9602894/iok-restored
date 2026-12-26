package p_0024;

/* JADX INFO: loaded from: classes2.dex */
public class O_0025 extends O_0001 {

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public O_0008 f1746O_0013;

    /* JADX WARN: Illegal instructions before constructor call */
    public O_0025(O_0008 o_0008) {
        super(2, !o_0008.O_0009());
        O_0001 o_0001 = (O_0001) o_0008;
        this.f1746O_0013 = o_0001.buffer();
        O_0038(o_0001.f1711O_0006);
        O_0029(o_0001.f1710O_0003);
        this.f1715O_0010 = o_0001.f1715O_0010;
        this.f1708O_0001 = o_0001.O_0009() ? 1 : 2;
    }

    @Override // p_0024.O_0008
    public final int O_0001() {
        return this.f1746O_0013.O_0001();
    }

    @Override // p_0024.O_0008
    public final int O_0002(int i, int i2, int i3, byte[] bArr) {
        return this.f1746O_0013.O_0002(i, 0, i3, bArr);
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final O_0008 O_0005(int i, int i2) {
        return this.f1746O_0013.O_0005(i, i2);
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final boolean O_0009() {
        return this.f1746O_0013.O_0009();
    }

    @Override // p_0024.O_0008
    public final byte O_0008(int i) {
        return this.f1746O_0013.O_0008(i);
    }

    @Override // p_0024.O_0008
    public final byte[] O_0010() {
        return this.f1746O_0013.O_0010();
    }

    @Override // p_0024.O_0008
    public final int O_0007(int i, int i2, int i3, byte[] bArr) {
        return this.f1746O_0013.O_0007(i, i2, i3, bArr);
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final boolean O_0012() {
        return true;
    }

    @Override // p_0024.O_0008
    public final void O_0014(int i, byte b) {
        this.f1746O_0013.O_0014(i, b);
    }

    @Override // p_0024.O_0008
    public final int O_0011(int i, O_0008 o_0008) {
        return this.f1746O_0013.O_0011(i, o_0008);
    }

    public final void O_0035(int i, int i2) {
        int i3 = this.f1708O_0001;
        this.f1708O_0001 = 2;
        O_0029(0);
        O_0038(i2);
        O_0029(i);
        this.f1715O_0010 = -1;
        this.f1708O_0001 = i3;
    }

    public final void O_0053(O_0008 o_0008) {
        this.f1708O_0001 = 2;
        this.f1746O_0013 = o_0008.buffer();
        O_0029(0);
        O_0001 o_0001 = (O_0001) o_0008;
        O_0038(o_0001.f1711O_0006);
        O_0029(o_0001.f1710O_0003);
        this.f1715O_0010 = o_0001.f1715O_0010;
        this.f1708O_0001 = o_0008.O_0009() ? 1 : 2;
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final O_0008 buffer() {
        return this.f1746O_0013.buffer();
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final void clear() {
        this.f1715O_0010 = -1;
        O_0029(0);
        O_0038(((O_0001) this.f1746O_0013).f1710O_0003);
        O_0029(((O_0001) this.f1746O_0013).f1710O_0003);
    }

    @Override // p_0024.O_0001
    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof O_0008) && obj.equals(this)) || super.equals(obj);
    }

    @Override // p_0024.O_0001
    public final String toString() {
        return this.f1746O_0013 == null ? "INVALID" : super.toString();
    }

    public O_0025() {
        super(2, true);
    }

    public O_0025(int i, boolean z) {
        super(i, z);
    }

    @Override // p_0024.O_0001, p_0024.O_0008
    public final void O_0015() {
    }
}
