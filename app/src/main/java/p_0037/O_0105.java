package p_0037;

import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.MarqueeTextView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0105 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f1296O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0074 f1297O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final LivePlayActivity f1298O_0003;

    public O_0105(LivePlayActivity livePlayActivity, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.f1296O_0001 = arrayList2;
        this.f1298O_0003 = livePlayActivity;
        setHasStableIds(true);
        arrayList2.clear();
        arrayList2.addAll(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1296O_0001;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        O_0046 o_0046 = (O_0046) viewHolder;
        int layoutPosition = o_0046.getLayoutPosition();
        TypedArray typedArrayObtainStyledAttributes = this.f1298O_0003.obtainStyledAttributes(((p_0033.O_0013) this.f1296O_0001.get(layoutPosition)).f970O_0002, new int[]{R.attr.color_theme});
        int color = typedArrayObtainStyledAttributes.getColor(0, -16777216);
        typedArrayObtainStyledAttributes.recycle();
        Drawable background = o_0046.f1292O_0001.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(color);
        }
        o_0046.f1294O_0003.setVisibility(layoutPosition != ((Integer) Hawk.get("主题切换", Integer.valueOf(p_0023.O_0018.O_0004().f1445O_0005))).intValue() ? 8 : 0);
        int i2 = com.github.tvbox.osc.ui.dialog.O_0026.f3136O_0015;
        MarqueeTextView marqueeTextView = o_0046.f1293O_0002;
        if (i2 == 0 && ((com.github.tvbox.osc.ui.dialog.O_0042.f3278O_0041 == 0 || com.github.tvbox.osc.ui.dialog.O_0015.f3051O_0063 == 4) && layoutPosition == com.github.tvbox.osc.ui.dialog.O_0026.f3138O_0017)) {
            marqueeTextView.setBackgroundResource(R.drawable.shape_menulist_item_hasfocus);
        } else {
            marqueeTextView.setBackgroundResource(R.drawable.shape_theme_item_drawable);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0046(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_theme_colors, viewGroup, false));
    }

    public void setOnSelectListener(O_0074 o_0074) {
        this.f1297O_0002 = o_0074;
    }
}
