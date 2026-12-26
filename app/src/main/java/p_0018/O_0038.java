package p_0018;

import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public final class O_0038 implements O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f537O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0021 f538O_0002;

    public /* synthetic */ O_0038(O_0021 o_0021, int i) {
        this.f537O_0001 = i;
        this.f538O_0002 = o_0021;
    }


    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        Uri uriFromFile;
        switch (this.f537O_0001) {
            case 0:
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    uriFromFile = null;
                } else if (str.charAt(0) == '/') {
                    uriFromFile = Uri.fromFile(new File(str));
                } else {
                    Uri uri = Uri.parse(str);
                    uriFromFile = uri.getScheme() == null ? Uri.fromFile(new File(str)) : uri;
                }
                if (uriFromFile == null) {
                    return null;
                }
                O_0021 o_0021 = this.f538O_0002;
                if (o_0021.O_0001(uriFromFile)) {
                    return o_0021.O_0002(uriFromFile, i, i2, o_0013);
                }
                return null;
            default:
                return this.f538O_0002.O_0002(new O_0012((URL) obj), i, i2, o_0013);
        }
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        return this.f538O_0002.O_0001(obj);
    }
}
