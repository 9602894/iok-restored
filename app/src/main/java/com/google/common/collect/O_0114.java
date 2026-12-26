package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0114 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public boolean f3589O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f3590O_0002 = -1;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f3591O_0003 = -1;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0090 f3592O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public O_0090 f3593O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public com.google.common.base.O_0013 f3594O_0009;

    public final O_0090 O_0001() {
        return (O_0090) com.bumptech.glide.O_0003.O_0006(this.f3592O_0006, O_0090.STRONG);
    }

    public final O_0090 O_0002() {
        return (O_0090) com.bumptech.glide.O_0003.O_0006(this.f3593O_0005, O_0090.STRONG);
    }

    public final String toString() {
        p_0015.O_0008 o_0008 = new p_0015.O_0008(O_0114.class.getSimpleName());
        int i = this.f3590O_0002;
        if (i != -1) {
            String strValueOf = String.valueOf(i);
            com.google.common.base.O_0016 o_0016 = new com.google.common.base.O_0016(12, false);
            ((p_0015.O_0008) o_0008.f234O_0006).f234O_0006 = o_0016;
            o_0008.f234O_0006 = o_0016;
            o_0016.f233O_0003 = strValueOf;
            o_0016.f232O_0002 = "initialCapacity";
        }
        int i2 = this.f3591O_0003;
        if (i2 != -1) {
            String strValueOf2 = String.valueOf(i2);
            com.google.common.base.O_0016 o00000OOoOOO00O00o0ooooooooO000ooooO0001 = new com.google.common.base.O_0016(12, false);
            ((p_0015.O_0008) o_0008.f234O_0006).f234O_0006 = o00000OOoOOO00O00o0ooooooooO000ooooO0001;
            o_0008.f234O_0006 = o00000OOoOOO00O00o0ooooooooO000ooooO0001;
            o00000OOoOOO00O00o0ooooooooO000ooooO0001.f233O_0003 = strValueOf2;
            o00000OOoOOO00O00o0ooooooooO000ooooO0001.f232O_0002 = "concurrencyLevel";
        }
        O_0090 o_0090 = this.f3592O_0006;
        if (o_0090 != null) {
            String strO_0030 = p_0047.O_0001.O_0030(o_0090.toString());
            p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = new p_0015.O_0008(12, false);
            ((p_0015.O_0008) o_0008.f234O_0006).f234O_0006 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
            o_0008.f234O_0006 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f233O_0003 = strO_0030;
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.f232O_0002 = "keyStrength";
        }
        O_0090 o_00902 = this.f3593O_0005;
        if (o_00902 != null) {
            String strO_00302 = p_0047.O_0001.O_0030(o_00902.toString());
            p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = new p_0015.O_0008(12, false);
            ((p_0015.O_0008) o_0008.f234O_0006).f234O_0006 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
            o_0008.f234O_0006 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.f233O_0003 = strO_00302;
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.f232O_0002 = "valueStrength";
        }
        if (this.f3594O_0009 != null) {
            p_0015.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003 = new p_0015.O_0008(12, false);
            ((p_0015.O_0008) o_0008.f234O_0006).f234O_0006 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
            o_0008.f234O_0006 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003;
            o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo003.f233O_0003 = "keyEquivalence";
        }
        return o_0008.toString();
    }
}
