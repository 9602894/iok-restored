package p_0037;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0069 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f1272O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0094 f1273O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ArrayList f1274O_0003 = new ArrayList();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public TextView f1275O_0006;

    public O_0069(LivePlayActivity livePlayActivity) {
        this.f1272O_0001 = livePlayActivity;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1274O_0003;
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
        O_0091 o_0091 = (O_0091) viewHolder;
        p_0033.O_0009 o_0009 = (p_0033.O_0009) this.f1274O_0003.get(i);
        if (p_0023.O_0018.O_0004().O_0025()) {
            o_0091.f1270O_0005.setVisibility(8);
        } else {
            o_0091.f1270O_0005.setVisibility(0);
        }
        TextView textView = o_0091.f1267O_0002;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        TextView textView2 = o_0091.f1268O_0003;
        textView2.setEllipsize(truncateAt);
        int i2 = o_0009.f941O_0003;
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        o_0091.f1266O_0001.setText(sb.toString());
        o_0091.f1267O_0002.setText(o_0009.f942O_0006);
        p_0033.O_0005 o_0005 = o_0009.f954O_0016;
        textView2.setText(o_0005.f912O_0002 + "（" + o_0005.f933O_0025.f909O_0001 + "）");
        boolean zO_0040 = p_0023.O_0018.O_0004().O_0040();
        ImageView imageView = o_0091.f1269O_0006;
        if (!zO_0040) {
            imageView.setVisibility(8);
        } else {
            p_0056.O_0005.O_0003(o_0009, imageView, false);
            imageView.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0091(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_search_channel, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        O_0091 o_0091 = (O_0091) viewHolder;
        super.onViewRecycled(o_0091);
        ImageView imageView = o_0091.f1269O_0006;
        if (imageView != null) {
            com.bumptech.glide.O_0022 o_0022O_0005 = com.bumptech.glide.O_0002.O_0005(App.f2953O_0001);
            o_0022O_0005.getClass();
            o_0022O_0005.O_0007(new com.bumptech.glide.O_0016(imageView));
        }
    }

    public void setOnItemClickListener(O_0094 o_0094) {
        this.f1273O_0002 = o_0094;
    }
}
