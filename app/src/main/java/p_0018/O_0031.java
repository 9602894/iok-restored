package p_0018;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0031 implements com.bumptech.glide.load.data.O_0005, com.bumptech.glide.load.data.O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ArrayList f518O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0035.O_0006 f519O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f520O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public com.bumptech.glide.O_0008 f521O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public com.bumptech.glide.load.data.O_0006 f522O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public List f523O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f524O_0008;

    public O_0031(ArrayList arrayList, p_0035.O_0006 o_0006) {
        this.f519O_0002 = o_0006;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f518O_0001 = arrayList;
        this.f520O_0003 = 0;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final Class O_0001() {
        return ((com.bumptech.glide.load.data.O_0005) this.f518O_0001.get(0)).O_0001();
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0002() {
        List list = this.f523O_0009;
        if (list != null) {
            this.f519O_0002.release(list);
        }
        this.f523O_0009 = null;
        Iterator it = this.f518O_0001.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.O_0005) it.next()).O_0002();
        }
    }

    @Override // com.bumptech.glide.load.data.O_0006
    public final void O_0003(Exception exc) {
        List list = this.f523O_0009;
        p_0032.O_0010.O_0003(list, "Argument must not be null");
        list.add(exc);
        O_0005();
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0006(com.bumptech.glide.O_0008 o_0008, com.bumptech.glide.load.data.O_0006 o_0006) {
        this.f521O_0006 = o_0008;
        this.f522O_0005 = o_0006;
        this.f523O_0009 = (List) this.f519O_0002.acquire();
        try { ((com.bumptech.glide.load.data.O_0005) this.f518O_0001.get(this.f520O_0003)).O_0006(o_0008, this); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
        if (this.f524O_0008) {
            cancel();
        }
    }

    public final void O_0005() {
        if (this.f524O_0008) {
            return;
        }
        if (this.f520O_0003 < this.f518O_0001.size() - 1) {
            this.f520O_0003++;
            O_0006(this.f521O_0006, this.f522O_0005);
        } else {
            p_0032.O_0010.O_0002(this.f523O_0009);
            this.f522O_0005.O_0003(new p_0015.O_0041("Fetch failed", new ArrayList(this.f523O_0009)));
        }
    }

    @Override // com.bumptech.glide.load.data.O_0006
    public final void O_0009(Object obj) {
        if (obj != null) {
            this.f522O_0005.O_0009(obj);
        } else {
            O_0005();
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void cancel() {
        this.f524O_0008 = true;
        Iterator it = this.f518O_0001.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.O_0005) it.next()).cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final p_0004.O_0001 getDataSource() {
        return ((com.bumptech.glide.load.data.O_0005) this.f518O_0001.get(0)).getDataSource();
    }
}
