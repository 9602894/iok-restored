package com.google.common.base;

/* JADX INFO: loaded from: classes.dex */
public final class O_0031 extends O_0003 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final CharSequence f3371O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0009 f3372O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f3373O_0005 = 0;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public int f3374O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final /* synthetic */ p_0080.O_0010 f3375O_0008;

    public O_0031(p_0080.O_0010 o_0010, O_0040 o_0040, CharSequence charSequence) {
        this.f3375O_0008 = o_0010;
        this.f3372O_0006 = o_0040.f3376O_0001;
        this.f3374O_0009 = o_0040.f3378O_0003;
        this.f3371O_0003 = charSequence;
    }

    @Override // com.google.common.base.O_0003
    public final Object O_0001() {
        int i = this.f3373O_0005;
        while (true) {
            int length = this.f3373O_0005;
            if (length == -1) {
                this.f3365O_0001 = O_0002.DONE;
                return null;
            }
            O_0005 o_0005 = (O_0005) this.f3375O_0008.f2103O_0002;
            CharSequence charSequence = this.f3371O_0003;
            int length2 = charSequence.length();
            org.eclipse.jetty.util.O_0007.O_0007(length, length2);
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (o_0005.O_0001(charSequence.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = charSequence.length();
                this.f3373O_0005 = -1;
            } else {
                this.f3373O_0005 = length + 1;
            }
            int i2 = this.f3373O_0005;
            if (i2 != i) {
                O_0009 o_0009 = this.f3372O_0006;
                if (i < length) {
                    charSequence.charAt(i);
                    o_0009.getClass();
                }
                if (length > i) {
                    charSequence.charAt(length - 1);
                    o_0009.getClass();
                }
                int i3 = this.f3374O_0009;
                if (i3 == 1) {
                    length = charSequence.length();
                    this.f3373O_0005 = -1;
                    if (length > i) {
                        charSequence.charAt(length - 1);
                        o_0009.getClass();
                    }
                } else {
                    this.f3374O_0009 = i3 - 1;
                }
                return charSequence.subSequence(i, length).toString();
            }
            int i4 = i2 + 1;
            this.f3373O_0005 = i4;
            if (i4 > charSequence.length()) {
                this.f3373O_0005 = -1;
            }
        }
    }
}
