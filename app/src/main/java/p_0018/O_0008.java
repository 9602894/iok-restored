package p_0018;

import android.content.res.Resources;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 implements com.bumptech.glide.load.data.O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Resources.Theme f486O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Resources f487O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f488O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final int f489O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public Object f490O_0005;

    public O_0008(Resources.Theme theme, Resources resources, O_0010 o_0010, int i) {
        this.f486O_0001 = theme;
        this.f487O_0002 = resources;
        this.f488O_0003 = o_0010;
        this.f489O_0006 = i;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [p_0018.O_0010, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.O_0005
    public final Class O_0001() {
        return ((O_0010) this.f488O_0003).O_0001();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p_0018.O_0010, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0002() {
        Object obj = this.f490O_0005;
        if (obj != null) {
            try {
                ((O_0010) this.f488O_0003).O_0003(obj);
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [p_0018.O_0010, java.lang.Object] */
    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0006(com.bumptech.glide.O_0008 o_0008, com.bumptech.glide.load.data.O_0006 o_0006) {
        try {
            Object objO_0002 = ((O_0010) this.f488O_0003).O_0002(this.f487O_0002, this.f489O_0006, this.f486O_0001);
            this.f490O_0005 = objO_0002;
            o_0006.O_0009(objO_0002);
        } catch (Resources.NotFoundException e) {
            o_0006.O_0003(e);
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final p_0004.O_0001 getDataSource() {
        return p_0004.O_0001.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void cancel() {
    }
}
