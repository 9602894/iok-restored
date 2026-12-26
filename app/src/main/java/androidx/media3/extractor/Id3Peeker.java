package androidx.media3.extractor;

import androidx.annotation.Nullable;
import androidx.media3.common.Metadata;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import java.io.EOFException;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class Id3Peeker {
    private final ParsableByteArray scratch = new ParsableByteArray(10);

    @Nullable
    public Metadata peekId3Data(ExtractorInput extractorInput, @Nullable Id3Decoder.FramePredicate framePredicate) {
        Metadata metadataDecode = null;
        int i = 0;
        while (true) {
            try {
                try { extractorInput.peekFully(this.scratch.getData(), 0, 10); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                this.scratch.setPosition(0);
                if (this.scratch.readUnsignedInt24() != 4801587) {
                    break;
                }
                this.scratch.skipBytes(3);
                int synchSafeInt = this.scratch.readSynchSafeInt();
                int i2 = synchSafeInt + 10;
                if (metadataDecode == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.scratch.getData(), 0, bArr, 0, 10);
                    try { extractorInput.peekFully(bArr, 10, synchSafeInt); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                    metadataDecode = new Id3Decoder(framePredicate).decode(bArr, i2);
                } else {
                    try { extractorInput.advancePeekPosition(synchSafeInt); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                }
                i += i2;
            } catch (Exception unused) {
            }
        }
        extractorInput.resetPeekPosition();
        try { extractorInput.advancePeekPosition(i); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        return metadataDecode;
    }
}
