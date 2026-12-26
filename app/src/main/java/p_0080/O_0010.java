package p_0080;

import p_0018.O_0017;
import p_0018.O_0021;
import p_0018.O_0019;
import p_0018.O_0029;
import p_0018.O_0043;
import p_0018.O_0032;
import p_0037.O_0016;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0010 implements O_0019, p_0018.O_0001, O_0043, O_0016 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static O_0010 f2101O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2102O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f2103O_0002;

    public /* synthetic */ O_0010(int i, boolean z) {
        this.f2102O_0001 = i;
    }

    @Override // p_0018.O_0001
    public com.bumptech.glide.load.data.O_0005 O_0001(AssetManager assetManager, String str) {
        return new com.bumptech.glide.load.data.O_0012(assetManager, str, 1);
    }

    public void O_0002() {
        if (((Thread) this.f2103O_0002) == Thread.currentThread()) {
            return;
        }
        throw new Error("All QuickJS methods must be called on the same thread. Invalid QuickJS thread access: current thread is " + Thread.currentThread() + " while the locker has thread " + ((Thread) this.f2103O_0002));
    }

    @Override // p_0018.O_0043
    public com.bumptech.glide.load.data.O_0005 O_0005(Uri uri) {
        return new com.bumptech.glide.load.data.O_0001((ContentResolver) this.f2103O_0002, uri, 1);
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        switch (this.f2102O_0001) {
            case 3:
                return new p_0018.O_0002((AssetManager) this.f2103O_0002, this);
            default:
                return new O_0032(this);
        }
    }

    public /* synthetic */ O_0010(Object obj, int i) {
        this.f2102O_0001 = i;
        this.f2103O_0002 = obj;
    }

    public O_0010(int i) {
        this.f2102O_0001 = i;
        switch (i) {
            case 4:
                this.f2103O_0002 = new O_0017(500L);
                break;
            case 5:
            default:
                this.f2103O_0002 = new HashMap();
                new HashMap();
                break;
            case 6:
                this.f2103O_0002 = new ArrayList();
                break;
        }
    }

    public O_0010(com.bumptech.glide.O_0009 o_0009) {
        this.f2102O_0001 = 8;
        this.f2103O_0002 = Collections.unmodifiableMap(new HashMap(o_0009.f2853O_0002));
    }

    public O_0010(Context context) {
        this.f2102O_0001 = 2;
        this.f2103O_0002 = new p_0017.O_0006(context, 0);
    }
}
