package androidx.media3.exoplayer.analytics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0031 implements com.google.common.base.O_0026 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2517O_0001;

    public /* synthetic */ O_0031(int i) {
        this.f2517O_0001 = i;
    }

    @Override // com.google.common.base.O_0026
    public final Object get() {
        switch (this.f2517O_0001) {
            case 0:
                return DefaultPlaybackSessionManager.generateDefaultSessionId();
            default:
                throw new IllegalStateException();
        }
    }
}
