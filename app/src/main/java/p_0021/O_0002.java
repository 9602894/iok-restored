package p_0021;

import p_0018.O_0021;
import p_0018.O_0019;
import p_0018.O_0029;
import android.content.Context;
import android.net.Uri;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements O_0019 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f549O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Class f550O_0002;

    public O_0002(Context context, Class cls) {
        this.f549O_0001 = context;
        this.f550O_0002 = cls;
    }

    @Override // p_0018.O_0019
    public final O_0021 O_0011(O_0029 o_0029) {
        Class cls = this.f550O_0002;
        return new O_0005(this.f549O_0001, o_0029.O_0002(File.class, cls), o_0029.O_0002(Uri.class, cls), cls);
    }
}
