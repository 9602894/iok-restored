package androidx.fragment.app;

import android.os.Bundle;
import androidx.lifecycle.SavedStateHandle;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements SavedStateRegistry.SavedStateProvider {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2236O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f2237O_0002;

    public /* synthetic */ O_0001(Object obj, int i) {
        this.f2236O_0001 = i;
        this.f2237O_0002 = obj;
    }

    @Override // androidx.savedstate.SavedStateRegistry.SavedStateProvider
    public final Bundle saveState() {
        switch (this.f2236O_0001) {
            case 0:
                return ((FragmentActivity) this.f2237O_0002).lambda$init$0();
            case 1:
                return ((FragmentManager) this.f2237O_0002).lambda$attachController$4();
            default:
                return SavedStateHandle.savedStateProvider$lambda$0((SavedStateHandle) this.f2237O_0002);
        }
    }
}
