package com.google.common.base;

import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes.dex */
public final class O_0018 extends O_0013 implements Serializable {
    private static final long serialVersionUID = 1;
    final O_0013 elementEquivalence;

    public O_0018(O_0013 o_0013) {
        o_0013.getClass();
        this.elementEquivalence = o_0013;
    }

    public boolean equals(@CheckForNull Object obj) {
        if (obj instanceof O_0018) {
            return this.elementEquivalence.equals(((O_0018) obj).elementEquivalence);
        }
        return false;
    }

    public int hashCode() {
        return this.elementEquivalence.hashCode() ^ 1185147655;
    }

    public String toString() {
        return this.elementEquivalence + ".pairwise()";
    }

    // com.google.common.base.O_0013
    public boolean doEquivalent(Iterable<Object> iterable, Iterable<Object> iterable2) {
        Iterator<Object> it = iterable.iterator();
        Iterator<Object> it2 = iterable2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            if (!this.elementEquivalence.equivalent(it.next(), it2.next())) {
                return false;
            }
        }
        return (it.hasNext() || it2.hasNext()) ? false : true;
    }

    // com.google.common.base.O_0013
    public int doHash(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        int iHash = 78721;
        while (it.hasNext()) {
            iHash = (iHash * 24943) + this.elementEquivalence.hash(it.next());
        }
        return iHash;
    }

    @Override // com.google.common.base.O_0013
    public boolean doEquivalent(Object obj, Object obj2) {
        return doEquivalent((Iterable<Object>) obj, (Iterable<Object>) obj2);
    }

    @Override // com.google.common.base.O_0013
    public int doHash(Object obj) {
        return doHash((Iterable<Object>) obj);
    }
}
