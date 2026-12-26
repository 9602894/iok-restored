package org.seamless.swing;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0005 implements O_0009 {
    Set<O_0003> firedInControllers = new HashSet();
    Object payload;

    public O_0005(String str) {
        this.payload = str;
    }

    @Override // org.seamless.swing.O_0009
    public void addFiredInController(O_0003 o_0003) {
        this.firedInControllers.add(o_0003);
    }

    @Override // org.seamless.swing.O_0009
    public boolean alreadyFired(O_0003 o_0003) {
        return this.firedInControllers.contains(o_0003);
    }

    public Object getPayload() {
        return this.payload;
    }

    public void setPayload(Object obj) {
        this.payload = obj;
    }
}
