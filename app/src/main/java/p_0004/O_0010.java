package p_0004;

import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public interface O_0010 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final Charset f189O_0001 = Charset.forName("UTF-8");

    void O_0001(MessageDigest messageDigest);

    boolean equals(Object obj);

    int hashCode();
}
