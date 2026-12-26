package com.lzy.okgo.request.base;

import p_0007.O_0009;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0005 implements Serializable {
    private static final long serialVersionUID = -7174118653689916252L;
    protected String baseUrl;
    protected String cacheKey;
    protected p_0077.O_0001 cacheMode;
    protected transient p_0100.O_0001 cachePolicy;
    protected long cacheTime;
    protected transient p_0092.O_0003 call;
    protected transient p_0101.O_0001 callback;
    protected transient OkHttpClient client;
    protected transient p_0117.O_0001 converter;
    protected transient Request mRequest;
    protected int retryCount;
    protected transient Object tag;
    protected transient O_0003 uploadInterceptor;
    protected String url;
    protected p_0074.O_0005 params = new p_0074.O_0005();
    protected p_0074.O_0001 headers = new p_0074.O_0001();

    public O_0005(String str) {
        this.url = str;
        this.baseUrl = str;
        p_0064.O_0002 o_0002 = p_0064.O_0001.f1615O_0001;
        String acceptLanguage = p_0074.O_0001.getAcceptLanguage();
        if (!TextUtils.isEmpty(acceptLanguage)) {
            headers(p_0074.O_0001.HEAD_KEY_ACCEPT_LANGUAGE, acceptLanguage);
        }
        String userAgent = p_0074.O_0001.getUserAgent();
        if (!TextUtils.isEmpty(userAgent)) {
            headers("User-Agent", userAgent);
        }
        o_0002.getClass();
        this.retryCount = o_0002.f1618O_0003;
        this.cacheMode = o_0002.f1619O_0006;
        this.cacheTime = o_0002.f1620O_0005;
    }

    public p_0092.O_0003 adapt() {
        p_0092.O_0003 o_0003 = this.call;
        return o_0003 == null ? new O_0009(this) : o_0003;
    }

    public O_0005 addUrlParams(String str, List<String> list) {
        this.params.putUrlParams(str, list);
        return this;
    }

    public O_0005 cacheKey(String str) {
        p_0124.O_0001.O_0001(str, "cacheKey == null");
        this.cacheKey = str;
        return this;
    }

    public O_0005 cacheMode(p_0077.O_0001 o_0001) {
        this.cacheMode = o_0001;
        return this;
    }

    public O_0005 cachePolicy(p_0100.O_0001 o_0001) {
        p_0124.O_0001.O_0001(o_0001, "cachePolicy == null");
        this.cachePolicy = o_0001;
        return this;
    }

    public O_0005 cacheTime(long j) {
        if (j <= -1) {
            j = -1;
        }
        this.cacheTime = j;
        return this;
    }

    public O_0005 call(p_0092.O_0003 o_0003) {
        p_0124.O_0001.O_0001(o_0003, "call == null");
        this.call = o_0003;
        return this;
    }

    public O_0005 client(OkHttpClient okHttpClient) {
        p_0124.O_0001.O_0001(okHttpClient, "OkHttpClient == null");
        this.client = okHttpClient;
        return this;
    }

    public O_0005 converter(p_0117.O_0001 o_0001) {
        p_0124.O_0001.O_0001(o_0001, "converter == null");
        return this;
    }

    public Response execute() {
        try { return getRawCall().execute(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    public abstract Request generateRequest(RequestBody requestBody);

    public abstract RequestBody generateRequestBody();

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public String getCacheKey() {
        return this.cacheKey;
    }

    public p_0077.O_0001 getCacheMode() {
        return this.cacheMode;
    }

    public p_0100.O_0001 getCachePolicy() {
        return this.cachePolicy;
    }

    public long getCacheTime() {
        return this.cacheTime;
    }

    public p_0117.O_0001 getConverter() {
        p_0124.O_0001.O_0001(null, "converter == null, do you forget to call Request#converter(Converter<T>) ?");
        throw null;
    }

    public p_0074.O_0006 getFileParam(String str) {
        List<p_0074.O_0006> list = this.params.fileParamsMap.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public p_0074.O_0001 getHeaders() {
        return this.headers;
    }

    public abstract p_0074.O_0003 getMethod();

    public p_0074.O_0005 getParams() {
        return this.params;
    }

    public Call getRawCall() {
        RequestBody requestBodyGenerateRequestBody = generateRequestBody();
        if (requestBodyGenerateRequestBody != null) {
            O_0006 o_0006 = new O_0006();
            o_0006.f3791O_0001 = requestBodyGenerateRequestBody;
            this.mRequest = generateRequest(o_0006);
        } else {
            this.mRequest = generateRequest(null);
        }
        if (this.client == null) {
            p_0064.O_0002 o_0002 = p_0064.O_0001.f1615O_0001;
            p_0124.O_0001.O_0001(o_0002.f1617O_0002, "please call OkGo.getInstance().setOkHttpClient() first in application!");
            this.client = o_0002.f1617O_0002;
        }
        return this.client.newCall(this.mRequest);
    }

    public Request getRequest() {
        return this.mRequest;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public Object getTag() {
        return this.tag;
    }

    public String getUrl() {
        return this.url;
    }

    public String getUrlParam(String str) {
        List<String> list = this.params.urlParamsMap.get(str);
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    public O_0005 headers(p_0074.O_0001 o_0001) {
        this.headers.put(o_0001);
        return this;
    }

    public O_0005 params(p_0074.O_0005 o_0005) {
        this.params.put(o_0005);
        return this;
    }

    public O_0005 removeAllHeaders() {
        this.headers.clear();
        return this;
    }

    public O_0005 removeAllParams() {
        this.params.clear();
        return this;
    }

    public O_0005 removeHeader(String str) {
        this.headers.remove(str);
        return this;
    }

    public O_0005 removeParam(String str) {
        this.params.remove(str);
        return this;
    }

    public O_0005 retryCount(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("retryCount must > 0");
        }
        this.retryCount = i;
        return this;
    }

    public O_0005 tag(Object obj) {
        this.tag = obj;
        return this;
    }

    public O_0005 uploadInterceptor(O_0003 o_0003) {
        return this;
    }

    public void execute(p_0101.O_0001 o_0001) {
        p_0124.O_0001.O_0001(o_0001, "callback == null");
        O_0009 o_0009 = (O_0009) adapt();
        o_0009.getClass();
        O_0005 o_0005 = (O_0005) ((p_0016.O_0001) ((p_0100.O_0001) o_0009.f82O_0002)).f406O_0001;
        if (o_0005.getCacheKey() == null) {
            o_0005.cacheKey(p_0124.O_0001.O_0002(o_0005.getBaseUrl(), o_0005.getParams().urlParamsMap));
        }
        if (o_0005.getCacheMode() == null) {
            o_0005.cacheMode(p_0077.O_0001.NO_CACHE);
        }
        if (o_0005.getCacheMode() == p_0077.O_0001.NO_CACHE) {
            ((p_0100.O_0001) o_0009.f82O_0002).O_0001();
        } else {
            int i = p_0126.O_0001.f1624O_0001;
            o_0005.getCacheKey();
            throw null;
        }
    }

    public O_0005 headers(String str, String str2) {
        this.headers.put(str, str2);
        return this;
    }

    public O_0005 params(Map<String, String> map, boolean... zArr) {
        this.params.put(map, zArr);
        return this;
    }

    public <E> E adapt(p_0092.O_0006 o_0006) {
        p_0100.O_0001 o_0002;
        if (this.call == null) {
            int i = p_0092.O_0002.f1621O_0001[getCacheMode().ordinal()];
            if (i == 1) {
                o_0002 = new p_0100.O_0002(this, 0);
            } else if (i == 2) {
                o_0002 = new p_0100.O_0002(this, 2);
            } else if (i == 3) {
                o_0002 = new p_0100.O_0002(this, 3);
            } else if (i != 4) {
                o_0002 = i != 5 ? null : new p_0100.O_0002(this, 4);
            } else {
                o_0002 = new p_0100.O_0002(this, 1);
            }
            if (getCachePolicy() != null) {
                o_0002 = getCachePolicy();
            }
            p_0124.O_0001.O_0001(o_0002, "policy == null");
        }
        return (E) o_0006.O_0001();
    }

    public O_0005 params(String str, String str2, boolean... zArr) {
        this.params.put(str, str2, zArr);
        return this;
    }

    public O_0005 params(String str, int i, boolean... zArr) {
        this.params.put(str, i, zArr);
        return this;
    }

    public O_0005 params(String str, float f, boolean... zArr) {
        this.params.put(str, f, zArr);
        return this;
    }

    public O_0005 params(String str, double d, boolean... zArr) {
        this.params.put(str, d, zArr);
        return this;
    }

    public O_0005 params(String str, long j, boolean... zArr) {
        this.params.put(str, j, zArr);
        return this;
    }

    public O_0005 params(String str, char c, boolean... zArr) {
        this.params.put(str, c, zArr);
        return this;
    }

    public O_0005 params(String str, boolean z, boolean... zArr) {
        this.params.put(str, z, zArr);
        return this;
    }

    public <E> E adapt(p_0092.O_0001 o_0001, p_0092.O_0006 o_0006) {
        p_0100.O_0001 o_0002;
        if (this.call == null) {
            int i = p_0092.O_0002.f1621O_0001[getCacheMode().ordinal()];
            if (i == 1) {
                o_0002 = new p_0100.O_0002(this, 0);
            } else if (i == 2) {
                o_0002 = new p_0100.O_0002(this, 2);
            } else if (i == 3) {
                o_0002 = new p_0100.O_0002(this, 3);
            } else if (i != 4) {
                o_0002 = i != 5 ? null : new p_0100.O_0002(this, 4);
            } else {
                o_0002 = new p_0100.O_0002(this, 1);
            }
            if (getCachePolicy() != null) {
                o_0002 = getCachePolicy();
            }
            p_0124.O_0001.O_0001(o_0002, "policy == null");
        }
        return (E) o_0006.O_0001();
    }

    public void setCallback(p_0101.O_0001 o_0001) {
    }
}
