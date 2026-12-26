package p_0037;

import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.player.ku9pz.R;
import is.xyz.mpv.MPVLib;
import java.util.ArrayList;
import java.util.HashMap;
import xyz.doikki.videoplayer.player.AbstractPlayer;

/* JADX INFO: loaded from: classes.dex */
public final class O_0048 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final HashMap f1306O_0005 = new HashMap();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public LivePlayActivity f1307O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0104 f1308O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f1309O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public ArrayList f1310O_0006;

    public final void O_0001(int i, AbstractPlayer abstractPlayer) {
        boolean z = abstractPlayer instanceof p_0076.O_0003;
        ArrayList arrayList = this.f1310O_0006;
        if (z) {
            abstractPlayer.pause();
            long currentPosition = abstractPlayer.getCurrentPosition();
            ((p_0076.O_0003) abstractPlayer).setTrack(((p_0033.O_0011) arrayList.get(i)).f974O_0003);
            new Handler().postDelayed(new p_0076.O_0009(abstractPlayer, currentPosition, 1), 800L);
            return;
        }
        if (abstractPlayer instanceof p_0076.O_0001) {
            ((p_0076.O_0001) abstractPlayer).O_0001((p_0033.O_0011) arrayList.get(i), true, false);
            return;
        }
        if (abstractPlayer instanceof p_0076.O_0008) {
            p_0033.O_0011 o_0011 = (p_0033.O_0011) arrayList.get(i);
            p_0076.O_0008 o_0008 = (p_0076.O_0008) abstractPlayer;
            int i2 = o_0011.f974O_0003;
            String str = o_0011.f975O_0006 == p_0033.O_0004.VIDEO ? "video" : "audio";
            o_0008.getClass();
            if (str.equals("audio")) {
                MPVLib.setPropertyInt("aid", i2);
            } else if (str.equals("video")) {
                MPVLib.setPropertyInt("vid", i2);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1310O_0006;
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
        O_0065 o_0065 = (O_0065) viewHolder;
        p_0033.O_0011 o_0011 = (p_0033.O_0011) this.f1310O_0006.get(i);
        String str = o_0011.f976O_0005;
        String strO_0029 = p_0008.O_0001.O_0029("√ ", str);
        if (o_0011.f977O_0009) {
            o_0065.f1305O_0001.setText(strO_0029);
            o_0065.f1305O_0001.setTextColor(this.f1307O_0001.O_0007());
        } else {
            o_0065.f1305O_0001.setText(str);
            o_0065.f1305O_0001.setTextColor(-1);
        }
        if (this.f1309O_0003 == i) {
            o_0065.f1305O_0001.setTextColor(-1);
            o_0065.itemView.setBackgroundResource(R.drawable.shape_recycleview_item_selected);
        } else {
            o_0065.itemView.setBackgroundResource(R.drawable.shape_recycleview_item_no_selected);
        }
        o_0065.itemView.setOnClickListener(new O_0012(this, i, 4));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = LayoutInflater.from(this.f1307O_0001).inflate(R.layout.item_track, viewGroup, false);
        O_0065 o_0065 = new O_0065(viewInflate);
        o_0065.f1305O_0001 = (TextView) viewInflate.findViewById(R.id.tvTrack);
        return o_0065;
    }

    public void setOnTrackItemClickListener(O_0104 o_0104) {
        this.f1308O_0002 = o_0104;
    }
}
