package p_0019;

import p_0004.O_0014;
import p_0004.O_0013;
import p_0004.O_0004;
import p_0020.O_0015;
import p_0020.O_0022;
import p_0020.O_0031;
import android.graphics.ColorSpace;
import android.graphics.ImageDecoder;
import android.os.Build;
import android.util.Log;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements ImageDecoder.OnHeaderDecodedListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0031 f566O_0001 = O_0031.O_0001();

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f567O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final int f568O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0004.O_0002 f569O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final O_0015 f570O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final boolean f571O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final O_0004 f572O_0008;

    public O_0003(int i, int i2, O_0013 o_0013) {
        this.f567O_0002 = i;
        this.f568O_0003 = i2;
        this.f569O_0006 = (p_0004.O_0002) o_0013.O_0003(O_0022.f604O_0009);
        this.f570O_0005 = (O_0015) o_0013.O_0003(O_0015.f600O_0008);
        O_0014 o_0014 = O_0022.f607O_0007;
        this.f571O_0009 = o_0013.O_0003(o_0014) != null && ((Boolean) o_0013.O_0003(o_0014)).booleanValue();
        this.f572O_0008 = (O_0004) o_0013.O_0003(O_0022.f605O_0008);
    }

    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        if (this.f566O_0001.O_0003(this.f567O_0002, this.f568O_0003, this.f571O_0009, false)) {
            imageDecoder.setAllocator(3);
        } else {
            imageDecoder.setAllocator(1);
        }
        if (this.f569O_0006 == p_0004.O_0002.PREFER_RGB_565) {
            imageDecoder.setMemorySizePolicy(0);
        }
        imageDecoder.setOnPartialImageListener(new O_0002(this));
        Size size = imageInfo.getSize();
        int width = this.f567O_0002;
        if (width == Integer.MIN_VALUE) {
            width = size.getWidth();
        }
        int height = this.f568O_0003;
        if (height == Integer.MIN_VALUE) {
            height = size.getHeight();
        }
        float fO_0002 = this.f570O_0005.O_0002(size.getWidth(), size.getHeight(), width, height);
        int iRound = Math.round(size.getWidth() * fO_0002);
        int iRound2 = Math.round(size.getHeight() * fO_0002);
        if (Log.isLoggable("ImageDecoder", 2)) {
            Log.v("ImageDecoder", "Resizing from [" + size.getWidth() + "x" + size.getHeight() + "] to [" + iRound + "x" + iRound2 + "] scaleFactor: " + fO_0002);
        }
        imageDecoder.setTargetSize(iRound, iRound2);
        O_0004 o_0004 = this.f572O_0008;
        if (o_0004 != null) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                imageDecoder.setTargetColorSpace(ColorSpace.get((o_0004 == O_0004.DISPLAY_P3 && imageInfo.getColorSpace() != null && imageInfo.getColorSpace().isWideGamut()) ? ColorSpace.Named.DISPLAY_P3 : ColorSpace.Named.SRGB));
            } else if (i >= 26) {
                imageDecoder.setTargetColorSpace(ColorSpace.get(ColorSpace.Named.SRGB));
            }
        }
    }
}
