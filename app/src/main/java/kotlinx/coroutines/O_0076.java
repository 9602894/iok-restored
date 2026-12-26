package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0076 extends O_0073 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0042 f4109O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final O_0063 f4110O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final O_0007 f4111O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final Object f4112O_0010;

    public O_0076(O_0042 o_0042, O_0063 o_0063, O_0007 o_0007, Object obj) {
        this.f4109O_0005 = o_0042;
        this.f4110O_0009 = o_0063;
        this.f4111O_0008 = o_0007;
        this.f4112O_0010 = obj;
    }

    @Override // kotlinx.coroutines.O_0073
    public final void O_0014(Throwable th) {
        O_0007 o_0007 = this.f4111O_0008;
        O_0042 o_0042 = this.f4109O_0005;
        o_0042.getClass();
        O_0007 o_0007O_0020 = O_0042.O_0020(o_0007);
        O_0063 o_0063 = this.f4110O_0009;
        Object obj = this.f4112O_0010;
        if (o_0007O_0020 != null) {
            while (O_0026.O_0005(o_0007O_0020.f4066O_0005, false, new O_0076(o_0042, o_0063, o_0007O_0020, obj), 1) == O_0037.f4120O_0001) {
                o_0007O_0020 = O_0042.O_0020(o_0007O_0020);
                if (o_0007O_0020 == null) {
                }
            }
            return;
        }
        o_0042.O_0002(o_0042.O_0012(o_0063, obj));
    }

}
