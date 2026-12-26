package fi.iki.elonen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public long f3961O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final List f3962O_0002 = Collections.synchronizedList(new ArrayList());

    public final void O_0001(O_0001 o_0001) {
        this.f3961O_0001++;
        Thread thread = new Thread(o_0001);
        thread.setDaemon(true);
        thread.setName("NanoHttpd Request Processor (#" + this.f3961O_0001 + ")");
        this.f3962O_0002.add(o_0001);
        thread.start();
    }
}
