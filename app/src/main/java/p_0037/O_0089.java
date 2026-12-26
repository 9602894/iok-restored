package p_0037;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.bean.ShortcutsMenuItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0089 extends RecyclerView.Adapter implements View.OnClickListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f1261O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ArrayList f1262O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0056 f1263O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1264O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f1265O_0005;

    public O_0089(LivePlayActivity livePlayActivity, List list) {
        ArrayList arrayList = new ArrayList();
        this.f1262O_0002 = arrayList;
        this.f1264O_0006 = -1;
        this.f1265O_0005 = -1;
        this.f1261O_0001 = livePlayActivity;
        arrayList.clear();
        arrayList.addAll(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1262O_0002;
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
        O_0023 o_0023 = (O_0023) viewHolder;
        o_0023.itemView.setTag(Integer.valueOf(i));
        ArrayList arrayList = this.f1262O_0002;
        String function = ((ShortcutsMenuItem) arrayList.get(i)).getFunction();
        int iconResId = ((ShortcutsMenuItem) arrayList.get(i)).getIconResId();
        boolean zIsSelected = ((ShortcutsMenuItem) arrayList.get(i)).isSelected();
        o_0023.f1258O_0001.setText(function);
        o_0023.f1259O_0002.setImageResource(iconResId);
        ImageView imageView = o_0023.f1260O_0003;
        imageView.setImageResource(R.drawable.shape_subscript_drawable);
        imageView.setVisibility(zIsSelected ? 0 : 8);
        if (i == this.f1265O_0005) {
            o_0023.itemView.setBackgroundResource(R.drawable.shape_menulist_item_hasfocus);
        } else if (zIsSelected) {
            o_0023.itemView.setBackgroundResource(R.drawable.shape_menulist_item_isselected);
        } else {
            o_0023.itemView.setBackgroundResource(R.drawable.shape_menulist_item_drawable);
        }
        o_0023.itemView.setOnClickListener(this);
        o_0023.itemView.setOnFocusChangeListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        com.github.tvbox.osc.ui.dialog.O_0084 o_0084 = (com.github.tvbox.osc.ui.dialog.O_0084) ((p_0023.O_0019) this.f1263O_0003).f1518O_0002;
        o_0084.getClass();
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        ArrayList arrayList = new ArrayList();
        o_0018O_0004.getClass();
        ArrayList arrayList2 = (ArrayList) Hawk.get("Shortcuts_ENU_list", arrayList);
        ShortcutsMenuItem shortcutsMenuItem = ShortcutsMenuItem.menuItems.get(iIntValue);
        String function = shortcutsMenuItem.getFunction();
        boolean zContains = arrayList2.contains(function);
        if (zContains) {
            arrayList2.remove(function);
            p_0023.O_0011.O_0016(2, shortcutsMenuItem.getFunction() + " 已从快捷菜单中移除");
            shortcutsMenuItem.setSelected(false);
        } else {
            arrayList2.add(function);
            p_0023.O_0011.O_0016(0, shortcutsMenuItem.getFunction() + " 已添加至快捷菜单");
        }
        shortcutsMenuItem.setSelected(!zContains);
        p_0023.O_0018.O_0004().getClass();
        Hawk.put("Shortcuts_ENU_list", arrayList2);
        O_0113 o_0113 = LivePlayActivity.f2958O_0069.f3092O_0028;
        o_0113.getClass();
        ArrayList arrayList3 = O_0113.f1290O_0002;
        arrayList3.clear();
        arrayList3.addAll(arrayList2);
        o_0113.notifyDataSetChanged();
        O_0089 o_0089 = o_0084.f3216O_0002;
        int i = o_0089.f1264O_0006;
        o_0089.f1264O_0006 = iIntValue;
        if (i != -1) {
            o_0089.notifyItemChanged(i);
        }
        int i2 = o_0089.f1264O_0006;
        if (i2 != -1) {
            o_0089.notifyItemChanged(i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.f1261O_0001).inflate(R.layout.item_menu_list, viewGroup, false);
        O_0023 o_0023 = new O_0023(viewInflate);
        o_0023.f1258O_0001 = (TextView) viewInflate.findViewById(R.id.menuName);
        o_0023.f1259O_0002 = (ImageView) viewInflate.findViewById(R.id.menuIcon);
        o_0023.f1260O_0003 = (ImageView) viewInflate.findViewById(R.id.badgeContainer);
        return o_0023;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (z) {
            int i = this.f1265O_0005;
            this.f1265O_0005 = iIntValue;
            if (i != -1) {
                notifyItemChanged(i);
            }
            int i2 = this.f1265O_0005;
            if (i2 != -1) {
                notifyItemChanged(i2);
                return;
            }
            return;
        }
        int i3 = this.f1265O_0005;
        this.f1265O_0005 = -1;
        if (i3 != -1) {
            notifyItemChanged(i3);
        }
        int i4 = this.f1265O_0005;
        if (i4 != -1) {
            notifyItemChanged(i4);
        }
    }

    public void setOnSelectListener(O_0056 o_0056) {
        this.f1263O_0003 = o_0056;
    }
}
