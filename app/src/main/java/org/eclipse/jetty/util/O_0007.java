package org.eclipse.jetty.util;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.preference.PreferenceManager;
import android.util.TypedValue;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.android.cast.dlna.dmr.CastAction;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0007 {
    public static String O_0001(int i, int i2, String str) {
        if (i < 0) {
            return p_0050.O_0003.O_0015("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return p_0050.O_0003.O_0015("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IllegalArgumentException(p_0008.O_0001.O_0005(i2, "negative size: "));
    }

    public static void O_0002(int i, String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(p_0050.O_0003.O_0015(str, Integer.valueOf(i)));
        }
    }

    public static void O_0003(String str, long j, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(p_0050.O_0003.O_0015(str, Long.valueOf(j)));
        }
    }

    public static void O_0006(String str, boolean z) {
        if (!z) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void O_0005(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void O_0009(boolean z, String str, Object obj, Object obj2) {
        if (!z) {
            throw new IllegalArgumentException(p_0050.O_0003.O_0015(str, obj, obj2));
        }
    }

    public static void O_0008(int i, int i2) {
        String strO_0015;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strO_0015 = p_0050.O_0003.O_0015("%s (%s) must not be negative", "index", Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    throw new IllegalArgumentException(p_0008.O_0001.O_0005(i2, "negative size: "));
                }
                strO_0015 = p_0050.O_0003.O_0015("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strO_0015);
        }
    }

    public static void O_0010(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void O_0007(int i, int i2) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(O_0001(i, i2, "index"));
        }
    }

    public static void O_0012(int i, int i2, int i3) {
        String strO_0001;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strO_0001 = O_0001(i, i3, "start index");
            } else {
                strO_0001 = (i2 < 0 || i2 > i3) ? O_0001(i2, i3, "end index") : p_0050.O_0003.O_0015("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strO_0001);
        }
    }

    public static void O_0014(String str, boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(p_0050.O_0003.O_0015(str, obj));
        }
    }

    public static void O_0013(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static long O_0004(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j2) < 0) || ((j ^ j3) >= 0)) {
            return j3;
        }
        throw new ArithmeticException(p_0008.O_0001.O_0004(p_0008.O_0001.O_0022(j, "overflow: checkedAdd(", ", "), j2, ")"));
    }

    public static byte O_0011(long j) {
        O_0003("out of range: %s", j, (j >> 8) == 0);
        return (byte) j;
    }

    public static String O_0015(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0 || (str.length() > 1 && Character.isUpperCase(str.charAt(1)))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    public static long O_0016(long j, long j2, RoundingMode roundingMode) {
        roundingMode.getClass();
        long j3 = j / j2;
        long j4 = j - (j2 * j3);
        if (j4 == 0) {
            return j3;
        }
        int i = ((int) ((j ^ j2) >> 63)) | 1;
        switch (p_0094.O_0005.f1614O_0001[roundingMode.ordinal()]) {
            case 1:
                p_0050.O_0003.O_0008(j4 == 0);
                return j3;
            case 2:
                return j3;
            case 3:
                if (i >= 0) {
                    return j3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i <= 0) {
                    return j3;
                }
                break;
            case 6:
            case 7:
            case 8:
                long jAbs = Math.abs(j4);
                long jAbs2 = jAbs - (Math.abs(j2) - jAbs);
                if (jAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP && (roundingMode != RoundingMode.HALF_EVEN || (1 & j3) == 0)) {
                        return j3;
                    }
                } else if (jAbs2 <= 0) {
                    return j3;
                }
            default:
                throw new AssertionError();
        }
        return j3 + ((long) i);
    }

    public static int O_0017(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public static long O_0022(long j, long j2) {
        p_0050.O_0003.O_0009(CmcdData.OBJECT_TYPE_AUDIO_ONLY, j);
        p_0050.O_0003.O_0009("b", j2);
        if (j == 0) {
            return j2;
        }
        if (j2 == 0) {
            return j;
        }
        int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        long jNumberOfTrailingZeros = j >> iNumberOfTrailingZeros;
        int iNumberOfTrailingZeros2 = Long.numberOfTrailingZeros(j2);
        long j3 = j2 >> iNumberOfTrailingZeros2;
        while (jNumberOfTrailingZeros != j3) {
            long j4 = jNumberOfTrailingZeros - j3;
            long j5 = (j4 >> 63) & j4;
            long j6 = (j4 - j5) - j5;
            j3 += j5;
            jNumberOfTrailingZeros = j6 >> Long.numberOfTrailingZeros(j6);
        }
        return jNumberOfTrailingZeros << Math.min(iNumberOfTrailingZeros, iNumberOfTrailingZeros2);
    }

    public static Class O_0018(Type type) {
        Class clsO_0018;
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return O_0018(((ParameterizedType) type).getRawType());
        }
        if (!(type instanceof GenericArrayType) || (clsO_0018 = O_0018(((GenericArrayType) type).getGenericComponentType())) == null) {
            return null;
        }
        return Array.newInstance((Class<?>) clsO_0018, 0).getClass();
    }

    public static Method O_0021(Class cls, String str) {
        while (cls != null && cls != Object.class) {
            for (Method method : cls.getDeclaredMethods()) {
                String name = method.getName();
                if (method.getParameterTypes().length == 0) {
                    if (name.startsWith("get")) {
                        if (O_0015(name.substring(3)).equals(str)) {
                            return method;
                        }
                    } else if (name.startsWith("is") && O_0015(name.substring(2)).equals(str)) {
                        return method;
                    }
                }
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public static Method O_0019(Class cls, String str) {
        for (Class superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            try {
                return superclass.getDeclaredMethod(str, null);
            } catch (NoSuchMethodException unused) {
            }
        }
        throw new IllegalArgumentException("No such method: " + cls.getName() + '.' + str);
    }

    public static String O_0020(String str) {
        if (str.startsWith("get")) {
            return O_0015(str.substring(3));
        }
        if (str.startsWith("is")) {
            return O_0015(str.substring(2));
        }
        if (str.startsWith("set")) {
            return O_0015(str.substring(3));
        }
        return null;
    }

    public static ArrayList O_0025(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        while (cls != null && cls != Object.class) {
            for (Method method : cls.getDeclaredMethods()) {
                if (method.isAnnotationPresent(cls2)) {
                    arrayList.add(method);
                }
            }
            cls = cls.getSuperclass();
        }
        return arrayList;
    }

    public static Object O_0031(Object obj, Method method, Object... objArr) throws Exception {
        String strSubstring;
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalArgumentException e) {
            String string = "Could not invoke method by reflection: " + O_0043(method);
            if (objArr != null && objArr.length > 0) {
                StringBuilder sbO_0025 = p_0008.O_0001.O_0025(string, " with parameters: (");
                if (objArr.length != 0) {
                    StringBuilder sb = new StringBuilder();
                    for (Object obj2 : objArr) {
                        sb.append(", ");
                        if (obj2 == null) {
                            sb.append("null");
                        } else {
                            sb.append(obj2.getClass().getName());
                        }
                    }
                    strSubstring = sb.substring(2);
                } else {
                    strSubstring = "";
                }
                sbO_0025.append(strSubstring);
                sbO_0025.append(')');
                string = sbO_0025.toString();
            }
            StringBuilder sbO00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = p_0008.O_0001.O_0025(string, " on: ");
            sbO00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.append(obj.getClass().getName());
            throw new IllegalArgumentException(sbO00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.toString(), e);
        } catch (InvocationTargetException e2) {
            if (e2.getCause() instanceof Exception) {
                throw ((Exception) e2.getCause());
            }
            throw e2;
        }
    }

    public static kotlin.sequences.O_0008 O_0040(Function2 function2) {
        kotlin.sequences.O_0008 o_0008 = new kotlin.sequences.O_0008();
        o_0008.f4039O_0006 = com.bumptech.glide.O_0006.O_0008(function2, o_0008, o_0008);
        return o_0008;
    }

    public static List O_0026(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.O_0007.O_0006(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }

    public static Class O_0028(Class cls, String str) throws ClassNotFoundException {
        HashSet hashSet = new HashSet();
        Class<?> cls2 = null;
        ClassNotFoundException classNotFoundException = null;
        for (ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader(); cls2 == null && contextClassLoader != null && hashSet.add(contextClassLoader); contextClassLoader = null) {
            try {
                cls2 = contextClassLoader.loadClass(str);
            } catch (ClassNotFoundException e) {
                if (classNotFoundException == null) {
                    classNotFoundException = e;
                }
            }
        }
        for (ClassLoader classLoader = cls.getClassLoader(); cls2 == null && classLoader != null && hashSet.add(classLoader); classLoader = null) {
            try {
                cls2 = classLoader.loadClass(str);
            } catch (ClassNotFoundException e2) {
                if (classNotFoundException == null) {
                    classNotFoundException = e2;
                }
            }
        }
        ClassLoader classLoader2 = O_0007.class.getClassLoader();
        if (cls2 == null && classLoader2 != null && hashSet.add(classLoader2)) {
            try {
                cls2 = Class.forName(str);
            } catch (ClassNotFoundException e3) {
                if (classNotFoundException == null) {
                    classNotFoundException = e3;
                }
            }
        }
        if (cls2 != null) {
            return cls2;
        }
        throw classNotFoundException;
    }

    public static void O_0029(String str) {
        try {
            Class<?> cls = Class.forName(str);
            try {
                throw new RuntimeException("Expected instanceof GlideModule, but found: " + cls.getDeclaredConstructor(null).newInstance(null));
            } catch (IllegalAccessException e) {
                O_0055(cls, e);
                throw null;
            } catch (InstantiationException e2) {
                O_0055(cls, e2);
                throw null;
            } catch (NoSuchMethodException e3) {
                O_0055(cls, e3);
                throw null;
            } catch (InvocationTargetException e4) {
                O_0055(cls, e4);
                throw null;
            }
        } catch (ClassNotFoundException e5) {
            throw new IllegalArgumentException("Unable to find GlideModule implementation", e5);
        }
    }

    public static long O_0030(long j, long j2) {
        int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(~j2) + Long.numberOfLeadingZeros(j2) + Long.numberOfLeadingZeros(~j) + Long.numberOfLeadingZeros(j);
        if (iNumberOfLeadingZeros > 65) {
            return j * j2;
        }
        long j3 = ((j ^ j2) >>> 63) + Long.MAX_VALUE;
        if ((iNumberOfLeadingZeros < 64) || ((j2 == Long.MIN_VALUE) & (j < 0))) {
            return j3;
        }
        long j4 = j * j2;
        return (j == 0 || j4 / j == j2) ? j4 : j3;
    }

    public static Context O_0038(Context context, String str) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putString("Locale.Helper.Selected.Language", str);
        editorEdit.apply();
        if (Build.VERSION.SDK_INT >= 24) {
            Locale locale = new Locale(str);
            Locale.setDefault(locale);
            Configuration configuration = context.getResources().getConfiguration();
            configuration.setLocale(locale);
            configuration.setLayoutDirection(locale);
            return context.createConfigurationContext(configuration);
        }
        Locale locale2 = new Locale(str);
        Locale.setDefault(locale2);
        Resources resources = context.getResources();
        Configuration configuration2 = resources.getConfiguration();
        configuration2.locale = locale2;
        configuration2.setLayoutDirection(locale2);
        resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
        return context;
    }

    public static void O_0041(com.android.cast.dlna.dmr.service.O_0002 o_0002, Function1 function1) {
        Context context = o_0002.f2814O_0001;
        Intent intent = new Intent("com.dlna.action.SetAvTransport");
        CastAction castAction = new CastAction(null, null, null, null, 31);
        function1.invoke(castAction);
        intent.putExtra("extra.castAction", castAction);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public static void O_0055(Class cls, ReflectiveOperationException reflectiveOperationException) {
        throw new RuntimeException(p_0008.O_0001.O_0008(cls, "Unable to instantiate GlideModule implementation for "), reflectiveOperationException);
    }

    public static String O_0043(Member member) {
        StringBuilder sb = new StringBuilder();
        String name = member.getDeclaringClass().getName();
        sb.append(name.substring(name.lastIndexOf(46) + 1, name.length()));
        sb.append('.');
        sb.append(member.getName());
        return sb.toString();
    }

    public static p_0123.O_0006 O_0032(int i, int i2) {
        if (i2 > Integer.MIN_VALUE) {
            return new p_0123.O_0006(i, i2 - 1, 1);
        }
        p_0123.O_0006 o_0006 = p_0123.O_0006.f1699O_0006;
        return p_0123.O_0006.f1699O_0006;
    }
}
