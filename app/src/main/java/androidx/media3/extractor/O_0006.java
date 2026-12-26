package androidx.media3.extractor;

import androidx.media3.common.DataReader;
import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0006 {
    public static int O_0002(TrackOutput trackOutput, DataReader dataReader, int i, boolean z) {
        try { return trackOutput.sampleData(dataReader, i, z, 0); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    public static void O_0003(TrackOutput trackOutput, ParsableByteArray parsableByteArray, int i) {
        trackOutput.sampleData(parsableByteArray, i, 0);
    }

    public static void O_0001(TrackOutput trackOutput, long j) {
    }
}
