package p_0018;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class O_0055 implements O_0021 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0055 f541O_0002 = new O_0055(0);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f542O_0001;

    public /* synthetic */ O_0055(int i) {
        this.f542O_0001 = i;
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        switch (this.f542O_0001) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, p_0004.O_0013 o_0013) {
        switch (this.f542O_0001) {
            case 0:
                return new O_0018(new p_0043.O_0002(obj), new O_0006(obj, 1));
            case 1:
                File file = (File) obj;
                return new O_0018(new p_0043.O_0002(file), new O_0006(file, 0));
            default:
                return null;
        }
    }
}
