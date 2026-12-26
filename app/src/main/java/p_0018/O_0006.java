package p_0018;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements com.bumptech.glide.load.data.O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f480O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f481O_0002;

    public /* synthetic */ O_0006(Object obj, int i) {
        this.f480O_0001 = i;
        this.f481O_0002 = obj;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final Class O_0001() {
        switch (this.f480O_0001) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f481O_0002.getClass();
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0002() {
        int i = this.f480O_0001;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0006(com.bumptech.glide.O_0008 o_0008, com.bumptech.glide.load.data.O_0006 o_0006) {
        switch (this.f480O_0001) {
            case 0:
                try {
                    try { o_0006.O_0009(p_0032.O_0003.O_0001((File) this.f481O_0002)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                } catch (IOException e) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
                    }
                    o_0006.O_0003(e);
                    return;
                }
                break;
            default:
                o_0006.O_0009(this.f481O_0002);
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void cancel() {
        int i = this.f480O_0001;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final p_0004.O_0001 getDataSource() {
        switch (this.f480O_0001) {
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
