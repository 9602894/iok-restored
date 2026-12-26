package com.bumptech.glide;

import p_0015.O_0020;
import p_0015.O_0025;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.collection.ArrayMap;
import com.bumptech.glide.manager.O_0021;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 extends ContextWrapper {

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public static final O_0001 f2841O_0014;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0016.O_0008 f2842O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0020 f2843O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0004.O_0007 f2844O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final p_0004.O_0007 f2845O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final List f2846O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public final ArrayMap f2847O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public final O_0025 f2848O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public final p_0080.O_0010 f2849O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public final int f2850O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public p_0038.O_0009 f2851O_0012;

    static {
        O_0001 o_0001 = new O_0001();
        o_0001.f2829O_0001 = p_0055.O_0002.f801O_0001;
        f2841O_0014 = o_0001;
    }

    public O_0005(Context context, p_0016.O_0008 o_0008, O_0021 o_0021, p_0004.O_0007 o_0007, p_0004.O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1, ArrayMap arrayMap, List list, O_0025 o_0025, p_0080.O_0010 o_0010) {
        super(context.getApplicationContext());
        this.f2842O_0001 = o_0008;
        this.f2844O_0003 = o_0007;
        this.f2845O_0006 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
        this.f2846O_0005 = list;
        this.f2847O_0009 = arrayMap;
        this.f2848O_0008 = o_0025;
        this.f2849O_0010 = o_0010;
        this.f2850O_0007 = 4;
        this.f2843O_0002 = new O_0020(o_0021);
    }

    public final synchronized p_0038.O_0009 O_0001() {
        try {
            if (this.f2851O_0012 == null) {
                this.f2845O_0006.getClass();
                p_0038.O_0009 o_0009 = new p_0038.O_0009();
                o_0009.f734O_0016 = true;
                this.f2851O_0012 = o_0009;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2851O_0012;
    }

    public final O_0004 O_0002() {
        return (O_0004) this.f2843O_0002.get();
    }
}
