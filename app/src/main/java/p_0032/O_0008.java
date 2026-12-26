package p_0032;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 implements Executor {
    public O_0008(int arg0) {}


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f816O_0001;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f816O_0001) {
            case 0:
                O_0016.O_0009().post(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
