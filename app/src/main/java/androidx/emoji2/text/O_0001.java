package androidx.emoji2.text;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements Executor {
    public O_0001(Handler arg0) {}


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ Handler f2228O_0001;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f2228O_0001.post(runnable);
    }
}
