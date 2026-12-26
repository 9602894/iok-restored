package p_0110;

import java.io.Serializable;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 extends O_0009 implements Serializable {
    public O_0005(kotlin.jvm.internal.O_0005 o_0005) {
    }

    private final Object writeReplace() {
        return O_0006.INSTANCE;
    }

    @Override // p_0110.O_0009
    public int nextBits(int i) {
        return O_0009.f1691O_0001.nextBits(i);
    }

    @Override // p_0110.O_0009
    public boolean nextBoolean() {
        return O_0009.f1691O_0001.nextBoolean();
    }

    @Override // p_0110.O_0009
    public byte[] nextBytes(byte[] array) {
        O_0007.O_0005(array, "array");
        return O_0009.f1691O_0001.nextBytes(array);
    }

    @Override // p_0110.O_0009
    public double nextDouble() {
        return O_0009.f1691O_0001.nextDouble();
    }

    @Override // p_0110.O_0009
    public float nextFloat() {
        return O_0009.f1691O_0001.nextFloat();
    }

    @Override // p_0110.O_0009
    public int nextInt() {
        return O_0009.f1691O_0001.nextInt();
    }

    @Override // p_0110.O_0009
    public long nextLong() {
        return O_0009.f1691O_0001.nextLong();
    }

    @Override // p_0110.O_0009
    public byte[] nextBytes(int i) {
        return O_0009.f1691O_0001.nextBytes(i);
    }

    @Override // p_0110.O_0009
    public double nextDouble(double d) {
        return O_0009.f1691O_0001.nextDouble(d);
    }

    @Override // p_0110.O_0009
    public int nextInt(int i) {
        return O_0009.f1691O_0001.nextInt(i);
    }

    @Override // p_0110.O_0009
    public long nextLong(long j) {
        return O_0009.f1691O_0001.nextLong(j);
    }

    @Override // p_0110.O_0009
    public byte[] nextBytes(byte[] array, int i, int i2) {
        O_0007.O_0005(array, "array");
        return O_0009.f1691O_0001.nextBytes(array, i, i2);
    }

    @Override // p_0110.O_0009
    public double nextDouble(double d, double d2) {
        return O_0009.f1691O_0001.nextDouble(d, d2);
    }

    @Override // p_0110.O_0009
    public int nextInt(int i, int i2) {
        return O_0009.f1691O_0001.nextInt(i, i2);
    }

    @Override // p_0110.O_0009
    public long nextLong(long j, long j2) {
        return O_0009.f1691O_0001.nextLong(j, j2);
    }
}
