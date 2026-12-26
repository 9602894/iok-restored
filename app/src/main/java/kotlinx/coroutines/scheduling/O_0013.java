package kotlinx.coroutines.scheduling;

import kotlinx.coroutines.O_0026;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0013 extends O_0012 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Runnable f4190O_0003;

    public O_0013(Runnable runnable, long j, O_0014 o_0014) {
        super(j, o_0014);
        this.f4190O_0003 = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f4190O_0003.run();
        } finally {
            this.f4188O_0002.getClass();
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.f4190O_0003;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(O_0026.O_0003(runnable));
        sb.append(", ");
        sb.append(this.f4187O_0001);
        sb.append(", ");
        sb.append(this.f4188O_0002);
        sb.append(']');
        return sb.toString();
    }
}
