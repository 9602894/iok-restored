package p_0042;

import android.content.Context;
import fi.iki.elonen.O_0007;
import fi.iki.elonen.O_0012;
import fi.iki.elonen.O_0004;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f1057O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f1058O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f1059O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final String f1060O_0006;

    public O_0003(Context context, String str, int i, String str2) {
        this.f1057O_0001 = context;
        this.f1058O_0002 = str;
        this.f1059O_0003 = i;
        this.f1060O_0006 = str2;
    }

    @Override // p_0042.O_0009
    public final O_0012 O_0001(String str, HashMap map) {
        InputStream inputStreamOpenRawResource = this.f1057O_0001.getResources().openRawResource(this.f1059O_0003);
        try {
            return new O_0012(O_0007.OK, this.f1060O_0006.concat("; charset=utf-8"), inputStreamOpenRawResource, inputStreamOpenRawResource.available());
        } catch (IOException e) {
            return O_0004.O_0003(O_0007.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e.getMessage());
        }
    }

    @Override // p_0042.O_0009
    public final boolean O_0002(fi.iki.elonen.O_0005 o_0005, String str) {
        return o_0005.f3971O_0008 == fi.iki.elonen.O_0009.GET && this.f1058O_0002.equalsIgnoreCase(str);
    }
}
