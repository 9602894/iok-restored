package p_0018;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class O_0016 implements O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f508O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Context f509O_0002;

    public O_0016(Context context, int i) {
        this.f508O_0001 = i;
        switch (i) {
            case 1:
                this.f509O_0002 = context.getApplicationContext();
                break;
            case 2:
                this.f509O_0002 = context.getApplicationContext();
                break;
            default:
                this.f509O_0002 = context;
                break;
        }
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        switch (this.f508O_0001) {
            case 0:
                return p_0047.O_0001.O_0017((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return p_0047.O_0001.O_0017(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return p_0047.O_0001.O_0017(uri2) && uri2.getPathSegments().contains("video");
        }
    }

    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        Long l;
        switch (this.f508O_0001) {
            case 0:
                Uri uri = (Uri) obj;
                return new O_0018(new p_0043.O_0002(uri), new O_0015(this.f509O_0002, uri, 0));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                p_0043.O_0002 o_0002 = new p_0043.O_0002(uri2);
                Context context = this.f509O_0002;
                return new O_0018(o_0002, p_0011.O_0002.O_0003(context, uri2, new p_0011.O_0001(context.getContentResolver(), 0)));
            default:
                Uri uri3 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) o_0013.O_0003(p_0020.O_0032.f640O_0006)) == null || l.longValue() != -1) {
                    return null;
                }
                p_0043.O_0002 o_00022 = new p_0043.O_0002(uri3);
                Context context2 = this.f509O_0002;
                return new O_0018(o_00022, p_0011.O_0002.O_0003(context2, uri3, new p_0011.O_0001(context2.getContentResolver(), 1)));
        }
    }
}
