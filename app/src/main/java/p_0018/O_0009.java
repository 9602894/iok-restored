package p_0018;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 implements O_0019, O_0010, p_0032.O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f484O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Context f485O_0002;

    public /* synthetic */ O_0009(Context context, int i) {
        this.f484O_0001 = i;
        this.f485O_0002 = context;
    }

    @Override // p_0018.O_0010
    public Class O_0001() {
        return InputStream.class;
    }

    @Override // p_0018.O_0010
    public Object O_0002(Resources resources, int i, Resources.Theme theme) {
        return resources.openRawResource(i);
    }

    @Override // p_0018.O_0010
    public void O_0003(Object obj) throws IOException {
        ((InputStream) obj).close();
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        switch (this.f484O_0001) {
            case 0:
                return new O_0002(this.f485O_0002, this);
            default:
                return new O_0016(this.f485O_0002, 2);
        }
    }

    @Override // p_0032.O_0007
    public Object get() {
        return (ConnectivityManager) this.f485O_0002.getSystemService("connectivity");
    }
}
