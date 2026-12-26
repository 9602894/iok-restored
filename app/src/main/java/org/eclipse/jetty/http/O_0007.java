package org.eclipse.jetty.http;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0024.O_0008 f4303O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0024.O_0008 f4304O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0007 f4305O_0003 = null;

    public O_0007(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        this.f4303O_0001 = o_0008;
        this.f4304O_0002 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
    }

    public final void O_0001(p_0024.O_0008 o_0008) {
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f4303O_0001;
        if ((o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 instanceof p_0024.O_0010 ? ((p_0024.O_0010) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).f1727O_0011 : -1) >= 0) {
            ((p_0024.O_0001) o_0008).O_0040(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
        } else {
            int i = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).f1710O_0003;
            int i2 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001).f1711O_0006;
            while (i < i2) {
                int i3 = i + 1;
                byte bO_0008 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.O_0008(i);
                if (bO_0008 != 10 && bO_0008 != 13 && bO_0008 != 58) {
                    ((p_0024.O_0001) o_0008).O_0028(bO_0008);
                }
                i = i3;
            }
        }
        p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
        o_0001.O_0028((byte) 58);
        o_0001.O_0028((byte) 32);
        p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = this.f4304O_0002;
        if ((o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 instanceof p_0024.O_0010 ? ((p_0024.O_0010) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002).f1727O_0011 : -1) >= 0) {
            o_0001.O_0040(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002);
        } else {
            int i4 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002).f1710O_0003;
            int i5 = ((p_0024.O_0001) o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002).f1711O_0006;
            while (i4 < i5) {
                int i6 = i4 + 1;
                byte bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.O_0008(i4);
                if (bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != 10 && bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != 13) {
                    o_0001.O_0028(bO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
                }
                i4 = i6;
            }
        }
        o_0001.O_0028((byte) 13);
        o_0001.O_0028((byte) 10);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(p_0024.O_0012.O_0003(this.f4303O_0001));
        sb.append("=");
        sb.append(this.f4304O_0002);
        return p_0008.O_0001.O_0015(sb, this.f4305O_0003 == null ? "" : "->", "]");
    }
}
