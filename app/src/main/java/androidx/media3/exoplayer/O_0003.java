package androidx.media3.exoplayer;

import android.media.AudioManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0003 implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ AudioFocusManager f2334O_0001;

    public /* synthetic */ O_0003(AudioFocusManager audioFocusManager) {
        this.f2334O_0001 = audioFocusManager;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
        this.f2334O_0001.handlePlatformAudioFocusChange(i);
    }
}
