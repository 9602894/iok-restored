package p_0110;

import java.util.Random;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 extends O_0009 {
    public abstract Random O_0001();

    @Override // p_0110.O_0009
    public final int nextBits(int i) {
        return ((-i) >> 31) & (O_0001().nextInt() >>> (32 - i));
    }

    @Override // p_0110.O_0009
    public final boolean nextBoolean() {
        return O_0001().nextBoolean();
    }

    @Override // p_0110.O_0009
    public final byte[] nextBytes(byte[] array) {
        O_0007.O_0005(array, "array");
        O_0001().nextBytes(array);
        return array;
    }

    @Override // p_0110.O_0009
    public final double nextDouble() {
        return O_0001().nextDouble();
    }

    @Override // p_0110.O_0009
    public final float nextFloat() {
        return O_0001().nextFloat();
    }

    @Override // p_0110.O_0009
    public final int nextInt() {
        return O_0001().nextInt();
    }

    @Override // p_0110.O_0009
    public final long nextLong() {
        return O_0001().nextLong();
    }

    @Override // p_0110.O_0009
    public final int nextInt(int i) {
        return O_0001().nextInt(i);
    }
}
