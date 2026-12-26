package p_0015;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0026 implements Iterable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f326O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Iterable f327O_0002;

    public /* synthetic */ O_0026(Iterable iterable, int i) {
        this.f326O_0001 = i;
        this.f327O_0002 = iterable;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f326O_0001) {
            case 0:
                return ((ArrayList) this.f327O_0002).iterator();
            default:
                return new com.google.common.base.O_0017(this);
        }
    }
}
