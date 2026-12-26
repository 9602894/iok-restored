package p_0110;

import p_0024.O_0021;
import java.util.Random;
import org.eclipse.jetty.http.O_0008;
import org.eclipse.jetty.http.O_0010;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 extends ThreadLocal {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1689O_0001;

    public /* synthetic */ O_0002(int i) {
        this.f1689O_0001 = i;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f1689O_0001) {
            case 0:
                return new Random();
            case 1:
                return new O_0021();
            case 2:
                return new p_0080.O_0003();
            case 3:
                return new O_0008();
            default:
                return new O_0010();
        }
    }
}
