package fi.iki.elonen;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 extends HashMap {
    final /* synthetic */ O_0012 this$0;

    public O_0008(O_0012 o_0012) {
        this.this$0 = o_0012;
    }

    @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
    public String put(String str, String str2) {
        this.this$0.f3986O_0009.put(str == null ? str : str.toLowerCase(), str2);
        return (String) super.put(str, str2);
    }
}
