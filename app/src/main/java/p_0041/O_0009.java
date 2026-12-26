package p_0041;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bumptech.glide.R$id;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0009 implements O_0010 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final int f794O_0003 = R$id.glide_custom_view_target_tag;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0005 f795O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ImageView f796O_0002;

    public O_0009(ImageView imageView) {
        p_0032.O_0010.O_0003(imageView, "Argument must not be null");
        this.f796O_0002 = imageView;
        this.f795O_0001 = new O_0005(imageView);
    }

    @Override // p_0041.O_0010
    public final void O_0001(p_0038.O_0003 o_0003) {
        this.f796O_0002.setTag(f794O_0003, o_0003);
    }

    @Override // p_0041.O_0010
    public final void O_0002(p_0038.O_0010 o_0010) {
        this.f795O_0001.f792O_0002.remove(o_0010);
    }

    @Override // p_0041.O_0010
    public final void O_0006(p_0038.O_0010 o_0010) throws Throwable {
        O_0005 o_0005 = this.f795O_0001;
        ImageView imageView = o_0005.f791O_0001;
        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iO_0001 = o_0005.O_0001(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        ImageView imageView2 = o_0005.f791O_0001;
        int paddingBottom = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iO_00012 = o_0005.O_0001(imageView2.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iO_0001 > 0 || iO_0001 == Integer.MIN_VALUE) && (iO_00012 > 0 || iO_00012 == Integer.MIN_VALUE)) {
            o_0010.O_0004(iO_0001, iO_00012);
            return;
        }
        ArrayList arrayList = o_0005.f792O_0002;
        if (!arrayList.contains(o_0010)) {
            arrayList.add(o_0010);
        }
        if (o_0005.f793O_0003 == null) {
            ViewTreeObserver viewTreeObserver = imageView2.getViewTreeObserver();
            O_0006 o_0006 = new O_0006(o_0005);
            o_0005.f793O_0003 = o_0006;
            viewTreeObserver.addOnPreDrawListener(o_0006);
        }
    }

    @Override // p_0041.O_0010
    public final p_0038.O_0003 O_0008() {
        Object tag = this.f796O_0002.getTag(f794O_0003);
        if (tag == null) {
            return null;
        }
        if (tag instanceof p_0038.O_0003) {
            return (p_0038.O_0003) tag;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // p_0041.O_0010
    public final void O_0010(Drawable drawable) {
        O_0005 o_0005 = this.f795O_0001;
        ViewTreeObserver viewTreeObserver = o_0005.f791O_0001.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(o_0005.f793O_0003);
        }
        o_0005.f793O_0003 = null;
        o_0005.f792O_0002.clear();
    }

    public final String toString() {
        return "Target for: " + this.f796O_0002;
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onDestroy() {
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStart() {
    }

    @Override // com.bumptech.glide.manager.O_0007
    public final void onStop() {
    }

    @Override // p_0041.O_0010
    public final void O_0009(Drawable drawable) {
    }
}
