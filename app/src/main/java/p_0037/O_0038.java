package p_0037;

import android.text.TextUtils;
import android.util.Log;
import com.github.tvbox.osc.bean.AddressItem;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0038 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1165O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ AddressItem f1166O_0002;

    public /* synthetic */ O_0038(AddressItem addressItem, int i) {
        this.f1165O_0001 = i;
        this.f1166O_0002 = addressItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AddressItem addressItem = this.f1166O_0002;
        switch (this.f1165O_0001) {
            case 0:
                p_0023.O_0010.O_0009(addressItem);
                break;
            case 1:
                HashMap map = p_0023.O_0010.f1383O_0001;
                String liveUrl = addressItem.getLiveUrl();
                String strO_0005 = p_0023.O_0010.O_0005(addressItem);
                if (TextUtils.isEmpty(strO_0005) || strO_0005.trim().startsWith("<?xml")) {
                    p_0023.O_0011.O_0016(1, addressItem.getLiveUrlName() + " 获取数据为空");
                } else {
                    try {
                        JSONObject jSONObject = new JSONObject(strO_0005);
                        boolean zHas = jSONObject.has("storeHouse");
                        HashMap map2 = p_0023.O_0010.f1383O_0001;
                        if (zHas) {
                            ArrayList arrayList = (ArrayList) map2.get(liveUrl);
                            p_0023.O_0010.f1384O_0002 = arrayList;
                            if (arrayList == null || arrayList.isEmpty()) {
                                p_0023.O_0010.f1384O_0002 = new ArrayList();
                                p_0023.O_0010.O_0003(jSONObject.getJSONArray("storeHouse"), p_0023.O_0010.f1384O_0002);
                                map2.put(liveUrl, p_0023.O_0010.f1384O_0002);
                            }
                        } else if (jSONObject.has("urls")) {
                            ArrayList arrayList2 = (ArrayList) map2.get(liveUrl);
                            p_0023.O_0010.f1384O_0002 = arrayList2;
                            if (arrayList2 == null || arrayList2.isEmpty()) {
                                p_0023.O_0010.f1384O_0002 = new ArrayList();
                                p_0023.O_0010.O_0006(jSONObject.getJSONArray("urls"), p_0023.O_0010.f1384O_0002);
                                map2.put(liveUrl, p_0023.O_0010.f1384O_0002);
                            }
                        } else if (jSONObject.has("lives")) {
                            ArrayList arrayList3 = (ArrayList) map2.get(liveUrl);
                            p_0023.O_0010.f1384O_0002 = arrayList3;
                            if (arrayList3 == null || arrayList3.isEmpty()) {
                                p_0023.O_0010.f1384O_0002 = new ArrayList();
                                p_0023.O_0010.O_0002(jSONObject.getJSONArray("lives"), p_0023.O_0010.f1384O_0002);
                                map2.put(liveUrl, p_0023.O_0010.f1384O_0002);
                            }
                        }
                    } catch (Exception e) {
                        Log.e("tvbox json error", "error：" + e.getMessage());
                        return;
                    }
                }
                break;
            default:
                p_0023.O_0010.O_0009(addressItem);
                break;
        }
    }
}
