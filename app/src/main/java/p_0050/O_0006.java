package p_0050;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0061.O_0002 f843O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final SharedPreferences f844O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final O_0002 f845O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public byte[] f846O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public boolean f847O_0005;

    public O_0006(Context context, p_0061.O_0002 o_0002) {
        this.f844O_0002 = context.getSharedPreferences(o_0002 == p_0061.O_0002.KEY_128 ? "crypto" : "crypto.".concat(String.valueOf(o_0002)), 0);
        this.f845O_0003 = new O_0002();
        this.f843O_0001 = o_0002;
    }
}
