package p_0012;

import com.android.cast.dlna.dmr.DLNARendererService;
import kotlin.jvm.internal.O_0007;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.support.lastchange.LastChangeAwareServiceManager;
import org.fourthline.cling.support.lastchange.LastChangeParser;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends LastChangeAwareServiceManager {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f101O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ DLNARendererService f102O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O_0003(LocalService localService, DLNARendererService dLNARendererService, LastChangeParser lastChangeParser, int i) {
        super(localService, lastChangeParser);
        this.f101O_0001 = i;
        this.f102O_0002 = dLNARendererService;
    }

    @Override // org.fourthline.cling.model.DefaultServiceManager
    public final Object createServiceInstance() {
        switch (this.f101O_0001) {
            case 0:
                com.android.cast.dlna.dmr.service.O_0002 o_0002 = this.f102O_0002.f2807O_0003;
                if (o_0002 != null) {
                    return new com.android.cast.dlna.dmr.service.O_0003(o_0002);
                }
                O_0007.O_0010("avTransportControl");
                throw null;
            default:
                p_0007.O_0005 o_0005 = this.f102O_0002.f2808O_0006;
                if (o_0005 != null) {
                    return new com.android.cast.dlna.dmr.service.O_0006(o_0005);
                }
                O_0007.O_0010("audioControl");
                throw null;
        }
    }
}
