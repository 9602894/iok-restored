package androidx.media3.ui;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0017 implements com.google.common.base.O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2786O_0001;

    public /* synthetic */ O_0017(int i) {
        this.f2786O_0001 = i;
    }

    @Override // com.google.common.base.O_0021
    public final boolean apply(Object obj) {
        switch (this.f2786O_0001) {
            case 0:
                return SubtitleViewUtils.lambda$removeAllEmbeddedStyling$0(obj);
            default:
                return SubtitleViewUtils.lambda$removeEmbeddedFontSizes$1(obj);
        }
    }
}
