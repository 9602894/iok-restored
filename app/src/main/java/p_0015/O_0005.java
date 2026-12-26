package p_0015;

import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements O_0007, com.bumptech.glide.load.data.O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final List f220O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0012 f221O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0010 f222O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f223O_0006 = -1;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public p_0004.O_0010 f224O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public List f225O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f226O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public volatile p_0018.O_0018 f227O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public File f228O_0007;

    public O_0005(List list, O_0012 o_0012, O_0010 o_0010) {
        this.f220O_0001 = list;
        this.f221O_0002 = o_0012;
        this.f222O_0003 = o_0010;
    }

    @Override // p_0015.O_0007
    public final boolean O_0002() {
        while (true) {
            List list = this.f225O_0009;
            boolean z = false;
            if (list != null && this.f226O_0008 < list.size()) {
                this.f227O_0010 = null;
                while (!z && this.f226O_0008 < this.f225O_0009.size()) {
                    List list2 = this.f225O_0009;
                    int i = this.f226O_0008;
                    this.f226O_0008 = i + 1;
                    p_0018.O_0021 o_0021 = (p_0018.O_0021) list2.get(i);
                    File file = this.f228O_0007;
                    O_0012 o_0012 = this.f221O_0002;
                    this.f227O_0010 = o_0021.O_0002(file, o_0012.f239O_0005, o_0012.f240O_0009, o_0012.f243O_0007);
                    if (this.f227O_0010 != null && this.f221O_0002.O_0003(this.f227O_0010.f514O_0003.O_0001()) != null) {
                        try { this.f227O_0010.f514O_0003.O_0006(this.f221O_0002.f249O_0015, this); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                        z = true;
                    }
                }
                return z;
            }
            int i2 = this.f223O_0006 + 1;
            this.f223O_0006 = i2;
            if (i2 >= this.f220O_0001.size()) {
                return false;
            }
            p_0004.O_0010 o_0010 = (p_0004.O_0010) this.f220O_0001.get(this.f223O_0006);
            O_0012 o_00122 = this.f221O_0002;
            File fileO_0009 = o_00122.f242O_0010.O_0001().O_0009(new O_0009(o_0010, o_00122.f248O_0011));
            this.f228O_0007 = fileO_0009;
            if (fileO_0009 != null) {
                this.f224O_0005 = o_0010;
                this.f225O_0009 = this.f221O_0002.f237O_0003.O_0002().O_0008(fileO_0009);
                this.f226O_0008 = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.O_0006
    public final void O_0003(Exception exc) {
        this.f222O_0003.O_0001(this.f224O_0005, exc, this.f227O_0010.f514O_0003, p_0004.O_0001.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.data.O_0006
    public final void O_0009(Object obj) {
        this.f222O_0003.O_0003(this.f224O_0005, obj, this.f227O_0010.f514O_0003, p_0004.O_0001.DATA_DISK_CACHE, this.f224O_0005);
    }

    @Override // p_0015.O_0007
    public final void cancel() {
        p_0018.O_0018 o_0018 = this.f227O_0010;
        if (o_0018 != null) {
            o_0018.f514O_0003.cancel();
        }
    }
}
