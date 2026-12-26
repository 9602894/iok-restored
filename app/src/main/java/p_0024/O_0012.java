package p_0024;

import androidx.media3.common.C;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0012 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final byte[] f1729O_0001 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final int[] f1730O_0002 = {268435456, 16777216, 1048576, 65536, 4096, 256, 16, 1};

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final long[] f1731O_0003 = {1000000000000000000L, 100000000000000000L, 10000000000000000L, 1000000000000000L, 100000000000000L, 10000000000000L, MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US, 100000000000L, 10000000000L, C.NANOS_PER_SECOND, 100000000, 10000000, 1000000, SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US, Renderer.DEFAULT_DURATION_TO_PROGRESS_US, 1000, 100, 10, 1};

    public static void O_0001(O_0008 o_0008, long j) {
        if (j < 0) {
            O_0001 o_0001 = (O_0001) o_0008;
            o_0001.O_0028((byte) 45);
            if (j == Long.MIN_VALUE) {
                o_0001.O_0028((byte) 57);
                j = 223372036854775808L;
            } else {
                j = -j;
            }
        }
        byte[] bArr = f1729O_0001;
        if (j < 10) {
            ((O_0001) o_0008).O_0028(bArr[(int) j]);
            return;
        }
        boolean z = false;
        for (int i = 0; i < 19; i++) {
            long[] jArr = f1731O_0003;
            long j2 = jArr[i];
            if (j >= j2) {
                long j3 = j / j2;
                ((O_0001) o_0008).O_0028(bArr[(int) j3]);
                j -= j3 * jArr[i];
                z = true;
            } else if (z) {
                ((O_0001) o_0008).O_0028((byte) 48);
            }
        }
    }

    public static void O_0002(int i, O_0008 o_0008) {
        if (i < 0) {
            O_0001 o_0001 = (O_0001) o_0008;
            o_0001.O_0028((byte) 45);
            if (i == Integer.MIN_VALUE) {
                o_0001.O_0028((byte) 56);
                o_0001.O_0028((byte) 48);
                o_0001.O_0028((byte) 48);
                o_0001.O_0028((byte) 48);
                o_0001.O_0028((byte) 48);
                o_0001.O_0028((byte) 48);
                o_0001.O_0028((byte) 48);
                o_0001.O_0028((byte) 48);
                return;
            }
            i = -i;
        }
        byte[] bArr = f1729O_0001;
        if (i < 16) {
            ((O_0001) o_0008).O_0028(bArr[i]);
            return;
        }
        boolean z = false;
        for (int i2 = 0; i2 < 8; i2++) {
            int[] iArr = f1730O_0002;
            int i3 = iArr[i2];
            if (i >= i3) {
                int i4 = i / i3;
                ((O_0001) o_0008).O_0028(bArr[i4]);
                i -= i4 * iArr[i2];
                z = true;
            } else if (z) {
                ((O_0001) o_0008).O_0028((byte) 48);
            }
        }
    }

    public static String O_0003(O_0008 o_0008) {
        if (o_0008 instanceof O_0010) {
            return o_0008.toString();
        }
        Charset charset = org.eclipse.jetty.util.O_0022.f4492O_0002;
        O_0001 o_0001 = (O_0001) o_0008;
        o_0001.getClass();
        try {
            byte[] bArrO_0010 = o_0001.O_0010();
            return bArrO_0010 != null ? new String(bArrO_0010, o_0001.f1710O_0003, o_0001.O_0020(), charset) : new String(o_0001.O_0017(), 0, o_0001.O_0020(), charset);
        } catch (Exception e) {
            ((p_0034.O_0005) O_0001.f1707O_0014).O_0016(e);
            return new String(o_0001.O_0017(), 0, o_0001.O_0020());
        }
    }

    public static int O_0006(O_0008 o_0008) {
        boolean z = false;
        int i = 0;
        boolean z2 = false;
        for (int i2 = ((O_0001) o_0008).f1710O_0003; i2 < ((O_0001) o_0008).f1711O_0006; i2++) {
            byte bO_0008 = o_0008.O_0008(i2);
            if (bO_0008 > 32) {
                if (bO_0008 >= 48 && bO_0008 <= 57) {
                    i = (bO_0008 - 48) + (i * 10);
                    z = true;
                } else {
                    if (bO_0008 != 45 || z) {
                        break;
                    }
                    z2 = true;
                }
            } else {
                if (z) {
                    break;
                }
            }
        }
        if (z) {
            return z2 ? -i : i;
        }
        throw new NumberFormatException(o_0008.toString());
    }

    public static long O_0005(O_0008 o_0008) {
        long j = 0;
        boolean z = false;
        boolean z2 = false;
        for (int i = ((O_0001) o_0008).f1710O_0003; i < ((O_0001) o_0008).f1711O_0006; i++) {
            byte bO_0008 = o_0008.O_0008(i);
            if (bO_0008 > 32) {
                if (bO_0008 >= 48 && bO_0008 <= 57) {
                    j = (j * 10) + ((long) (bO_0008 - 48));
                    z = true;
                } else {
                    if (bO_0008 != 45 || z) {
                        break;
                    }
                    z2 = true;
                }
            } else {
                if (z) {
                    break;
                }
            }
        }
        if (z) {
            return z2 ? -j : j;
        }
        throw new NumberFormatException(o_0008.toString());
    }
}
