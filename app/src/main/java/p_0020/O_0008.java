package p_0020;

import p_0015.O_0035;
import android.graphics.ImageDecoder;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 implements p_0004.O_0011 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f587O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0003 f588O_0002;

    public O_0008(int i) {
        this.f587O_0001 = i;
        switch (i) {
            case 1:
                this.f588O_0002 = new O_0003();
                break;
            default:
                this.f588O_0002 = new O_0003();
                break;
        }
    }


    @Override // p_0004.O_0011
    public final O_0035 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        try {
            return O_0002Impl(obj, i, i2, o_0013);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private O_0035 O_0002Impl(Object obj, int i, int i2, p_0004.O_0013 o_0013) throws Throwable {
        switch (this.f587O_0001) {
            case 0:
                return this.f588O_0002.O_0003(ImageDecoder.createSource((ByteBuffer) obj), i, i2, o_0013);
            default:
                return this.f588O_0002.O_0003(ImageDecoder.createSource(p_0032.O_0003.O_0002((InputStream) obj)), i, i2, o_0013);
        }
    }

    @Override // p_0004.O_0011
    public final boolean O_0001(Object obj, p_0004.O_0013 o_0013) {
        return this.f587O_0001 == 0 ? obj instanceof ByteBuffer : obj instanceof InputStream;
    }
}
