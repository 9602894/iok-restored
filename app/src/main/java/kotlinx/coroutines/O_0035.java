package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0035 implements O_0057 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final boolean f4098O_0001;

    public O_0035(boolean z) {
        this.f4098O_0001 = z;
    }

    @Override // kotlinx.coroutines.O_0057
    public final O_0060 O_0002() {
        return null;
    }

    @Override // kotlinx.coroutines.O_0057
    public final boolean isActive() {
        return this.f4098O_0001;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f4098O_0001 ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
