package com.bumptech.glide.load.data;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes.dex */
public final class O_0014 implements O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0018.O_0012 f2907O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f2908O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public HttpURLConnection f2909O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public InputStream f2910O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public volatile boolean f2911O_0005;

    public O_0014(p_0018.O_0012 o_0012, int i) {
        this.f2907O_0001 = o_0012;
        this.f2908O_0002 = i;
    }

    public static int O_0003(HttpURLConnection httpURLConnection) {
        try {
            return httpURLConnection.getResponseCode();
        } catch (IOException e) {
            if (!Log.isLoggable("HttpUrlFetcher", 3)) {
                return -1;
            }
            Log.d("HttpUrlFetcher", "Failed to get a response code", e);
            return -1;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final Class O_0001() {
        return InputStream.class;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0002() {
        InputStream inputStream = this.f2910O_0006;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f2909O_0003;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f2909O_0003 = null;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0006(com.bumptech.glide.O_0008 o_0008, O_0006 o_0006) {
        StringBuilder sb;
        p_0018.O_0012 o_0012 = this.f2907O_0001;
        int i = p_0032.O_0012.f820O_0002;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            o_0006.O_0009(O_0005(o_0012.O_0006(), 0, null, o_0012.f491O_0002.O_0002()));
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                sb = new StringBuilder("Finished http url fetcher fetch in ");
                sb.append(p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
                String string = sb.toString();
            }
        } catch (IOException e) {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                Log.d("HttpUrlFetcher", "Failed to load data for url", e);
            }
            o_0006.O_0003(e);
            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
            } else {
                sb = new StringBuilder("Finished http url fetcher fetch in ");
            }
        } finally {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                Log.v("HttpUrlFetcher", "Finished http url fetcher fetch in " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
            }
        }
    }

    public final InputStream O_0005(URL url, int i, URL url2, Map map) throws p_0004.O_0005 {
        if (i >= 5) {
            throw new p_0004.O_0005("Too many (> 5) redirects!", -1);
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new p_0004.O_0005("In re-direct loop", -1);
                }
            } catch (URISyntaxException unused) {
            }
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (map.entrySet())) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            int i2 = this.f2908O_0002;
            httpURLConnection.setConnectTimeout(i2);
            httpURLConnection.setReadTimeout(i2);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f2909O_0003 = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.f2910O_0006 = this.f2909O_0003.getInputStream();
                if (this.f2911O_0005) {
                    return null;
                }
                int iO_0003 = O_0003(this.f2909O_0003);
                int i3 = iO_0003 / 100;
                if (i3 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f2909O_0003;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.f2910O_0006 = new p_0032.O_0005(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                Log.d("HttpUrlFetcher", "Got non empty content encoding: " + httpURLConnection2.getContentEncoding());
                            }
                            this.f2910O_0006 = httpURLConnection2.getInputStream();
                        }
                        return this.f2910O_0006;
                    } catch (IOException e) {
                        throw new p_0004.O_0005("Failed to obtain InputStream", O_0003(httpURLConnection2), e);
                    }
                }
                if (i3 != 3) {
                    if (iO_0003 == -1) {
                        throw new p_0004.O_0005(iO_0003);
                    }
                    try {
                        throw new p_0004.O_0005(this.f2909O_0003.getResponseMessage(), iO_0003);
                    } catch (IOException e2) {
                        throw new p_0004.O_0005("Failed to get a response message", iO_0003, e2);
                    }
                }
                String headerField = this.f2909O_0003.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new p_0004.O_0005("Received empty or null redirect url", iO_0003);
                }
                try {
                    URL url3 = new URL(url, headerField);
                    O_0002();
                    return O_0005(url3, i + 1, url, map);
                } catch (MalformedURLException e3) {
                    throw new p_0004.O_0005(p_0008.O_0001.O_0029("Bad redirect url: ", headerField), iO_0003, e3);
                }
            } catch (IOException e4) {
                throw new p_0004.O_0005("Failed to connect or obtain data", O_0003(this.f2909O_0003), e4);
            }
        } catch (IOException e5) {
            throw new p_0004.O_0005("URL.openConnection threw", 0, e5);
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void cancel() {
        this.f2911O_0005 = true;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final p_0004.O_0001 getDataSource() {
        return p_0004.O_0001.REMOTE;
    }
}
