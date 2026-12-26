package p_0160;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends p_0110.O_0001 {
    @Override // p_0110.O_0001
    public final Random O_0001() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        O_0007.O_0006(threadLocalRandomCurrent, "current()");
        return threadLocalRandomCurrent;
    }

    @Override // p_0110.O_0009
    public final double nextDouble(double d) {
        return ThreadLocalRandom.current().nextDouble(d);
    }

    @Override // p_0110.O_0009
    public final int nextInt(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // p_0110.O_0009
    public final long nextLong(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    @Override // p_0110.O_0009
    public final long nextLong(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }
}
