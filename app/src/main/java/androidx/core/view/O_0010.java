package androidx.core.view;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0010 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2216O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2217O_0002;

    public /* synthetic */ O_0010(Object obj, int i) {
        this.f2216O_0001 = i;
        this.f2217O_0002 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2216O_0001) {
            case 0:
                SoftwareKeyboardControllerCompat.Impl20.lambda$show$0((View) this.f2217O_0002);
                break;
            default:
                ((Function0) this.f2217O_0002).invoke();
                break;
        }
    }
}
