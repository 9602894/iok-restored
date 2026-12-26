package p_0022;

import com.google.common.util.concurrent.O_0028;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 implements ThreadFactory {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0002 f466O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f467O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0006 f468O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final boolean f469O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final AtomicInteger f470O_0005;

    public O_0003(O_0002 o_0002, String str, boolean z) {
        O_0006 o_0006 = O_0006.f471O_0001;
        this.f470O_0005 = new AtomicInteger();
        this.f466O_0001 = o_0002;
        this.f467O_0002 = str;
        this.f468O_0003 = o_0006;
        this.f469O_0006 = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        O_0028 o_0028 = new O_0028(this, 1, runnable, false);
        this.f466O_0001.getClass();
        O_0001 o_0001 = new O_0001(o_0028);
        o_0001.setName("glide-" + this.f467O_0002 + "-thread-" + this.f470O_0005.getAndIncrement());
        return o_0001;
    }
}
