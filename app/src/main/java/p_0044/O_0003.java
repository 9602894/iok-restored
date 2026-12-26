package p_0044;

import p_0037.O_0012;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0003 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f1319O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ArrayList f1320O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f1321O_0003 = -1;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0002 f1322O_0006;

    public O_0003(LivePlayActivity livePlayActivity, ArrayList arrayList) {
        this.f1320O_0002 = arrayList;
        this.f1319O_0001 = livePlayActivity;
        setHasStableIds(true);
    }

    public abstract int O_0001();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: O_0002, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(O_0001 o_0001, int i) {
        String str = (String) this.f1320O_0002.get(i);
        if (O_0001() == i) {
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
        o_0001.itemView.setOnClickListener(new O_0012(this, i, 5));
    }

    public abstract void O_0003(int i);

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1320O_0002;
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
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0001(p_0008.O_0001.O_0002(viewGroup, R.layout.item_track, viewGroup, false));
    }

    public void setOnSelectListener(O_0002 o_0002) {
        this.f1322O_0006 = o_0002;
    }
}
