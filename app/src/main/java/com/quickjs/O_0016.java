package com.quickjs;

import java.io.Closeable;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0016 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3853O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Closeable f3854O_0002;

    public /* synthetic */ O_0016(Closeable closeable, int i) {
        this.f3853O_0001 = i;
        this.f3854O_0002 = closeable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f3853O_0001) {
            case 0:
                O_0017.O_0010((O_0017) this.f3854O_0002);
                break;
            default:
                QuickJS quickJS = (QuickJS) this.f3854O_0002;
                if (!quickJS.f3867O_0001) {
                    Map map = QuickJS.f3866O_0006;
                    int size = map.size();
                    O_0017[] o_0017Arr = new O_0017[size];
                    map.values().toArray(o_0017Arr);
                    for (int i = 0; i < size; i++) {
                        O_0017 o_0017 = o_0017Arr[i];
                        if (o_0017.f3855O_0001 == quickJS) {
                            o_0017.close();
                        }
                    }
                    quickJS.f3869O_0003._releaseRuntime(quickJS.f3868O_0002);
                    quickJS.f3867O_0001 = true;
                    break;
                }
                break;
        }
    }
}
