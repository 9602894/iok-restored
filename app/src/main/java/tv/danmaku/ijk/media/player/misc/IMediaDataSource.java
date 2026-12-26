package tv.danmaku.ijk.media.player.misc;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public interface IMediaDataSource {
    void close() throws IOException;

    long getSize();

    int readAt(long j, byte[] bArr, int i, int i2);
}
