package com.google.common.collect;

import java.lang.ref.ReferenceQueue;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0182 extends O_0096 {
    private final ReferenceQueue<Object> queueForKeys;
    private final ReferenceQueue<Object> queueForValues;

    public O_0182(O_0109 o_0109, int i) {
        super(o_0109, i);
        this.queueForKeys = new ReferenceQueue<>();
        this.queueForValues = new ReferenceQueue<>();
    }

    @Override // com.google.common.collect.O_0096
    public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
        return this.queueForKeys;
    }

    @Override // com.google.common.collect.O_0096
    public ReferenceQueue<Object> getValueReferenceQueueForTesting() {
        return this.queueForValues;
    }

    @Override // com.google.common.collect.O_0096
    public O_0122 getWeakValueReferenceForTesting(O_0052 o_0052) {
        return castForTesting(o_0052).f3626O_0002;
    }

    @Override // com.google.common.collect.O_0096
    public void maybeClearReferenceQueues() {
        clearReferenceQueue(this.queueForKeys);
    }

    @Override // com.google.common.collect.O_0096
    public void maybeDrainReferenceQueues() {
        drainKeyReferenceQueue(this.queueForKeys);
        drainValueReferenceQueue(this.queueForValues);
    }

    @Override // com.google.common.collect.O_0096
    public O_0122 newWeakValueReferenceForTesting(O_0052 o_0052, Object obj) {
        return new O_0241(this.queueForValues, obj, castForTesting(o_0052));
    }

    @Override // com.google.common.collect.O_0096
    public O_0182 self() {
        return this;
    }

    @Override // com.google.common.collect.O_0096
    public void setWeakValueReferenceForTesting(O_0052 o_0052, O_0122 o_0122) {
        O_0142 o_0142CastForTesting = castForTesting(o_0052);
        O_0122 o_01222 = o_0142CastForTesting.f3626O_0002;
        o_0142CastForTesting.f3626O_0002 = o_0122;
        o_01222.clear();
    }

    @Override // com.google.common.collect.O_0096
    @CheckForNull
    public O_0142 castForTesting(@CheckForNull O_0052 o_0052) {
        return (O_0142) o_0052;
    }
}
