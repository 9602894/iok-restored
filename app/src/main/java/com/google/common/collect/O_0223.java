package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0223 extends O_0096 {
    private final ReferenceQueue<Object> queueForValues;

    public O_0223(O_0109 o_0109, int i) {
        super(o_0109, i);
        this.queueForValues = new ReferenceQueue<>();
    }

    @Override // com.google.common.collect.O_0096
    public ReferenceQueue<Object> getValueReferenceQueueForTesting() {
        return this.queueForValues;
    }

    @Override // com.google.common.collect.O_0096
    public O_0122 getWeakValueReferenceForTesting(O_0052 o_0052) {
        return castForTesting(o_0052).f3621O_0003;
    }

    @Override // com.google.common.collect.O_0096
    public void maybeClearReferenceQueues() {
        clearReferenceQueue(this.queueForValues);
    }

    @Override // com.google.common.collect.O_0096
    public void maybeDrainReferenceQueues() {
        drainValueReferenceQueue(this.queueForValues);
    }

    @Override // com.google.common.collect.O_0096
    public O_0122 newWeakValueReferenceForTesting(O_0052 o_0052, Object obj) {
        return new O_0241(this.queueForValues, obj, castForTesting(o_0052));
    }

    @Override // com.google.common.collect.O_0096
    public O_0223 self() {
        return this;
    }

    @Override // com.google.common.collect.O_0096
    public void setWeakValueReferenceForTesting(O_0052 o_0052, O_0122 o_0122) {
        O_0141 o_0141CastForTesting = castForTesting(o_0052);
        O_0122 o_01222 = o_0141CastForTesting.f3621O_0003;
        o_0141CastForTesting.f3621O_0003 = o_0122;
        o_01222.clear();
    }

    @Override // com.google.common.collect.O_0096
    @CheckForNull
    public O_0141 castForTesting(@CheckForNull O_0052 o_0052) {
        return (O_0141) o_0052;
    }
}
