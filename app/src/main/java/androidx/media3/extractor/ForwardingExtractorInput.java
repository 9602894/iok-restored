package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class ForwardingExtractorInput implements ExtractorInput {
    private final ExtractorInput input;

    public ForwardingExtractorInput(ExtractorInput extractorInput) {
        this.input = extractorInput;
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean advancePeekPosition(int i, boolean z) {
        try { return this.input.advancePeekPosition(i, z); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getLength() {
        return this.input.getLength();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPeekPosition() {
        return this.input.getPeekPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public long getPosition() {
        return this.input.getPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int peek(byte[] bArr, int i, int i2) {
        try { return this.input.peek(bArr, i, i2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean peekFully(byte[] bArr, int i, int i2, boolean z) {
        try { return this.input.peekFully(bArr, i, i2, z); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput, androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) {
        try { return this.input.read(bArr, i, i2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean readFully(byte[] bArr, int i, int i2, boolean z) {
        try { return this.input.readFully(bArr, i, i2, z); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void resetPeekPosition() {
        this.input.resetPeekPosition();
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public <E extends Throwable> void setRetryPosition(long j, E e) {
        try { this.input.setRetryPosition(j, e); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public int skip(int i) {
        try { return this.input.skip(i); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public boolean skipFully(int i, boolean z) {
        try { return this.input.skipFully(i, z); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void advancePeekPosition(int i) {
        try { this.input.advancePeekPosition(i); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void peekFully(byte[] bArr, int i, int i2) {
        try { this.input.peekFully(bArr, i, i2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void readFully(byte[] bArr, int i, int i2) {
        try { this.input.readFully(bArr, i, i2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // androidx.media3.extractor.ExtractorInput
    public void skipFully(int i) {
        try { this.input.skipFully(i); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }
}
