package p_0025;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.O_0009;
import com.bumptech.glide.load.data.O_0008;
import com.bumptech.glide.load.data.O_0010;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f647O_0001;

    public /* synthetic */ O_0001(int i) {
        this.f647O_0001 = i;
    }

    @Override // com.bumptech.glide.load.data.O_0009
    public final Class O_0001() {
        switch (this.f647O_0001) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0009
    public final O_0008 O_0002(Object obj) {
        switch (this.f647O_0001) {
            case 0:
                return new p_0050.O_0001((ByteBuffer) obj, 9);
            case 1:
                return new O_0010(obj);
            default:
                return new O_0010((ParcelFileDescriptor) obj);
        }
    }
}
