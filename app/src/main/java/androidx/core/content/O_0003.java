package androidx.core.content;

import android.content.ComponentName;
import android.content.UriMatcher;
import android.net.Uri;
import androidx.core.util.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements Predicate {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2165O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2166O_0002;

    public /* synthetic */ O_0003(Object obj, int i) {
        this.f2165O_0001 = i;
        this.f2166O_0002 = obj;
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate and(Predicate predicate) {
        int i = this.f2165O_0001;
        return androidx.core.util.O_0003.O_0001(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate negate() {
        switch (this.f2165O_0001) {
            case 0:
                break;
        }
        return androidx.core.util.O_0003.O_0002(this);
    }

    @Override // androidx.core.util.Predicate
    public final /* synthetic */ Predicate or(Predicate predicate) {
        int i = this.f2165O_0001;
        return androidx.core.util.O_0003.O_0003(this, predicate);
    }

    @Override // androidx.core.util.Predicate
    public final boolean test(Object obj) {
        switch (this.f2165O_0001) {
            case 0:
                return ((ComponentName) this.f2166O_0002).equals((ComponentName) obj);
            default:
                return UriMatcherCompat.lambda$asPredicate$0((UriMatcher) this.f2166O_0002, (Uri) obj);
        }
    }
}
