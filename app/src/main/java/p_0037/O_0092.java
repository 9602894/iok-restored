package p_0037;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0092 extends RecyclerView.Adapter implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f1277O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ArrayList f1278O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0064 f1279O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1280O_0006;

    public O_0092(LivePlayActivity livePlayActivity, ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        this.f1278O_0002 = arrayList2;
        this.f1280O_0006 = -1;
        this.f1277O_0001 = livePlayActivity;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1278O_0002;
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
        O_0082 o_0082 = (O_0082) viewHolder;
        o_0082.itemView.setTag(Integer.valueOf(i));
        o_0082.f1276O_0001.setText((String) this.f1278O_0002.get(i));
        o_0082.itemView.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iIntValue = ((Integer) view.getTag()).intValue();
        p_0023.O_0025 o_0025 = (p_0023.O_0025) this.f1279O_0003;
        com.github.tvbox.osc.ui.dialog.O_0051 o_0051 = (com.github.tvbox.osc.ui.dialog.O_0051) o_0025.f1523O_0002;
        o_0051.getClass();
        O_0092 o_0092 = (O_0092) o_0025.f1524O_0003;
        int i = o_0092.f1280O_0006;
        o_0092.f1280O_0006 = iIntValue;
        if (i != -1) {
            o_0092.notifyItemChanged(i);
        }
        int i2 = o_0092.f1280O_0006;
        if (i2 != -1) {
            o_0092.notifyItemChanged(i2);
        }
        o_0051.f3224O_0006.append((CharSequence) ((ArrayList) o_0025.f1525O_0006).get(iIntValue));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.f1277O_0001).inflate(R.layout.item_search_keyboard, viewGroup, false);
        O_0082 o_0082 = new O_0082(viewInflate);
        o_0082.f1276O_0001 = (TextView) viewInflate.findViewById(R.id.keyName);
        return o_0082;
    }

    public void setOnSelectListener(O_0064 o_0064) {
        this.f1279O_0003 = o_0064;
    }
}
