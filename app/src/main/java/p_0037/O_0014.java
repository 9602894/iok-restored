package p_0037;

import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.util.ArrayList;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 extends p_0044.O_0003 {
    public O_0014(LivePlayActivity arg0, ArrayList arg1) { super(arg0, arg1); }


    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public com.github.tvbox.osc.ui.dialog.O_0060 f1117O_0005;

    @Override // p_0044.O_0003
    public final int O_0001() {
        return 0;
    }

    @Override // p_0044.O_0003
    /* JADX INFO: renamed from: O_0002 */
    public final void onBindViewHolder(p_0044.O_0001 o_0001, int i) {
        String str = (String) this.f1320O_0002.get(i);
        boolean zBooleanValue = ((Boolean) Hawk.get("EPG缓存路径", Boolean.valueOf(p_0023.O_0018.O_0004().f1491O_0042))).booleanValue();
        if (i == 1 && zBooleanValue) {
            o_0001.f1318O_0001.setText("√ " + str);
            o_0001.f1318O_0001.setTextColor(this.f1319O_0001.O_0007());
        } else {
            o_0001.f1318O_0001.setText(str);
            o_0001.f1318O_0001.setTextColor(-1);
        }
        if (this.f1321O_0003 == i) {
            o_0001.f1318O_0001.setTextColor(-1);
            o_0001.itemView.setBackgroundResource(R.drawable.shape_recycleview_item_selected);
        } else {
            o_0001.itemView.setBackgroundResource(R.drawable.shape_recycleview_item_no_selected);
        }
        o_0001.itemView.setOnClickListener(new O_0012(this, i, 0));
    }

    @Override // p_0044.O_0003
    public final void O_0003(int i) {
        if (i != 0) {
            boolean zBooleanValue = ((Boolean) Hawk.get("EPG缓存路径", Boolean.valueOf(p_0023.O_0018.O_0004().f1491O_0042))).booleanValue();
            p_0008.O_0001.O_0028("EPG缓存路径", !zBooleanValue);
            if (zBooleanValue) {
                p_0023.O_0011.O_0016(0, "重启生效，缓存设置为内部储存");
                return;
            } else {
                p_0023.O_0011.O_0016(0, "重启生效，缓存设置为外部储存，部分设备可能出现程序出错");
                return;
            }
        }
        if (this.f1117O_0005 == null) {
            LivePlayActivity livePlayActivity = this.f1319O_0001;
            com.github.tvbox.osc.ui.dialog.O_0060 o_0060 = new com.github.tvbox.osc.ui.dialog.O_0060(livePlayActivity);
            o_0060.setContentView(R.layout.dialog_theme);
            o_0060.setCanceledOnTouchOutside(true);
            CustomRecyclerView customRecyclerView = (CustomRecyclerView) o_0060.findViewById(R.id.theme_GridView);
            o_0060.f3307O_0001 = customRecyclerView;
            customRecyclerView.addItemDecoration(new p_0044.O_0008(6));
            ArrayList arrayList = com.github.tvbox.osc.ui.dialog.O_0060.f3306O_0003;
            O_0067 o_0067 = new O_0067();
            ArrayList arrayList2 = new ArrayList();
            o_0067.f1300O_0001 = arrayList2;
            o_0067.f1301O_0002 = -1;
            o_0067.f1302O_0003 = livePlayActivity;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            o_0060.f3308O_0002 = o_0067;
            customRecyclerView.setAdapter(o_0067);
            o_0067.setOnSelectListener(new com.github.tvbox.osc.ui.dialog.O_0047(o_0060));
            customRecyclerView.setOnItemListener(new com.github.tvbox.osc.ui.dialog.O_0047(o_0060));
            this.f1117O_0005 = o_0060;
        }
        this.f1117O_0005.show();
        com.github.tvbox.osc.ui.dialog.O_0060 o0000Oo00000ooOOo0oo000OOOoo000OoOoo0O01 = this.f1117O_0005;
        o0000Oo00000ooOOo0oo000OOOoo000OoOoo0O01.getClass();
        int iO_0015 = p_0023.O_0018.O_0004().O_0015();
        CustomRecyclerView customRecyclerView2 = o0000Oo00000ooOOo0oo000OOOoo000OoOoo0O01.f3307O_0001;
        if (customRecyclerView2 != null) {
            customRecyclerView2.O_0006(iO_0015);
            customRecyclerView2.setSelection(iO_0015);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((p_0044.O_0001) viewHolder, i);
    }
}
