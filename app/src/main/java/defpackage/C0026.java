package defpackage;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.ByteArrayOutputStream;

/* JADX INFO: renamed from: ۠ۨۨۨ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0026 {

    /* JADX INFO: renamed from: ۟ۦۤۥۣ, reason: not valid java name and contains not printable characters */
    public static int f14 = 21;

    /* JADX INFO: renamed from: ۡۥۧ۠, reason: not valid java name and contains not printable characters */
    public static int m762() {
        return 56330 ^ C0025.m757((Object) "ۡۦ");
    }

    /* JADX INFO: renamed from: ۢۧ, reason: not valid java name and contains not printable characters */
    public static String m764(String str) {
        String string = "";
        int i = 0;
        String str2 = "";
        while (i < 15) {
            string = new StringBuffer().append(string).append(Integer.toHexString(i)).toString();
            String string2 = new StringBuffer().append(str2).append(((int) (Math.random() * ((double) 10))) ^ i).toString();
            i++;
            str2 = string2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length() / 2);
        for (int i2 = 0; i2 < str.length(); i2 += 2) {
            byteArrayOutputStream.write((string.indexOf(str.charAt(i2)) << 4) | string.indexOf(str.charAt(i2 + 1)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        String str3 = CmcdData.OBJECT_TYPE_AUDIO_ONLY;
        while (str3.length() > 0) {
            str3 = "";
            if ("".length() == 0) {
                str3 = CmcdData.OBJECT_TYPE_AUDIO_ONLY;
            }
        }
        int length = str3.length();
        int length2 = str2.length();
        for (int i3 = 0; i3 < length; i3++) {
            byteArray[i3] = (byte) (byteArray[i3] ^ str2.charAt(i3 % length2));
        }
        for (int length3 = 0; length3 < byteArray.length; length3 = "".length() + 1) {
        }
        return new String(byteArray);
    }

    /* JADX INFO: renamed from: ۢۡۤۧ, reason: not valid java name and contains not printable characters */
    public static String m763(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
