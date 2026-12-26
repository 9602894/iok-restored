package com.google.common.util.concurrent;

import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0041 extends AbstractOwnableSynchronizer implements Runnable {
    private final O_0055 task;

    public O_0041(O_0055 o_0055, Object o_0038) {
        this.task = o_0055;
    }

    public void setOwnerThread(Thread thread) {
        setExclusiveOwnerThread(thread);
    }

    @CheckForNull
    public Thread getOwner() {
        return getExclusiveOwnerThread();
    }

    @Override // java.lang.Runnable
    public void run() {
    }

    public String toString() {
        return this.task.toString();
    }
}
