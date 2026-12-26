package p_0015;

import android.os.SystemClock;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class O_0045 implements O_0007, O_0010 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0012 f399O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0015 f400O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile int f401O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public volatile O_0005 f402O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public volatile Object f403O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public volatile p_0018.O_0018 f404O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public volatile O_0009 f405O_0008;

    public O_0045(O_0012 o_0012, O_0015 o_0015) {
        this.f399O_0001 = o_0012;
        this.f400O_0002 = o_0015;
    }

    @Override // p_0015.O_0010
    public final void O_0001(p_0004.O_0010 o_0010, Exception exc, com.bumptech.glide.load.data.O_0005 o_0005, p_0004.O_0001 o_0001) {
        this.f400O_0002.O_0001(o_0010, exc, o_0005, this.f404O_0009.f514O_0003.getDataSource());
    }

    @Override // p_0015.O_0007
    public final boolean O_0002() {
        if (this.f403O_0005 != null) {
            Object obj = this.f403O_0005;
            this.f403O_0005 = null;
            try {
                if (!O_0006(obj)) {
                    return true;
                }
            } catch (IOException e) {
                if (Log.isLoggable("SourceGenerator", 3)) {
                    Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e);
                }
            }
        }
        if (this.f402O_0006 != null && this.f402O_0006.O_0002()) {
            return true;
        }
        this.f402O_0006 = null;
        this.f404O_0009 = null;
        boolean z = false;
        while (!z && this.f401O_0003 < this.f399O_0001.O_0002().size()) {
            ArrayList arrayListO_0002 = this.f399O_0001.O_0002();
            int i = this.f401O_0003;
            this.f401O_0003 = i + 1;
            this.f404O_0009 = (p_0018.O_0018) arrayListO_0002.get(i);
            if (this.f404O_0009 != null && (this.f399O_0001.f250O_0016.O_0001(this.f404O_0009.f514O_0003.getDataSource()) || this.f399O_0001.O_0003(this.f404O_0009.f514O_0003.O_0001()) != null)) {
                try { this.f404O_0009.f514O_0003.O_0006(this.f399O_0001.f249O_0015, new p_0007.O_0009((O_0010) this, (Object) this.f404O_0009, 2)); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                z = true;
            }
        }
        return z;
    }

    @Override // p_0015.O_0010
    public final void O_0003(p_0004.O_0010 o_0010, Object obj, com.bumptech.glide.load.data.O_0005 o_0005, p_0004.O_0001 o_0001, p_0004.O_0010 o_00102) {
        this.f400O_0002.O_0003(o_0010, obj, o_0005, this.f404O_0009.f514O_0003.getDataSource(), o_0010);
    }

    public final boolean O_0006(Object obj) throws Throwable {
        boolean z = false;
        int i = p_0032.O_0012.f820O_0002;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        try {
            com.bumptech.glide.load.data.O_0008 o_0008O_0010 = this.f399O_0001.f237O_0003.O_0002().O_0010(obj);
            Object objO_0006 = o_0008O_0010.O_0006();
            p_0004.O_0006 O_00062 = this.f399O_0001.O_0006(objO_0006);
            O_0008 o_0008 = new O_0008(O_00062, 0, objO_0006, this.f399O_0001.f243O_0007);
            p_0004.O_0010 o_0010 = this.f404O_0009.f512O_0001;
            O_0012 o_0012 = this.f399O_0001;
            O_0009 o_0009 = new O_0009(o_0010, o_0012.f248O_0011);
            p_0017.O_0001 O_00012 = o_0012.f242O_0010.O_0001();
            O_00012.O_0013(o_0009, o_0008);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + o_0009 + ", data: " + obj + ", encoder: " + O_00062 + ", duration: " + p_0032.O_0012.O_0001(jElapsedRealtimeNanos));
            }
            if (O_00012.O_0009(o_0009) != null) {
                this.f405O_0008 = o_0009;
                this.f402O_0006 = new O_0005(Collections.singletonList(this.f404O_0009.f512O_0001), this.f399O_0001, this);
                this.f404O_0009.f514O_0003.O_0002();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f405O_0008 + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f400O_0002.O_0003(this.f404O_0009.f512O_0001, o_0008O_0010.O_0006(), this.f404O_0009.f514O_0003, this.f404O_0009.f514O_0003.getDataSource(), this.f404O_0009.f512O_0001);
                return false;
            } catch (Throwable th) {
                z = true;
                if (!z) {
                    this.f404O_0009.f514O_0003.O_0002();
                }
                throw th;
            }
        } catch (Throwable th2) {
        }
        return false;
    }

    @Override // p_0015.O_0007
    public final void cancel() {
        p_0018.O_0018 o_0018 = this.f404O_0009;
        if (o_0018 != null) {
            o_0018.f514O_0003.cancel();
        }
    }
}
