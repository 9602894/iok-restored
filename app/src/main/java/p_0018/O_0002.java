package p_0018;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f475O_0001 = 1;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f476O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f477O_0003;

    public O_0002(AssetManager assetManager, O_0001 o_0001) {
        this.f477O_0003 = assetManager;
        this.f476O_0002 = o_0001;
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        switch (this.f475O_0001) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                return true;
            case 2:
                return true;
            default:
                Uri uri2 = (Uri) obj;
                return "android.resource".equals(uri2.getScheme()) && ((Context) this.f477O_0003).getPackageName().equals(uri2.getAuthority());
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [p_0018.O_0010, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v2, types: [p_0018.O_0001, java.lang.Object] */
    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        Uri uri;
        switch (this.f475O_0001) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new O_0018(new p_0043.O_0002(uri2), ((O_0001) this.f476O_0002).O_0001((AssetManager) this.f477O_0003, uri2.toString().substring(22)));
            case 1:
                Integer num = (Integer) obj;
                Resources.Theme theme = (Resources.Theme) o_0013.O_0003(p_0031.O_0003.f652O_0002);
                return new O_0018(new p_0043.O_0002(num), new O_0008(theme, theme != null ? theme.getResources() : ((Context) this.f477O_0003).getResources(), (O_0010) this.f476O_0002, num.intValue()));
            case 2:
                Integer num2 = (Integer) obj;
                Resources resources = (Resources) this.f476O_0002;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num2.intValue()) + '/' + resources.getResourceTypeName(num2.intValue()) + '/' + resources.getResourceEntryName(num2.intValue()));
                    break;
                } catch (Resources.NotFoundException e) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num2, e);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((O_0021) this.f477O_0003).O_0002(uri, i, i2, o_0013);
            default:
                Uri uri3 = (Uri) obj;
                List<String> pathSegments = uri3.getPathSegments();
                int size = pathSegments.size();
                O_0021 o_0021 = (O_0021) this.f476O_0002;
                O_0018 o_0018O_0002 = null;
                if (size == 1) {
                    try {
                        int i3 = Integer.parseInt(uri3.getPathSegments().get(0));
                        if (i3 != 0) {
                            o_0018O_0002 = o_0021.O_0002(Integer.valueOf(i3), i, i2, o_0013);
                        } else if (Log.isLoggable("ResourceUriLoader", 5)) {
                            Log.w("ResourceUriLoader", "Failed to parse a valid non-0 resource id from: " + uri3);
                        }
                        return o_0018O_0002;
                    } catch (NumberFormatException e2) {
                        if (!Log.isLoggable("ResourceUriLoader", 5)) {
                            return o_0018O_0002;
                        }
                        Log.w("ResourceUriLoader", "Failed to parse resource id from: " + uri3, e2);
                        return o_0018O_0002;
                    }
                }
                if (pathSegments.size() != 2) {
                    if (!Log.isLoggable("ResourceUriLoader", 5)) {
                        return null;
                    }
                    Log.w("ResourceUriLoader", "Failed to parse resource uri: " + uri3);
                    return null;
                }
                List<String> pathSegments2 = uri3.getPathSegments();
                String str = pathSegments2.get(0);
                String str2 = pathSegments2.get(1);
                Context context = (Context) this.f477O_0003;
                int identifier = context.getResources().getIdentifier(str2, str, context.getPackageName());
                if (identifier != 0) {
                    return o_0021.O_0002(Integer.valueOf(identifier), i, i2, o_0013);
                }
                if (!Log.isLoggable("ResourceUriLoader", 5)) {
                    return null;
                }
                Log.w("ResourceUriLoader", "Failed to find resource id for: " + uri3);
                return null;
        }
        return null;
    }

    public O_0002(Resources resources, O_0021 o_0021) {
        this.f476O_0002 = resources;
        this.f477O_0003 = o_0021;
    }

    public O_0002(Context context, O_0010 o_0010) {
        this.f477O_0003 = context.getApplicationContext();
        this.f476O_0002 = o_0010;
    }

    public O_0002(Context context, O_0021 o_0021) {
        this.f477O_0003 = context.getApplicationContext();
        this.f476O_0002 = o_0021;
    }
}
