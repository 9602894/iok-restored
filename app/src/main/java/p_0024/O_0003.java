package p_0024;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0014 f1719O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f1720O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0014 f1721O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final int f1722O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0014 f1723O_0005;

    public O_0003(O_0014 o_0014, int i, O_0014 o_00142, int i2, O_0014 o_00143) {
        this.f1719O_0001 = o_0014;
        this.f1720O_0002 = i;
        this.f1721O_0003 = o_00142;
        this.f1722O_0006 = i2;
        this.f1723O_0005 = o_00143;
    }

    public abstract O_0008 O_0001();

    public abstract O_0008 O_0002(int i);

    public abstract O_0008 O_0003();

    public final boolean O_0006(O_0008 o_0008) {
        if (o_0008.O_0001() != this.f1722O_0006) {
            return false;
        }
        int i = O_0002.f1718O_0001[this.f1721O_0003.ordinal()];
        if (i == 1) {
            return (o_0008 instanceof O_0004) && !(o_0008 instanceof p_0106.O_0006);
        }
        if (i == 2) {
            return o_0008 instanceof p_0106.O_0003;
        }
        if (i != 3) {
            return false;
        }
        return o_0008 instanceof p_0106.O_0006;
    }

    public final boolean O_0005(O_0008 o_0008) {
        if (o_0008.O_0001() != this.f1720O_0002) {
            return false;
        }
        int i = O_0002.f1718O_0001[this.f1719O_0001.ordinal()];
        if (i == 1) {
            return (o_0008 instanceof O_0004) && !(o_0008 instanceof p_0106.O_0006);
        }
        if (i == 2) {
            return o_0008 instanceof p_0106.O_0003;
        }
        if (i != 3) {
            return false;
        }
        return o_0008 instanceof p_0106.O_0006;
    }

    public final O_0001 O_0009() {
        int i = O_0002.f1718O_0001[this.f1721O_0003.ordinal()];
        int i2 = this.f1722O_0006;
        if (i == 1) {
            return new O_0004(i2);
        }
        if (i == 2) {
            return new p_0106.O_0003(i2);
        }
        if (i == 3) {
            return new p_0106.O_0006(i2);
        }
        throw new IllegalStateException();
    }

    public final O_0001 O_0008(int i) {
        int i2 = O_0002.f1718O_0001[this.f1723O_0005.ordinal()];
        if (i2 == 1) {
            return new O_0004(i);
        }
        if (i2 == 2) {
            return new p_0106.O_0003(i);
        }
        if (i2 == 3) {
            return new p_0106.O_0006(i);
        }
        throw new IllegalStateException();
    }

    public final O_0001 O_0010() {
        int i = O_0002.f1718O_0001[this.f1719O_0001.ordinal()];
        int i2 = this.f1720O_0002;
        if (i == 1) {
            return new O_0004(i2);
        }
        if (i == 2) {
            return new p_0106.O_0003(i2);
        }
        if (i == 3) {
            return new p_0106.O_0006(i2);
        }
        throw new IllegalStateException();
    }

    public abstract void O_0007(O_0008 o_0008);
}
