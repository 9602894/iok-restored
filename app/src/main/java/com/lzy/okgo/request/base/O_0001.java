package com.lzy.okgo.request.base;

import java.util.Map;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 extends O_0005 {
    private static final long serialVersionUID = 1200621102761691196L;

    public O_0001(String str) {
        super(str);
    }

    @Override // com.lzy.okgo.request.base.O_0005
    public RequestBody generateRequestBody() {
        return null;
    }

    public Request.Builder generateRequestBuilder(RequestBody requestBody) {
        this.url = p_0124.O_0001.O_0002(this.baseUrl, this.params.urlParamsMap);
        Request.Builder builder = new Request.Builder();
        p_0074.O_0001 o_0001 = this.headers;
        if (!o_0001.headersMap.isEmpty()) {
            Headers.Builder builder2 = new Headers.Builder();
            try {
                for (Map.Entry<String, String> entry : o_0001.headersMap.entrySet()) {
                    builder2.add(entry.getKey(), entry.getValue());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            builder.headers(builder2.build());
        }
        return builder;
    }
}
