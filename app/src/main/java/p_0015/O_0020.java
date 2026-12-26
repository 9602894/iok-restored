package p_0015;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class O_0020 implements p_0032.O_0007 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public volatile Object f311O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f312O_0002;

    public /* synthetic */ O_0020(Object obj) {
        this.f312O_0002 = obj;
    }

    public p_0017.O_0001 O_0001() {
        if (((p_0017.O_0001) this.f311O_0001) == null) {
            synchronized (this) {
                try {
                    if (((p_0017.O_0001) this.f311O_0001) == null) {
                        File cacheDir = ((p_0017.O_0006) ((p_0080.O_0010) this.f312O_0002).f2103O_0002).f452O_0002.getCacheDir();
                        p_0017.O_0003 o_0003 = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            o_0003 = new p_0017.O_0003(file);
                        }
                        this.f311O_0001 = o_0003;
                    }
                    if (((p_0017.O_0001) this.f311O_0001) == null) {
                        this.f311O_0001 = new p_0004.O_0007(7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (p_0017.O_0001) this.f311O_0001;
    }

    @Override // p_0032.O_0007
    public Object get() {
        if (this.f311O_0001 == null) {
            synchronized (this) {
                try {
                    if (this.f311O_0001 == null) {
                        Object obj = ((p_0032.O_0007) this.f312O_0002).get();
                        p_0032.O_0010.O_0003(obj, "Argument must not be null");
                        this.f311O_0001 = obj;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f311O_0001;
    }
}
