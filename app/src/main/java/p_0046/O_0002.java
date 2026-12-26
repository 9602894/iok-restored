package p_0046;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okio.Buffer;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 implements Interceptor {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final Charset f1628O_0006 = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public volatile O_0001 f1629O_0001 = O_0001.NONE;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Level f1630O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Logger f1631O_0003;

    public O_0002(String str) {
        this.f1631O_0003 = Logger.getLogger(str);
    }

    public static boolean O_0002(MediaType mediaType) {
        if (mediaType == null) {
            return false;
        }
        if (mediaType.type() != null && mediaType.type().equals("text")) {
            return true;
        }
        String strSubtype = mediaType.subtype();
        if (strSubtype != null) {
            String lowerCase = strSubtype.toLowerCase();
            if (lowerCase.contains("x-www-form-urlencoded") || lowerCase.contains("json") || lowerCase.contains("xml") || lowerCase.contains("html")) {
                return true;
            }
        }
        return false;
    }

    public final void O_0001(Request request) {
        try {
            RequestBody requestBodyBody = request.newBuilder().build().body();
            if (requestBodyBody == null) {
                return;
            }
            Buffer buffer = new Buffer();
            requestBodyBody.writeTo(buffer);
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            Charset charset = f1628O_0006;
            Charset charset2 = mediaTypeContentType != null ? mediaTypeContentType.charset(charset) : charset;
            if (charset2 != null) {
                charset = charset2;
            }
            O_0003("\tbody:" + buffer.readString(charset));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void O_0003(String str) {
        this.f1631O_0003.log(this.f1630O_0002, str);
    }

    public final void O_0006(O_0001 o_0001) {
        if (this.f1629O_0001 == null) {
            throw new NullPointerException("printLevel == null. Use Level.NONE instead.");
        }
        this.f1629O_0001 = o_0001;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) throws Exception {
        StringBuilder sb;
        Request request = chain.request();
        if (this.f1629O_0001 == O_0001.NONE) {
            return chain.proceed(request);
        }
        Connection connection = chain.connection();
        O_0001 o_0001 = this.f1629O_0001;
        O_0001 o_00012 = O_0001.BODY;
        boolean z = o_0001 == o_00012;
        boolean z2 = this.f1629O_0001 == o_00012 || this.f1629O_0001 == O_0001.HEADERS;
        RequestBody requestBodyBody = request.body();
        boolean z3 = requestBodyBody != null;
        try {
            O_0003("--> " + request.method() + ' ' + request.url() + ' ' + (connection != null ? connection.protocol() : Protocol.HTTP_1_1));
            if (z2) {
                if (z3) {
                    if (requestBodyBody.contentType() != null) {
                        O_0003("\tContent-Type: " + requestBodyBody.contentType());
                    }
                    if (requestBodyBody.contentLength() != -1) {
                        O_0003("\tContent-Length: " + requestBodyBody.contentLength());
                    }
                }
                Headers headers = request.headers();
                int size = headers.size();
                for (int i = 0; i < size; i++) {
                    String strName = headers.name(i);
                    if (!"Content-Type".equalsIgnoreCase(strName) && !"Content-Length".equalsIgnoreCase(strName)) {
                        O_0003("\t" + strName + ": " + headers.value(i));
                    }
                }
                O_0003(" ");
                if (z && z3) {
                    if (O_0002(requestBodyBody.contentType())) {
                        O_0001(request);
                    } else {
                        O_0003("\tbody: maybe [binary body], omitted!");
                    }
                }
            }
            sb = new StringBuilder("--> END ");
        } catch (Exception e) {
            e.printStackTrace();
            sb = new StringBuilder("--> END ");
        } finally {
            O_0003("--> END " + request.method());
        }
        sb.append(request.method());
        String string = sb.toString();
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            Response responseBuild = responseProceed.newBuilder().build();
            ResponseBody responseBodyBody = responseBuild.body();
            O_0001 o_00013 = this.f1629O_0001;
            O_0001 o_00014 = O_0001.BODY;
            boolean z4 = o_00013 == o_00014;
            boolean z5 = this.f1629O_0001 == o_00014 || this.f1629O_0001 == O_0001.HEADERS;
            try {
                try {
                    O_0003("<-- " + responseBuild.code() + ' ' + responseBuild.message() + ' ' + responseBuild.request().url() + " (" + millis + "ms）");
                    if (z5) {
                        Headers headers2 = responseBuild.headers();
                        int size2 = headers2.size();
                        for (int i2 = 0; i2 < size2; i2++) {
                            O_0003("\t" + headers2.name(i2) + ": " + headers2.value(i2));
                        }
                        O_0003(" ");
                        if (z4 && HttpHeaders.hasBody(responseBuild) && responseBodyBody != null) {
                            if (O_0002(responseBodyBody.contentType())) {
                                InputStream inputStreamByteStream = responseBodyBody.byteStream();
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i3 = inputStreamByteStream.read(bArr);
                                    if (i3 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream.write(bArr, 0, i3);
                                }
                                byteArrayOutputStream.close();
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                MediaType mediaTypeContentType = responseBodyBody.contentType();
                                Charset charset = f1628O_0006;
                                Charset charset2 = mediaTypeContentType != null ? mediaTypeContentType.charset(charset) : charset;
                                if (charset2 != null) {
                                    charset = charset2;
                                }
                                O_0003("\tbody:" + new String(byteArray, charset));
                                responseProceed = responseProceed.newBuilder().body(ResponseBody.create(responseBodyBody.contentType(), byteArray)).build();
                            } else {
                                O_0003("\tbody: maybe [binary body], omitted!");
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return responseProceed;
            } finally {
                O_0003("<-- END HTTP");
            }
        } catch (Exception e3) {
            O_0003("<-- HTTP FAILED: " + e3);
            throw e3;
        }
    }
}
