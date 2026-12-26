package p_0041;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bumptech.glide.R$id;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 extends O_0001 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final int f780O_0005 = R$id.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ImageView f781O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0007 f782O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Animatable f783O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ int f784O_0006;

    public O_0002(ImageView imageView, int i) {
        this.f784O_0006 = i;
        p_0032.O_0010.O_0003(imageView, "Argument must not be null");
        this.f781O_0001 = imageView;
        this.f782O_0002 = new O_0007(imageView);
    }

    @Override // p_0041.O_0010
    public final void O_0001(p_0038.O_0003 o_0003) {
        this.f781O_0001.setTag(f780O_0005, o_0003);
    }

    @Override // p_0041.O_0010
    public final void O_0002(p_0038.O_0010 o_0010) {
        this.f782O_0002.f799O_0002.remove(o_0010);
    }

    @Override // p_0041.O_0010
    public final void O_0003(Object obj) {
        O_0007(obj);
        if (!(obj instanceof Animatable)) {
            this.f783O_0003 = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f783O_0003 = animatable;
        animatable.start();
    }

    @Override // p_0041.O_0010
    public final void O_0006(p_0038.O_0010 o_0010) throws Throwable {
        O_0007 o_0007 = this.f782O_0002;
        ImageView imageView = o_0007.f798O_0001;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iO_0001 = o_0007.O_0001(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        ImageView imageView2 = o_0007.f798O_0001;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iO_00012 = o_0007.O_0001(imageView2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iO_0001 > 0 || iO_0001 == Integer.MIN_VALUE) && (iO_00012 > 0 || iO_00012 == Integer.MIN_VALUE)) {
            o_0010.O_0004(iO_0001, iO_00012);
            return;
        }
        ArrayList arrayList = o_0007.f799O_0002;
        if (!arrayList.contains(o_0010)) {
            arrayList.add(o_0010);
        }
        if (o_0007.f800O_0003 == null) {
            ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
            O_0006 o_0006 = new O_0006(o_0007);
            o_0007.f800O_0003 = o_0006;
            viewTreeObserver.addOnPreDrawListener(o_0006);
        }
    }

    @Override // p_0041.O_0010
    public final void O_0005(Drawable drawable) {
        O_0007(null);
        this.f783O_0003 = null;
        this.f781O_0001.setImageDrawable(drawable);
    }

    @Override // p_0041.O_0010
    public final void O_0009(Drawable drawable) {
        O_0007(null);
        this.f783O_0003 = null;
        this.f781O_0001.setImageDrawable(drawable);
    }

    @Override // p_0041.O_0010
    public final p_0038.O_0003 O_0008() {
        Object tag = this.f781O_0001.getTag(f780O_0005);
        if (tag == null) {
            return null;
        }
        if (tag instanceof p_0038.O_0003) {
            return (p_0038.O_0003) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // p_0041.O_0010
    public final void O_0010(Drawable drawable) {
        O_0007 o_0007 = this.f782O_0002;
        ViewTreeObserver viewTreeObserver = o_0007.f798O_0001.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(o_0007.f800O_0003);
        }
        o_0007.f800O_0003 = null;
        o_0007.f799O_0002.clear();
        Animatable animatable = this.f783O_0003;
        if (animatable != null) {
            animatable.stop();
        }
        O_0007(null);
        this.f783O_0003 = null;
        this.f781O_0001.setImageDrawable(drawable);
    }

    public final void O_0007(Object obj) {
        switch (this.f784O_0006) {
            case 0:
                this.f781O_0001.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f781O_0001.setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStart() {
        Animatable animatable = this.f783O_0003;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStop() {
        Animatable animatable = this.f783O_0003;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final String toString() {
        return "Target for: " + this.f781O_0001;
    }
}
