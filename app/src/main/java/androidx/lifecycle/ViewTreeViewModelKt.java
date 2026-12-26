package androidx.lifecycle;

import android.view.View;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeViewModelKt {
    public static final /* synthetic */ ViewModelStoreOwner findViewTreeViewModelStoreOwner(View view) {
        O_0007.O_0005(view, "view");
        return ViewTreeViewModelStoreOwner.get(view);
    }
}
