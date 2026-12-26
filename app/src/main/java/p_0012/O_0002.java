package p_0012;

import com.android.cast.dlna.dmr.DLNARendererService;
import org.fourthline.cling.android.AndroidUpnpServiceImpl;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 extends AndroidUpnpServiceImpl.Binder implements O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ DLNARendererService f100O_0001;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0002(DLNARendererService dLNARendererService) {
        dLNARendererService.super();
        this.f100O_0001 = dLNARendererService;
    }
}
