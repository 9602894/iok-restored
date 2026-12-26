package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0002 implements O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2891O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f2892O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Comparable f2893O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final Object f2894O_0006;

    public /* synthetic */ O_0002(int i, Comparable comparable, Object obj) {
        this.f2891O_0001 = i;
        this.f2894O_0006 = obj;
        this.f2893O_0003 = comparable;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0002() {
        switch (this.f2891O_0001) {
            case 0:
                Object obj = this.f2892O_0002;
                if (obj != null) {
                    try {
                        O_0009(obj);
                    } catch (IOException unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                Object obj2 = this.f2892O_0002;
                if (obj2 != null) {
                    try {
                        O_0009(obj2);
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0006(com.bumptech.glide.O_0008 o_0008, O_0006 o_0006) {
        switch (this.f2891O_0001) {
            case 0:
                try {
                    Object objO_0008 = O_0008((AssetManager) this.f2894O_0006, (String) this.f2893O_0003);
                    this.f2892O_0002 = objO_0008;
                    o_0006.O_0009(objO_0008);
                } catch (IOException e) {
                    if (Log.isLoggable("AssetPathFetcher", 3)) {
                        Log.d("AssetPathFetcher", "Failed to load data from asset manager", e);
                    }
                    o_0006.O_0003(e);
                    return;
                }
                break;
            default:
                try {
                    Object objO_0010 = O_0010((Uri) this.f2893O_0003, (ContentResolver) this.f2894O_0006);
                    this.f2892O_0002 = objO_0010;
                    o_0006.O_0009(objO_0010);
                } catch (FileNotFoundException e2) {
                    if (Log.isLoggable("LocalUriFetcher", 3)) {
                        Log.d("LocalUriFetcher", "Failed to open Uri", e2);
                    }
                    o_0006.O_0003(e2);
                }
                break;
        }
    }

    public abstract void O_0009(Object obj) throws IOException;

    public Object O_0008(AssetManager assetManager, String str) throws IOException { throw new IOException("Not supported"); }

    public Object O_0010(Uri uri, ContentResolver contentResolver) throws FileNotFoundException { throw new FileNotFoundException("Not supported"); }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void cancel() {
        int i = this.f2891O_0001;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final p_0004.O_0001 getDataSource() {
        switch (this.f2891O_0001) {
            case 0:
                break;
        }
        return p_0004.O_0001.LOCAL;
    }

    private final void O_0003() {
    }

    private final void O_0005() {
    }
}
