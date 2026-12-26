package androidx.lifecycle;

import android.app.Application;
import androidx.annotation.RestrictTo;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.O_0010;
import kotlin.collections.O_0021;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class SavedStateViewModelFactoryKt {
    private static final List<Class<?>> ANDROID_VIEWMODEL_SIGNATURE;
    private static final List<Class<?>> VIEWMODEL_SIGNATURE;

    static {
        List<Class<?>> listAsList = Arrays.asList(Application.class, SavedStateHandle.class);
        O_0007.O_0006(listAsList, "asList(this)");
        ANDROID_VIEWMODEL_SIGNATURE = listAsList;
        VIEWMODEL_SIGNATURE = org.eclipse.jetty.util.O_0007.O_0026(SavedStateHandle.class);
    }

    public static final <T> Constructor<T> findMatchingConstructor(Class<T> modelClass, List<? extends Class<?>> signature) {
        O_0007.O_0005(modelClass, "modelClass");
        O_0007.O_0005(signature, "signature");
        Object[] constructors = modelClass.getConstructors();
        O_0007.O_0006(constructors, "modelClass.constructors");
        for (Object obj : constructors) {
            Constructor<T> constructor = (Constructor<T>) obj;
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            O_0007.O_0006(parameterTypes, "constructor.parameterTypes");
            int length = parameterTypes.length;
            List arrayList = length != 0 ? length != 1 ? new ArrayList(new O_0010(parameterTypes)) : org.eclipse.jetty.util.O_0007.O_0026(parameterTypes[0]) : O_0021.INSTANCE;
            if (signature.equals(arrayList)) {
                return constructor;
            }
            if (signature.size() == arrayList.size() && arrayList.containsAll(signature)) {
                throw new UnsupportedOperationException("Class " + modelClass.getSimpleName() + " must have parameters in the proper order: " + signature);
            }
        }
        return null;
    }

    public static final <T extends ViewModel> T newInstance(Class<T> modelClass, Constructor<T> constructor, Object... params) {
        O_0007.O_0005(modelClass, "modelClass");
        O_0007.O_0005(constructor, "constructor");
        O_0007.O_0005(params, "params");
        try {
            return constructor.newInstance(Arrays.copyOf(params, params.length));
        } catch (IllegalAccessException e) {
            throw new RuntimeException(p_0008.O_0001.O_0008(modelClass, "Failed to access "), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException("A " + modelClass + " cannot be instantiated.", e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(p_0008.O_0001.O_0008(modelClass, "An exception happened in constructor of "), e3.getCause());
        }
    }
}
