package androidx.core.util;

import androidx.core.content.IntentSanitizer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Predicate {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2203O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Predicate f2204O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2205O_0003;

    public /* synthetic */ O_0001(Predicate predicate, Predicate predicate2, int i) {
        this.f2203O_0001 = i;
        this.f2204O_0002 = predicate;
        this.f2205O_0003 = predicate2;
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate and(Predicate predicate) {
        int i = this.f2203O_0001;
        return O_0003.O_0001(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate negate() {
        switch (this.f2203O_0001) {
            case 0:
                break;
            case 1:
                break;
        }
        return O_0003.O_0002(this);
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate or(Predicate predicate) {
        int i = this.f2203O_0001;
        return O_0003.O_0003(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        switch (this.f2203O_0001) {
            case 0:
                return O_0003.O_0009(this.f2204O_0002, (Predicate) this.f2205O_0003, obj);
            case 1:
                return O_0003.O_0006(this.f2204O_0002, (Predicate) this.f2205O_0003, obj);
            default:
                return IntentSanitizer.Builder.lambda$allowExtra$13((Class) this.f2205O_0003, this.f2204O_0002, obj);
        }
    }

    public /* synthetic */ O_0001(Class cls, Predicate predicate) {
        this.f2203O_0001 = 2;
        this.f2205O_0003 = cls;
        this.f2204O_0002 = predicate;
    }
}
