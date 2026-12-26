package com.google.common.collect;

import javax.annotation.CheckForNull;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0113 extends O_0046 {
    private static final long serialVersionUID = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0113(Comparable comparable) {
        super(comparable);
        comparable.getClass();
    }


    @Override // com.google.common.collect.O_0046
    public void describeAsLowerBound(StringBuilder sb) {
        sb.append('[');
        sb.append(this.endpoint);
    }

    @Override // com.google.common.collect.O_0046
    public void describeAsUpperBound(StringBuilder sb) {
        sb.append(this.endpoint);
        sb.append(')');
    }

    @Override // com.google.common.collect.O_0046
    @CheckForNull
    public Comparable greatestValueBelow(O_0067 o_0067) {
        return o_0067.previous(this.endpoint);
    }

    @Override // com.google.common.collect.O_0046
    public int hashCode() {
        return this.endpoint.hashCode();
    }

    @Override // com.google.common.collect.O_0046
    public boolean isLessThan(Comparable comparable) {
        return O_0036.compareOrThrow(this.endpoint, comparable) <= 0;
    }

    @Override // com.google.common.collect.O_0046
    public Comparable leastValueAbove(O_0067 o_0067) {
        return this.endpoint;
    }

    public String toString() {
        return "\\" + this.endpoint + ServiceReference.DELIMITER;
    }

    @Override // com.google.common.collect.O_0046
    public O_0045 typeAsLowerBound() {
        return O_0045.CLOSED;
    }

    @Override // com.google.common.collect.O_0046
    public O_0045 typeAsUpperBound() {
        return O_0045.OPEN;
    }

    @Override // com.google.common.collect.O_0046
    public O_0046 withLowerBoundType(O_0045 o_0045, O_0067 o_0067) {
        int i = O_0100.f3495O_0001[o_0045.ordinal()];
        if (i == 1) {
            return this;
        }
        if (i != 2) {
            throw new AssertionError();
        }
        Comparable comparablePrevious = o_0067.previous(this.endpoint);
        return comparablePrevious == null ? O_0046.belowAll() : new O_0117(comparablePrevious);
    }

    @Override // com.google.common.collect.O_0046
    public O_0046 withUpperBoundType(O_0045 o_0045, O_0067 o_0067) {
        int i = O_0100.f3495O_0001[o_0045.ordinal()];
        if (i == 1) {
            Comparable comparablePrevious = o_0067.previous(this.endpoint);
            return comparablePrevious == null ? O_0046.aboveAll() : new O_0117(comparablePrevious);
        }
        if (i == 2) {
            return this;
        }
        throw new AssertionError();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return compareTo((O_0046) obj);
    }
}
