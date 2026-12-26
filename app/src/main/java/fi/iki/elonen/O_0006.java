package fi.iki.elonen;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final File f3963O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final FileOutputStream f3964O_0002;

    public O_0006(File file) throws IOException {
        File fileCreateTempFile = File.createTempFile("NanoHTTPD-", "", file);
        this.f3963O_0001 = fileCreateTempFile;
        this.f3964O_0002 = new FileOutputStream(fileCreateTempFile);
    }
}
