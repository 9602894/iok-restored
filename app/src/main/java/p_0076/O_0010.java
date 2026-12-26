package p_0076;

import android.content.Context;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.player.PlayerFactory;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 extends PlayerFactory {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f996O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ String f997O_0002;

    public /* synthetic */ O_0010(String str, int i) {
        this.f996O_0001 = i;
        this.f997O_0002 = str;
    }

    @Override // xyz.doikki.videoplayer.player.PlayerFactory
    public final AbstractPlayer createPlayer(Context context) {
        switch (this.f996O_0001) {
            case 0:
                return new O_0003(context, 1, this.f997O_0002);
            default:
                return new O_0003(context, 0, this.f997O_0002);
        }
    }
}
