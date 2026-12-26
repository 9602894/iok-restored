package androidx.lifecycle;

import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.ViewModelInitializer;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0009 {
    static {
        ViewModelProvider.Factory.Companion companion = ViewModelProvider.Factory.Companion;
    }

    public static ViewModel O_0001(ViewModelProvider.Factory factory, Class modelClass) {
        O_0007.O_0005(modelClass, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public static ViewModel O_0002(ViewModelProvider.Factory factory, Class modelClass, CreationExtras extras) {
        O_0007.O_0005(modelClass, "modelClass");
        O_0007.O_0005(extras, "extras");
        return factory.create(modelClass);
    }

    public static ViewModelProvider.Factory O_0003(ViewModelInitializer... viewModelInitializerArr) {
        return ViewModelProvider.Factory.Companion.from(viewModelInitializerArr);
    }
}
