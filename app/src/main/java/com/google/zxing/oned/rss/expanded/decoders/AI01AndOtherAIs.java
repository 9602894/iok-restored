package com.google.zxing.oned.rss.expanded.decoders;

import p_0008.O_0001;
import com.google.zxing.common.BitArray;

/* JADX INFO: loaded from: classes2.dex */
final class AI01AndOtherAIs extends AI01decoder {
    private static final int HEADER_SIZE = 4;

    public AI01AndOtherAIs(BitArray bitArray) {
        super(bitArray);
    }

    @Override // com.google.zxing.oned.rss.expanded.decoders.AbstractExpandedDecoder
    public String parseInformation() {
        StringBuilder sbO_0020 = O_0001.O_0020("(01)");
        int length = sbO_0020.length();
        sbO_0020.append(getGeneralDecoder().extractNumericValueFromBitArray(4, 4));
        encodeCompressedGtinWithoutAI(sbO_0020, 8, length);
        try { return getGeneralDecoder().decodeAllCodes(sbO_0020, 48); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }
}
