package androidx.media3.extractor.ts;

import p_0023.O_0004;
import androidx.media3.common.C;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class Ac3Extractor implements Extractor {
    private static final int AC3_SYNC_WORD = 2935;
    public static final ExtractorsFactory FACTORY = new O_0004(29);
    private static final int MAX_SNIFF_BYTES = 8192;
    private static final int MAX_SYNC_FRAME_SIZE = 2786;
    private final Ac3Reader reader = new Ac3Reader(MimeTypes.AUDIO_AC3);
    private final ParsableByteArray sampleData = new ParsableByteArray(MAX_SYNC_FRAME_SIZE);
    private boolean startedPacket;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] lambda$static$0() {
        return new Extractor[]{new Ac3Extractor()};
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ List getSniffFailureDetails() {
        return androidx.media3.extractor.O_0002.O_0001(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public final /* synthetic */ Extractor getUnderlyingImplementation() {
        return androidx.media3.extractor.O_0002.O_0002(this);
    }

    @Override // androidx.media3.extractor.Extractor
    public void init(ExtractorOutput extractorOutput) {
        this.reader.createTracks(extractorOutput, new TsPayloadReader.TrackIdGenerator(0, 1));
        extractorOutput.endTracks();
        extractorOutput.seekMap(new SeekMap.Unseekable(C.TIME_UNSET));
    }

    @Override // androidx.media3.extractor.Extractor
    public int read(ExtractorInput extractorInput, PositionHolder positionHolder) {
        int i = 0;
        try { i = extractorInput.read(this.sampleData.getData(), 0, MAX_SYNC_FRAME_SIZE); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        if (i == -1) {
            return -1;
        }
        this.sampleData.setPosition(0);
        this.sampleData.setLimit(i);
        if (!this.startedPacket) {
            this.reader.packetStarted(0L, 4);
            this.startedPacket = true;
        }
        this.reader.consume(this.sampleData);
        return 0;
    }

    @Override // androidx.media3.extractor.Extractor
    public void release() {
    }

    @Override // androidx.media3.extractor.Extractor
    public void seek(long j, long j2) {
        this.startedPacket = false;
        this.reader.seek();
    }

    @Override // androidx.media3.extractor.Extractor
    public boolean sniff(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(10);
        int i = 0;
        while (true) {
            try { extractorInput.peekFully(parsableByteArray.getData(), 0, 10); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            parsableByteArray.setPosition(0);
            if (parsableByteArray.readUnsignedInt24() != 4801587) {
                break;
            }
            parsableByteArray.skipBytes(3);
            int synchSafeInt = parsableByteArray.readSynchSafeInt();
            i += synchSafeInt + 10;
            try { extractorInput.advancePeekPosition(synchSafeInt); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        extractorInput.resetPeekPosition();
        try { extractorInput.advancePeekPosition(i); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        int i2 = i;
        while (true) {
            int i3 = 0;
            while (true) {
                try { extractorInput.peekFully(parsableByteArray.getData(), 0, 6); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                parsableByteArray.setPosition(0);
                if (parsableByteArray.readUnsignedShort() != AC3_SYNC_WORD) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int ac3SyncframeSize = Ac3Util.parseAc3SyncframeSize(parsableByteArray.getData());
                if (ac3SyncframeSize == -1) {
                    return false;
                }
                try { extractorInput.advancePeekPosition(ac3SyncframeSize - 6); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            }
            extractorInput.resetPeekPosition();
            i2++;
            if (i2 - i >= 8192) {
                return false;
            }
            try { extractorInput.advancePeekPosition(i2); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }
}
