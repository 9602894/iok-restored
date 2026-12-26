package org.eclipse.jetty.util;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0014 extends HashMap {
    final /* synthetic */ O_0013 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0014(O_0013 o_0013, int i) {
        super(i);
        this.this$0 = o_0013;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        for (Object obj : keySet()) {
            if (sb.length() > 1) {
                sb.append(',');
            }
            sb.append(obj);
            sb.append('=');
            sb.append(Arrays.asList((Object[]) get(obj)));
        }
        sb.append('}');
        return sb.toString();
    }
}
