package p_0100;

import com.lzy.okgo.request.base.O_0005;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends p_0016.O_0001 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f1623O_0002;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O_0002(O_0005 o_0005, int i) {
        super(o_0005);
        this.f1623O_0002 = i;
    }

    @Override // p_0100.O_0001
    public final void O_0001() {
        switch (this.f1623O_0002) {
            case 0:
                p_0016.O_0001.O_0003(new p_0015.O_0001(this, 6));
                break;
            case 1:
                p_0016.O_0001.O_0003(new p_0015.O_0001(this, 7));
                break;
            case 2:
                p_0016.O_0001.O_0003(new p_0015.O_0001(this, 8));
                break;
            case 3:
                p_0016.O_0001.O_0003(new p_0015.O_0001(this, 9));
                break;
            default:
                p_0016.O_0001.O_0003(new p_0015.O_0001(this, 10));
                break;
        }
    }
}
