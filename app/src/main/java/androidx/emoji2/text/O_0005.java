package androidx.emoji2.text;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2233O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ FontRequestEmojiCompatConfig.FontRequestMetadataLoader f2234O_0002;

    public /* synthetic */ O_0005(FontRequestEmojiCompatConfig.FontRequestMetadataLoader fontRequestMetadataLoader, int i) {
        this.f2233O_0001 = i;
        this.f2234O_0002 = fontRequestMetadataLoader;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2233O_0001) {
            case 0:
                this.f2234O_0002.createMetadata();
                break;
            default:
                this.f2234O_0002.loadInternal();
                break;
        }
    }
}
