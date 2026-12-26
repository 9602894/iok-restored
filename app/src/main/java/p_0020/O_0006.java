package p_0020;

import p_0015.O_0035;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements O_0035, p_0015.O_0055 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f582O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f583O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f584O_0003;

    public O_0006(p_0016.O_0002 o_0002, Bitmap bitmap) {
        p_0032.O_0010.O_0003(bitmap, "Bitmap must not be null");
        this.f583O_0002 = bitmap;
        p_0032.O_0010.O_0003(o_0002, "BitmapPool must not be null");
        this.f584O_0003 = o_0002;
    }

    public static O_0006 O_0002(p_0016.O_0002 o_0002, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new O_0006(o_0002, bitmap);
    }

    @Override // p_0015.O_0035
    public final Class O_0001() {
        switch (this.f582O_0001) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // p_0015.O_0035
    public final Object get() {
        switch (this.f582O_0001) {
            case 0:
                return (Bitmap) this.f583O_0002;
            default:
                return new BitmapDrawable((Resources) this.f583O_0002, (Bitmap) ((O_0035) this.f584O_0003).get());
        }
    }

    @Override // p_0015.O_0035
    public final int getSize() {
        switch (this.f582O_0001) {
            case 0:
                return p_0032.O_0016.O_0003((Bitmap) this.f583O_0002);
            default:
                return ((O_0035) this.f584O_0003).getSize();
        }
    }

    @Override // p_0015.O_0055
    public final void initialize() {
        switch (this.f582O_0001) {
            case 0:
                ((Bitmap) this.f583O_0002).prepareToDraw();
                break;
            default:
                O_0035 o_0035 = (O_0035) this.f584O_0003;
                if (o_0035 instanceof p_0015.O_0055) {
                    ((p_0015.O_0055) o_0035).initialize();
                }
                break;
        }
    }

    @Override // p_0015.O_0035
    public final void recycle() {
        switch (this.f582O_0001) {
            case 0:
                ((p_0016.O_0002) this.f584O_0003).O_0006((Bitmap) this.f583O_0002);
                break;
            default:
                ((O_0035) this.f584O_0003).recycle();
                break;
        }
    }

    public O_0006(Resources resources, O_0035 o_0035) {
        p_0032.O_0010.O_0003(resources, "Argument must not be null");
        this.f583O_0002 = resources;
        p_0032.O_0010.O_0003(o_0035, "Argument must not be null");
        this.f584O_0003 = o_0035;
    }
}
