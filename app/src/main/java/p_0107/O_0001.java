package p_0107;

import java.util.List;
import java.util.Map;
import kotlin.reflect.KAnnotatedElement;

/* JADX INFO: loaded from: classes2.dex */
public interface O_0001 extends KAnnotatedElement {
    Object call(Object... objArr);

    Object callBy(Map map);

    List getParameters();

    O_0007 getReturnType();

    List getTypeParameters();

    O_0012 getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}
