package p_0018;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 implements com.bumptech.glide.load.data.O_0005 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final String[] f504O_0006 = {"_data"};

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f505O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f506O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f507O_0003;

    public /* synthetic */ O_0015(Object obj, Object obj2, int i) {
        this.f505O_0001 = i;
        this.f506O_0002 = obj;
        this.f507O_0003 = obj2;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final Class O_0001() {
        switch (this.f505O_0001) {
            case 0:
                return File.class;
            default:
                return ((O_0041) this.f507O_0003).O_0003();
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0002() {
        int i = this.f505O_0001;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0006(com.bumptech.glide.O_0008 o_0008, com.bumptech.glide.load.data.O_0006 o_0006) {
        Object objWrap;
        switch (this.f505O_0001) {
            case 0:
                Cursor cursorQuery = ((Context) this.f506O_0002).getContentResolver().query((Uri) this.f507O_0003, f504O_0006, null, null, null);
                String string = null;
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                        cursorQuery.close();
                    } catch (Throwable th) {
                        cursorQuery.close();
                        throw th;
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    o_0006.O_0009(new File(string));
                    return;
                }
                o_0006.O_0003(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f507O_0003)));
                return;
            default:
                O_0041 o_0041 = (O_0041) this.f507O_0003;
                byte[] bArr = (byte[]) this.f506O_0002;
                switch (o_0041.f540O_0001) {
                    case 1:
                        objWrap = ByteBuffer.wrap(bArr);
                        break;
                    default:
                        objWrap = new ByteArrayInputStream(bArr);
                        break;
                }
                o_0006.O_0009(objWrap);
                return;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void cancel() {
        int i = this.f505O_0001;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final p_0004.O_0001 getDataSource() {
        switch (this.f505O_0001) {
            case 0:
                break;
        }
        return p_0004.O_0001.LOCAL;
    }

    private final void O_0003() {
    }

    private final void O_0005() {
    }

    private final void O_0009() {
    }

    private final void O_0008() {
    }
}
