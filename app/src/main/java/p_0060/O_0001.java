package p_0060;

import p_0037.O_0017;
import p_0023.O_0011;
import p_0023.O_0018;
import p_0023.O_0061;
import android.animation.ObjectAnimator;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0015;
import com.google.gson.JsonArray;
import com.orhanobut.hawk.Hawk;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1075O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ LivePlayActivity f1076O_0002;

    public /* synthetic */ O_0001(LivePlayActivity livePlayActivity, int i) {
        this.f1075O_0001 = i;
        this.f1076O_0002 = livePlayActivity;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    @Override // java.lang.Runnable
    public final void run() {
        File[] fileArrListFiles;
        boolean z;
        boolean z2;
        LivePlayActivity livePlayActivity = this.f1076O_0002;
        switch (this.f1075O_0001) {
            case 0:
                String str = LivePlayActivity.f2957O_0094;
                livePlayActivity.getClass();
                JsonArray jsonArray = new JsonArray();
                O_0018.O_0004().getClass();
                ArrayList<AddressItem> arrayList = (ArrayList) Hawk.get("live_url_list", new ArrayList());
                HashSet hashSet = new HashSet();
                for (AddressItem addressItem : arrayList) {
                    if (!TextUtils.isEmpty(addressItem.getRequestUrl()) && addressItem.isSelected()) {
                        p_0023.O_0010.O_0001(addressItem, false, livePlayActivity, jsonArray);
                        StringBuilder sb = new StringBuilder();
                        sb.append(addressItem.getItemId());
                        String str2 = p_0023.O_0001.f1326O_0002;
                        sb.append(".txt");
                        hashSet.add(sb.toString());
                    }
                }
                p_0051.O_0001.O_0002().O_0008(jsonArray, 0);
                p_0051.O_0001.O_0002().O_0010();
                if (p_0051.O_0001.O_0002().f880O_0001.isEmpty()) {
                    return;
                }
                livePlayActivity.runOnUiThread(new O_0001(livePlayActivity, 3));
                File file = new File(p_0023.O_0001.f1328O_0006);
                if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isFile()) {
                            String name = file2.getName();
                            String str3 = p_0023.O_0001.f1326O_0002;
                            if (name.endsWith(".txt") && !hashSet.contains(file2.getName())) {
                                file2.delete();
                            }
                        }
                    }
                    return;
                }
                return;
            case 1:
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(livePlayActivity.f2995O_0038, "translationX", -livePlayActivity.f2995O_0038.getWidth(), ((ViewGroup) livePlayActivity.f2995O_0038.getParent()).getWidth());
                livePlayActivity.f3010O_0075 = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(1100L);
                livePlayActivity.f3010O_0075.setRepeatCount(-1);
                livePlayActivity.f3010O_0075.start();
                return;
            case 2:
                livePlayActivity.O_0026();
                return;
            case 3:
                livePlayActivity.getClass();
                ArrayList arrayList2 = p_0051.O_0001.O_0002().f880O_0001;
                O_0017 o_0017 = LivePlayActivity.f2958O_0069.O_0029;
                o_0017.getClass();
                ArrayList arrayList3 = O_0017.f1131O_0002;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                o_0017.notifyDataSetChanged();
                if (arrayList2.isEmpty()) {
                    return;
                }
                int i = !O_0018.O_0004().O_0020() ? 1 : 0;
                LivePlayActivity.f2961O_0077.clear();
                O_0018 o_0018O_0004 = O_0018.O_0004();
                Integer numValueOf = Integer.valueOf(i);
                o_0018O_0004.getClass();
                int iIntValue = ((Integer) Hawk.get("last_large_live_group_index", numValueOf)).intValue();
                O_0018.O_0004().getClass();
                int iIntValue2 = ((Integer) Hawk.get("last_live_group_index", 0)).intValue();
                O_0018.O_0004().getClass();
                int iIntValue3 = ((Integer) Hawk.get("last_live_channel_index", 0)).intValue();
                while (iIntValue > arrayList2.size() - 1) {
                    iIntValue--;
                }
                if (iIntValue < 0) {
                    iIntValue = 0;
                }
                ArrayList arrayListO_0006 = p_0051.O_0001.O_0002().O_0006(iIntValue);
                LivePlayActivity.f2958O_0069.f3093O_0030.O_0001(arrayListO_0006);
                while (iIntValue2 > arrayListO_0006.size() - 1) {
                    iIntValue2--;
                }
                if (iIntValue2 < 0) {
                    iIntValue2 = 0;
                }
                if (iIntValue == 0 && !O_0018.O_0004().O_0020() && ((p_0033.O_0005) p_0051.O_0001.O_0002().f881O_0002.get(0)).f914O_0006.isEmpty() && arrayList2.size() > 1) {
                    iIntValue = 1;
                }
                while (iIntValue3 > p_0051.O_0001.O_0002().O_0005(iIntValue, iIntValue2).size() - 1) {
                    iIntValue3--;
                }
                if (iIntValue3 < 0) {
                    iIntValue3 = 0;
                }
                livePlayActivity.O_0035();
                livePlayActivity.O_0032();
                LivePlayActivity.f2958O_0069.getClass();
                boolean zO_0004 = O_0015.O_0004(iIntValue, iIntValue2);
                O_0015 o_0015 = LivePlayActivity.f2958O_0069;
                o_0015.getClass();
                o_0015.O_0016(zO_0004, O_0015.O_0013(iIntValue, iIntValue2));
                O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = LivePlayActivity.f2958O_0069;
                if (zO_0004) {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.getClass();
                } else {
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f3067O_0001.O_0021(iIntValue, iIntValue2, iIntValue3, false);
                }
                O_0015.f3052O_0039 = iIntValue;
                O_0015.f3053O_0042 = iIntValue2;
                O_0015.f3054O_0047 = iIntValue3;
                O_0015.f3056O_0037 = O_0015.f3052O_0039;
                O_0015.f3057O_0044 = O_0015.f3053O_0042;
                O_0015.f3058O_0023 = O_0015.f3054O_0047;
                return;
            default:
                O_0018.O_0004().getClass();
                Date date = (Date) Hawk.get("epg_delete_time", null);
                if (date == null) {
                    z = false;
                } else {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(date.getTime());
                    if (calendar.get(5) == Calendar.getInstance().get(5)) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                int i2 = Calendar.getInstance().get(11);
                int iO_0001 = O_0061.O_0001();
                if (!z && i2 >= iO_0001) {
                    p_0023.O_0008 o_0008O_0005 = p_0023.O_0008.O_0005(livePlayActivity);
                    String str4 = O_0061.f1580O_0001.format(new Date());
                    o_0008O_0005.getClass();
                    if (!TextUtils.isEmpty(str4)) {
                        ReentrantLock reentrantLock = o_0008O_0005.f1381O_0001;
                        reentrantLock.lock();
                        try {
                            SQLiteDatabase writableDatabase = o_0008O_0005.getWritableDatabase();
                            if (writableDatabase != null) {
                                Cursor cursorRawQuery = writableDatabase.rawQuery("SELECT channel_key FROM epg_data WHERE date = ?", new String[]{str4});
                                while (cursorRawQuery.moveToNext()) {
                                    o_0008O_0005.f1382O_0002.remove(cursorRawQuery.getString(0));
                                }
                                cursorRawQuery.close();
                                writableDatabase.delete("epg_data", "date = ?", new String[]{str4});
                            }
                            reentrantLock.unlock();
                        } catch (Throwable th) {
                            reentrantLock.unlock();
                            throw th;
                        }
                    }
                    livePlayActivity.getClass();
                    LivePlayActivity.f2961O_0077.clear();
                    O_0018 o_0018O_00042 = O_0018.O_0004();
                    Date date2 = new Date();
                    o_0018O_00042.getClass();
                    Hawk.put("epg_delete_time", date2);
                    break;
                }
                if (O_0018.O_0004().O_0003() == 0) {
                    O_0011.O_0016(2, "EPG缓存已关闭，已跳过XML EPG缓存到本地");
                    return;
                }
                O_0018.O_0004().getClass();
                Date date3 = (Date) Hawk.get("epg_update_time", null);
                if (date3 == null) {
                    z2 = false;
                } else {
                    Calendar calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(date3.getTime());
                    if (calendar2.get(5) == Calendar.getInstance().get(5)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                int iO_00012 = O_0061.O_0001();
                int i3 = Calendar.getInstance().get(11);
                O_0018 o_0018O_00043 = O_0018.O_0004();
                Boolean bool = Boolean.FALSE;
                o_0018O_00043.getClass();
                boolean zBooleanValue = ((Boolean) Hawk.get("need_update_epg", bool)).booleanValue();
                if (!z2) {
                    O_0018 o_0018O_00044 = O_0018.O_0004();
                    Date date4 = new Date();
                    o_0018O_00044.getClass();
                    Hawk.put("epg_update_time", date4);
                    O_0018 o_0018O_00045 = O_0018.O_0004();
                    Boolean boolValueOf = Boolean.valueOf(i3 < iO_00012);
                    o_0018O_00045.getClass();
                    Hawk.put("need_update_epg", boolValueOf);
                } else {
                    if (!zBooleanValue || i3 < iO_00012) {
                        return;
                    }
                    O_0018.O_0004().getClass();
                    Hawk.put("need_update_epg", bool);
                }
                O_0018.O_0004().getClass();
                ArrayList<AddressItem> arrayList4 = (ArrayList) Hawk.get("live_epg_list", new ArrayList());
                if (arrayList4.isEmpty()) {
                    return;
                }
                for (AddressItem addressItem2 : arrayList4) {
                    String requestUrl = addressItem2.getRequestUrl();
                    if (!TextUtils.isEmpty(requestUrl)) {
                        if (TextUtils.isEmpty(addressItem2.getFormat())) {
                            addressItem2.setFormat((requestUrl.contains(".xml") || requestUrl.endsWith(".gz")) ? "XML" : "DIYP");
                        }
                        if ("XML".equals(addressItem2.getFormat()) && addressItem2.isSelected()) {
                            p_0023.O_0010.O_0009(addressItem2);
                        }
                    }
                }
                return;
        }
    }
}
