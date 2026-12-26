package p_0110;

import java.util.Random;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 extends O_0001 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0002 f1690O_0002 = new O_0002(0);

    @Override // p_0110.O_0001
    public final Random O_0001() {
        Object obj = this.f1690O_0002.get();
        O_0007.O_0006(obj, "implStorage.get()");
        return (Random) obj;
    }
}
