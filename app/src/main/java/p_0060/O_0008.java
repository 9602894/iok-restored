package p_0060;

import p_0023.O_0011;
import p_0023.O_0018;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.widget.TextView;
import androidx.core.content.FileProvider;
import com.github.tvbox.osc.bean.Appoint;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0075;
import com.github.tvbox.osc.ui.dialog.O_0056;
import com.orhanobut.hawk.Hawk;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 extends Handler {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1089O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f1090O_0002;

    public /* synthetic */ O_0008(Object obj, int i) {
        this.f1089O_0001 = i;
        this.f1090O_0002 = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Uri uriForFile;
        Object obj = this.f1090O_0002;
        switch (this.f1089O_0001) {
            case 0:
                int i = message.what;
                LivePlayActivity livePlayActivity = (LivePlayActivity) obj;
                if (i == 21) {
                    livePlayActivity.f2970O_0003.start();
                    break;
                } else if (i == 48) {
                    int i2 = message.arg1;
                    ArrayList arrayList = (ArrayList) message.obj;
                    if (i2 != -1 && i2 < arrayList.size()) {
                        String str = LivePlayActivity.f2957O_0094;
                        livePlayActivity.getClass();
                        p_0033.O_0003 o_0003 = (p_0033.O_0003) arrayList.get(i2);
                        String str2 = o_0003.f898O_0006;
                        String str3 = o_0003.f899O_0005;
                        livePlayActivity.f2986O_0018.setText(str2 + " - " + str3);
                        livePlayActivity.f2985O_0022.setText(o_0003.f897O_0003);
                        if (i2 != arrayList.size() - 1) {
                            TextView textView = livePlayActivity.f2989O_0020;
                            StringBuilder sb = new StringBuilder();
                            int i3 = i2 + 1;
                            sb.append(((p_0033.O_0003) arrayList.get(i3)).f898O_0006);
                            sb.append(" - ");
                            sb.append(((p_0033.O_0003) arrayList.get(i3)).f899O_0005);
                            textView.setText(sb.toString());
                            livePlayActivity.f2987O_0021.setText(((p_0033.O_0003) arrayList.get(i3)).f897O_0003);
                        } else {
                            livePlayActivity.f2989O_0020.setText("00:00 - 23:59");
                            livePlayActivity.f2987O_0021.setText("精彩节目");
                        }
                        if (O_0018.O_0004().O_0017()) {
                            livePlayActivity.f3004O_0083.setText(o_0003.f900O_0009);
                            livePlayActivity.f3004O_0083.setVisibility(0);
                        } else {
                            livePlayActivity.f3004O_0083.setVisibility(8);
                        }
                        long j = o_0003.f902O_0010;
                        long j2 = o_0003.f903O_0007;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j3 = j2 - jCurrentTimeMillis;
                        long j4 = j2 - j;
                        if (j4 != 0) {
                            livePlayActivity.f2996O_0041.setProgress((int) (((jCurrentTimeMillis - j) * 100) / j4));
                            long j5 = j3 / 60000;
                            if (j5 > 60) {
                                TextView textView2 = livePlayActivity.f2988O_0019;
                                Long lValueOf = Long.valueOf(j5 / 60);
                                long j6 = j5 % 60;
                                textView2.setText("距结束：".concat(String.format("%d小时%s", lValueOf, j6 > 0 ? String.format("%d分钟", Long.valueOf(j6)) : "")));
                            } else {
                                livePlayActivity.f2988O_0019.setText("距结束：".concat(String.format("%d分钟", Long.valueOf(j5))));
                            }
                        }
                    } else {
                        livePlayActivity.f2986O_0018.setText("00:00 - 23:59");
                        livePlayActivity.f2985O_0022.setText("精彩节目");
                        livePlayActivity.f2989O_0020.setText("00:00 - 23:59");
                        livePlayActivity.f2987O_0021.setText("精彩节目");
                    }
                    break;
                } else if (i == 26248) {
                    O_0018 o_0018O_0004 = O_0018.O_0004();
                    Appoint appoint = new Appoint();
                    o_0018O_0004.getClass();
                    Appoint appoint2 = (Appoint) Hawk.get("appointment", appoint);
                    if (appoint2 != null) {
                        int largeGroupIndex = appoint2.getLargeGroupIndex();
                        int groupIndex = appoint2.getGroupIndex();
                        int itemIndex = appoint2.getItemIndex();
                        if (groupIndex != -1 && itemIndex != -1) {
                            ((LivePlayActivity) obj).O_0018(largeGroupIndex, groupIndex, itemIndex, false, false);
                            LivePlayActivity.f2958O_0069.f3096O_0055.O_0009();
                            O_0011.O_0016(0, "正在播放预约频道");
                            break;
                        }
                    }
                }
                break;
            case 1:
                O_0075 o_0075 = (O_0075) obj;
                if (o_0075.isShowing() && message.what == 0) {
                    o_0075.O_0008();
                    o_0075.f3219O_0002.sendEmptyMessageDelayed(0, 1000L);
                    break;
                }
                break;
            default:
                int i4 = message.what;
                O_0056 o_0056 = (O_0056) obj;
                if (i4 == 1) {
                    o_0056.f3323O_0005.setProgress(o_0056.f3322O_0006);
                    o_0056.f3331O_0004.setText("已完成\t" + o_0056.f3323O_0005.getProgress() + "%");
                    break;
                } else if (i4 == 2) {
                    o_0056.getClass();
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.addFlags(268435456);
                    File file = new File(O_0056.f3317O_0017);
                    int i5 = Build.VERSION.SDK_INT;
                    LivePlayActivity livePlayActivity2 = o_0056.f3319O_0001;
                    if (i5 >= 24) {
                        intent.setFlags(1);
                        uriForFile = FileProvider.getUriForFile(livePlayActivity2, livePlayActivity2.getPackageName() + ".fileprovider", file);
                        intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
                    } else {
                        uriForFile = Uri.parse("file://" + file);
                    }
                    intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
                    livePlayActivity2.startActivity(intent);
                    o_0056.dismiss();
                    System.exit(0);
                    break;
                }
                break;
        }
    }
}
