package p_0020;

import p_0015.O_0035;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class O_0030 implements O_0035 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f636O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f637O_0002;

    public /* synthetic */ O_0030(Object obj, int i) {
        this.f636O_0001 = i;
        this.f637O_0002 = obj;
    }

    @Override // p_0015.O_0035
    public final Class O_0001() {
        switch (this.f636O_0001) {
            case 0:
                return Bitmap.class;
            case 1:
                return byte[].class;
            case 2:
                return Drawable.class;
            default:
                return ((File) this.f637O_0002).getClass();
        }
    }

    @Override // p_0015.O_0035
    public final Object get() {
        switch (this.f636O_0001) {
            case 0:
                return (Bitmap) this.f637O_0002;
            case 1:
                return (byte[]) this.f637O_0002;
            case 2:
                return (AnimatedImageDrawable) this.f637O_0002;
            default:
                return (File) this.f637O_0002;
        }
    }

    @Override // p_0015.O_0035
    public final int getSize() {
        switch (this.f636O_0001) {
            case 0:
                return p_0032.O_0016.O_0003((Bitmap) this.f637O_0002);
            case 1:
                return ((byte[]) this.f637O_0002).length;
            case 2:
                return p_0032.O_0016.O_0006(Bitmap.Config.ARGB_8888) * ((AnimatedImageDrawable) this.f637O_0002).getIntrinsicHeight() * ((AnimatedImageDrawable) this.f637O_0002).getIntrinsicWidth() * 2;
            default:
                return 1;
        }
    }

    @Override // p_0015.O_0035
    public final void recycle() {
        switch (this.f636O_0001) {
            case 2:
                ((AnimatedImageDrawable) this.f637O_0002).stop();
                ((AnimatedImageDrawable) this.f637O_0002).clearAnimationCallbacks();
                break;
        }
    }

    public O_0030(byte[] bArr) {
        this.f636O_0001 = 1;
        p_0032.O_0010.O_0003(bArr, "Argument must not be null");
        this.f637O_0002 = bArr;
    }

    public O_0030(File file) {
        this.f636O_0001 = 3;
        p_0032.O_0010.O_0003(file, "Argument must not be null");
        this.f637O_0002 = file;
    }

    private final void O_0002() {
    }

    private final void O_0003() {
    }

    private final void O_0006() {
    }
}
