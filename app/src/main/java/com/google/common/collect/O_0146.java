package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0146 implements O_0204 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0146 f3610O_0002 = new O_0146(0);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final O_0146 f3611O_0003 = new O_0146(1);

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final O_0146 f3612O_0006 = new O_0146(2);

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0146 f3613O_0005 = new O_0146(3);

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final O_0146 f3614O_0009 = new O_0146(4);

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final O_0146 f3615O_0008 = new O_0146(5);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3616O_0001;

    public /* synthetic */ O_0146(int i) {
        this.f3616O_0001 = i;
    }

    @Override // com.google.common.collect.O_0204
    public O_0096 O_0001(O_0109 o_0109, int i) {
        switch (this.f3616O_0001) {
            case 0:
                return new O_0280(o_0109, i);
            case 1:
                return new O_0281(o_0109, i);
            case 2:
                return new O_0223(o_0109, i);
            case 3:
                return new O_0196(o_0109, i);
            case 4:
                return new O_0197(o_0109, i);
            default:
                return new O_0182(o_0109, i);
        }
    }

    @Override // com.google.common.collect.O_0204
    public O_0052 O_0002(O_0096 o_0096, O_0052 o_0052, O_0052 o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001) {
        switch (this.f3616O_0001) {
            case 0:
                O_0157 o_0157 = (O_0157) o_0052;
                O_0157 o_01572 = (O_0157) o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001;
                Object obj = o_0157.f3595O_0001;
                int i = o_0157.f3596O_0002;
                return o_01572 == null ? new O_0157(obj, i) : new O_0282(obj, i, o_01572);
            case 1:
                O_0149 o_0149 = (O_0149) o_0052;
                O_0149 o_01492 = (O_0149) o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001;
                Object obj2 = o_0149.f3595O_0001;
                int i2 = o_0149.f3596O_0002;
                O_0149 o_01493 = o_01492 == null ? new O_0149(obj2, i2) : new O_0283(obj2, i2, o_01492);
                o_01493.f3619O_0003 = o_0149.f3619O_0003;
                return o_01493;
            case 2:
                O_0223 o_0223 = (O_0223) o_0096;
                O_0141 o_0141 = (O_0141) o_0052;
                O_0141 o_01412 = (O_0141) o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001;
                if (O_0096.isCollected(o_0141)) {
                    return null;
                }
                Object obj3 = o_0141.f3595O_0001;
                int i3 = o_0141.f3596O_0002;
                O_0141 o_01413 = o_01412 == null ? new O_0141(obj3, i3) : new O_0284(obj3, i3, o_01412);
                o_01413.f3621O_0003 = o_0141.f3621O_0003.O_0001(o_0223.queueForValues, o_01413);
                return o_01413;
            case 3:
                O_0196 o_0196 = (O_0196) o_0096;
                O_0158 o_0158 = (O_0158) o_0052;
                O_0158 o000o0O0OOO0OO0O0oOOOOo00oOO000O000O0o01 = (O_0158) o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001;
                Object t = o_0158.get();
                if (t == null) {
                    return null;
                }
                int i4 = o_0158.f3597O_0001;
                return o000o0O0OOO0OO0O0oOOOOo00oOO000O000O0o01 == null ? new O_0158(o_0196.queueForKeys, t, i4) : new O_0285(o_0196.queueForKeys, t, i4, o000o0O0OOO0OO0O0oOOOOo00oOO000O000O0o01);
            case 4:
                O_0197 o_0197 = (O_0197) o_0096;
                O_0150 o_0150 = (O_0150) o_0052;
                O_0150 o_01502 = (O_0150) o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001;
                Object t2 = o_0150.get();
                if (t2 == null) {
                    return null;
                }
                int i5 = o_0150.f3597O_0001;
                O_0150 o_01503 = o_01502 == null ? new O_0150(o_0197.queueForKeys, t2, i5) : new O_0286(o_0197.queueForKeys, t2, i5, o_01502);
                o_01503.f3624O_0002 = o_0150.f3624O_0002;
                return o_01503;
            default:
                O_0182 o_0182 = (O_0182) o_0096;
                O_0142 o_0142 = (O_0142) o_0052;
                O_0142 o_01422 = (O_0142) o000Oooo0oo00o0OOo0o0oOOO0o0oo0O0ooOo001;
                Object t3 = o_0142.get();
                O_0142 o_01423 = null;
                if (t3 != null && !O_0096.isCollected(o_0142)) {
                    int i6 = o_0142.f3597O_0001;
                    o_01423 = o_01422 == null ? new O_0142(o_0182.queueForKeys, t3, i6) : new O_0287(o_0182.queueForKeys, t3, i6, o_01422);
                    o_01423.f3626O_0002 = o_0142.f3626O_0002.O_0001(o_0182.queueForValues, o_01423);
                }
                return o_01423;
        }
    }

    @Override // com.google.common.collect.O_0204
    public O_0090 O_0003() {
        switch (this.f3616O_0001) {
            case 0:
                return O_0090.STRONG;
            case 1:
                return O_0090.STRONG;
            case 2:
                return O_0090.STRONG;
            case 3:
                return O_0090.WEAK;
            case 4:
                return O_0090.WEAK;
            default:
                return O_0090.WEAK;
        }
    }

    @Override // com.google.common.collect.O_0204
    public O_0090 O_0006() {
        switch (this.f3616O_0001) {
            case 0:
                return O_0090.STRONG;
            case 1:
                return O_0090.STRONG;
            case 2:
                return O_0090.WEAK;
            case 3:
                return O_0090.STRONG;
            case 4:
                return O_0090.STRONG;
            default:
                return O_0090.WEAK;
        }
    }

    @Override // com.google.common.collect.O_0204
    public void O_0005(O_0096 o_0096, O_0052 o_0052, Object obj) {
        switch (this.f3616O_0001) {
            case 0:
                break;
            case 1:
                ((O_0149) o_0052).f3619O_0003 = obj;
                break;
            case 2:
                O_0141 o_0141 = (O_0141) o_0052;
                O_0122 o_0122 = o_0141.f3621O_0003;
                o_0141.f3621O_0003 = new O_0241(((O_0223) o_0096).queueForValues, obj, o_0141);
                o_0122.clear();
                break;
            case 3:
                break;
            case 4:
                ((O_0150) o_0052).f3624O_0002 = obj;
                break;
            default:
                O_0142 o_0142 = (O_0142) o_0052;
                O_0122 o_01222 = o_0142.f3626O_0002;
                o_0142.f3626O_0002 = new O_0241(((O_0182) o_0096).queueForValues, obj, o_0142);
                o_01222.clear();
                break;
        }
    }

    @Override // com.google.common.collect.O_0204
    public O_0052 O_0009(O_0096 o_0096, Object obj, int i, O_0052 o_0052) {
        switch (this.f3616O_0001) {
            case 0:
                O_0157 o_0157 = (O_0157) o_0052;
                return o_0157 == null ? new O_0157(obj, i) : new O_0282(obj, i, o_0157);
            case 1:
                O_0149 o_0149 = (O_0149) o_0052;
                return o_0149 == null ? new O_0149(obj, i) : new O_0283(obj, i, o_0149);
            case 2:
                O_0141 o_0141 = (O_0141) o_0052;
                return o_0141 == null ? new O_0141(obj, i) : new O_0284(obj, i, o_0141);
            case 3:
                O_0196 o_0196 = (O_0196) o_0096;
                O_0158 o_0158 = (O_0158) o_0052;
                return o_0158 == null ? new O_0158(o_0196.queueForKeys, obj, i) : new O_0285(o_0196.queueForKeys, obj, i, o_0158);
            case 4:
                O_0197 o_0197 = (O_0197) o_0096;
                O_0150 o_0150 = (O_0150) o_0052;
                return o_0150 == null ? new O_0150(o_0197.queueForKeys, obj, i) : new O_0286(o_0197.queueForKeys, obj, i, o_0150);
            default:
                O_0182 o_0182 = (O_0182) o_0096;
                O_0142 o_0142 = (O_0142) o_0052;
                return o_0142 == null ? new O_0142(o_0182.queueForKeys, obj, i) : new O_0287(o_0182.queueForKeys, obj, i, o_0142);
        }
    }
}
