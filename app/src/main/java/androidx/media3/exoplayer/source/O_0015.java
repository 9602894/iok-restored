package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;
import androidx.media3.datasource.DataSource;
import com.google.common.base.O_0026;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0015 implements O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2652O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2653O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2654O_0003;

    public /* synthetic */ O_0015(Object obj, Object obj2, int i) {
        this.f2652O_0001 = i;
        this.f2653O_0002 = obj;
        this.f2654O_0003 = obj2;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2652O_0001) {
            case 0:
                return ProgressiveMediaSource.Factory.lambda$setDownloadExecutor$1((O_0026) this.f2653O_0002, (Consumer) this.f2654O_0003);
            case 1:
                return SingleSampleMediaSource.Factory.lambda$setDownloadExecutor$0((O_0026) this.f2653O_0002, (Consumer) this.f2654O_0003);
            default:
                return ((DefaultMediaSourceFactory.DelegateFactoryLoader) this.f2653O_0002).lambda$loadSupplier$4((DataSource.Factory) this.f2654O_0003);
        }
    }
}
