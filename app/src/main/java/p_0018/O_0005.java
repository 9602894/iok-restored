package p_0018;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements O_0019, O_0010 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f482O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Context f483O_0002;

    public /* synthetic */ O_0005(Context context, int i) {
        this.f482O_0001 = i;
        this.f483O_0002 = context;
    }

    @Override // p_0018.O_0010
    public Class O_0001() {
        return Drawable.class;
    }

    @Override // p_0018.O_0010
    public Object O_0002(Resources resources, int i, Resources.Theme theme) {
        Context context = this.f483O_0002;
        return com.bumptech.glide.O_0003.O_0008(context, context, i, theme);
    }


    @Override // p_0018.O_0019
    public final O_0021 O_0011(O_0029 o_0029) {
        switch (this.f482O_0001) {
            case 0:
                return new O_0002(this.f483O_0002, this);
            case 1:
                return new O_0002(this.f483O_0002, o_0029.O_0002(Integer.class, InputStream.class));
            default:
                return new O_0016(this.f483O_0002, 1);
        }
    }

    @Override // p_0018.O_0010
    public final void O_0003(Object obj) {
    }
}
