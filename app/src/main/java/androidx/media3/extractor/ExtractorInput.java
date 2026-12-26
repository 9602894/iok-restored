package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public interface ExtractorInput extends DataReader {
    void advancePeekPosition(int i) throws InterruptedIOException;

    boolean advancePeekPosition(int i, boolean z) throws InterruptedIOException;

    long getLength();

    long getPeekPosition();

    long getPosition();

    int peek(byte[] bArr, int i, int i2) throws InterruptedIOException;

    void peekFully(byte[] bArr, int i, int i2);

    boolean peekFully(byte[] bArr, int i, int i2, boolean z);

    @Override // androidx.media3.common.DataReader
    int read(byte[] bArr, int i, int i2) throws InterruptedIOException;

    void readFully(byte[] bArr, int i, int i2) throws InterruptedIOException;

    boolean readFully(byte[] bArr, int i, int i2, boolean z) throws InterruptedIOException;

    void resetPeekPosition();

    <E extends Throwable> void setRetryPosition(long j, E e);

    int skip(int i) throws InterruptedIOException;

    void skipFully(int i) throws InterruptedIOException;

    boolean skipFully(int i, boolean z) throws InterruptedIOException;
}
