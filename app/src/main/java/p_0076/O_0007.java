package p_0076;

import android.content.Context;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.player.PlayerFactory;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 extends PlayerFactory {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f998O_0001;

    public /* synthetic */ O_0007(int i) {
        this.f998O_0001 = i;
    }

    @Override // xyz.doikki.videoplayer.player.PlayerFactory
    public final AbstractPlayer createPlayer(Context context) {
        switch (this.f998O_0001) {
            case 0:
                O_0001 o_0001 = new O_0001(context);
                o_0001.f980O_0001 = "";
                o_0001.f981O_0002 = "";
                o_0001.f982O_0003 = "";
                return o_0001;
            case 1:
                return new O_0008(context);
            default:
                return new O_0015(context);
        }
    }
}
