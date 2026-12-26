package p_0017;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class O_0010 implements p_0035.O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final MessageDigest f462O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0035.O_0010 f463O_0002 = new p_0035.O_0010();

    public O_0010(MessageDigest messageDigest) {
        this.f462O_0001 = messageDigest;
    }

    @Override // p_0035.O_0005
    public final p_0035.O_0010 O_0002() {
        return this.f463O_0002;
    }
}
