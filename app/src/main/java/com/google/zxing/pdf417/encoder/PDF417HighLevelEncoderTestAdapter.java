package com.google.zxing.pdf417.encoder;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public final class PDF417HighLevelEncoderTestAdapter {
    private PDF417HighLevelEncoderTestAdapter() {
    }

    public static String encodeHighLevel(String str, Compaction compaction, Charset charset, boolean z) {
        try { return PDF417HighLevelEncoder.encodeHighLevel(str, compaction, charset, z); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }
}
