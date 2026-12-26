package p_0037;

import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.google.gson.JsonArray;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0047 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1243O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0044 f1244O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ AddressItem f1245O_0003;

    public /* synthetic */ O_0047(O_0044 o_0044, AddressItem addressItem, int i) {
        this.f1243O_0001 = i;
        this.f1244O_0002 = o_0044;
        this.f1245O_0003 = addressItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1243O_0001) {
            case 0:
                O_0044 o_0044 = this.f1244O_0002;
                o_0044.getClass();
                File file = new File(p_0023.O_0001.f1328O_0006, this.f1245O_0003.getItemId() + ".txt");
                if (file.exists()) {
                    file.delete();
                    o_0044.f1251O_0002.O_0053(0);
                }
                break;
            default:
                O_0044 o_00442 = this.f1244O_0002;
                o_00442.getClass();
                JsonArray jsonArray = new JsonArray();
                AddressItem addressItem = this.f1245O_0003;
                LivePlayActivity livePlayActivity = o_00442.f1251O_0002;
                p_0023.O_0010.O_0001(addressItem, true, livePlayActivity, jsonArray);
                livePlayActivity.O_0053(0);
                break;
        }
    }
}
