package p_0018;

import android.net.Uri;
import android.text.TextUtils;
import java.net.URL;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0012 implements p_0004.O_0010 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0011 f491O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final URL f492O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final String f493O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public String f494O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public URL f495O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public volatile byte[] f496O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public int f497O_0010;

    public O_0012(URL url) {
        O_0011 o_0011 = O_0014.f498O_0001;
        p_0032.O_0010.O_0003(url, "Argument must not be null");
        this.f492O_0003 = url;
        this.f493O_0006 = null;
        p_0032.O_0010.O_0003(o_0011, "Argument must not be null");
        this.f491O_0002 = o_0011;
    }

    @Override // p_0004.O_0010
    public final void O_0001(MessageDigest messageDigest) {
        if (this.f496O_0008 == null) {
            this.f496O_0008 = O_0003().getBytes(p_0004.O_0010.f189O_0001);
        }
        messageDigest.update(this.f496O_0008);
    }

    public final String O_0003() {
        String str = this.f493O_0006;
        if (str != null) {
            return str;
        }
        URL url = this.f492O_0003;
        p_0032.O_0010.O_0003(url, "Argument must not be null");
        return url.toString();
    }

    public final URL O_0006() {
        if (this.f495O_0009 == null) {
            if (TextUtils.isEmpty(this.f494O_0005)) {
                String string = this.f493O_0006;
                if (TextUtils.isEmpty(string)) {
                    URL url = this.f492O_0003;
                    p_0032.O_0010.O_0003(url, "Argument must not be null");
                    string = url.toString();
                }
                this.f494O_0005 = Uri.encode(string, "@#&=*+-_.,:!?()/~'%;$");
            }
            try { this.f495O_0009 = new URL(this.f494O_0005); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return this.f495O_0009;
    }

    @Override // p_0004.O_0010
    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0012)) {
            return false;
        }
        O_0012 o_0012 = (O_0012) obj;
        return O_0003().equals(o_0012.O_0003()) && this.f491O_0002.equals(o_0012.f491O_0002);
    }

    @Override // p_0004.O_0010
    public final int hashCode() {
        if (this.f497O_0010 == 0) {
            int iHashCode = O_0003().hashCode();
            this.f497O_0010 = iHashCode;
            this.f497O_0010 = this.f491O_0002.f502O_0002.hashCode() + (iHashCode * 31);
        }
        return this.f497O_0010;
    }

    public final String toString() {
        return O_0003();
    }

    public O_0012(String str) {
        O_0011 o_0011 = O_0014.f498O_0001;
        this.f492O_0003 = null;
        if (!TextUtils.isEmpty(str)) {
            this.f493O_0006 = str;
            p_0032.O_0010.O_0003(o_0011, "Argument must not be null");
            this.f491O_0002 = o_0011;
            return;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }
}
