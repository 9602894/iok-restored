package androidx.lifecycle.viewmodel;

import p_0107.O_0002;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.O_0003;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
@ViewModelFactoryDsl
public final class InitializerViewModelFactoryBuilder {
    private final List<ViewModelInitializer<?>> initializers = new ArrayList();

    public final <T extends ViewModel> void addInitializer(O_0002 clazz, Function1<? super CreationExtras, ? extends T> initializer) {
        O_0007.O_0005(clazz, "clazz");
        O_0007.O_0005(initializer, "initializer");
        List<ViewModelInitializer<?>> list = this.initializers;
        Class clsO_0001 = ((O_0003) clazz).O_0001();
        O_0007.O_0003(clsO_0001, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        list.add(new ViewModelInitializer<>(clsO_0001, initializer));
    }

    public final ViewModelProvider.Factory build() {
        ViewModelInitializer[] viewModelInitializerArr = (ViewModelInitializer[]) this.initializers.toArray(new ViewModelInitializer[0]);
        return new InitializerViewModelFactory((ViewModelInitializer[]) Arrays.copyOf(viewModelInitializerArr, viewModelInitializerArr.length));
    }
}
