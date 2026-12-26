package p_0018;

import android.net.Uri;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class O_0032 implements O_0021 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Set f543O_0002 = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "content", "android.resource")));

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f544O_0001;

    public O_0032(O_0043 o_0043) {
        this.f544O_0001 = o_0043;
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        return f543O_0002.contains(((Uri) obj).getScheme());
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [p_0018.O_0043, java.lang.Object] */
    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        Uri uri = (Uri) obj;
        return new O_0018(new p_0043.O_0002(uri), ((O_0043) this.f544O_0001).O_0005(uri));
    }
}
