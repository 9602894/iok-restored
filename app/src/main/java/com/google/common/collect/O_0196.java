package com.google.common.collect;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0196 extends O_0096 {
    private final ReferenceQueue<Object> queueForKeys;

    public O_0196(O_0109 o_0109, int i) {
        super(o_0109, i);
        this.queueForKeys = new ReferenceQueue<>();
    }

    @Override // com.google.common.collect.O_0096
    public ReferenceQueue<Object> getKeyReferenceQueueForTesting() {
        return this.queueForKeys;
    }

    @Override // com.google.common.collect.O_0096
    public void maybeClearReferenceQueues() {
        clearReferenceQueue(this.queueForKeys);
    }

    @Override // com.google.common.collect.O_0096
    public void maybeDrainReferenceQueues() {
        drainKeyReferenceQueue(this.queueForKeys);
    }

    @Override // com.google.common.collect.O_0096
    public O_0196 self() {
        return this;
    }

    @Override // com.google.common.collect.O_0096
    public O_0158 castForTesting(O_0052 o_0052) {
        return (O_0158) o_0052;
    }
}
