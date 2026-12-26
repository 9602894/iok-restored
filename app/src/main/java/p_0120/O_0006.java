package p_0120;

import java.io.FilterInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 extends FilterInputStream {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ O_0005 f2011O_0001;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0006(O_0005 o_0005, InputStream inputStream) {
        super(inputStream);
        this.f2011O_0001 = o_0005;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((FilterInputStream) this).in = org.eclipse.jetty.util.O_0008.f4481O_0003;
    }
}
