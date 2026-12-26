package p_0037;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.MusicLoadingView;
import com.player.ku9pz.R;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class O_0025 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public ArrayList f1145O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0020 f1146O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public TextView f1147O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1148O_0006;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1145O_0001;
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
    public final int getItemViewType(int i) {
        return p_0023.O_0018.O_0004().O_0025() ? 1 : 0;
    }


    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        return new O_0019(this, i == 1 ? layoutInflaterFrom.inflate(R.layout.item_live_channel_hide_number, viewGroup, false) : layoutInflaterFrom.inflate(R.layout.item_live_channel, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        O_0019 o_0019 = (O_0019) viewHolder;
        super.onViewRecycled(o_0019);
        ImageView imageView = o_0019.f1140O_0006;
        if (imageView != null) {
            com.bumptech.glide.O_0022 o_0022O_0005 = com.bumptech.glide.O_0002.O_0005(App.f2953O_0001);
            o_0022O_0005.getClass();
            o_0022O_0005.O_0007(new com.bumptech.glide.O_0016(imageView));
        }
    }

    public void setOnItemClickListener(O_0020 o_0020) {
        this.f1146O_0002 = o_0020;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(viewHolder, i, java.util.Collections.emptyList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        ExecutorService executorService;
        O_0019 o_0019 = (O_0019) viewHolder;
        int layoutPosition = o_0019.getLayoutPosition();
        p_0033.O_0009 o_0009 = (p_0033.O_0009) this.f1145O_0001.get(layoutPosition);
        TextView textView = o_0019.f1138O_0002;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        o_0019.f1139O_0003.setEllipsize(truncateAt);
        o_0019.f1138O_0002.setText(o_0009.f942O_0006);
        o_0019.f1137O_0001.setText(String.valueOf(o_0009.f941O_0003));
        String str = o_0009.f949O_0014;
        TextView textView2 = o_0019.f1139O_0003;
        if (str == null || TextUtils.isEmpty(str)) {
            str = "精彩节目";
        }
        textView2.setText(str);
        int i2 = 0;
        o_0019.f1142O_0009.setVisibility(o_0009.f947O_0007 ? 0 : 8);
        O_0020 o_0020 = this.f1146O_0002;
        if (o_0020 != null) {
            com.github.tvbox.osc.ui.dialog.O_0008 o_0008 = (com.github.tvbox.osc.ui.dialog.O_0008) o_0020;
            boolean z = com.github.tvbox.osc.ui.dialog.O_0015.f3052O_0039 == com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 && com.github.tvbox.osc.ui.dialog.O_0015.f3053O_0042 == com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 && layoutPosition == com.github.tvbox.osc.ui.dialog.O_0015.f3054O_0047;
            boolean zO_0040 = p_0023.O_0018.O_0004().O_0040();
            boolean zO_0022 = p_0023.O_0018.O_0004().O_0022();
            boolean z2 = com.github.tvbox.osc.ui.dialog.O_0015.f3051O_0063 == 1;
            boolean z3 = layoutPosition == com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023;
            o_0008.f3039O_0001.getClass();
            if (z) {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0031(o_0019.f1141O_0005, 0);
                com.github.tvbox.osc.ui.dialog.O_0015.O_0031(o_0019.f1137O_0001, 8);
                if (!o_0019.f1143O_0008) {
                    o_0019.f1143O_0008 = true;
                    MusicLoadingView musicLoadingView = o_0019.f1141O_0005;
                    if (!musicLoadingView.f3341O_0003) {
                        musicLoadingView.f3341O_0003 = true;
                        p_0007.O_0003 o_0003 = new p_0007.O_0003(musicLoadingView, 4);
                        synchronized (p_0047.O_0001.class) {
                            try {
                                ExecutorService executorService2 = p_0047.O_0001.f1071O_0001;
                                if (executorService2 == null || executorService2.isShutdown()) {
                                    p_0047.O_0001.f1071O_0001 = Executors.newCachedThreadPool();
                                }
                                executorService = p_0047.O_0001.f1071O_0001;
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        executorService.execute(o_0003);
                    }
                }
            } else {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0031(o_0019.f1141O_0005, 8);
                com.github.tvbox.osc.ui.dialog.O_0015.O_0031(o_0019.f1137O_0001, 0);
                if (o_0019.f1143O_0008) {
                    o_0019.f1143O_0008 = false;
                    MusicLoadingView musicLoadingView2 = o_0019.f1141O_0005;
                    int i3 = musicLoadingView2.f3350O_0013;
                    musicLoadingView2.f3353O_0015 = i3;
                    musicLoadingView2.f3354O_0016 = false;
                    int i4 = musicLoadingView2.f3349O_0014;
                    musicLoadingView2.f3355O_0017 = (i3 + i4) / 2;
                    musicLoadingView2.f3356O_0022 = true;
                    musicLoadingView2.f3357O_0018 = i4;
                    musicLoadingView2.f3358O_0021 = true;
                    musicLoadingView2.f3341O_0003 = false;
                    musicLoadingView2.postInvalidate();
                }
            }
            if (z) {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1138O_0002, LivePlayActivity.f2967O_0046);
                com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1139O_0003, LivePlayActivity.f2967O_0046);
            } else {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1138O_0002, LivePlayActivity.f2968O_0074);
                com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1139O_0003, LivePlayActivity.f2966O_0113);
                com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1137O_0001, LivePlayActivity.f2968O_0074);
            }
            if (z2) {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1138O_0002, LivePlayActivity.f2968O_0074);
                if (z3) {
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1139O_0003, LivePlayActivity.f2968O_0074);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0003(o_0008.f3039O_0001, o_0019.f1138O_0002);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0003(o_0008.f3039O_0001, o_0019.f1139O_0003);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o_0008.f3039O_0001, o_0019.itemView, true);
                } else {
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1139O_0003, LivePlayActivity.f2966O_0113);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o_0008.f3039O_0001, o_0019.itemView, false);
                }
            } else {
                if (z3) {
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1138O_0002, LivePlayActivity.f2967O_0046);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1139O_0003, LivePlayActivity.f2967O_0046);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0003(o_0008.f3039O_0001, o_0019.f1138O_0002);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0003(o_0008.f3039O_0001, o_0019.f1139O_0003);
                } else {
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1138O_0002, LivePlayActivity.f2968O_0074);
                    com.github.tvbox.osc.ui.dialog.O_0015.O_0005(o_0008.f3039O_0001, o_0019.f1139O_0003, LivePlayActivity.f2966O_0113);
                }
                com.github.tvbox.osc.ui.dialog.O_0015.O_0006(o_0008.f3039O_0001, o_0019.itemView, false);
            }
            com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = o_0008.f3039O_0001;
            o_0015.getClass();
            if (zO_0022) {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0031(o_0019.f1139O_0003, 8);
            } else {
                com.github.tvbox.osc.ui.dialog.O_0015.O_0031(o_0019.f1139O_0003, 0);
                LivePlayActivity livePlayActivity = o_0015.f3067O_0001;
                livePlayActivity.getClass();
                p_0047.O_0001.O_0012(new p_0060.O_0005(livePlayActivity, o_0009, i2, 0));
            }
            o_0008.f3039O_0001.getClass();
            com.github.tvbox.osc.ui.dialog.O_0015.O_0031(o_0019.f1140O_0006, zO_0040 ? 0 : 8);
            if (zO_0040) {
                p_0056.O_0005.O_0003(o_0009, o_0019.f1140O_0006, false);
            }
        }
    }
}
