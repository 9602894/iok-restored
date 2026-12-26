package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0187 extends O_0003 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f3712O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f3713O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final Iterator f3714O_0005;

    public /* synthetic */ O_0187(O_0055 o_0055, Iterator it, int i) {
        this.f3712O_0003 = i;
        this.f3714O_0005 = it;
        this.f3713O_0006 = o_0055;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.common.collect.O_0003
    public final Object O_0001() {
        Object next;
        Object next2;
        switch (this.f3712O_0003) {
            case 0:
                Iterator it = this.f3714O_0005;
                if (!it.hasNext()) {
                    this.f3387O_0001 = O_0002.DONE;
                    return null;
                }
                O_0036 o_0036 = (O_0036) it.next();
                if (!((O_0198) this.f3713O_0006).f3716O_0002.upperBound.isLessThan(o_0036.upperBound)) {
                    return new O_0024(o_0036.upperBound, o_0036);
                }
                this.f3387O_0001 = O_0002.DONE;
                return null;
            case 1:
                O_0153 o_0153 = (O_0153) this.f3714O_0005;
                if (!o_0153.hasNext()) {
                    this.f3387O_0001 = O_0002.DONE;
                    return null;
                }
                O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1 = (O_0036) o_0153.next();
                if (((O_0198) this.f3713O_0006).f3716O_0002.lowerBound.isLessThan(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound)) {
                    return new O_0024(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1.upperBound, o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo1);
                }
                this.f3387O_0001 = O_0002.DONE;
                return null;
            case 2:
                Iterator it2 = this.f3714O_0005;
                if (!it2.hasNext()) {
                    this.f3387O_0001 = O_0002.DONE;
                    return null;
                }
                O_0036 o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo2 = (O_0036) it2.next();
                O_0194 o_0194 = (O_0194) this.f3713O_0006;
                if (o_0194.f3718O_0002.lowerBound.compareTo(o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo2.upperBound) >= 0) {
                    this.f3387O_0001 = O_0002.DONE;
                    return null;
                }
                O_0036 o_0036Intersection = o000oOo0o0000OO0oooo00OO0OoOoo00OoO0oOo2.intersection(o_0194.f3718O_0002);
                if (o_0194.f3717O_0001.contains(o_0036Intersection.lowerBound)) {
                    return new O_0024(o_0036Intersection.lowerBound, o_0036Intersection);
                }
                this.f3387O_0001 = O_0002.DONE;
                return null;
            case 3:
                do {
                    Iterator it3 = this.f3714O_0005;
                    if (!it3.hasNext()) {
                        this.f3387O_0001 = O_0002.DONE;
                        return null;
                    }
                    next = it3.next();
                } while (!((com.google.common.base.O_0021) this.f3713O_0006).apply(next));
                return next;
            default:
                do {
                    Iterator it4 = this.f3714O_0005;
                    if (!it4.hasNext()) {
                        this.f3387O_0001 = O_0002.DONE;
                        return null;
                    }
                    next2 = it4.next();
                } while (!((O_0201) this.f3713O_0006).f3687O_0002.contains(next2));
                return next2;
        }
    }

    public O_0187(Iterator it, com.google.common.base.O_0021 o_0021) {
        this.f3712O_0003 = 3;
        this.f3714O_0005 = it;
        this.f3713O_0006 = o_0021;
    }

    public O_0187(O_0201 o_0201) {
        this.f3712O_0003 = 4;
        this.f3713O_0006 = o_0201;
        this.f3714O_0005 = o_0201.f3686O_0001.iterator();
    }
}
