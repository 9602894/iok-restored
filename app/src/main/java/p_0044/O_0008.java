package p_0044;

import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.base.App;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 extends RecyclerView.ItemDecoration {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f1323O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f1324O_0002 = 1;

    public O_0008(int i) {
        this.f1323O_0001 = (int) TypedValue.applyDimension(1, i, App.f2953O_0001.getResources().getDisplayMetrics());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        int i = this.f1324O_0002;
        int i2 = this.f1323O_0001;
        if (childAdapterPosition >= 0 && i == -1) {
            rect.left = childAdapterPosition == 0 ? 0 : i2 / 2;
            rect.right = childAdapterPosition != recyclerView.getAdapter().getItemCount() + (-1) ? i2 / 2 : 0;
            return;
        }
        if (childAdapterPosition < 0 || i <= 0) {
            rect.left = 0;
            rect.right = 0;
            rect.top = 0;
            rect.bottom = 0;
            return;
        }
        int i3 = childAdapterPosition % i;
        rect.left = (i3 * i2) / i;
        rect.right = i2 - (((i3 + 1) * i2) / i);
        if (childAdapterPosition >= i) {
            rect.top = i2;
        }
    }
}
