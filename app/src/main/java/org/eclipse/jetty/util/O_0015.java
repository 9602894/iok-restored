package org.eclipse.jetty.util;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0015 implements Map.Entry {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public char[] f4484O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public char[] f4485O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0015 f4486O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0015[] f4487O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public String f4488O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public Object f4489O_0009;

    public final void O_0001(O_0017 o_0017, int i) {
        O_0015 o_0015 = new O_0015();
        char[] cArr = this.f4484O_0001;
        int length = cArr.length - i;
        this.f4484O_0001 = new char[i];
        o_0015.f4484O_0001 = new char[length];
        System.arraycopy(cArr, 0, this.f4484O_0001, 0, i);
        System.arraycopy(cArr, i, o_0015.f4484O_0001, 0, length);
        char[] cArr2 = this.f4485O_0002;
        if (cArr2 != null) {
            this.f4485O_0002 = new char[i];
            o_0015.f4485O_0002 = new char[length];
            System.arraycopy(cArr2, 0, this.f4485O_0002, 0, i);
            System.arraycopy(cArr2, i, o_0015.f4485O_0002, 0, length);
        }
        o_0015.f4488O_0005 = this.f4488O_0005;
        o_0015.f4489O_0009 = this.f4489O_0009;
        this.f4488O_0005 = null;
        this.f4489O_0009 = null;
        if (o_0017._entrySet.remove(this)) {
            o_0017._entrySet.add(o_0015);
        }
        o_0015.f4487O_0006 = this.f4487O_0006;
        int i2 = o_0017._width;
        O_0015[] o_0015Arr = new O_0015[i2];
        this.f4487O_0006 = o_0015Arr;
        o_0015Arr[o_0015.f4484O_0001[0] % i2] = o_0015;
        char[] cArr3 = o_0015.f4485O_0002;
        if (cArr3 != null) {
            int i3 = cArr3[0] % i2;
            if (o_0015Arr[i3] != o_0015) {
                o_0015Arr[i3] = o_0015;
            }
        }
    }

    public final void O_0002(StringBuilder sb) {
        sb.append("{[");
        if (this.f4484O_0001 != null) {
            int i = 0;
            while (true) {
                char[] cArr = this.f4484O_0001;
                if (i >= cArr.length) {
                    break;
                }
                sb.append(cArr[i]);
                i++;
            }
        } else {
            sb.append('-');
        }
        sb.append(':');
        sb.append(this.f4488O_0005);
        sb.append('=');
        sb.append(this.f4489O_0009);
        sb.append(']');
        if (this.f4487O_0006 != null) {
            for (int i2 = 0; i2 < this.f4487O_0006.length; i2++) {
                sb.append('|');
                O_0015 o_0015 = this.f4487O_0006[i2];
                if (o_0015 != null) {
                    o_0015.O_0002(sb);
                } else {
                    sb.append("-");
                }
            }
        }
        sb.append('}');
        if (this.f4486O_0003 != null) {
            sb.append(",\n");
            this.f4486O_0003.O_0002(sb);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f4488O_0005;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f4489O_0009;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f4489O_0009;
        this.f4489O_0009 = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        O_0002(sb);
        return sb.toString();
    }
}
