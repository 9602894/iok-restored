package androidx.media3.ui;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements View.OnClickListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2766O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2767O_0002;

    public /* synthetic */ O_0003(Object obj, int i) {
        this.f2766O_0001 = i;
        this.f2767O_0002 = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f2766O_0001) {
            case 0:
                ((PlayerControlView.AudioTrackSelectionAdapter) this.f2767O_0002).lambda$onBindViewHolderAtZeroPosition$0(view);
                break;
            case 1:
                ((PlayerControlView.SettingViewHolder) this.f2767O_0002).lambda$new$0(view);
                break;
            case 2:
                ((PlayerControlView.TextTrackSelectionAdapter) this.f2767O_0002).lambda$onBindViewHolderAtZeroPosition$0(view);
                break;
            case 3:
                ((PlayerControlViewLayoutManager) this.f2767O_0002).onOverflowButtonClick(view);
                break;
            default:
                ((PlayerControlView) this.f2767O_0002).onFullscreenButtonClicked(view);
                break;
        }
    }
}
