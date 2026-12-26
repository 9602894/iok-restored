package p_0018;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Base64;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0041 implements O_0019, p_0004.O_0006 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0041 f539O_0002 = new O_0041(0);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f540O_0001;

    public /* synthetic */ O_0041(int i) {
        this.f540O_0001 = i;
    }

    public static ByteArrayInputStream O_0002(String str) {
        if (!str.startsWith("data:image")) {
            throw new IllegalArgumentException("Not a valid image data URL.");
        }
        int iIndexOf = str.indexOf(44);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Missing comma in data URL.");
        }
        if (str.substring(0, iIndexOf).endsWith(";base64")) {
            return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
        }
        throw new IllegalArgumentException("Not a base64 image data URL.");
    }

    public Class O_0003() {
        switch (this.f540O_0001) {
            case 1:
                return ByteBuffer.class;
            case 3:
                return InputStream.class;
            case 8:
                return ParcelFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // p_0004.O_0006
    public boolean O_0012(Object obj, File file, p_0004.O_0013 o_0013) throws Throwable {
        try {
            p_0032.O_0003.O_0006((ByteBuffer) obj, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        switch (this.f540O_0001) {
            case 0:
                return O_0055.f541O_0002;
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 9:
            default:
                return new O_0035(o_0029.O_0002(O_0012.class, InputStream.class));
            case 2:
                return new O_0003(new O_0041(1), 0);
            case 4:
                return new O_0003(new O_0041(3), 0);
            case 6:
                return new O_0055(1);
            case 10:
                return new O_0038(o_0029.O_0002(Uri.class, AssetFileDescriptor.class), 0);
            case 11:
                return new O_0038(o_0029.O_0002(Uri.class, ParcelFileDescriptor.class), 0);
            case 12:
                return new O_0038(o_0029.O_0002(Uri.class, InputStream.class), 0);
        }
    }
}
