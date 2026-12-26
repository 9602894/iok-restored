package p_0021;

import p_0004.O_0014;
import p_0004.O_0013;
import p_0018.O_0012;
import p_0018.O_0017;
import p_0018.O_0022;
import p_0018.O_0018;
import p_0018.O_0021;
import p_0080.O_0010;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements O_0021 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final O_0014 f547O_0002 = O_0014.O_0001(2500, "com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout");

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0010 f548O_0001;

    public O_0001(O_0010 o_0010) {
        this.f548O_0001 = o_0010;
    }


    @Override // p_0018.O_0021
    public final O_0018 O_0002(Object obj, int i, int i2, O_0013 o_0013) {
        O_0012 o_0012 = (O_0012) obj;
        O_0010 o_0010 = this.f548O_0001;
        if (o_0010 != null) {
            O_0022 o_0022O_0001 = O_0022.O_0001(o_0012);
            O_0017 o_0017 = (O_0017) o_0010.f2103O_0002;
            Object objO_0001 = o_0017.O_0001(o_0022O_0001);
            ArrayDeque arrayDeque = O_0022.f510O_0002;
            synchronized (arrayDeque) {
                arrayDeque.offer(o_0022O_0001);
            }
            O_0012 o_00122 = (O_0012) objO_0001;
            if (o_00122 == null) {
                o_0017.O_0006(O_0022.O_0001(o_0012), o_0012);
            } else {
                o_0012 = o_00122;
            }
        }
        return new O_0018(o_0012, new com.bumptech.glide.load.data.O_0014(o_0012, ((Integer) o_0013.O_0003(f547O_0002)).intValue()));
    }

    @Override // p_0018.O_0021
    public final boolean O_0001(Object obj) {
        return obj instanceof O_0012;
    }
}
