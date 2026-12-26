package p_0037;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.tv.CustomView.MarqueeTextView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f1102O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0002 f1103O_0002;

    public O_0003(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.f1102O_0001 = arrayList2;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1102O_0001;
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
        O_0001 o_0001 = (O_0001) viewHolder;
        int layoutPosition = o_0001.getLayoutPosition();
        MarqueeTextView marqueeTextView = o_0001.f1098O_0001;
        if (layoutPosition == 9) {
            marqueeTextView.setBackgroundResource(R.drawable.custom_colors_icon);
        } else {
            int color = Color.parseColor(((p_0033.O_0013) this.f1102O_0001.get(layoutPosition)).f969O_0001);
            Drawable background = marqueeTextView.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).setColor(color);
            }
        }
        o_0001.f1099O_0002.setVisibility(layoutPosition == ((Integer) Hawk.get("背景色系", Integer.valueOf(p_0023.O_0018.O_0004().f1446O_0009))).intValue() ? 0 : 8);
        int i2 = com.github.tvbox.osc.ui.dialog.O_0026.f3136O_0015;
        MarqueeTextView marqueeTextView2 = o_0001.f1100O_0003;
        if (i2 == 1 && ((com.github.tvbox.osc.ui.dialog.O_0042.f3278O_0041 == 0 || com.github.tvbox.osc.ui.dialog.O_0015.f3051O_0063 == 4) && layoutPosition == com.github.tvbox.osc.ui.dialog.O_0026.f3137O_0016)) {
            marqueeTextView2.setBackgroundResource(R.drawable.shape_menulist_item_hasfocus);
        } else {
            marqueeTextView2.setBackgroundResource(R.drawable.shape_theme_item_drawable);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0001(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_theme_colors, viewGroup, false));
    }

    public void setOnSelectListener(O_0002 o_0002) {
        this.f1103O_0002 = o_0002;
    }
}
