package com.google.common.collect;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0249 extends O_0003 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ int f3546O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Iterator f3547O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public Object f3548O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final /* synthetic */ Object f3549O_0009;

    public O_0249(O_0213 o_0213, int i) {
        this.f3546O_0003 = i;
        switch (i) {
            case 1:
                this.f3549O_0009 = o_0213;
                this.f3547O_0006 = o_0213.this$0.f3554O_0001.reverse().iterator();
                this.f3548O_0005 = O_0179.f3574O_0006;
                break;
            default:
                this.f3549O_0009 = o_0213;
                this.f3547O_0006 = o_0213.this$0.f3554O_0001.iterator();
                this.f3548O_0005 = O_0179.f3574O_0006;
                break;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.common.collect.O_0003
    public final Object O_0001() {
        switch (this.f3546O_0003) {
            case 0:
                while (!((O_0078) this.f3548O_0005).hasNext()) {
                    O_0078 o_0078 = (O_0078) this.f3547O_0006;
                    if (!o_0078.hasNext()) {
                        this.f3387O_0001 = O_0002.DONE;
                        return null;
                    }
                    this.f3548O_0005 = O_0077.create((O_0036) o_0078.next(), ((O_0213) this.f3549O_0009).domain).iterator();
                }
                return (Comparable) ((O_0078) this.f3548O_0005).next();
            case 1:
                while (!((O_0078) this.f3548O_0005).hasNext()) {
                    O_0078 o_00782 = (O_0078) this.f3547O_0006;
                    if (!o_00782.hasNext()) {
                        this.f3387O_0001 = O_0002.DONE;
                        return null;
                    }
                    this.f3548O_0005 = O_0077.create((O_0036) o_00782.next(), ((O_0213) this.f3549O_0009).domain).descendingIterator();
                }
                return (Comparable) ((O_0078) this.f3548O_0005).next();
            default:
                Iterator it = this.f3547O_0006;
                if (!it.hasNext()) {
                    this.f3387O_0001 = O_0002.DONE;
                    return null;
                }
                O_0036 o_0036 = (O_0036) it.next();
                if (((O_0046) this.f3548O_0005).isLessThan(o_0036.lowerBound)) {
                    this.f3387O_0001 = O_0002.DONE;
                    return null;
                }
                O_0036 o_0036Intersection = o_0036.intersection(((O_0194) this.f3549O_0009).f3718O_0002);
                return new O_0024(o_0036Intersection.lowerBound, o_0036Intersection);
        }
    }

    public O_0249(O_0194 o_0194, Iterator it, O_0046 o_0046) {
        this.f3546O_0003 = 2;
        this.f3547O_0006 = it;
        this.f3548O_0005 = o_0046;
        this.f3549O_0009 = o_0194;
    }
}
