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
public final class O_0101 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final LivePlayActivity f1284O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0100 f1285O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final ArrayList f1286O_0003 = new ArrayList();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public TextView f1287O_0006;

    public O_0101(LivePlayActivity livePlayActivity) {
        this.f1284O_0001 = livePlayActivity;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1286O_0003;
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
        O_0077 o_0077 = (O_0077) viewHolder;
        int layoutPosition = o_0077.getLayoutPosition();
        p_0033.O_0009 o_0009 = (p_0033.O_0009) this.f1286O_0003.get(i);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextView textView = o_0077.f1281O_0001;
        textView.setEllipsize(truncateAt);
        textView.setText(o_0009.f942O_0006);
        textView.setTextColor(layoutPosition == com.github.tvbox.osc.ui.dialog.O_0015.f3054O_0047 ? this.f1284O_0001.O_0007() : LivePlayActivity.f2968O_0074);
        boolean zO_0040 = p_0023.O_0018.O_0004().O_0040();
        ImageView imageView = o_0077.f1282O_0002;
        if (!zO_0040) {
            imageView.setVisibility(8);
        } else {
            p_0056.O_0005.O_0003(o_0009, imageView, false);
            imageView.setVisibility(0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new O_0077(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_seekbar_channel, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        O_0077 o_0077 = (O_0077) viewHolder;
        super.onViewRecycled(o_0077);
        ImageView imageView = o_0077.f1282O_0002;
        if (imageView != null) {
            com.bumptech.glide.O_0022 o_0022O_0005 = com.bumptech.glide.O_0002.O_0005(App.f2953O_0001);
            o_0022O_0005.getClass();
            o_0022O_0005.O_0007(new com.bumptech.glide.O_0016(imageView));
        }
    }

    public void setOnItemClickListener(O_0100 o_0100) {
        this.f1285O_0002 = o_0100;
    }
}
