package p_0017;

import p_0018.O_0016;
import p_0018.O_0021;
import p_0018.O_0019;
import p_0018.O_0029;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements O_0019, p_0018.O_0010 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f451O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Context f452O_0002;

    public /* synthetic */ O_0006(Context context, int i) {
        this.f451O_0001 = i;
        this.f452O_0002 = context;
    }

    @Override // p_0018.O_0010
    public Class O_0001() {
        return AssetFileDescriptor.class;
    }

    @Override // p_0018.O_0010
    public Object O_0002(Resources resources, int i, Resources.Theme theme) {
        return resources.openRawResourceFd(i);
    }

    @Override // p_0018.O_0010
    public void O_0003(Object obj) throws IOException {
        ((AssetFileDescriptor) obj).close();
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        switch (this.f451O_0001) {
            case 1:
                return new p_0018.O_0002(this.f452O_0002, this);
            case 2:
                return new O_0016(this.f452O_0002, 0);
            default:
                return new p_0018.O_0002(this.f452O_0002, o_0029.O_0002(Integer.class, AssetFileDescriptor.class));
        }
    }
}
