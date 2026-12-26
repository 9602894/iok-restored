package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0089 extends O_0042 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final boolean f4121O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0089(O_0051 o_0051) {
        super(true);
        boolean z = true;
        O_0018(o_0051);
        O_0010 o_0010O_0015 = O_0015();
        O_0007 o_0007 = o_0010O_0015 instanceof O_0007 ? (O_0007) o_0010O_0015 : null;
        if (o_0007 == null) {
            z = false;
            return;
        }
        O_0042 o_0042O_0012 = o_0007.O_0012();
        while (!o_0042O_0012.O_0004()) {
            O_0010 o_0010O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o_0042O_0012.O_0015();
            O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o_0010O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 instanceof O_0007 ? (O_0007) o_0010O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 : null;
            if (o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 == null) {
                z = false;
                break;
            }
            o_0042O_0012 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.O_0012();
        }
        this.f4121O_0002 = z;
    }

    @Override // kotlinx.coroutines.O_0042
    public final boolean O_0008(Throwable th) {
        return false;
    }

    @Override // kotlinx.coroutines.O_0042
    public final boolean O_0004() {
        return this.f4121O_0002;
    }
}
