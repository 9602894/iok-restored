package p_0007;

import p_0037.O_0026;
import p_0037.O_0044;
import p_0023.O_0018;
import p_0023.O_0038;
import p_0023.O_0043;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.RectF;
import android.os.Handler;
import android.widget.PopupWindow;
import androidx.constraintlayout.helper.widget.Carousel;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.media3.exoplayer.analytics.DefaultAnalyticsCollector;
import androidx.media3.exoplayer.source.ads.AdsMediaSource;
import com.chaquo.python.PyObject;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.github.tvbox.osc.ui.dialog.O_0051;
import com.github.tvbox.osc.ui.tv.CustomView.MusicLoadingView;
import com.orhanobut.hawk.Hawk;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import xyz.doikki.videoplayer.player.VideoView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f73O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f74O_0002;

    public /* synthetic */ O_0003(Object obj, int i) {
        this.f73O_0001 = i;
        this.f74O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f73O_0001) {
            case 0:
                O_0015 this_run = (O_0015) this.f74O_0002;
                kotlin.jvm.internal.O_0007.O_0005(this_run, "$this_run");
                com.github.tvbox.osc.ui.dialog.O_0022 o_0022 = (com.github.tvbox.osc.ui.dialog.O_0022) this_run;
                LivePlayActivity livePlayActivity = o_0022.f3116O_0003;
                VideoView videoView = livePlayActivity.f2970O_0003;
                if (videoView != null && videoView.getDuration() > 0) {
                    livePlayActivity.f2970O_0003.pause();
                }
                o_0022.dismiss();
                return;
            case 1:
                O_0026 o_0026 = LivePlayActivity.f2958O_0069.f3096O_0055;
                ArrayList arrayList = o_0026.f1155O_0002;
                arrayList.clear();
                arrayList.addAll((ArrayList) this.f74O_0002);
                if (com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 != -1) {
                    com.github.tvbox.osc.ui.dialog.O_0015 o_0015 = LivePlayActivity.f2958O_0069;
                    int i = com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037;
                    int i2 = com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044;
                    o_0015.getClass();
                    ArrayList arrayListO_0013 = com.github.tvbox.osc.ui.dialog.O_0015.O_0013(i, i2);
                    int size = arrayListO_0013.size();
                    int i3 = com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023;
                    if (size > i3) {
                        o_0026.f1159O_0009 = (p_0033.O_0009) arrayListO_0013.get(i3);
                    }
                }
                o_0026.notifyDataSetChanged();
                com.github.tvbox.osc.ui.dialog.O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = LivePlayActivity.f2958O_0069;
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.getClass();
                int i4 = com.github.tvbox.osc.ui.dialog.O_0015.f3059O_0056;
                if (i4 == 6) {
                    if (!O_0026.f1153O_0008) {
                        int i5 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3096O_0055.f1157O_0006;
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3073O_0008.O_0006(Math.max(0, i5 - 4));
                        com.github.tvbox.osc.ui.dialog.O_0015.f3060O_0089 = i5;
                        return;
                    } else if (com.github.tvbox.osc.ui.dialog.O_0015.f3052O_0039 == com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 && com.github.tvbox.osc.ui.dialog.O_0015.f3053O_0042 == com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 && com.github.tvbox.osc.ui.dialog.O_0015.f3054O_0047 == com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 && com.github.tvbox.osc.ui.dialog.O_0015.f3062O_0094 == i4) {
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3073O_0008.O_0006(Math.max(0, com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091 - 4));
                        com.github.tvbox.osc.ui.dialog.O_0015.f3060O_0089 = com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091;
                        return;
                    } else {
                        int i6 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3096O_0055.f1157O_0006;
                        o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3073O_0008.O_0006(Math.max(0, i6 - 4));
                        com.github.tvbox.osc.ui.dialog.O_0015.f3060O_0089 = i6;
                        return;
                    }
                }
                if (i4 >= 6) {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3073O_0008.O_0006(0);
                    com.github.tvbox.osc.ui.dialog.O_0015.f3060O_0089 = -1;
                    return;
                }
                if (!O_0026.f1153O_0008) {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3073O_0008.O_0006(0);
                    com.github.tvbox.osc.ui.dialog.O_0015.f3060O_0089 = -1;
                    return;
                } else if (com.github.tvbox.osc.ui.dialog.O_0015.f3052O_0039 == com.github.tvbox.osc.ui.dialog.O_0015.f3056O_0037 && com.github.tvbox.osc.ui.dialog.O_0015.f3053O_0042 == com.github.tvbox.osc.ui.dialog.O_0015.f3057O_0044 && com.github.tvbox.osc.ui.dialog.O_0015.f3054O_0047 == com.github.tvbox.osc.ui.dialog.O_0015.f3058O_0023 && com.github.tvbox.osc.ui.dialog.O_0015.f3062O_0094 == i4) {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3073O_0008.O_0006(Math.max(0, com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091 - 4));
                    com.github.tvbox.osc.ui.dialog.O_0015.f3060O_0089 = com.github.tvbox.osc.ui.dialog.O_0015.f3061O_0091;
                    return;
                } else {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3073O_0008.O_0006(0);
                    com.github.tvbox.osc.ui.dialog.O_0015.f3060O_0089 = -1;
                    return;
                }
            case 2:
                Handler handler = ((LoginActivity) this.f74O_0002).f3031O_0005;
                handler.removeMessages(22);
                handler.sendEmptyMessage(22);
                p_0023.O_0011.O_0016(0, "启动时间过长，正在强制进入界面，请稍后！");
                return;
            case 3:
                ((O_0044) this.f74O_0002).f1251O_0002.O_0053(0);
                return;
            case 4:
                break;
            case 5:
                p_0050.O_0001 o_0001 = ((p_0023.O_0017) this.f74O_0002).f1433O_0002;
                if (o_0001 != null) {
                    ((PyObject) o_0001.f841O_0002).callAttr("stop", new Object[0]);
                    return;
                }
                return;
            case 6:
                O_0043 o_0043 = ((O_0038) this.f74O_0002).f1544O_0001;
                Handler handler2 = o_0043.f1551O_0005;
                if (handler2 != null) {
                    handler2.removeCallbacks(o_0043.f1560O_0011);
                    return;
                }
                return;
            case 7:
                ((Carousel) this.f74O_0002).lambda$updateItems$0();
                return;
            case 8:
                ProcessLifecycleOwner.delayedPauseRunnable$lambda$0((ProcessLifecycleOwner) this.f74O_0002);
                return;
            case 9:
                ((DefaultAnalyticsCollector) this.f74O_0002).releaseInternal();
                return;
            case 10:
                ((AdsMediaSource) this.f74O_0002).maybeUpdateSourceInfo();
                return;
            case 11:
                ((com.github.tvbox.osc.ui.dialog.O_0015) this.f74O_0002).f3067O_0001.O_0035();
                return;
            case 12:
                com.github.tvbox.osc.ui.dialog.O_0017 o_0017 = (com.github.tvbox.osc.ui.dialog.O_0017) this.f74O_0002;
                LivePlayActivity livePlayActivity2 = o_0017.f3113O_0002;
                int i7 = o_0017.f3112O_0001;
                if (i7 == 0) {
                    File file = new File(p_0023.O_0001.f1328O_0006);
                    if (!file.exists()) {
                        p_0023.O_0011.O_0016(2, "下载列表为空");
                        return;
                    }
                    o_0017.dismiss();
                    p_0089.O_0001.O_0001(file);
                    p_0023.O_0011.O_0016(0, "已清除下载的列表");
                    livePlayActivity2.O_0053(0);
                    return;
                }
                if (i7 == 1) {
                    File file2 = new File(p_0023.O_0001.f1326O_0002);
                    if (!file2.exists()) {
                        p_0023.O_0011.O_0016(2, "本地列表为空");
                        return;
                    }
                    o_0017.dismiss();
                    p_0089.O_0001.O_0001(file2);
                    p_0023.O_0011.O_0016(0, "已清除本地列表");
                    livePlayActivity2.O_0053(1);
                    return;
                }
                if (i7 == 2) {
                    p_0023.O_0008 o_0008O_0005 = p_0023.O_0008.O_0005(livePlayActivity2);
                    ReentrantLock reentrantLock = o_0008O_0005.f1381O_0001;
                    reentrantLock.lock();
                    try {
                        SQLiteDatabase writableDatabase = o_0008O_0005.getWritableDatabase();
                        if (writableDatabase != null) {
                            writableDatabase.delete("epg_data", null, null);
                            writableDatabase.execSQL("DELETE FROM sqlite_sequence WHERE name='epg_data'");
                            o_0008O_0005.f1382O_0002.evictAll();
                        }
                        break;
                    } catch (Exception unused) {
                    } finally {
                        reentrantLock.unlock();
                    }
                    livePlayActivity2.getClass();
                    LivePlayActivity.f2961O_0077.clear();
                    p_0023.O_0011.O_0016(0, "已清除EPG缓存");
                    o_0017.dismiss();
                    return;
                }
                if (i7 == 3) {
                    File file3 = new File(p_0023.O_0001.f1331O_0008);
                    if (!file3.exists()) {
                        p_0023.O_0011.O_0016(2, "图标文件为空");
                        return;
                    }
                    o_0017.dismiss();
                    p_0089.O_0001.O_0001(file3);
                    p_0023.O_0011.O_0016(0, "已清除图标文件");
                    return;
                }
                if (i7 == 4) {
                    ArrayList<File> arrayList2 = new ArrayList();
                    App app = App.f2953O_0001;
                    arrayList2.add(app.getExternalCacheDir());
                    arrayList2.add(app.getCacheDir());
                    o_0017.dismiss();
                    for (File file4 : arrayList2) {
                        if (file4.exists()) {
                            p_0089.O_0001.O_0001(file4);
                        }
                    }
                    O_0018.O_0004().getClass();
                    Hawk.deleteAll();
                    p_0023.O_0011.O_0016(0, "已清除APP缓存");
                    livePlayActivity2.O_0040();
                    return;
                }
                return;
            case 13:
                O_0051 o_0051 = (O_0051) this.f74O_0002;
                o_0051.getClass();
                if (O_0051.f3220O_0016.isEmpty()) {
                    o_0051.f3234O_0011 = true;
                    Iterator it = p_0051.O_0001.O_0002().f880O_0001.iterator();
                    while (it.hasNext()) {
                        Iterator it2 = ((p_0033.O_0006) it.next()).f910O_0002.iterator();
                        while (it2.hasNext()) {
                            Iterator it3 = ((p_0033.O_0005) it2.next()).f914O_0006.iterator();
                            while (it3.hasNext()) {
                                O_0051.O_0001(((p_0033.O_0009) it3.next()).f942O_0006, "Z");
                            }
                        }
                    }
                    o_0051.f3234O_0011 = false;
                    PopupWindow popupWindow = o_0051.f3230O_0012;
                    if (popupWindow == null || !popupWindow.isShowing()) {
                        return;
                    }
                    o_0051.O_0006(o_0051.f3235O_0015);
                    return;
                }
                return;
            default:
                com.github.tvbox.osc.ui.dialog.O_0044 o_0044 = (com.github.tvbox.osc.ui.dialog.O_0044) this.f74O_0002;
                o_0044.getClass();
                O_0044 o_00442 = LivePlayActivity.O_0082.f3295O_0017.f3211O_0003;
                LinkedHashSet linkedHashSet = new LinkedHashSet(o_00442.f1254O_0005);
                linkedHashSet.addAll(o_0044.f3311O_0001.f1316O_0002);
                o_00442.f1251O_0002.f3007O_0057.post(new O_0012(o_0044, 10, linkedHashSet, o_00442));
                return;
        }
        while (true) {
            MusicLoadingView musicLoadingView = (MusicLoadingView) this.f74O_0002;
            if (!musicLoadingView.f3341O_0003) {
                return;
            }
            RectF rectF = musicLoadingView.f3340O_0002;
            rectF.left = 0.0f;
            rectF.right = musicLoadingView.f3345O_0008;
            musicLoadingView.postInvalidate();
            try {
                Thread.sleep(1000 / musicLoadingView.f3346O_0010);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
