package p_0018;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class O_0035 implements O_0021 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Set f545O_0002 = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0021 f546O_0001;

    public O_0035(O_0021 o_0021) {
        this.f546O_0001 = o_0021;
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        return f545O_0002.contains(((Uri) obj).getScheme());
    }

    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        return this.f546O_0001.O_0002(new O_0012(((Uri) obj).toString()), i, i2, o_0013);
    }
}
