package androidx.core.location;

import android.location.Location;
import androidx.core.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0008 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2174O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Consumer f2175O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Location f2176O_0003;

    public /* synthetic */ O_0008(Consumer consumer, Location location, int i) {
        this.f2174O_0001 = i;
        this.f2175O_0002 = consumer;
        this.f2176O_0003 = location;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2174O_0001) {
            case 0:
                this.f2175O_0002.accept(this.f2176O_0003);
                break;
            default:
                this.f2175O_0002.accept(this.f2176O_0003);
                break;
        }
    }
}
