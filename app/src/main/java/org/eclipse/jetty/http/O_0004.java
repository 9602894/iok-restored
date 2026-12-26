package org.eclipse.jetty.http;

import androidx.media3.exoplayer.rtsp.RtspHeaders;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0004 extends p_0015.O_0008 {
    public O_0004(int arg0) { super(arg0); }


    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final O_0004 f4332O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final p_0024.O_0010 f4333O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final p_0024.O_0010 f4334O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final p_0024.O_0010 f4335O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public static final p_0024.O_0010 f4336O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public static final p_0024.O_0010 f4337O_0012;

    static {
        O_0004 o_0004 = new O_0004(10);
        f4332O_0005 = o_0004;
        f4333O_0009 = o_0004.O_0013(27, "Host");
        o_0004.O_0013(19, "Accept");
        o_0004.O_0013(20, "Accept-Charset");
        o_0004.O_0013(21, p_0074.O_0001.HEAD_KEY_ACCEPT_ENCODING);
        o_0004.O_0013(22, p_0074.O_0001.HEAD_KEY_ACCEPT_LANGUAGE);
        f4334O_0008 = o_0004.O_0013(12, "Content-Length");
        f4335O_0010 = o_0004.O_0013(1, "Connection");
        o_0004.O_0013(57, "Cache-Control");
        o_0004.O_0013(2, "Date");
        o_0004.O_0013(3, p_0074.O_0001.HEAD_KEY_PRAGMA);
        o_0004.O_0013(4, "Trailer");
        o_0004.O_0013(5, "Transfer-Encoding");
        o_0004.O_0013(6, "Upgrade");
        o_0004.O_0013(7, RtspHeaders.VIA);
        o_0004.O_0013(8, "Warning");
        o_0004.O_0013(9, RtspHeaders.ALLOW);
        o_0004.O_0013(10, "Content-Encoding");
        o_0004.O_0013(11, RtspHeaders.CONTENT_LANGUAGE);
        o_0004.O_0013(13, RtspHeaders.CONTENT_LOCATION);
        o_0004.O_0013(14, "Content-MD5");
        o_0004.O_0013(15, p_0074.O_0001.HEAD_KEY_CONTENT_RANGE);
        f4336O_0007 = o_0004.O_0013(16, "Content-Type");
        o_0004.O_0013(17, "Expires");
        f4337O_0012 = o_0004.O_0013(18, p_0074.O_0001.HEAD_KEY_LAST_MODIFIED);
        o_0004.O_0013(23, RtspHeaders.AUTHORIZATION);
        o_0004.O_0013(24, "Expect");
        o_0004.O_0013(25, "Forwarded");
        o_0004.O_0013(26, "From");
        o_0004.O_0013(28, "If-Match");
        o_0004.O_0013(29, p_0074.O_0001.HEAD_KEY_IF_MODIFIED_SINCE);
        o_0004.O_0013(30, p_0074.O_0001.HEAD_KEY_IF_NONE_MATCH);
        o_0004.O_0013(31, "If-Range");
        o_0004.O_0013(32, "If-Unmodified-Since");
        o_0004.O_0013(33, "Keep-Alive");
        o_0004.O_0013(34, "Max-Forwards");
        o_0004.O_0013(35, "Proxy-Authorization");
        o_0004.O_0013(36, "Range");
        o_0004.O_0013(37, "Request-Range");
        o_0004.O_0013(38, "Referer");
        o_0004.O_0013(39, "TE");
        o_0004.O_0013(40, "User-Agent");
        o_0004.O_0013(41, "X-Forwarded-For");
        o_0004.O_0013(59, "X-Forwarded-Proto");
        o_0004.O_0013(60, "X-Forwarded-Server");
        o_0004.O_0013(61, "X-Forwarded-Host");
        o_0004.O_0013(42, "Accept-Ranges");
        o_0004.O_0013(43, "Age");
        o_0004.O_0013(44, p_0074.O_0001.HEAD_KEY_E_TAG);
        o_0004.O_0013(45, "Location");
        o_0004.O_0013(46, RtspHeaders.PROXY_AUTHENTICATE);
        o_0004.O_0013(47, "Retry-After");
        o_0004.O_0013(48, "Server");
        o_0004.O_0013(49, "Servlet-Engine");
        o_0004.O_0013(50, "Vary");
        o_0004.O_0013(51, RtspHeaders.WWW_AUTHENTICATE);
        o_0004.O_0013(52, p_0074.O_0001.HEAD_KEY_COOKIE);
        o_0004.O_0013(53, p_0074.O_0001.HEAD_KEY_SET_COOKIE);
        o_0004.O_0013(54, p_0074.O_0001.HEAD_KEY_SET_COOKIE2);
        o_0004.O_0013(55, "MIME-Version");
        o_0004.O_0013(56, "identity");
        o_0004.O_0013(58, "Proxy-Connection");
    }
}
