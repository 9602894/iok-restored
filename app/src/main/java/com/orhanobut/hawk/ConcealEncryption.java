package com.orhanobut.hawk;

import p_0007.O_0009;
import p_0015.O_0008;
import p_0050.O_0006;
import p_0061.O_0001;
import p_0061.O_0002;
import p_0061.O_0003;
import android.content.Context;
import android.util.Base64;
import com.facebook.crypto.cipher.NativeGCMCipher;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
class ConcealEncryption implements Encryption {
    private final O_0001 crypto;

    public ConcealEncryption(Context context) {
        p_0050.O_0001 o_0001;
        O_0002 o_0002 = O_0002.KEY_256;
        O_0006 o_0006 = new O_0006(context, o_0002);
        synchronized (p_0050.O_0001.class) {
            try {
                if (p_0050.O_0001.f839O_0003 == null) {
                    p_0050.O_0001.f839O_0003 = new p_0050.O_0001(0);
                }
                o_0001 = p_0050.O_0001.f839O_0003;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.crypto = new O_0001(o_0006, (p_0070.O_0002) o_0001.f841O_0002, o_0002);
    }

    @Override // com.orhanobut.hawk.Encryption
    public String decrypt(String str, String str2) throws IOException {
        byte[] bytes = str.getBytes(O_0003.f851O_0002);
        O_0003 o_0003 = new O_0003();
        o_0003.f852O_0001 = bytes;
        byte[] bArrDecode = Base64.decode(str2, 2);
        O_0001 o_0001 = this.crypto;
        o_0001.getClass();
        int length = bArrDecode.length;
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
        O_0008 o_0008 = o_0001.f849O_0002;
        byte b = (byte) byteArrayInputStream.read();
        byte b2 = (byte) byteArrayInputStream.read();
        boolean z = b == 1;
        String strO_0005 = p_0008.O_0001.O_0005(b, "Unexpected crypto version ");
        if (!z) {
            throw new IOException(strO_0005);
        }
        O_0002 o_0002 = (O_0002) o_0008.f234O_0006;
        boolean z2 = b2 == o_0002.cipherId;
        String strO000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = p_0008.O_0001.O_0005(b2, "Unexpected cipher ID ");
        if (!z2) {
            throw new IOException(strO000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1);
        }
        byte[] bArr = new byte[o_0002.ivLength];
        new DataInputStream(byteArrayInputStream).readFully(bArr);
        NativeGCMCipher nativeGCMCipher = new NativeGCMCipher((p_0070.O_0002) o_0008.f232O_0002);
        nativeGCMCipher.O_0002(((O_0009) o_0008.f233O_0003).O_0016(), bArr);
        byte[] bArr2 = o_0003.f852O_0001;
        nativeGCMCipher.O_0007(new byte[]{b}, 1);
        nativeGCMCipher.O_0007(new byte[]{b2}, 1);
        nativeGCMCipher.O_0007(bArr2, bArr2.length);
        p_0057.O_0002 o_00022 = new p_0057.O_0002(byteArrayInputStream, nativeGCMCipher, o_0002.tagLength);
        O_0002 o_00023 = (O_0002) o_0008.f234O_0006;
        p_0057.O_0001 o_00012 = new p_0057.O_0001(length - ((o_00023.ivLength + 2) + o_00023.tagLength));
        byte[] bArr3 = new byte[1024];
        while (true) {
            int i = o_00022.read(bArr3, 0, 1024);
            if (i == -1) {
                o_00022.close();
                return new String(o_00012.O_0002());
            }
            o_00012.write(bArr3, 0, i);
        }
    }

    @Override // com.orhanobut.hawk.Encryption
    public String encrypt(String str, String str2) throws IOException {
        byte[] bytes = str.getBytes(O_0003.f851O_0002);
        O_0003 o_0003 = new O_0003();
        o_0003.f852O_0001 = bytes;
        O_0001 o_0001 = this.crypto;
        byte[] bytes2 = str2.getBytes();
        o_0001.getClass();
        int length = bytes2.length;
        O_0008 o_0008 = o_0001.f849O_0002;
        O_0002 o_0002 = (O_0002) o_0008.f234O_0006;
        p_0057.O_0001 o_00012 = new p_0057.O_0001(o_0002.ivLength + 2 + o_0002.tagLength + length);
        o_00012.write(1);
        O_0002 o_00022 = (O_0002) o_0008.f234O_0006;
        o_00012.write(o_00022.cipherId);
        O_0009 o_0009 = (O_0009) o_0008.f233O_0003;
        O_0006 o_0006 = (O_0006) o_0009.f82O_0002;
        byte[] bArr = new byte[o_0006.f843O_0001.ivLength];
        o_0006.f845O_0003.nextBytes(bArr);
        O_0009.O_0007("IV", ((O_0002) o_0009.f83O_0003).ivLength, bArr);
        NativeGCMCipher nativeGCMCipher = new NativeGCMCipher((p_0070.O_0002) o_0008.f232O_0002);
        nativeGCMCipher.O_0005(o_0009.O_0016(), bArr);
        o_00012.write(bArr);
        byte b = o_00022.cipherId;
        byte[] bArr2 = o_0003.f852O_0001;
        nativeGCMCipher.O_0007(new byte[]{1}, 1);
        nativeGCMCipher.O_0007(new byte[]{b}, 1);
        nativeGCMCipher.O_0007(bArr2, bArr2.length);
        p_0057.O_0003 o_00032 = new p_0057.O_0003(o_00012, nativeGCMCipher, o_00022.tagLength);
        o_00032.write(bytes2, 0, bytes2.length);
        o_00032.close();
        return Base64.encodeToString(o_00012.O_0002(), 2);
    }

    @Override // com.orhanobut.hawk.Encryption
    public boolean init() {
        O_0001 o_0001 = this.crypto;
        o_0001.getClass();
        try {
            o_0001.f848O_0001.O_0001();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
