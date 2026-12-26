package p_0020;

import android.media.MediaDataSource;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0055 extends MediaDataSource {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ ByteBuffer f639O_0001;

    public O_0055(ByteBuffer byteBuffer) {
        this.f639O_0001 = byteBuffer;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return this.f639O_0001.limit();
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        if (j >= this.f639O_0001.limit()) {
            return -1;
        }
        this.f639O_0001.position((int) j);
        int iMin = Math.min(i2, this.f639O_0001.remaining());
        this.f639O_0001.get(bArr, i, iMin);
        return iMin;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
