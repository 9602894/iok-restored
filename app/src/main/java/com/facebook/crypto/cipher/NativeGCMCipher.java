package com.facebook.crypto.cipher;

import p_0050.O_0003;
import p_0086.O_0001;
import p_0070.O_0002;

/* JADX INFO: loaded from: classes.dex */
@O_0001
public class NativeGCMCipher {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public p_0083.O_0001 f2951O_0001 = p_0083.O_0001.UNINITIALIZED;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0002 f2952O_0002;

    @O_0001
    private long mCtxPtr;

    public NativeGCMCipher(O_0002 o_0002) {
        this.f2952O_0002 = o_0002;
    }

    private native int nativeDecryptFinal(byte[] bArr, int i);

    private native int nativeDecryptInit(byte[] bArr, byte[] bArr2);

    private native int nativeDestroy();

    private native int nativeEncryptFinal(byte[] bArr, int i);

    private native int nativeEncryptInit(byte[] bArr, byte[] bArr2);

    private static native int nativeFailure();

    private native int nativeGetCipherBlockSize();

    private native int nativeUpdate(byte[] bArr, int i, int i2, byte[] bArr2, int i3);

    private native int nativeUpdateAad(byte[] bArr, int i);

    public final void O_0001(byte[] bArr, int i) throws p_0083.O_0002 {
        O_0003.O_0010(this.f2951O_0001 == p_0083.O_0001.DECRYPT_INITIALIZED, "Cipher has not been initialized");
        this.f2951O_0001 = p_0083.O_0001.DECRYPT_FINALIZED;
        if (nativeDecryptFinal(bArr, i) == nativeFailure()) {
            throw new p_0083.O_0002("The message could not be decrypted successfully.It has either been tampered with or the wrong resource is being decrypted.");
        }
    }

    public final void O_0002(byte[] bArr, byte[] bArr2) throws p_0083.O_0002 {
        O_0003.O_0010(this.f2951O_0001 == p_0083.O_0001.UNINITIALIZED, "Cipher has already been initialized");
        this.f2952O_0002.O_0001();
        if (nativeDecryptInit(bArr, bArr2) == nativeFailure()) {
            throw new p_0083.O_0002("decryptInit");
        }
        this.f2951O_0001 = p_0083.O_0001.DECRYPT_INITIALIZED;
    }

    public final void O_0003() throws p_0083.O_0002 {
        p_0083.O_0001 o_0001 = this.f2951O_0001;
        O_0003.O_0010(o_0001 == p_0083.O_0001.DECRYPT_FINALIZED || o_0001 == p_0083.O_0001.ENCRYPT_FINALIZED, "Cipher has not been finalized");
        if (nativeDestroy() == nativeFailure()) {
            throw new p_0083.O_0002("destroy");
        }
        this.f2951O_0001 = p_0083.O_0001.UNINITIALIZED;
    }

    public final void O_0006(byte[] bArr, int i) throws p_0083.O_0002 {
        O_0003.O_0010(this.f2951O_0001 == p_0083.O_0001.ENCRYPT_INITIALIZED, "Cipher has not been initialized");
        this.f2951O_0001 = p_0083.O_0001.ENCRYPT_FINALIZED;
        if (nativeEncryptFinal(bArr, i) == nativeFailure()) {
            throw new p_0083.O_0002(p_0008.O_0001.O_0005(i, "encryptFinal: "));
        }
    }

    public final void O_0005(byte[] bArr, byte[] bArr2) throws p_0083.O_0002 {
        O_0003.O_0010(this.f2951O_0001 == p_0083.O_0001.UNINITIALIZED, "Cipher has already been initialized");
        this.f2952O_0002.O_0001();
        if (nativeEncryptInit(bArr, bArr2) == nativeFailure()) {
            throw new p_0083.O_0002("encryptInit");
        }
        this.f2951O_0001 = p_0083.O_0001.ENCRYPT_INITIALIZED;
    }

    public final void O_0009() {
        p_0083.O_0001 o_0001 = this.f2951O_0001;
        O_0003.O_0010(o_0001 == p_0083.O_0001.DECRYPT_INITIALIZED || o_0001 == p_0083.O_0001.ENCRYPT_INITIALIZED, "Cipher has not been initialized");
    }

    public final int O_0008() {
        O_0009();
        return nativeGetCipherBlockSize();
    }

    public final int O_0010(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws p_0083.O_0002 {
        O_0009();
        int iNativeUpdate = nativeUpdate(bArr, i, i2, bArr2, i3);
        if (iNativeUpdate >= 0) {
            return iNativeUpdate;
        }
        StringBuilder sbO_0016 = p_0008.O_0001.O_0016(i, i2, "update: Offset = ", "; DataLen = ", "; Result = ");
        sbO_0016.append(iNativeUpdate);
        throw new p_0083.O_0002(sbO_0016.toString());
    }

    public final void O_0007(byte[] bArr, int i) throws p_0083.O_0002 {
        O_0009();
        if (nativeUpdateAad(bArr, i) < 0) {
            throw new p_0083.O_0002(p_0008.O_0001.O_0005(i, "updateAAd: DataLen = "));
        }
    }
}
