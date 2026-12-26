package p_0044;

import android.content.Context;
import android.graphics.PointF;
import androidx.recyclerview.widget.LinearSmoothScroller;
import com.github.tvbox.osc.ui.tv.CustomView.TopLinearLayoutManager;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 extends LinearSmoothScroller {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ TopLinearLayoutManager f1325O_0001;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0010(TopLinearLayoutManager topLinearLayoutManager, Context context) {
        super(context);
        this.f1325O_0001 = topLinearLayoutManager;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    public final PointF computeScrollVectorForPosition(int i) {
        return this.f1325O_0001.computeScrollVectorForPosition(i);
    }

    @Override // androidx.recyclerview.widget.LinearSmoothScroller
    public final int getVerticalSnapPreference() {
        return -1;
    }
}
