package p_0018;

import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0030 implements O_0019, p_0028.O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Resources f536O_0001;

    public /* synthetic */ O_0030(Resources resources) {
        this.f536O_0001 = resources;
    }

    @Override // p_0028.O_0002
    public p_0015.O_0035 O_0007(p_0015.O_0035 o_0035, p_0004.O_0013 o_0013) {
        if (o_0035 == null) {
            return null;
        }
        return new p_0020.O_0006(this.f536O_0001, o_0035);
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        return new O_0002(this.f536O_0001, o_0029.O_0002(Uri.class, InputStream.class));
    }
}
