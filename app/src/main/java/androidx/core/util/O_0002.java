package androidx.core.util;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Predicate {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2206O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2207O_0002;

    public /* synthetic */ O_0002(Object obj, int i) {
        this.f2206O_0001 = i;
        this.f2207O_0002 = obj;
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate and(Predicate predicate) {
        int i = this.f2206O_0001;
        return O_0003.O_0001(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate negate() {
        switch (this.f2206O_0001) {
            case 0:
                break;
        }
        return O_0003.O_0002(this);
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate or(Predicate predicate) {
        int i = this.f2206O_0001;
        return O_0003.O_0003(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        switch (this.f2206O_0001) {
            case 0:
                return this.f2207O_0002.equals(obj);
            default:
                return O_0003.O_0005((Predicate) this.f2207O_0002, obj);
        }
    }
}
