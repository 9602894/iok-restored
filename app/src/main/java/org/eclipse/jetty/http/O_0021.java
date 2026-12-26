package org.eclipse.jetty.http;

import java.io.IOException;
import java.net.URI;

/* JADX INFO: loaded from: classes2.dex */
public class O_0021 {

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public static final byte[] f4367O_0011 = new byte[0];

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public String f4369O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f4370O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f4371O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f4372O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f4373O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f4374O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public int f4375O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public int f4376O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public int f4377O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public int f4378O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public int f4379O_0013;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public byte[] f4368O_0001 = f4367O_0011;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final org.eclipse.jetty.util.O_0020 f4380O_0004 = new org.eclipse.jetty.util.O_0020(0);

    public O_0021() {
    }

    public String O_0001() {
        int i = this.f4375O_0010;
        int i2 = this.f4376O_0007;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        boolean z = false;
        while (true) {
            int i4 = this.f4376O_0007;
            org.eclipse.jetty.util.O_0020 o_0020 = this.f4380O_0004;
            if (i >= i4) {
                return !z ? O_0012(this.f4375O_0010, i3) : o_0020.toString();
            }
            byte b = this.f4368O_0001[i];
            if (b == 37) {
                if (!z) {
                    o_0020.O_0006();
                    byte[] bArr = this.f4368O_0001;
                    int i5 = this.f4375O_0010;
                    int i6 = (i - i5) + i5;
                    while (i5 < i6) {
                        try {
                            o_0020.O_0002(bArr[i5]);
                            i5++;
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    z = true;
                }
                int i7 = i + 2;
                int i8 = this.f4376O_0007;
                if (i7 >= i8) {
                    throw new IllegalArgumentException("Bad % encoding: " + this);
                }
                byte[] bArr2 = this.f4368O_0001;
                int i9 = i + 1;
                if (bArr2[i9] == 117) {
                    i += 5;
                    if (i >= i8) {
                        throw new IllegalArgumentException("Bad %u encoding: " + this);
                    }
                    try {
                        String str = new String(Character.toChars(org.eclipse.jetty.util.O_0018.O_0002(i7, 4, 16, bArr2)));
                        o_0020.O_0003();
                        o_0020.f4501O_0006.append(str);
                    } catch (Exception e2) {
                        throw new RuntimeException(e2);
                    }
                } else {
                    o_0020.O_0001((byte) (org.eclipse.jetty.util.O_0018.O_0002(i9, 2, 16, bArr2) & 255));
                    i = i7;
                }
            } else if (z) {
                o_0020.O_0001(b);
            }
            i++;
        }
    }

    public final String O_0002() {
        int i = this.f4375O_0010;
        int i2 = this.f4376O_0007;
        byte[] bArr = null;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        int length = 0;
        while (true) {
            int i4 = this.f4376O_0007;
            if (i >= i4) {
                if (bArr != null) {
                    return org.eclipse.jetty.util.O_0022.O_0005("ISO-8859-1", bArr, 0, length);
                }
                byte[] bArr2 = this.f4368O_0001;
                int i5 = this.f4375O_0010;
                return org.eclipse.jetty.util.O_0022.O_0005("ISO-8859-1", bArr2, i5, i4 - i5);
            }
            byte[] bArr3 = this.f4368O_0001;
            byte b = bArr3[i];
            if (b == 37) {
                if (bArr == null) {
                    bArr = new byte[i3];
                    System.arraycopy(bArr3, this.f4375O_0010, bArr, 0, length);
                }
                int i6 = i + 2;
                int i7 = this.f4376O_0007;
                if (i6 >= i7) {
                    throw new IllegalArgumentException("Bad % encoding: " + this);
                }
                byte[] bArr4 = this.f4368O_0001;
                int i8 = i + 1;
                if (bArr4[i8] == 117) {
                    i += 5;
                    if (i >= i7) {
                        throw new IllegalArgumentException("Bad %u encoding: " + this);
                    }
                    try {
                        byte[] bytes = new String(Character.toChars(org.eclipse.jetty.util.O_0018.O_0002(i6, 4, 16, bArr4))).getBytes("ISO-8859-1");
                        System.arraycopy(bytes, 0, bArr, length, bytes.length);
                        length += bytes.length;
                    } catch (Exception e) {
                        throw new RuntimeException(e);
                    }
                } else {
                    bArr[length] = (byte) (org.eclipse.jetty.util.O_0018.O_0002(i8, 2, 16, bArr4) & 255);
                    i = i6;
                    length++;
                }
            } else if (bArr == null) {
                length++;
            } else {
                bArr[length] = b;
                length++;
            }
            i++;
        }
    }

    public String O_0003() {
        int i = this.f4372O_0005;
        int i2 = this.f4373O_0009;
        if (i == i2) {
            return null;
        }
        return O_0012(i, i2 - i);
    }

    public String O_0006() {
        int i = this.f4375O_0010;
        int i2 = this.f4377O_0012;
        if (i == i2) {
            return null;
        }
        return O_0012(i, i2 - i);
    }

    public int O_0005() {
        return this.f4374O_0008;
    }

    public String O_0009() {
        int i = this.f4377O_0012;
        int i2 = this.f4378O_0014;
        if (i == i2) {
            return null;
        }
        return O_0012(i + 1, (i2 - i) - 1);
    }

    public String O_0008() {
        int i = this.f4370O_0003;
        int i2 = this.f4371O_0006;
        if (i == i2) {
            return null;
        }
        int i3 = i2 - i;
        if (i3 == 5) {
            byte[] bArr = this.f4368O_0001;
            if (bArr[i] == 104 && bArr[i + 1] == 116 && bArr[i + 2] == 116 && bArr[i + 3] == 112) {
                return "http";
            }
        }
        if (i3 == 6) {
            byte[] bArr2 = this.f4368O_0001;
            if (bArr2[i] == 104 && bArr2[i + 1] == 116 && bArr2[i + 2] == 116 && bArr2[i + 3] == 112 && bArr2[i + 4] == 115) {
                return "https";
            }
        }
        return O_0012(i, i3 - 1);
    }

    public final void O_0010(byte[] bArr, int i, int i2) {
        this.f4368O_0001 = bArr;
        int i3 = i + i2;
        this.f4379O_0013 = i3;
        this.f4370O_0003 = i;
        this.f4371O_0006 = i;
        this.f4372O_0005 = i;
        this.f4373O_0009 = i;
        this.f4374O_0008 = -1;
        this.f4375O_0010 = i;
        this.f4376O_0007 = i3;
        this.f4377O_0012 = i3;
        this.f4378O_0014 = i3;
        char c = 0;
        int i4 = i;
        int i5 = i4;
        while (i4 < i3) {
            byte[] bArr2 = this.f4368O_0001;
            char c2 = (char) (bArr2[i4] & 255);
            int i6 = i4 + 1;
            switch (c) {
                case 0:
                    if (c2 == '#') {
                        this.f4376O_0007 = i4;
                        this.f4377O_0012 = i4;
                        this.f4378O_0014 = i4;
                    } else if (c2 == '*') {
                        this.f4375O_0010 = i4;
                        i5 = i4;
                        i4 = i6;
                        c = '\n';
                    } else if (c2 == '/') {
                        i5 = i4;
                        i4 = i6;
                        c = 1;
                    } else if (c2 == ';') {
                        this.f4376O_0007 = i4;
                        i5 = i4;
                        i4 = i6;
                        c = '\b';
                    } else if (c2 != '?') {
                        c = 2;
                    } else {
                        this.f4376O_0007 = i4;
                        this.f4377O_0012 = i4;
                        i5 = i4;
                        i4 = i6;
                        c = '\t';
                    }
                    i5 = i4;
                    i4 = i6;
                    break;
                case 1:
                    if (this.f4370O_0003 == this.f4371O_0006 || c2 != '/') {
                        if (c2 != ';' && c2 != '?' && c2 != '#') {
                            this.f4372O_0005 = i5;
                            this.f4373O_0009 = i5;
                            i4 = i6;
                        }
                        c = 7;
                    } else {
                        this.f4372O_0005 = i6;
                        int i7 = this.f4379O_0013;
                        this.f4373O_0009 = i7;
                        this.f4375O_0010 = i7;
                        i4 = i6;
                        c = 4;
                    }
                    break;
                case 2:
                    if (i2 > 6 && c2 == 't') {
                        int i8 = i + 3;
                        if (bArr2[i8] == 58) {
                            i6 = i + 4;
                        } else {
                            i8 = i + 4;
                            if (bArr2[i8] == 58) {
                                i6 = i + 5;
                            } else {
                                i8 = i + 5;
                                if (bArr2[i8] == 58) {
                                    i6 = i + 6;
                                }
                            }
                        }
                        i4 = i8;
                        c2 = ':';
                    }
                    if (c2 != '#') {
                        if (c2 == '/') {
                            i4 = i6;
                        } else if (c2 == '?') {
                            this.f4376O_0007 = i4;
                            this.f4377O_0012 = i4;
                            i4 = i6;
                            c = '\t';
                            break;
                        } else if (c2 == ':') {
                            int i9 = i6 + 1;
                            this.f4371O_0006 = i6;
                            this.f4375O_0010 = i6;
                            if (((char) (bArr2[i9] & 255)) == '/') {
                                i4 = i9;
                                i5 = i6;
                                c = 1;
                            } else {
                                this.f4372O_0005 = i6;
                                this.f4373O_0009 = i6;
                                i4 = i9;
                                i5 = i6;
                            }
                            break;
                        } else if (c2 == ';') {
                            this.f4376O_0007 = i4;
                            i4 = i6;
                            c = '\b';
                            break;
                        }
                        c = 7;
                    } else {
                        this.f4376O_0007 = i4;
                        this.f4377O_0012 = i4;
                        this.f4378O_0014 = i4;
                    }
                    i4 = i6;
                    break;
                case 3:
                default:
                    i4 = i6;
                    break;
                case 4:
                    if (c2 == '/') {
                        this.f4375O_0010 = i4;
                        this.f4373O_0009 = i4;
                        i5 = i4;
                        c = 7;
                    } else if (c2 == ':') {
                        this.f4373O_0009 = i4;
                        c = 6;
                    } else if (c2 == '@') {
                        this.f4372O_0005 = i6;
                    } else if (c2 == '[') {
                        c = 5;
                    }
                    i4 = i6;
                    break;
                case 5:
                    if (c2 == '/') {
                        throw new IllegalArgumentException("No closing ']' for ".concat(org.eclipse.jetty.util.O_0022.O_0005(org.eclipse.jetty.util.O_0021.f4495O_0001, this.f4368O_0001, i, i2)));
                    }
                    if (c2 == ']') {
                        c = 4;
                    }
                    i4 = i6;
                    break;
                    break;
                case 6:
                    if (c2 != '/') {
                        i4 = i6;
                    } else {
                        this.f4375O_0010 = i4;
                        if (this.f4373O_0009 <= this.f4371O_0006) {
                            this.f4373O_0009 = i4;
                        }
                        i5 = i4;
                        i4 = i6;
                        c = 7;
                    }
                    break;
                case 7:
                    if (c2 == '#') {
                        this.f4376O_0007 = i4;
                        this.f4377O_0012 = i4;
                        this.f4378O_0014 = i4;
                    } else if (c2 == ';') {
                        this.f4376O_0007 = i4;
                        c = '\b';
                    } else if (c2 == '?') {
                        this.f4376O_0007 = i4;
                        this.f4377O_0012 = i4;
                        c = '\t';
                    }
                    i4 = i6;
                    break;
                case '\b':
                    if (c2 == '#') {
                        this.f4377O_0012 = i4;
                        this.f4378O_0014 = i4;
                    } else if (c2 == '?') {
                        this.f4377O_0012 = i4;
                        c = '\t';
                    }
                    i4 = i6;
                    break;
                case '\t':
                    if (c2 == '#') {
                        this.f4378O_0014 = i4;
                    }
                    i4 = i6;
                    break;
                case '\n':
                    throw new IllegalArgumentException("only '*'");
            }
        }
        int i10 = this.f4373O_0009;
        int i11 = this.f4375O_0010;
        if (i10 < i11) {
            this.f4374O_0008 = org.eclipse.jetty.util.O_0018.O_0002(i10 + 1, (i11 - i10) - 1, 10, this.f4368O_0001);
        }
    }

    public final void O_0007(byte[] bArr, int i, int i2) {
        this.f4369O_0002 = null;
        this.f4368O_0001 = bArr;
        int i3 = i + i2;
        this.f4379O_0013 = i3;
        this.f4370O_0003 = i;
        this.f4371O_0006 = i;
        this.f4372O_0005 = i;
        this.f4373O_0009 = i3;
        this.f4374O_0008 = -1;
        this.f4375O_0010 = i3;
        this.f4376O_0007 = i3;
        this.f4377O_0012 = i3;
        this.f4378O_0014 = i3;
        int i4 = i;
        char c = 4;
        while (i4 < i3) {
            char c2 = (char) (this.f4368O_0001[i4] & 255);
            int i5 = i4 + 1;
            if (c == 4) {
                if (c2 == ':') {
                    this.f4373O_0009 = i4;
                    break;
                } else if (c2 == '[') {
                    c = 5;
                }
            } else if (c != 5) {
                continue;
            } else {
                if (c2 == '/') {
                    throw new IllegalArgumentException("No closing ']' for ".concat(org.eclipse.jetty.util.O_0022.O_0005(org.eclipse.jetty.util.O_0021.f4495O_0001, this.f4368O_0001, i, i2)));
                }
                if (c2 == ']') {
                    c = 4;
                }
            }
            i4 = i5;
        }
        int i6 = this.f4373O_0009;
        int i7 = this.f4375O_0010;
        if (i6 >= i7) {
            throw new IllegalArgumentException("No port");
        }
        this.f4374O_0008 = org.eclipse.jetty.util.O_0018.O_0002(i6 + 1, (i7 - i6) - 1, 10, this.f4368O_0001);
        this.f4375O_0010 = i;
    }

    public final String O_0012(int i, int i2) {
        org.eclipse.jetty.util.O_0020 o_0020 = this.f4380O_0004;
        o_0020.O_0006();
        byte[] bArr = this.f4368O_0001;
        int i3 = i2 + i;
        while (i < i3) {
            try {
                o_0020.O_0002(bArr[i]);
                i++;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return o_0020.toString();
    }

    public String toString() {
        if (this.f4369O_0002 == null) {
            int i = this.f4370O_0003;
            this.f4369O_0002 = O_0012(i, this.f4379O_0013 - i);
        }
        return this.f4369O_0002;
    }

    public O_0021(URI uri) {
        String aSCIIString = uri.toASCIIString();
        byte[] bytes = aSCIIString.getBytes();
        O_0010(bytes, 0, bytes.length);
        this.f4369O_0002 = aSCIIString;
    }
}
