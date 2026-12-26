package androidx.lifecycle;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.viewmodel.CreationExtras;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.O_0007;
import kotlin.jvm.internal.O_0012;

/* JADX INFO: loaded from: classes.dex */
public final class ViewModelLazy<VM extends ViewModel> implements p_0048.O_0003 {
    private VM cached;
    private final Function0<CreationExtras> extrasProducer;
    private final Function0<ViewModelProvider.Factory> factoryProducer;
    private final Function0<ViewModelStore> storeProducer;
    private final p_0107.O_0002 viewModelClass;

    /* JADX INFO: renamed from: androidx.lifecycle.ViewModelLazy$1, reason: invalid class name */
    public static final class AnonymousClass1 extends O_0012 implements Function0<CreationExtras.Empty> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final CreationExtras.Empty invoke() {
            return CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(p_0107.O_0002 viewModelClass, Function0<? extends ViewModelStore> storeProducer, Function0<? extends ViewModelProvider.Factory> factoryProducer) {
        this(viewModelClass, storeProducer, factoryProducer, null, 8, null);
        O_0007.O_0005(viewModelClass, "viewModelClass");
        O_0007.O_0005(storeProducer, "storeProducer");
        O_0007.O_0005(factoryProducer, "factoryProducer");
    }

    public boolean isInitialized() {
        return this.cached != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelLazy(p_0107.O_0002 viewModelClass, Function0<? extends ViewModelStore> storeProducer, Function0<? extends ViewModelProvider.Factory> factoryProducer, Function0<? extends CreationExtras> extrasProducer) {
        O_0007.O_0005(viewModelClass, "viewModelClass");
        O_0007.O_0005(storeProducer, "storeProducer");
        O_0007.O_0005(factoryProducer, "factoryProducer");
        O_0007.O_0005(extrasProducer, "extrasProducer");
        this.viewModelClass = viewModelClass;
        this.storeProducer = (Function0) storeProducer;
        this.factoryProducer = (Function0) factoryProducer;
        this.extrasProducer = (Function0) extrasProducer;
    }

    @Override // p_0048.O_0003
    public VM getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        ViewModelProvider viewModelProvider = new ViewModelProvider(this.storeProducer.invoke(), this.factoryProducer.invoke(), this.extrasProducer.invoke());
        p_0107.O_0002 o_0002 = this.viewModelClass;
        O_0007.O_0005(o_0002, "<this>");
        Class clsO_0001 = ((kotlin.jvm.internal.O_0003) o_0002).O_0001();
        O_0007.O_0003(clsO_0001, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        VM vm2 = (VM) viewModelProvider.get(clsO_0001);
        this.cached = vm2;
        return vm2;
    }

    public /* synthetic */ ViewModelLazy(p_0107.O_0002 o_0002, Function0 function0, Function0 function1, Function0 function2, int i, kotlin.jvm.internal.O_0005 o_0005) {
        this(o_0002, function0, function1, (i & 8) != 0 ? AnonymousClass1.INSTANCE : function2);
    }
}
