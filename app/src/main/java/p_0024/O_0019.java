package p_0024;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0019 extends O_0003 {

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final p_0110.O_0002 f1745O_0009;

    public O_0019(O_0014 o_0014, int i, O_0014 o_00142, int i2, O_0014 o_00143) {
        super(o_0014, i, o_00142, i2, o_00143);
        this.f1745O_0009 = new p_0110.O_0002(1);
    }

    @Override // p_0024.O_0003
    public final O_0008 O_0001() {
        O_0021 o_0021 = (O_0021) this.f1745O_0009.get();
        O_0008 o_0008 = o_0021.f1742O_0001;
        if (o_0008 != null) {
            o_0021.f1742O_0001 = null;
            return o_0008;
        }
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0021.f1744O_0003;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null || !O_0006(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001)) {
            return O_0009();
        }
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = o_0021.f1744O_0003;
        o_0021.f1744O_0003 = null;
        return o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
    }

    @Override // p_0024.O_0003
    public final O_0008 O_0002(int i) {
        O_0021 o_0021 = (O_0021) this.f1745O_0009.get();
        O_0008 o_0008 = o_0021.f1744O_0003;
        if (o_0008 == null || o_0008.O_0001() != i) {
            return O_0008(i);
        }
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0021.f1744O_0003;
        o_0021.f1744O_0003 = null;
        return o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
    }

    @Override // p_0024.O_0003
    public final O_0008 O_0003() {
        O_0021 o_0021 = (O_0021) this.f1745O_0009.get();
        O_0008 o_0008 = o_0021.f1743O_0002;
        if (o_0008 != null) {
            o_0021.f1743O_0002 = null;
            return o_0008;
        }
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o_0021.f1744O_0003;
        if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 == null || !O_0005(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001)) {
            return O_0010();
        }
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = o_0021.f1744O_0003;
        o_0021.f1744O_0003 = null;
        return o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
    }

    @Override // p_0024.O_0003
    public final void O_0007(O_0008 o_0008) {
        o_0008.clear();
        if (o_0008.O_0012() || ((O_0001) o_0008).O_0019()) {
            return;
        }
        O_0021 o_0021 = (O_0021) this.f1745O_0009.get();
        if (o_0021.f1743O_0002 == null && O_0005(o_0008)) {
            o_0021.f1743O_0002 = o_0008;
        } else if (o_0021.f1742O_0001 == null && O_0006(o_0008)) {
            o_0021.f1742O_0001 = o_0008;
        } else {
            o_0021.f1744O_0003 = o_0008;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{{");
        sb.append(this.f1720O_0002);
        sb.append(",");
        return p_0008.O_0001.O_0011(sb, "}}", this.f1722O_0006);
    }
}
