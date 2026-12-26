package p_0105;

import p_0074.O_0003;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0001 extends com.lzy.okgo.request.base.O_0001 {
    public O_0001(String str) {
        super(str);
    }

    @Override // com.lzy.okgo.request.base.O_0005
    public Request generateRequest(RequestBody requestBody) {
        return generateRequestBuilder(requestBody).get().url(this.url).tag(this.tag).build();
    }

    @Override // com.lzy.okgo.request.base.O_0005
    public O_0003 getMethod() {
        return O_0003.GET;
    }
}
