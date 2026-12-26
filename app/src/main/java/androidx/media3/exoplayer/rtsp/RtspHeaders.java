package androidx.media3.exoplayer.rtsp;

import androidx.annotation.Nullable;
import androidx.media3.common.util.Util;
import com.google.common.collect.O_0039;
import com.google.common.collect.O_0027;
import com.google.common.collect.O_0095;
import com.google.common.collect.O_0034;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class RtspHeaders {
    public static final String ACCEPT = "Accept";
    public static final String ALLOW = "Allow";
    public static final String AUTHORIZATION = "Authorization";
    public static final String BANDWIDTH = "Bandwidth";
    public static final String BLOCKSIZE = "Blocksize";
    public static final String CACHE_CONTROL = "Cache-Control";
    public static final String CONNECTION = "Connection";
    public static final String CONTENT_BASE = "Content-Base";
    public static final String CONTENT_ENCODING = "Content-Encoding";
    public static final String CONTENT_LANGUAGE = "Content-Language";
    public static final String CONTENT_LENGTH = "Content-Length";
    public static final String CONTENT_LOCATION = "Content-Location";
    public static final String CONTENT_TYPE = "Content-Type";
    public static final String CSEQ = "CSeq";
    public static final String DATE = "Date";
    public static final RtspHeaders EMPTY = new Builder().build();
    public static final String EXPIRES = "Expires";
    public static final String LOCATION = "Location";
    public static final String PROXY_AUTHENTICATE = "Proxy-Authenticate";
    public static final String PROXY_REQUIRE = "Proxy-Require";
    public static final String PUBLIC = "Public";
    public static final String RANGE = "Range";
    public static final String RTCP_INTERVAL = "RTCP-Interval";
    public static final String RTP_INFO = "RTP-Info";
    public static final String SCALE = "Scale";
    public static final String SESSION = "Session";
    public static final String SPEED = "Speed";
    public static final String SUPPORTED = "Supported";
    public static final String TIMESTAMP = "Timestamp";
    public static final String TRANSPORT = "Transport";
    public static final String USER_AGENT = "User-Agent";
    public static final String VIA = "Via";
    public static final String WWW_AUTHENTICATE = "WWW-Authenticate";
    private final O_0034 namesAndValues;

    public static final class Builder {
        private final O_0095 namesAndValuesBuilder;

        @CanIgnoreReturnValue
        public Builder add(String str, String str2) {
            this.namesAndValuesBuilder.O_0010(RtspHeaders.convertToStandardHeaderName(str.trim()), str2.trim());
            return this;
        }

        @CanIgnoreReturnValue
        public Builder addAll(List<String> list) {
            for (int i = 0; i < list.size(); i++) {
                String[] strArrSplitAtFirst = Util.splitAtFirst(list.get(i), ":\\s?");
                if (strArrSplitAtFirst.length == 2) {
                    add(strArrSplitAtFirst[0], strArrSplitAtFirst[1]);
                }
            }
            return this;
        }

        public RtspHeaders build() {
            return new RtspHeaders(this);
        }

        public Builder() {
            this.namesAndValuesBuilder = new O_0095();
        }

        @CanIgnoreReturnValue
        public Builder addAll(Map<String, String> map) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                add(entry.getKey(), entry.getValue());
            }
            return this;
        }

        public Builder(String str, @Nullable String str2, int i) {
            this();
            add("User-Agent", str);
            add(RtspHeaders.CSEQ, String.valueOf(i));
            if (str2 != null) {
                add(RtspHeaders.SESSION, str2);
            }
        }

        private Builder(O_0095 o_0095) {
            this.namesAndValuesBuilder = o_0095;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String convertToStandardHeaderName(String str) {
        if (p_0047.O_0001.O_0010(str, "Accept")) {
            return "Accept";
        }
        if (p_0047.O_0001.O_0010(str, ALLOW)) {
            return ALLOW;
        }
        if (p_0047.O_0001.O_0010(str, AUTHORIZATION)) {
            return AUTHORIZATION;
        }
        if (p_0047.O_0001.O_0010(str, BANDWIDTH)) {
            return BANDWIDTH;
        }
        if (p_0047.O_0001.O_0010(str, BLOCKSIZE)) {
            return BLOCKSIZE;
        }
        if (p_0047.O_0001.O_0010(str, "Cache-Control")) {
            return "Cache-Control";
        }
        if (p_0047.O_0001.O_0010(str, "Connection")) {
            return "Connection";
        }
        if (p_0047.O_0001.O_0010(str, CONTENT_BASE)) {
            return CONTENT_BASE;
        }
        if (p_0047.O_0001.O_0010(str, "Content-Encoding")) {
            return "Content-Encoding";
        }
        if (p_0047.O_0001.O_0010(str, CONTENT_LANGUAGE)) {
            return CONTENT_LANGUAGE;
        }
        if (p_0047.O_0001.O_0010(str, "Content-Length")) {
            return "Content-Length";
        }
        if (p_0047.O_0001.O_0010(str, CONTENT_LOCATION)) {
            return CONTENT_LOCATION;
        }
        if (p_0047.O_0001.O_0010(str, "Content-Type")) {
            return "Content-Type";
        }
        if (p_0047.O_0001.O_0010(str, CSEQ)) {
            return CSEQ;
        }
        if (p_0047.O_0001.O_0010(str, "Date")) {
            return "Date";
        }
        if (p_0047.O_0001.O_0010(str, "Expires")) {
            return "Expires";
        }
        if (p_0047.O_0001.O_0010(str, "Location")) {
            return "Location";
        }
        if (p_0047.O_0001.O_0010(str, PROXY_AUTHENTICATE)) {
            return PROXY_AUTHENTICATE;
        }
        if (p_0047.O_0001.O_0010(str, PROXY_REQUIRE)) {
            return PROXY_REQUIRE;
        }
        if (p_0047.O_0001.O_0010(str, PUBLIC)) {
            return PUBLIC;
        }
        if (p_0047.O_0001.O_0010(str, "Range")) {
            return "Range";
        }
        if (p_0047.O_0001.O_0010(str, RTP_INFO)) {
            return RTP_INFO;
        }
        if (p_0047.O_0001.O_0010(str, RTCP_INTERVAL)) {
            return RTCP_INTERVAL;
        }
        if (p_0047.O_0001.O_0010(str, SCALE)) {
            return SCALE;
        }
        if (p_0047.O_0001.O_0010(str, SESSION)) {
            return SESSION;
        }
        if (p_0047.O_0001.O_0010(str, SPEED)) {
            return SPEED;
        }
        if (p_0047.O_0001.O_0010(str, SUPPORTED)) {
            return SUPPORTED;
        }
        if (p_0047.O_0001.O_0010(str, TIMESTAMP)) {
            return TIMESTAMP;
        }
        if (p_0047.O_0001.O_0010(str, TRANSPORT)) {
            return TRANSPORT;
        }
        if (p_0047.O_0001.O_0010(str, "User-Agent")) {
            return "User-Agent";
        }
        if (p_0047.O_0001.O_0010(str, VIA)) {
            return VIA;
        }
        return p_0047.O_0001.O_0010(str, WWW_AUTHENTICATE) ? WWW_AUTHENTICATE : str;
    }

    public O_0034 asMultiMap() {
        return this.namesAndValues;
    }

    public Builder buildUpon() {
        O_0095 o_0095 = new O_0095();
        for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (this.namesAndValues.asMap().entrySet())) {
            o_0095.O_0009(entry.getKey(), (Iterable) entry.getValue());
        }
        return new Builder(o_0095);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RtspHeaders) {
            return this.namesAndValues.equals(((RtspHeaders) obj).namesAndValues);
        }
        return false;
    }

    @Nullable
    public String get(String str) {
        O_0027 o_0027Values = values(str);
        if (o_0027Values.isEmpty()) {
            return null;
        }
        return (String) O_0039.O_0017(o_0027Values);
    }

    public int hashCode() {
        return this.namesAndValues.hashCode();
    }

    public O_0027 values(String str) {
        return this.namesAndValues.get((Object) convertToStandardHeaderName(str));
    }

    private RtspHeaders(Builder builder) {
        this.namesAndValues = builder.namesAndValuesBuilder.O_0008();
    }
}
