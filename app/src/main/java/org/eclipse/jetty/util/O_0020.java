package org.eclipse.jetty.util;

import java.io.IOException;
import java.util.Properties;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0020 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final byte[] f4496O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final byte[] f4497O_0009;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Appendable f4498O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f4499O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f4500O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final StringBuilder f4501O_0006;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        p_0034.O_0003.O_0001(O_0020.class.getName());
        f4496O_0005 = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 9, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 10, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 3, 3, 11, 6, 6, 6, 5, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};
        f4497O_0009 = new byte[]{0, 12, 24, 36, 60, 96, 84, 12, 12, 12, 48, 72, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 0, 12, 12, 12, 12, 12, 0, 12, 0, 12, 12, 12, 24, 12, 12, 12, 12, 12, 24, 12, 24, 12, 12, 12, 12, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 12, 12, 24, 12, 12, 12, 12, 12, 12, 12, 12, 12, 36, 12, 36, 12, 12, 12, 36, 12, 12, 12, 12, 12, 36, 12, 36, 12, 12, 12, 36, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};
    }

    public O_0020(int i) {
        StringBuilder sb = new StringBuilder(64);
        this.f4499O_0002 = 0;
        this.f4498O_0001 = sb;
        this.f4501O_0006 = sb;
    }

    public final void O_0001(byte b) {
        try {
            O_0002(b);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Appendable, java.lang.Object] */
    public final void O_0002(byte b) throws IOException {
        var r2 = this.f4498O_0001;
        if (b > 0 && this.f4499O_0002 == 0) {
            r2.append((char) (b & 255));
            return;
        }
        int i = b & 255;
        byte b2 = f4496O_0005[i];
        int i2 = this.f4499O_0002;
        int i3 = i2 == 0 ? i & (255 >> b2) : (b & 63) | (this.f4500O_0003 << 6);
        this.f4500O_0003 = i3;
        byte b3 = f4497O_0009[i2 + b2];
        if (b3 == 0) {
            this.f4499O_0002 = b3;
            if (i3 < 55296) {
                r2.append((char) i3);
                return;
            }
            for (char c : Character.toChars(i3)) {
                r2.append(c);
            }
            return;
        }
        if (b3 != 12) {
            this.f4499O_0002 = b3;
            return;
        }
        StringBuilder sb = new StringBuilder("byte ");
        int i4 = O_0018.f4494O_0001;
        byte[] bArr = {b};
        StringBuilder sb2 = new StringBuilder();
        int i5 = bArr[0] & 255;
        int i6 = (i5 / 16) % 16;
        int i7 = i6 + 48;
        if (i7 > 57) {
            i7 = i6 + 55;
        }
        sb2.append((char) i7);
        int i8 = i5 % 16;
        int i9 = i8 + 48;
        if (i9 > 57) {
            i9 = i8 + 87;
        }
        sb2.append((char) i9);
        sb.append(sb2.toString());
        sb.append(" in state ");
        sb.append(this.f4499O_0002 / 12);
        String string = sb.toString();
        this.f4500O_0003 = 0;
        this.f4499O_0002 = 0;
        r2.append((char) 65533);
        throw new O_0019(string);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Appendable, java.lang.Object] */
    public final void O_0003() {
        if (this.f4499O_0002 == 0) {
            return;
        }
        this.f4500O_0003 = 0;
        this.f4499O_0002 = 0;
        try {
            this.f4498O_0001.append((char) 65533);
            throw new O_0019("incomplete UTF8 sequence");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public final void O_0006() {
        this.f4499O_0002 = 0;
        this.f4501O_0006.setLength(0);
    }

    public final String toString() {
        O_0003();
        return this.f4501O_0006.toString();
    }
}
