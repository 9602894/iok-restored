package p_0061;

/* JADX INFO: loaded from: classes.dex */
public enum O_0002 {
    KEY_128((byte) 1, 16),
    KEY_256((byte) 2, 32);

    public final byte cipherId;
    public final int keyLength;
    public final int ivLength = 12;
    public final int tagLength = 16;

    O_0002(byte b, int i) {
        this.cipherId = b;
        this.keyLength = i;
    }
}
