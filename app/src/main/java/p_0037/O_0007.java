package p_0037;

import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import java.util.ArrayList;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 extends p_0044.O_0003 {
    public O_0007(LivePlayActivity arg0, ArrayList arg1) { super(arg0, arg1); }

    @Override // p_0044.O_0003
    public final int O_0001() {
        return p_0023.O_0018.O_0004().O_0003();
    }

    @Override // p_0044.O_0003
    public final void O_0003(int i) {
        p_0023.O_0018.O_0004().getClass();
        Hawk.put("EPG缓存设置", Integer.valueOf(i));
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        Boolean bool = Boolean.FALSE;
        o_0018O_0004.getClass();
        Hawk.put("epg_cache_is_delete", bool);
        com.github.tvbox.osc.ui.dialog.O_0041 o_0041 = LivePlayActivity.O_0082.f3296O_0022;
        o_0041.getClass();
        o_0041.f3161O_0005.setText((CharSequence) o_0041.f3166O_0012.get(p_0023.O_0018.O_0004().O_0003()));
        p_0023.O_0011.O_0016(0, "EPG缓存已设为 " + this.f1320O_0002.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((p_0044.O_0001) viewHolder, i);
    }
}
