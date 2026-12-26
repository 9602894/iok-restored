package p_0018;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f478O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f479O_0002;

    public /* synthetic */ O_0003(Object obj, int i) {
        this.f478O_0001 = i;
        this.f479O_0002 = obj;
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        switch (this.f478O_0001) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        switch (this.f478O_0001) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new O_0018(new p_0043.O_0002(bArr), new O_0015(bArr, (O_0041) this.f479O_0002, 1));
            case 1:
                return new O_0018(new p_0043.O_0002(obj), new p_0011.O_0002(1, obj.toString(), (O_0041) this.f479O_0002));
            default:
                File file = (File) obj;
                return new O_0018(new p_0043.O_0002(file), new p_0011.O_0002(2, file, (O_0041) this.f479O_0002));
        }
    }
}
