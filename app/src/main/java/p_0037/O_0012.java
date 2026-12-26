package p_0037;

import android.view.View;
import androidx.media3.exoplayer.upstream.CmcdConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import is.xyz.mpv.MPVLib;
import java.util.ArrayList;
import java.util.HashMap;
import xyz.doikki.videoplayer.player.AbstractPlayer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0012 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1114O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f1115O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ RecyclerView.Adapter f1116O_0003;

    public /* synthetic */ O_0012(RecyclerView.Adapter adapter, int i, int i2) {
        this.f1114O_0001 = i2;
        this.f1116O_0003 = adapter;
        this.f1115O_0002 = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f1114O_0001) {
            case 0:
                O_0014 o_0014 = (O_0014) this.f1116O_0003;
                p_0044.O_0002 o_0002 = o_0014.f1322O_0006;
                int i = this.f1115O_0002;
                if (o_0002 != null) {
                    o_0002.O_0001(i);
                }
                o_0014.O_0003(i);
                break;
            case 1:
                com.github.tvbox.osc.ui.dialog.O_0042 o_0042 = ((com.github.tvbox.osc.ui.dialog.O_0073) ((O_0075) this.f1116O_0003).f1212O_0002).f3272O_0001;
                o_0042.getClass();
                com.bumptech.glide.O_0006.O_0002(view);
                o_0042.O_0005(this.f1115O_0002);
                break;
            case 2:
                com.github.tvbox.osc.ui.dialog.O_0042 o_00422 = ((com.github.tvbox.osc.ui.dialog.O_0073) ((O_0033) this.f1116O_0003).f1216O_0002).f3272O_0001;
                o_00422.getClass();
                com.bumptech.glide.O_0006.O_0002(view);
                o_00422.O_0009(this.f1115O_0002);
                break;
            case 3:
                O_0134 o_0134 = ((O_0067) this.f1116O_0003).f1303O_0006;
                if (o_0134 != null) {
                    com.github.tvbox.osc.ui.dialog.O_0060 o_0060 = ((com.github.tvbox.osc.ui.dialog.O_0047) o_0134).f3305O_0001;
                    O_0067 o_0067 = o_0060.f3308O_0002;
                    o_0067.getClass();
                    int iO_0015 = p_0023.O_0018.O_0004().O_0015();
                    if (iO_0015 != -1) {
                        o_0067.notifyItemChanged(iO_0015);
                    }
                    int i2 = this.f1115O_0002;
                    if (i2 != -1) {
                        o_0067.notifyItemChanged(i2);
                    }
                    p_0023.O_0018.O_0004().getClass();
                    Hawk.put("XML时区", Integer.valueOf(i2));
                    p_0023.O_0011.O_0016(0, "偏移时间已更改，EPG加载时生效");
                    o_0060.dismiss();
                }
                break;
            case 4:
                O_0048 o_0048 = (O_0048) ((p_0023.O_0019) ((O_0048) this.f1116O_0003).f1308O_0002).f1518O_0002;
                int i3 = this.f1115O_0002;
                if (i3 != -1) {
                    o_0048.notifyItemChanged(i3);
                }
                HashMap map = O_0048.f1306O_0005;
                Integer num = (Integer) map.get("videoSelected");
                Integer num2 = (Integer) map.get("audioSelected");
                Integer num3 = (Integer) map.get("subSelected");
                ArrayList arrayList = o_0048.f1310O_0006;
                p_0033.O_0004 o_0004 = ((p_0033.O_0011) arrayList.get(i3)).f975O_0006;
                AbstractPlayer mediaPlayer = o_0048.f1307O_0001.f2970O_0003.getMediaPlayer();
                int i4 = O_0171.f1304O_0001[o_0004.ordinal()];
                if (i4 == 1) {
                    o_0048.O_0001(i3, mediaPlayer);
                    ((p_0033.O_0011) arrayList.get(i3)).f977O_0009 = true;
                    if (num != null && num.intValue() != -1) {
                        if (num.intValue() != i3) {
                            ((p_0033.O_0011) arrayList.get(num.intValue())).f977O_0009 = false;
                        }
                        o_0048.notifyItemChanged(num.intValue());
                    }
                    map.put("videoSelected", Integer.valueOf(i3));
                    break;
                } else if (i4 == 2) {
                    o_0048.O_0001(i3, mediaPlayer);
                    ((p_0033.O_0011) arrayList.get(i3)).f977O_0009 = true;
                    if (num2 != null && num2.intValue() != -1) {
                        if (num2.intValue() != i3) {
                            ((p_0033.O_0011) arrayList.get(num2.intValue())).f977O_0009 = false;
                        }
                        o_0048.notifyItemChanged(num2.intValue());
                    }
                    map.put("audioSelected", Integer.valueOf(i3));
                    break;
                } else if (i4 == 3) {
                    boolean z = ((p_0033.O_0011) arrayList.get(i3)).f977O_0009;
                    boolean z2 = !z;
                    if (mediaPlayer instanceof p_0076.O_0003) {
                        p_0076.O_0003 o_0003 = (p_0076.O_0003) mediaPlayer;
                        int i5 = ((p_0033.O_0011) arrayList.get(i3)).f974O_0003;
                        if (z) {
                            o_0003.O_0001(i5);
                            LivePlayActivity.f2960O_0092.setVisibility(8);
                        } else {
                            o_0003.setTrack(i5);
                        }
                    } else if (mediaPlayer instanceof p_0076.O_0001) {
                        ((p_0076.O_0001) mediaPlayer).O_0001((p_0033.O_0011) arrayList.get(i3), z2, true);
                    } else if (mediaPlayer instanceof p_0076.O_0008) {
                        int i6 = ((p_0033.O_0011) arrayList.get(i3)).f974O_0003;
                        ((p_0076.O_0008) mediaPlayer).getClass();
                        if (z) {
                            MPVLib.setPropertyInt(CmcdConfiguration.KEY_SESSION_ID, -1);
                        } else {
                            MPVLib.setPropertyInt(CmcdConfiguration.KEY_SESSION_ID, i6);
                        }
                    }
                    ((p_0033.O_0011) arrayList.get(i3)).f977O_0009 = z2;
                    if (num3 != null && num3.intValue() != -1) {
                        if (num3.intValue() != i3) {
                            ((p_0033.O_0011) arrayList.get(num3.intValue())).f977O_0009 = false;
                        }
                        o_0048.notifyItemChanged(num3.intValue());
                    }
                    map.put("subSelected", Integer.valueOf(i3));
                    break;
                }
                break;
            default:
                p_0044.O_0003 o_00032 = (p_0044.O_0003) this.f1116O_0003;
                p_0044.O_0002 o_00022 = o_00032.f1322O_0006;
                int i7 = this.f1115O_0002;
                if (o_00022 != null) {
                    o_00022.O_0001(i7);
                }
                o_00032.O_0003(i7);
                break;
        }
    }
}
