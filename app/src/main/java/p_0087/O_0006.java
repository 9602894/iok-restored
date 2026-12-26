package p_0087;

import androidx.media3.extractor.ts.PsExtractor;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends Writer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0003 f1861O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f1862O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f1863O_0003;

    public O_0006(O_0009 o_0009) {
        O_0003 o_0003 = o_0009.f1878O_0015;
        this.f1861O_0001 = o_0003;
        org.eclipse.jetty.http.O_0014 o_0014 = o_0003.f1854O_0003;
        this.f1863O_0003 = 0;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f1861O_0001.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() throws p_0024.O_0017 {
        this.f1861O_0001.flush();
    }

    @Override // java.io.Writer
    public final void write(String str, int i, int i2) throws IOException {
        while (i2 > 512) {
            write(str, i, 512);
            i += 512;
            i2 -= 512;
        }
        O_0003 o_0003 = this.f1861O_0001;
        if (o_0003.f1858O_0008 == null) {
            o_0003.f1858O_0008 = new char[512];
        }
        char[] cArr = o_0003.f1858O_0008;
        str.getChars(i, i + i2, cArr, 0);
        write(cArr, 0, i2);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0176  */
    /* JADX WARN: Code duplicated, block: B:98:0x0173 A[SYNTHETIC] */
    @Override // java.io.Writer
    public final void write(char[] cArr, int i, int i2) throws IOException {
        int codePoint;
        int i3;
        int i4;
        int i5 = i;
        int i6 = i2;
        while (i6 > 0) {
            O_0003 o_0003 = this.f1861O_0001;
            o_0003.f1859O_0010.reset();
            int length = i6 <= 512 ? i6 : 512;
            int i7 = this.f1862O_0002;
            if (i7 != 0) {
                int i8 = 1;
                int i9 = 0;
                if (i7 == 1) {
                    byte[] bArrO_0001 = o_0003.f1859O_0010.O_0001();
                    int count = o_0003.f1859O_0010.getCount();
                    if (length > bArrO_0001.length - count) {
                        length = bArrO_0001.length - count;
                    }
                    while (i9 < length) {
                        char c = cArr[i5 + i9];
                        int i10 = count + 1;
                        if (c >= 256) {
                            c = '?';
                        }
                        bArrO_0001[count] = (byte) c;
                        i9++;
                        count = i10;
                    }
                    if (count >= 0) {
                        o_0003.f1859O_0010.O_0003(count);
                    }
                } else if (i7 == 2) {
                    byte[] bArrO_00012 = o_0003.f1859O_0010.O_0001();
                    int count2 = o_0003.f1859O_0010.getCount();
                    if (count2 + length > bArrO_00012.length) {
                        length = bArrO_00012.length - count2;
                    }
                    int i11 = 0;
                    while (i11 < length) {
                        char c2 = cArr[i5 + i11];
                        if (this.f1863O_0003 == 0) {
                            if (Character.isHighSurrogate(c2)) {
                                codePoint = c2;
                                this.f1863O_0003 = c2;
                            }
                            i11 += i8;
                        } else {
                            char c3 = c2;
                            if (Character.isLowSurrogate(c3)) {
                                codePoint = Character.toCodePoint((char) this.f1863O_0003, c3);
                            } else {
                                int i12 = this.f1863O_0003;
                                this.f1863O_0003 = 0;
                                i11--;
                                codePoint = i12;
                            }
                        }
                        codePoint = c2;
                        if ((codePoint & (-128)) != 0) {
                            if ((codePoint & (-2048)) == 0) {
                                i4 = count2 + 2;
                                if (i4 <= bArrO_00012.length) {
                                    bArrO_00012[count2] = (byte) ((codePoint >> 6) | PsExtractor.AUDIO_STREAM);
                                    bArrO_00012[count2 + 1] = (byte) ((codePoint & 63) | 128);
                                    count2 = i4;
                                    this.f1863O_0003 = 0;
                                    if (count2 == bArrO_00012.length) {
                                        i11++;
                                    } else {
                                        i8 = 1;
                                        i11 += i8;
                                    }
                                }
                            } else if (((-65536) & codePoint) == 0) {
                                i4 = count2 + 3;
                                if (i4 <= bArrO_00012.length) {
                                    bArrO_00012[count2] = (byte) ((codePoint >> 12) | 224);
                                    bArrO_00012[count2 + 1] = (byte) (((codePoint >> 6) & 63) | 128);
                                    bArrO_00012[count2 + 2] = (byte) ((codePoint & 63) | 128);
                                    count2 = i4;
                                    this.f1863O_0003 = 0;
                                    if (count2 == bArrO_00012.length) {
                                        i11++;
                                    } else {
                                        i8 = 1;
                                        i11 += i8;
                                    }
                                }
                            } else if (((-14680064) & codePoint) == 0) {
                                i4 = count2 + 4;
                                if (i4 <= bArrO_00012.length) {
                                    bArrO_00012[count2] = (byte) ((codePoint >> 18) | 240);
                                    bArrO_00012[count2 + 1] = (byte) (((codePoint >> 12) & 63) | 128);
                                    bArrO_00012[count2 + 2] = (byte) (((codePoint >> 6) & 63) | 128);
                                    bArrO_00012[count2 + 3] = (byte) ((codePoint & 63) | 128);
                                    count2 = i4;
                                    this.f1863O_0003 = 0;
                                    if (count2 == bArrO_00012.length) {
                                        i11++;
                                    } else {
                                        i8 = 1;
                                        i11 += i8;
                                    }
                                }
                            } else if (((-201326592) & codePoint) == 0) {
                                i3 = count2 + 5;
                                if (i3 <= bArrO_00012.length) {
                                    bArrO_00012[count2] = (byte) ((codePoint >> 24) | 248);
                                    bArrO_00012[count2 + 1] = (byte) (((codePoint >> 18) & 63) | 128);
                                    bArrO_00012[count2 + 2] = (byte) (((codePoint >> 12) & 63) | 128);
                                    bArrO_00012[count2 + 3] = (byte) (((codePoint >> 6) & 63) | 128);
                                    bArrO_00012[count2 + 4] = (byte) ((codePoint & 63) | 128);
                                    count2 = i3;
                                    this.f1863O_0003 = 0;
                                    if (count2 == bArrO_00012.length) {
                                        i11++;
                                    } else {
                                        i8 = 1;
                                        i11 += i8;
                                    }
                                }
                            } else {
                                if ((Integer.MIN_VALUE & codePoint) == 0) {
                                    i3 = count2 + 6;
                                    if (i3 <= bArrO_00012.length) {
                                        bArrO_00012[count2] = (byte) ((codePoint >> 30) | 252);
                                        bArrO_00012[count2 + 1] = (byte) (((codePoint >> 24) & 63) | 128);
                                        bArrO_00012[count2 + 2] = (byte) (((codePoint >> 18) & 63) | 128);
                                        bArrO_00012[count2 + 3] = (byte) (((codePoint >> 12) & 63) | 128);
                                        bArrO_00012[count2 + 4] = (byte) (((codePoint >> 6) & 63) | 128);
                                        bArrO_00012[count2 + 5] = (byte) ((codePoint & 63) | 128);
                                    }
                                } else {
                                    i3 = count2 + 1;
                                    bArrO_00012[count2] = 63;
                                }
                                count2 = i3;
                                this.f1863O_0003 = 0;
                                if (count2 == bArrO_00012.length) {
                                    i11++;
                                } else {
                                    i8 = 1;
                                    i11 += i8;
                                }
                            }
                            length = i11;
                            break;
                        }
                        if (count2 >= bArrO_00012.length) {
                            length = i11;
                            break;
                        } else {
                            bArrO_00012[count2] = (byte) codePoint;
                            count2++;
                            i11 += i8;
                        }
                    }
                    o_0003.f1859O_0010.O_0003(count2);
                } else {
                    throw new IllegalStateException();
                }
            } else {
                if (o_0003.f1857O_0009 == null) {
                    o_0003.f1857O_0009 = new OutputStreamWriter(o_0003.f1859O_0010, (String) null);
                }
                OutputStreamWriter outputStreamWriter = o_0003.f1857O_0009;
                outputStreamWriter.write(cArr, i5, length);
                outputStreamWriter.flush();
            }
            o_0003.f1859O_0010.writeTo(o_0003);
            i6 -= length;
            i5 += length;
        }
    }
}
