package com.google.common.collect;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0293 extends O_0003 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f3705O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0046 f3706O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ O_0153 f3707O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ O_0206 f3708O_0009;

    public /* synthetic */ O_0293(O_0206 o_0206, O_0046 o_0046, O_0153 o_0153, int i) {
        this.f3705O_0003 = i;
        this.f3707O_0005 = o_0153;
        this.f3708O_0009 = o_0206;
        this.f3706O_0006 = o_0046;
    }

    @Override // com.google.common.collect.O_0003
    public final Object O_0001() {
        O_0036 o_0036Create;
        switch (this.f3705O_0003) {
            case 0:
                if (this.f3708O_0009.f3711O_0003.upperBound.isLessThan(this.f3706O_0006) || this.f3706O_0006 == O_0046.aboveAll()) {
                    this.f3387O_0001 = O_0002.DONE;
                    return null;
                }
                O_0153 o_0153 = this.f3707O_0005;
                if (o_0153.hasNext()) {
                    O_0036 o_0036 = (O_0036) o_0153.next();
                    o_0036Create = O_0036.create(this.f3706O_0006, o_0036.lowerBound);
                    this.f3706O_0006 = o_0036.upperBound;
                } else {
                    o_0036Create = O_0036.create(this.f3706O_0006, O_0046.aboveAll());
                    this.f3706O_0006 = O_0046.aboveAll();
                }
                return new O_0024(o_0036Create.lowerBound, o_0036Create);
            default:
                if (this.f3706O_0006 == O_0046.belowAll()) {
                    this.f3387O_0001 = O_0002.DONE;
                    return null;
                }
                O_0153 o_01532 = this.f3707O_0005;
                boolean zHasNext = o_01532.hasNext();
                O_0206 o_0206 = this.f3708O_0009;
                if (zHasNext) {
                    O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = (O_0036) o_01532.next();
                    O_0036 o_0036Create2 = O_0036.create(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound, this.f3706O_0006);
                    this.f3706O_0006 = o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.lowerBound;
                    if (o_0206.f3711O_0003.lowerBound.isLessThan(o_0036Create2.lowerBound)) {
                        return new O_0024(o_0036Create2.lowerBound, o_0036Create2);
                    }
                } else if (o_0206.f3711O_0003.lowerBound.isLessThan(O_0046.belowAll())) {
                    O_0036 o_0036Create3 = O_0036.create(O_0046.belowAll(), this.f3706O_0006);
                    this.f3706O_0006 = O_0046.belowAll();
                    return new O_0024(O_0046.belowAll(), o_0036Create3);
                }
                this.f3387O_0001 = O_0002.DONE;
                return null;
        }
    }
}
