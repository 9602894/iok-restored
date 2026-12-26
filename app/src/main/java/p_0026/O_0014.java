package p_0026;

import p_0004.O_0013;
import p_0004.O_0011;
import p_0015.O_0035;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 implements O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f698O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0001 f699O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0016.O_0008 f700O_0003;

    public O_0014(ArrayList arrayList, O_0001 o_0001, p_0016.O_0008 o_0008) {
        this.f698O_0001 = arrayList;
        this.f699O_0002 = o_0001;
        this.f700O_0003 = o_0008;
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, O_0013 o_0013) {
        try { return !((Boolean) o_0013.O_0003(O_0012.f697O_0002)).booleanValue() && p_0050.O_0003.O_0004(this.f698O_0001, (InputStream) obj, this.f700O_0003) == ImageHeaderParser$ImageType.GIF; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, O_0013 o_0013) {
        byte[] byteArray;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
            }
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.f699O_0002.O_0002(ByteBuffer.wrap(byteArray), i, i2, o_0013);
    }
}
