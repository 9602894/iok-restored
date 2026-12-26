package p_0037;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0067 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public ArrayList f1300O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f1301O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public LivePlayActivity f1302O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0134 f1303O_0006;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1300O_0001;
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
        O_0124 o_0124 = (O_0124) viewHolder;
        AddressItem addressItem = (AddressItem) this.f1300O_0001.get(i);
        o_0124.f1299O_0001.setText(addressItem.getLiveUrlName());
        int iO_0015 = p_0023.O_0018.O_0004().O_0015();
        TextView textView = o_0124.f1299O_0001;
        if (iO_0015 == i) {
            textView.setText("√ " + addressItem.getLiveUrlName());
            textView.setTextColor(this.f1302O_0003.O_0007());
        } else {
            textView.setText(addressItem.getLiveUrlName());
            textView.setTextColor(-1);
        }
        if (this.f1301O_0002 == i) {
            textView.setTextColor(-1);
            o_0124.itemView.setBackgroundResource(R.drawable.shape_recycleview_item_selected);
        } else {
            o_0124.itemView.setBackgroundResource(R.drawable.shape_recycleview_item_no_selected);
        }
        o_0124.itemView.setOnClickListener(new O_0012(this, i, 3));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0124(p_0008.O_0001.O_0002(viewGroup, R.layout.item_track, viewGroup, false));
    }

    public void setOnSelectListener(O_0134 o_0134) {
        this.f1303O_0006 = o_0134;
    }
}
