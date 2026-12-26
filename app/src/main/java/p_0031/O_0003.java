package p_0031;

import p_0004.O_0014;
import p_0004.O_0013;
import p_0004.O_0011;
import p_0015.O_0035;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements O_0011 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0014 f652O_0002 = new O_0014("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, O_0014.f196O_0005);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f653O_0001;

    public O_0003(Context context) {
        this.f653O_0001 = context.getApplicationContext();
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, O_0013 o_0013) {
        String scheme = ((Uri) obj).getScheme();
        return scheme != null && scheme.equals("android.resource");
    }


    public final O_0035 O_0003(Uri uri, O_0013 o_0013) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new IllegalStateException("Package name for " + uri + " is null or empty");
        }
        Context context = this.f653O_0001;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                throw new IllegalArgumentException("Failed to find resource id for: " + uri);
            }
        } else {
            if (pathSegments.size() != 1) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e2) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e2);
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) o_0013.O_0003(f652O_0002) : null;
        Drawable drawableO_0008 = theme == null ? com.bumptech.glide.O_0003.O_0008(context, contextCreatePackageContext, identifier, null) : com.bumptech.glide.O_0003.O_0008(context, context, identifier, theme);
        if (drawableO_0008 != null) {
            return new O_0002(drawableO_0008, 0);
        }
        return null;
    }

    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        return O_0003((Uri) obj, o_0013);
    }
}
