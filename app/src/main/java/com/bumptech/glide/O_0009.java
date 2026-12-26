package com.bumptech.glide;

import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2852O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final HashMap f2853O_0002;

    public O_0009(int i) {
        this.f2852O_0001 = i;
        switch (i) {
            case 1:
                this.f2853O_0002 = new HashMap();
                break;
            default:
                this.f2853O_0002 = new HashMap();
                break;
        }
    }

    public void O_0001(Object obj, String str) {
        HashMap map = this.f2853O_0002;
        if (obj == null) {
            map.remove(str);
        } else {
            map.put(str, obj);
        }
    }

    public String toString() {
        switch (this.f2852O_0001) {
            case 1:
                return this.f2853O_0002.toString();
            default:
                return super.toString();
        }
    }
}
