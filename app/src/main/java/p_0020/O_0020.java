package p_0020;

import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class O_0020 implements p_0004.O_0008 {
    @Override // p_0004.O_0008
    public final ImageHeaderParser$ImageType O_0001(ByteBuffer byteBuffer) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // p_0004.O_0008
    public final ImageHeaderParser$ImageType O_0002(InputStream inputStream) {
        return ImageHeaderParser$ImageType.UNKNOWN;
    }

    @Override // p_0004.O_0008
    public final int O_0003(ByteBuffer byteBuffer, p_0016.O_0008 o_0008) {
        AtomicReference atomicReference = p_0032.O_0003.f809O_0001;
        return O_0006(new p_0032.O_0001(byteBuffer), o_0008);
    }

    @Override // p_0004.O_0008
    public final int O_0006(InputStream inputStream, p_0016.O_0008 o_0008) {
        int attributeInt;
        try {
            attributeInt = new ExifInterface(inputStream).getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
        } catch (IOException e) {
            return -1;
        }
        if (attributeInt == 0) {
            return -1;
        }
        return attributeInt;
    }
}
