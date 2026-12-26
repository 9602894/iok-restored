package p_0007;

import p_0023.O_0018;
import android.text.TextUtils;
import androidx.media3.common.Format;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.drm.DrmSessionEventListener;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.preload.BasePreloadManager;
import androidx.media3.exoplayer.source.preload.PreloadException;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.O_0061;
import com.github.tvbox.osc.ui.dialog.O_0042;
import com.github.tvbox.osc.ui.dialog.O_0044;
import com.google.common.util.concurrent.O_0019;
import com.google.common.util.concurrent.O_0032;
import com.google.common.util.concurrent.O_0045;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.fourthline.cling.model.gena.GENASubscription;
import org.fourthline.cling.support.contentdirectory.DIDLParser;
import org.fourthline.cling.support.lastchange.EventedValue;
import org.fourthline.cling.support.model.item.Item;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0012 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f90O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f91O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f92O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f93O_0006;

    public /* synthetic */ O_0012(Object obj, int i, Object obj2, Object obj3) {
        this.f90O_0001 = i;
        this.f91O_0002 = obj;
        this.f92O_0003 = obj2;
        this.f93O_0006 = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        List<Item> items;
        switch (this.f90O_0001) {
            case 0:
                O_0014 this$0 = (O_0014) this.f91O_0002;
                kotlin.jvm.internal.O_0007.O_0005(this$0, "this$0");
                GENASubscription subscription = (GENASubscription) this.f92O_0003;
                kotlin.jvm.internal.O_0007.O_0005(subscription, "$subscription");
                this$0.f95O_0002.O_0002(subscription.getSubscriptionId(), (EventedValue) this.f93O_0006);
                return;
            case 1:
                ((p_0076.O_0008) this.f91O_0002).mPlayerEventListener.onVideoSizeChanged(((Integer) this.f92O_0003).intValue(), ((Integer) this.f93O_0006).intValue());
                return;
            case 2:
                String str = LivePlayActivity.f2957O_0094;
                ((LivePlayActivity) this.f91O_0002).O_0011((p_0033.O_0009) this.f92O_0003, 3, (Date) this.f93O_0006);
                return;
            case 3:
                String str2 = (String) this.f92O_0003;
                String str3 = LivePlayActivity.f2957O_0094;
                ((LivePlayActivity) this.f91O_0002).getClass();
                p_0033.O_0005 o_0005 = (p_0033.O_0005) this.f93O_0006;
                String str4 = o_0005.f936O_0028;
                if (str4 == null) {
                    str4 = o_0005.f924O_0011;
                }
                try {
                    try {
                        new JSONObject(str4);
                        JSONObject jSONObject = new JSONObject(str4);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            p_0056.O_0008.f1602O_0001.setDomainIp(next, jSONObject.getString(next));
                        }
                        return;
                    } catch (Exception unused) {
                        p_0056.O_0008.f1602O_0001.setDomainIp(str2, str4);
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    p_0023.O_0011.O_0016(1, "Host设置失败");
                    return;
                }
            case 4:
                String str5 = (String) this.f93O_0006;
                LivePlayActivity livePlayActivity = (LivePlayActivity) this.f91O_0002;
                com.android.cast.dlna.dmr.service.O_0002 o_0002 = livePlayActivity.f3006O_0086.f2807O_0003;
                if (o_0002 == null) {
                    kotlin.jvm.internal.O_0007.O_0010("avTransportControl");
                    throw null;
                }
                o_0002.O_0003(livePlayActivity);
                AddressItem addressItem = new AddressItem();
                addressItem.setLiveUrl((String) this.f92O_0003);
                String title = "精彩视频";
                try {
                    if (!TextUtils.isEmpty(str5) && (items = new DIDLParser().parse(str5).getItems()) != null && !items.isEmpty()) {
                        title = items.get(0).getTitle();
                    }
                    break;
                } catch (Exception unused2) {
                }
                addressItem.setLiveUrlName(title);
                O_0042 o_0042 = LivePlayActivity.O_0082;
                if (o_0042.f3302O_0031 == null) {
                    o_0042.f3302O_0031 = new O_0061(livePlayActivity);
                }
                ArrayList arrayList = p_0023.O_0001.f1340O_0016;
                arrayList.add(addressItem);
                livePlayActivity.O_0053(4);
                LivePlayActivity.O_0082.f3302O_0031.f3191O_0003.O_0002(p_0051.O_0001.O_0002().f883O_0006);
                LivePlayActivity.O_0082.f3302O_0031.f3193O_0005.scrollToPosition(arrayList.indexOf(addressItem));
                LivePlayActivity.O_0082.f3302O_0031.f3191O_0003.O_0001(((p_0033.O_0005) p_0051.O_0001.O_0002().f883O_0006.get(0)).f914O_0006.size() - 1);
                return;
            case 5:
                Util.lambda$transformFutureAsync$2((O_0032) this.f91O_0002, (O_0045) this.f92O_0003, (O_0019) this.f93O_0006);
                return;
            case 6:
                Util.lambda$postOrRunWithCompletion$0((O_0045) this.f91O_0002, (Runnable) this.f92O_0003, this.f93O_0006);
                return;
            case 7:
                ((AudioRendererEventListener.EventDispatcher) this.f91O_0002).lambda$inputFormatChanged$2((Format) this.f92O_0003, (DecoderReuseEvaluation) this.f93O_0006);
                return;
            case 8:
                ((DrmSessionEventListener.EventDispatcher) this.f91O_0002).lambda$drmSessionManagerError$2((DrmSessionEventListener) this.f92O_0003, (Exception) this.f93O_0006);
                return;
            case 9:
                ((BasePreloadManager) this.f91O_0002).lambda$onPreloadError$4((PreloadException) this.f92O_0003, (MediaSource) this.f93O_0006);
                return;
            case 10:
                O_0044 o_0044 = (O_0044) this.f91O_0002;
                o_0044.getClass();
                ArrayList arrayList2 = new ArrayList((LinkedHashSet) this.f92O_0003);
                p_0037.O_0044 o_00442 = (p_0037.O_0044) this.f93O_0006;
                ArrayList arrayList3 = o_00442.f1254O_0005;
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                o_00442.notifyDataSetChanged();
                O_0018.O_0004().getClass();
                O_0018.O_0083(arrayList2);
                p_0023.O_0011.O_0016(0, "已全部添加至订阅列表");
                o_0044.dismiss();
                return;
            default:
                Object[] objArr = (Object[]) this.f91O_0002;
                com.quickjs.O_0011 o_0011 = (com.quickjs.O_0011) this.f92O_0003;
                RuntimeException[] runtimeExceptionArr = (RuntimeException[]) this.f93O_0006;
                try {
                    objArr[0] = o_0011.run();
                    break;
                } catch (RuntimeException e2) {
                    runtimeExceptionArr[0] = e2;
                }
                synchronized (objArr) {
                    objArr[1] = Boolean.TRUE;
                    objArr.notifyAll();
                    break;
                }
                return;
        }
    }
}
