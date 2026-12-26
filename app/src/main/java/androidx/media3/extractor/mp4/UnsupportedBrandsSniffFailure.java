package androidx.media3.extractor.mp4;

import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.extractor.SniffFailure;
import com.google.common.primitives.O_0006;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class UnsupportedBrandsSniffFailure implements SniffFailure {
    public final O_0006 compatibleBrands;
    public final int majorBrand;

    public UnsupportedBrandsSniffFailure(int i, @Nullable int[] iArr) {
        this.majorBrand = i;
        this.compatibleBrands = iArr != null ? O_0006.copyOf(iArr) : O_0006.of();
    }
}
