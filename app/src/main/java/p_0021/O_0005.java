package p_0021;

import p_0004.O_0013;
import p_0018.O_0018;
import p_0018.O_0021;
import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f562O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0021 f563O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0021 f564O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Class f565O_0006;

    public O_0005(Context context, O_0021 o_0021, O_0021 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1, Class cls) {
        this.f562O_0001 = context.getApplicationContext();
        this.f563O_0002 = o_0021;
        this.f564O_0003 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1;
        this.f565O_0006 = cls;
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && p_0047.O_0001.O_0017((Uri) obj);
    }

    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, O_0013 o_0013) {
        Uri uri = (Uri) obj;
        return new O_0018(new p_0043.O_0002(uri), new O_0006(this.f562O_0001, this.f563O_0002, this.f564O_0003, uri, i, i2, o_0013, this.f565O_0006));
    }
}
