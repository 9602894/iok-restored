package p_0014;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f112O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final long[] f113O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final File[] f114O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final File[] f115O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public boolean f116O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0003 f117O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final /* synthetic */ O_0005 f118O_0008;

    public O_0006(O_0005 o_0005, String str) {
        this.f118O_0008 = o_0005;
        this.f112O_0001 = str;
        int i = o_0005.f125O_0008;
        this.f113O_0002 = new long[i];
        this.f114O_0003 = new File[i];
        this.f115O_0006 = new File[i];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i2 = 0; i2 < o_0005.f125O_0008; i2++) {
            sb.append(i2);
            File[] fileArr = this.f114O_0003;
            String string = sb.toString();
            File file = o_0005.f119O_0001;
            fileArr[i2] = new File(file, string);
            sb.append(".tmp");
            this.f115O_0006[i2] = new File(file, sb.toString());
            sb.setLength(length);
        }
    }

    public final String O_0001() {
        StringBuilder sb = new StringBuilder();
        for (long j : this.f113O_0002) {
            sb.append(' ');
            sb.append(j);
        }
        return sb.toString();
    }
}
