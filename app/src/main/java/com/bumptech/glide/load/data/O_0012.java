package com.bumptech.glide.load.data;

import android.content.res.AssetFileDescriptor;
import android.content.res.AssetManager;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0012 extends O_0002 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ int f2906O_0005;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O_0012(AssetManager assetManager, String str, int i) {
        super(0, str, assetManager);
        this.f2906O_0005 = i;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final Class O_0001() {
        switch (this.f2906O_0005) {
            case 0:
                return AssetFileDescriptor.class;
            default:
                return InputStream.class;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0002
    public final void O_0009(Object obj) throws IOException {
        switch (this.f2906O_0005) {
            case 0:
                ((AssetFileDescriptor) obj).close();
                break;
            default:
                ((InputStream) obj).close();
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0002
    public final Object O_0008(AssetManager assetManager, String str) {
        switch (this.f2906O_0005) {
            case 0:
                try { return assetManager.openFd(str); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            default:
                try { return assetManager.open(str); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }
}
