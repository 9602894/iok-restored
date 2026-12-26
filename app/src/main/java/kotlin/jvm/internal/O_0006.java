package kotlin.jvm.internal;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.O_0040;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function10;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function12;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function14;
import kotlin.jvm.functions.Function15;
import kotlin.jvm.functions.Function16;
import kotlin.jvm.functions.Function17;
import kotlin.jvm.functions.Function18;
import kotlin.jvm.functions.Function19;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function20;
import kotlin.jvm.functions.Function21;
import kotlin.jvm.functions.Function22;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.functions.Function9;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 implements p_0107.O_0002, O_0003 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static final Map f4019O_0002;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Class f4020O_0001;

    static {
        int i = 0;
        List listAsList = Arrays.asList(Function0.class, Function1.class, Function2.class, Function3.class, Function4.class, Function5.class, Function6.class, Function7.class, Function8.class, Function9.class, Function10.class, Function11.class, Function12.class, Function13.class, Function14.class, Function15.class, Function16.class, Function17.class, Function18.class, Function19.class, Function20.class, Function21.class, Function22.class);
        O_0007.O_0006(listAsList, "asList(this)");
        ArrayList arrayList = new ArrayList(kotlin.collections.O_0011.O_0053(listAsList));
        for (Object obj : listAsList) {
            int i2 = i + 1;
            if (i < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new p_0048.O_0005((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        f4019O_0002 = O_0040.O_0031(arrayList);
        HashMap map = new HashMap();
        map.put(TypedValues.Custom.S_BOOLEAN, "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put(TypedValues.Custom.S_FLOAT, "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        O_0007.O_0006(collectionValues, "primitiveFqNames.values");
        for (String kotlinName : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            O_0007.O_0006(kotlinName, "kotlinName");
            sb.append(kotlin.text.O_0014.O_0028(kotlinName));
            sb.append("CompanionObject");
            p_0048.O_0005 o_0005 = new p_0048.O_0005(sb.toString(), kotlinName.concat(".Companion"));
            map3.put(o_0005.getFirst(), o_0005.getSecond());
        }
        for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (f4019O_0002.entrySet())) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(O_0040.O_0025(map3.size()));
        for (Map.Entry entry2 : (Iterable<Map.Entry>) (Iterable) (map3.entrySet())) {
            linkedHashMap.put(entry2.getKey(), kotlin.text.O_0014.O_0028((String) entry2.getValue()));
        }
    }

    public O_0006(Class jClass) {
        O_0007.O_0005(jClass, "jClass");
        this.f4020O_0001 = jClass;
    }

    @Override // kotlin.jvm.internal.O_0003
    public final Class O_0001() {
        return this.f4020O_0001;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof O_0006) && com.bumptech.glide.O_0003.O_0010(this).equals(com.bumptech.glide.O_0003.O_0010((p_0107.O_0002) obj));
    }

    @Override // kotlin.reflect.KAnnotatedElement
    public final List getAnnotations() {
        throw new p_0208.O_0001();
    }

    public final int hashCode() {
        return com.bumptech.glide.O_0003.O_0010(this).hashCode();
    }

    public final String toString() {
        return this.f4020O_0001.toString() + " (Kotlin reflection is not available)";
    }
}
