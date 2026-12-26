package androidx.media3.exoplayer.source;

import androidx.media3.common.util.Consumer;
import androidx.media3.extractor.SeekMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0004 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2648O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2649O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f2650O_0003;

    public /* synthetic */ O_0004(Object obj, Object obj2, int i) {
        this.f2648O_0001 = i;
        this.f2649O_0002 = obj;
        this.f2650O_0003 = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2648O_0001) {
            case 0:
                ((ProgressiveMediaPeriod) this.f2649O_0002).lambda$seekMap$1((SeekMap) this.f2650O_0003);
                break;
            default:
                ((Consumer) this.f2649O_0002).accept((MediaSourceEventListener) this.f2650O_0003);
                break;
        }
    }
}
