package p_0021;

import p_0004.O_0013;
import p_0018.O_0018;
import p_0018.O_0021;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.O_0008;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements com.bumptech.glide.load.data.O_0005 {

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final String[] f551O_0014 = {"_data"};

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Context f552O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0021 f553O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0021 f554O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Uri f555O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final int f556O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final int f557O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final O_0013 f558O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final Class f559O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public volatile boolean f560O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public volatile com.bumptech.glide.load.data.O_0005 f561O_0012;

    public O_0006(Context context, O_0021 o_0021, O_0021 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1, Uri uri, int i, int i2, O_0013 o_0013, Class cls) {
        this.f552O_0001 = context.getApplicationContext();
        this.f553O_0002 = o_0021;
        this.f554O_0003 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1;
        this.f555O_0006 = uri;
        this.f556O_0005 = i;
        this.f557O_0009 = i2;
        this.f558O_0008 = o_0013;
        this.f559O_0010 = cls;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final Class O_0001() {
        return this.f559O_0010;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0002() {
        com.bumptech.glide.load.data.O_0005 o_0005 = this.f561O_0012;
        if (o_0005 != null) {
            o_0005.O_0002();
        }
    }

    public final com.bumptech.glide.load.data.O_0005 O_0003() throws Throwable {
        O_0018 o_0018O_0002;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        Context context = this.f552O_0001;
        O_0013 o_0013 = this.f558O_0008;
        int i = this.f557O_0009;
        int i2 = this.f556O_0005;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.f555O_0006;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, f551O_0014, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            o_0018O_0002 = this.f553O_0002.O_0002(file, i2, i, o_0013);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            Uri requireOriginal = this.f555O_0006;
            boolean zO_0017 = p_0047.O_0001.O_0017(requireOriginal);
            O_0021 o_0021 = this.f554O_0003;
            if (zO_0017 && requireOriginal.getPathSegments().contains("picker")) {
                o_0018O_0002 = o_0021.O_0002(requireOriginal, i2, i, o_0013);
            } else {
                if (context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
                }
                o_0018O_0002 = o_0021.O_0002(requireOriginal, i2, i, o_0013);
            }
        }
        if (o_0018O_0002 != null) {
            return o_0018O_0002.f514O_0003;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0006(O_0008 o_0008, com.bumptech.glide.load.data.O_0006 o_0006) throws Throwable {
        try {
            com.bumptech.glide.load.data.O_0005 o_0005O_0003 = O_0003();
            if (o_0005O_0003 == null) {
                o_0006.O_0003(new IllegalArgumentException("Failed to build fetcher for: " + this.f555O_0006));
            } else {
                this.f561O_0012 = o_0005O_0003;
                if (this.f560O_0007) {
                    cancel();
                } else {
                    o_0005O_0003.O_0006(o_0008, o_0006);
                }
            }
        } catch (FileNotFoundException e) {
            o_0006.O_0003(e);
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void cancel() {
        this.f560O_0007 = true;
        com.bumptech.glide.load.data.O_0005 o_0005 = this.f561O_0012;
        if (o_0005 != null) {
            o_0005.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final p_0004.O_0001 getDataSource() {
        return p_0004.O_0001.LOCAL;
    }
}
