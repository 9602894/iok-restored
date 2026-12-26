package p_0037;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.bean.Appoint;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class O_0026 extends RecyclerView.Adapter {

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static boolean f1153O_0008;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0040 f1154O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public ArrayList f1155O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public LivePlayActivity f1156O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f1157O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f1158O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public p_0033.O_0009 f1159O_0009;

    public static int O_0006(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int size = arrayList.size() - 1;
        int i = 0;
        long j = Long.MAX_VALUE;
        int i2 = -1;
        while (i <= size) {
            int i3 = (i + size) / 2;
            p_0033.O_0003 o_0003 = (p_0033.O_0003) arrayList.get(i3);
            if (jCurrentTimeMillis < o_0003.f902O_0010) {
                size = i3 - 1;
            } else {
                if (jCurrentTimeMillis <= o_0003.f903O_0007) {
                    return i3;
                }
                i = i3 + 1;
            }
            long jAbs = Math.abs(jCurrentTimeMillis - o_0003.f903O_0007);
            if (jAbs < j) {
                i2 = i3;
                j = jAbs;
            }
        }
        return i2 != -1 ? i2 : arrayList.size() - 1;
    }

    public final void O_0001(TextView textView, int i) {
        int i2;
        p_0023.O_0018 o_0018O_0004 = p_0023.O_0018.O_0004();
        Appoint appoint = new Appoint();
        o_0018O_0004.getClass();
        Appoint appoint2 = (Appoint) Hawk.get("appointment", appoint);
        int largeGroupIndex = appoint2.getLargeGroupIndex();
        int groupIndex = appoint2.getGroupIndex();
        int itemIndex = appoint2.getItemIndex();
        O_0030 o_0030 = LivePlayActivity.f2958O_0069.f3095O_0041;
        String dateStr = appoint2.getDateStr();
        ArrayList arrayList = o_0030.f1163O_0001;
        int i3 = -1;
        if (arrayList.isEmpty() || dateStr == null) {
            i2 = -1;
            return;
        }
        i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            } else if (((p_0033.O_0008) arrayList.get(i2)).f958O_0003.equals(dateStr)) {
                break;
            } else {
                i2++;
            }
        }
        String timeStr = appoint2.getTimeStr();
        ArrayList arrayList2 = this.f1155O_0002;
        if (!arrayList2.isEmpty() && timeStr != null) {
            for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                if ((((p_0033.O_0003) arrayList2.get(i4)).f898O_0006 + "-" + ((p_0033.O_0003) arrayList2.get(i4)).f899O_0005).equals(timeStr)) {
                    i3 = i4;
                    break;
                }
            }
        }
        long time = appoint2.getTime();
        if (largeGroupIndex == com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 && groupIndex == com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 && itemIndex == com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 && com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056 == i2 && i == i3 && time > System.currentTimeMillis() / 1000) {
            textView.setText("已预约");
        } else {
            textView.setText("预约");
        }
    }

    public final String O_0002(int i) {
        ArrayList arrayList = this.f1155O_0002;
        return !arrayList.isEmpty() ? new SimpleDateFormat("MM月dd日 EE", Locale.CHINESE).format(((p_0033.O_0003) arrayList.get(i)).f901O_0008) : new SimpleDateFormat("MM月dd日 EE", Locale.CHINESE).format(new Date());
    }

    public final String O_0003(int i) {
        ArrayList arrayList = this.f1155O_0002;
        if (arrayList.isEmpty()) {
            return "精彩节目";
        }
        return ((p_0033.O_0003) arrayList.get(i)).f898O_0006 + "-" + ((p_0033.O_0003) arrayList.get(i)).f899O_0005 + " " + ((p_0033.O_0003) arrayList.get(i)).f897O_0003;
    }

    public final void O_0005(int i, boolean z) {
        int i2 = this.f1158O_0005;
        this.f1158O_0005 = i;
        if (i2 != -1) {
            notifyItemChanged(i2);
        }
        int i3 = this.f1158O_0005;
        if (i3 != -1) {
            notifyItemChanged(i3);
        }
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = this.f1155O_0002;
        sb.append(((p_0033.O_0003) arrayList.get(this.f1158O_0005)).f898O_0006);
        sb.append("-");
        sb.append(((p_0033.O_0003) arrayList.get(this.f1158O_0005)).f899O_0005);
        sb.append(" ");
        sb.append(((p_0033.O_0003) arrayList.get(this.f1158O_0005)).f897O_0003);
        String string = sb.toString();
        if (z) {
            p_0023.O_0011.O_0016(0, "预约节目：" + string);
        } else {
            p_0023.O_0011.O_0016(2, "取消预约：" + string);
        }
    }

    public final void O_0009() {
        f1153O_0008 = false;
        int i = com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091;
        if (i != -1) {
            notifyItemChanged(i);
        }
        com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091 = -1;
    }

    public final void O_0008(int i) {
        if (i == -1) {
            return;
        }
        f1153O_0008 = true;
        int i2 = com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091;
        com.github.tvbox.osc.ui.dialog.O_0015.f3062O_0094 = com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056;
        com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091 = i;
        if (i != -1) {
            notifyItemChanged(i);
        }
        if (i2 != -1) {
            notifyItemChanged(i2);
        }
        int i3 = this.f1157O_0006;
        if (i3 != -1) {
            notifyItemChanged(i3);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList arrayList = this.f1155O_0002;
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
        return new O_0031(this, p_0008.O_0001.O_0002(viewGroup, R.layout.item_epglist, viewGroup, false));
    }

    public void setOnItemClickListener(O_0040 o_0040) {
        this.f1154O_0001 = o_0040;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(viewHolder, i, java.util.Collections.emptyList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        int i2;
        O_0031 o_0031 = (O_0031) viewHolder;
        int layoutPosition = o_0031.getLayoutPosition();
        ArrayList arrayList = this.f1155O_0002;
        p_0033.O_0003 o_0003 = (p_0033.O_0003) arrayList.get(layoutPosition);
        String str = o_0003.f897O_0003;
        TextView textView = o_0031.f1149O_0001;
        textView.setText(str);
        String str2 = o_0003.f898O_0006 + " - " + o_0003.f899O_0005;
        TextView textView2 = o_0031.f1150O_0002;
        textView2.setText(str2);
        textView.setTextColor(LivePlayActivity.f2968O_0074);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView2.setTextColor(LivePlayActivity.f2968O_0074);
        com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = LivePlayActivity.f2958O_0069;
        int i3 = com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037;
        int i4 = com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044;
        o_0015.getClass();
        int size = com.github.tvbox.osc.ui.dialog.O_0015.O_0013(i3, i4).size();
        boolean zIsEmpty = arrayList.isEmpty();
        TextView textView3 = o_0031.f1151O_0003;
        if (zIsEmpty || this.f1157O_0006 == -1 || com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 == -1 || com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 == -1 || (i2 = com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023) == -1 || i2 >= size) {
            textView3.setVisibility(8);
        } else {
            p_0033.O_0009 o_0009 = this.f1159O_0009;
            boolean z = o_0009 != null && o_0009.O_0001();
            int i5 = com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056;
            LivePlayActivity livePlayActivity = this.f1156O_0003;
            if (i5 == 6) {
                int i6 = this.f1157O_0006;
                if (i6 == layoutPosition) {
                    textView3.setVisibility(0);
                    textView3.setTextColor(livePlayActivity.O_0007());
                    textView3.setText("直播");
                    textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                } else if (i6 > layoutPosition) {
                    textView3.setTextColor(-1);
                    textView3.setText("回看");
                    if (z) {
                        textView3.setVisibility(0);
                    } else {
                        textView3.setVisibility(8);
                    }
                } else {
                    textView3.setVisibility(0);
                    textView3.setTextColor(-1);
                    O_0001(textView3, layoutPosition);
                }
            } else if (i5 < 6) {
                textView3.setTextColor(-1);
                textView3.setText("回看");
                if (z) {
                    textView3.setVisibility(0);
                } else {
                    textView3.setVisibility(8);
                }
            } else {
                textView3.setVisibility(0);
                textView3.setTextColor(-1);
                O_0001(textView3, layoutPosition);
            }
            boolean z2 = com.github.tvbox.osc.ui.dialog.O_0015.f3052O_0039 == com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 && com.github.tvbox.osc.ui.dialog.O_0015.f3053O_0042 == com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 && com.github.tvbox.osc.ui.dialog.O_0015.f3054O_0047 == com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 && layoutPosition == com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091 && com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056 == com.github.tvbox.osc.ui.dialog.O_0015.f3062O_0094;
            if (f1153O_0008) {
                int i7 = com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056;
                String str3 = o_0003.f897O_0003;
                if (i7 < 6) {
                    if (z2) {
                        textView.setTextColor(livePlayActivity.O_0007());
                        textView2.setTextColor(livePlayActivity.O_0007());
                        textView3.setTextColor(livePlayActivity.O_0007());
                        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                        textView3.setText("回看中");
                        com.github.tvbox.osc.ui.dialog.O_0033.f3244O_0038.setText(o_0003.f898O_0006 + " - " + o_0003.f899O_0005);
                        com.github.tvbox.osc.ui.dialog.O_0033.f3245O_0041.setText(str3);
                    }
                } else if (i7 == 6) {
                    if (z2) {
                        textView.setTextColor(livePlayActivity.O_0007());
                        textView2.setTextColor(livePlayActivity.O_0007());
                        textView3.setTextColor(livePlayActivity.O_0007());
                        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                        textView3.setText("回看中");
                        com.github.tvbox.osc.ui.dialog.O_0033.f3244O_0038.setText(o_0003.f898O_0006 + " - " + o_0003.f899O_0005);
                        com.github.tvbox.osc.ui.dialog.O_0033.f3245O_0041.setText(str3);
                    }
                    if (this.f1157O_0006 == layoutPosition) {
                        textView.setTextColor(-1);
                        textView2.setTextColor(-1);
                        textView3.setTextColor(livePlayActivity.O_0007());
                        textView.setEllipsize(truncateAt);
                        textView3.setText("直播");
                    }
                }
            } else if (com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056 == 6 && this.f1157O_0006 == layoutPosition) {
                textView.setTextColor(livePlayActivity.O_0007());
                textView2.setTextColor(livePlayActivity.O_0007());
                textView3.setTextColor(livePlayActivity.O_0007());
                textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                textView3.setText("直播");
            }
        }
        if (com.github.tvbox.osc.ui.dialog.O_0015.f3051O_0063 != 3) {
            o_0031.itemView.setBackground(LivePlayActivity.f2965O_0126);
            return;
        }
        if (layoutPosition != com.github.tvbox.osc.ui.dialog.O_0015.f3060O_0089) {
            o_0031.itemView.setBackground(LivePlayActivity.f2965O_0126);
            return;
        }
        textView.setTextColor(LivePlayActivity.f2968O_0074);
        textView2.setTextColor(LivePlayActivity.f2968O_0074);
        textView3.setTextColor(LivePlayActivity.f2968O_0074);
        textView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
        o_0031.itemView.setBackground(LivePlayActivity.f2964O_0117);
    }
}
