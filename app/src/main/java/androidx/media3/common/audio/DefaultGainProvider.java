package androidx.media3.common.audio;

import p_0023.O_0004;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Pair;
import androidx.annotation.IntRange;
import androidx.media3.common.C;
import androidx.media3.common.O_0005;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.google.common.collect.O_0209;
import com.google.common.collect.O_0036;
import com.google.common.collect.O_0169;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public final class DefaultGainProvider implements GainProcessor.GainProvider {
    private static final float GAIN_UNSET = -3.4028235E38f;
    private final float defaultGain;
    private final O_0169 gainMap;
    public static final FadeProvider FADE_IN_LINEAR = new O_0004(10);
    public static final FadeProvider FADE_OUT_LINEAR = new O_0004(11);
    public static final FadeProvider FADE_IN_EQUAL_POWER = new O_0004(12);
    public static final FadeProvider FADE_OUT_EQUAL_POWER = new O_0004(13);

    public static final class Builder {
        private final float defaultGain;
        private final O_0169 gainMap;

        public Builder(float f) {
            O_0169 o_0169 = new O_0169();
            this.gainMap = o_0169;
            this.defaultGain = f;
            o_0169.O_0003(O_0036.all(), new O_0005(14));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$addFadeAt$1(long j, FadeProvider fadeProvider, long j2, Pair pair) {
            int iIntValue = ((Integer) pair.second).intValue();
            return Float.valueOf(fadeProvider.getGainFactorAt(((Long) pair.first).longValue() - Util.durationUsToSampleCount(j, iIntValue), Util.durationUsToSampleCount(j2, iIntValue)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Float lambda$new$0(Pair pair) {
            return Float.valueOf(-3.4028235E38f);
        }

        @CanIgnoreReturnValue
        public Builder addFadeAt(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) final long j, @IntRange(from = 1) final long j2, final FadeProvider fadeProvider) {
            Assertions.checkArgument(j >= 0);
            Assertions.checkArgument(j2 > 1);
            this.gainMap.O_0003(O_0036.closedOpen(Long.valueOf(j), Long.valueOf(j + j2)), new com.google.common.base.O_0004() { // from class: androidx.media3.common.audio.O_0003
                @Override // com.google.common.base.O_0004
                public final Object apply(Object obj) {
                    return DefaultGainProvider.Builder.lambda$addFadeAt$1(j, fadeProvider, j2, (Pair) obj);
                }
            });
            return this;
        }

        public DefaultGainProvider build() {
            return new DefaultGainProvider(this.gainMap, this.defaultGain);
        }
    }

    public interface FadeProvider {
        float getGainFactorAt(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j, @IntRange(from = 1) long j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$0(long j, long j2) {
        return j / j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$1(long j, long j2) {
        return (j2 - j) / j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$2(long j, long j2) {
        return (float) Math.sin((j * 1.5707963267948966d) / j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ float lambda$static$3(long j, long j2) {
        return (float) Math.cos((j * 1.5707963267948966d) / j2);
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public float getGainFactorAtSamplePosition(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j, @IntRange(from = 1) int i) {
        Assertions.checkState(i > 0);
        Assertions.checkArgument(j >= 0);
        Map.Entry entryO_0002 = this.gainMap.O_0002(Long.valueOf(Util.sampleCountToDurationUs(j, i)));
        float fFloatValue = ((Float) ((com.google.common.base.O_0004) Assertions.checkNotNull((com.google.common.base.O_0004) (entryO_0002 == null ? null : entryO_0002.getValue()))).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        return fFloatValue == -3.4028235E38f ? this.defaultGain : fFloatValue;
    }

    @Override // androidx.media3.common.audio.GainProcessor.GainProvider
    public long isUnityUntil(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) long j, @IntRange(from = 1) int i) {
        Assertions.checkState(i > 0);
        Assertions.checkArgument(j >= 0);
        Map.Entry entry = (Map.Entry) Assertions.checkNotNull(this.gainMap.O_0002(Long.valueOf(Util.sampleCountToDurationUs(j, i))));
        float fFloatValue = ((Float) ((com.google.common.base.O_0004) entry.getValue()).apply(Pair.create(Long.valueOf(j), Integer.valueOf(i)))).floatValue();
        if (fFloatValue == 1.0f) {
            return j + 1;
        }
        if (this.defaultGain != 1.0f || fFloatValue != -3.4028235E38f) {
            return C.TIME_UNSET;
        }
        if (((O_0036) entry.getKey()).hasUpperBound()) {
            return Util.durationUsToSampleCount(((Long) ((O_0036) entry.getKey()).upperEndpoint()).longValue(), i);
        }
        return Long.MIN_VALUE;
    }

    private DefaultGainProvider(O_0169 o_0169, float f) {
        O_0169 o_01692 = new O_0169();
        this.gainMap = o_01692;
        for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (((O_0209) o_0169.O_0001()).entrySet())) {
            o_01692.O_0003((O_0036) entry.getKey(), entry.getValue());
        }
        this.defaultGain = f;
    }
}
