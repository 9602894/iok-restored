package p_0033;

import p_0023.O_0018;
import com.github.tvbox.osc.bean.ShortcutsMenuItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0014 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f968O_0001;

    public /* synthetic */ O_0014(int i) {
        this.f968O_0001 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f968O_0001) {
            case 0:
                ShortcutsMenuItem.lambda$static$0();
                break;
            case 1:
                ShortcutsMenuItem.lambda$static$4();
                break;
            case 2:
                ShortcutsMenuItem.lambda$static$5();
                break;
            case 3:
                ShortcutsMenuItem.lambda$static$6();
                break;
            case 4:
                ShortcutsMenuItem.lambda$static$7();
                break;
            case 5:
                ShortcutsMenuItem.lambda$static$8();
                break;
            case 6:
                ShortcutsMenuItem.lambda$static$9();
                break;
            case 7:
                ShortcutsMenuItem.lambda$static$10();
                break;
            case 8:
                ShortcutsMenuItem.lambda$static$11();
                break;
            case 9:
                ShortcutsMenuItem.lambda$static$12();
                break;
            case 10:
                ShortcutsMenuItem.lambda$static$13();
                break;
            case 11:
                ShortcutsMenuItem.lambda$static$14();
                break;
            case 12:
                ShortcutsMenuItem.lambda$static$15();
                break;
            case 13:
                ShortcutsMenuItem.lambda$static$1();
                break;
            case 14:
                ShortcutsMenuItem.lambda$static$2();
                break;
            case 15:
                ShortcutsMenuItem.lambda$static$3();
                break;
            case 16:
                LivePlayActivity.f2960O_0092.setVisibility(8);
                break;
            default:
                try {
                    O_0018.O_0004().getClass();
                    p_0023.O_0014.f1390O_0006 = new JSONObject((String) Hawk.get("cacheData", "{}"));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator<String> itKeys = p_0023.O_0014.f1390O_0006.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        long j = p_0023.O_0014.f1390O_0006.getJSONObject(next).getLong("time");
                        if (j != 0 && j < jCurrentTimeMillis) {
                            p_0023.O_0014.f1390O_0006.remove(next);
                        }
                    }
                    O_0018 o_0018O_0004 = O_0018.O_0004();
                    String string = p_0023.O_0014.f1390O_0006.toString();
                    o_0018O_0004.getClass();
                    Hawk.put("cacheData", string);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
        }
    }
}
