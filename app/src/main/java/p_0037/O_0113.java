package p_0037;

import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.bean.ShortcutsMenuItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0113 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final ArrayList f1290O_0002 = new ArrayList();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0126 f1291O_0001;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = f1290O_0002;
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
        ShortcutsMenuItem shortcutsMenuItem;
        O_0117 o_0117 = (O_0117) viewHolder;
        String str = (String) f1290O_0002.get(o_0117.getLayoutPosition());
        boolean zEquals = ShortcutsMenuItem.MENU.equals(str);
        ImageView imageView = o_0117.f1288O_0001;
        if (zEquals) {
            imageView.setImageResource(R.drawable.menu_addmenu_icon);
        } else if (ShortcutsMenuItem.mapItems.containsKey(str) && (shortcutsMenuItem = ShortcutsMenuItem.mapItems.get(str)) != null) {
            imageView.setImageResource(shortcutsMenuItem.getIconResId());
        }
        if (com.github.tvbox.osc.ui.dialog.O_0015.f3051O_0063 != 4) {
            o_0117.itemView.setBackground(LivePlayActivity.f2965O_0126);
        } else if (i == com.github.tvbox.osc.ui.dialog.O_0015.f3055O_0060) {
            o_0117.itemView.setBackground(LivePlayActivity.f2964O_0117);
        } else {
            o_0117.itemView.setBackground(LivePlayActivity.f2965O_0126);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0117(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_shortcuts_menu, viewGroup, false));
    }

    public void setOnItemClickListener(O_0126 o_0126) {
        this.f1291O_0001 = o_0126;
    }
}
