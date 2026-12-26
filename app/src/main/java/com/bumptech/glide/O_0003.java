package com.bumptech.glide;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static volatile boolean f2839O_0001 = true;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public static Stack f2840O_0002;

    public static List O_0001(int... iArr) {
        return iArr.length == 0 ? Collections.emptyList() : new com.google.common.primitives.O_0005(iArr);
    }

    public static int O_0002(long j) {
        int i = (int) j;
        org.eclipse.jetty.util.O_0007.O_0003("Out of range: %s", j, ((long) i) == j);
        return i;
    }

    public static int O_0003(int i, int i2) {
        if (i2 <= 1073741823) {
            return Math.min(Math.max(i, i2), 1073741823);
        }
        throw new IllegalArgumentException(p_0050.O_0003.O_0015("min (%s) must be less than or equal to max (%s)", Integer.valueOf(i2), 1073741823));
    }

    public static Object O_0006(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        if (obj2 != null) {
            return obj2;
        }
        throw new NullPointerException("Both parameters are null");
    }

    public static int O_0005(byte b, byte b2, byte b3, byte b4) {
        return (b << 24) | ((b2 & 255) << 16) | ((b3 & 255) << 8) | (b4 & 255);
    }

    public static kotlin.coroutines.O_0012 O_0009(kotlin.coroutines.O_0012 o_0012, kotlin.coroutines.O_0014 key) {
        kotlin.jvm.internal.O_0007.O_0005(key, "key");
        if (kotlin.jvm.internal.O_0007.O_0001(o_0012.getKey(), key)) {
            return o_0012;
        }
        return null;
    }

    public static Drawable O_0008(Context context, Context context2, int i, Resources.Theme theme) {
        try {
            if (f2839O_0001) {
                return O_0011(context2, i, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e;
            }
            return ContextCompat.getDrawable(context2, i);
        } catch (NoClassDefFoundError unused2) {
            f2839O_0001 = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return ResourcesCompat.getDrawable(context2.getResources(), i, theme);
    }

    public static final Class O_0010(p_0107.O_0002 o_0002) {
        kotlin.jvm.internal.O_0007.O_0005(o_0002, "<this>");
        Class clsO_0001 = ((kotlin.jvm.internal.O_0003) o_0002).O_0001();
        if (!clsO_0001.isPrimitive()) {
            return clsO_0001;
        }
        String name = clsO_0001.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return !name.equals("double") ? clsO_0001 : Double.class;
            case 104431:
                return !name.equals("int") ? clsO_0001 : Integer.class;
            case 3039496:
                return !name.equals("byte") ? clsO_0001 : Byte.class;
            case 3052374:
                return !name.equals("char") ? clsO_0001 : Character.class;
            case 3327612:
                return !name.equals("long") ? clsO_0001 : Long.class;
            case 3625364:
                return !name.equals("void") ? clsO_0001 : Void.class;
            case 64711720:
                return !name.equals(TypedValues.Custom.S_BOOLEAN) ? clsO_0001 : Boolean.class;
            case 97526364:
                return !name.equals(TypedValues.Custom.S_FLOAT) ? clsO_0001 : Float.class;
            case 109413500:
                return !name.equals("short") ? clsO_0001 : Short.class;
            default:
                return clsO_0001;
        }
    }

    public static long O_0007(double d) {
        org.eclipse.jetty.util.O_0007.O_0006("not a normal value", O_0004(d));
        int exponent = Math.getExponent(d);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d) & 4503599627370495L;
        return exponent == -1023 ? jDoubleToRawLongBits << 1 : jDoubleToRawLongBits | 4503599627370496L;
    }

    public static Object O_0012(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                try { throw th; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    public static int O_0014(int[] iArr, int i, int i2, int i3) {
        while (i2 < i3) {
            if (iArr[i2] == i) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public static boolean O_0013() {
        try {
            return Class.forName("android.os.Looper").getDeclaredMethod("getMainLooper", null).invoke(null, null) != null;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return false;
        }
    }

    public static boolean O_0004(double d) {
        return Math.getExponent(d) <= 1023;
    }

    public static Drawable O_0011(Context context, int i, Resources.Theme theme) {
        if (theme != null) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, theme);
            contextThemeWrapper.applyOverrideConfiguration(theme.getResources().getConfiguration());
            context = contextThemeWrapper;
        }
        return AppCompatResources.getDrawable(context, i);
    }

    public static kotlin.coroutines.O_0004 O_0015(kotlin.coroutines.O_0012 o_0012, kotlin.coroutines.O_0014 key) {
        kotlin.jvm.internal.O_0007.O_0005(key, "key");
        return kotlin.jvm.internal.O_0007.O_0001(o_0012.getKey(), key) ? kotlin.coroutines.O_0011.INSTANCE : o_0012;
    }

    public static int O_0016(long j) {
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    public static int[] O_0017(Collection collection) {
        if (collection instanceof com.google.common.primitives.O_0005) {
            return ((com.google.common.primitives.O_0005) collection).toIntArray();
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            Object obj = array[i];
            obj.getClass();
            iArr[i] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000c  */
    public static Integer O_0022(String str) {
        byte b;
        Long lValueOf;
        byte b2;
        str.getClass();
        if (!str.isEmpty()) {
            int i = str.charAt(0) == '-' ? 1 : 0;
            if (i != str.length()) {
                int i2 = i + 1;
                char cCharAt = str.charAt(i);
                if (cCharAt < 128) {
                    b = com.google.common.primitives.O_0009.f3728O_0001[cCharAt];
                } else {
                    byte[] bArr = com.google.common.primitives.O_0009.f3728O_0001;
                    b = -1;
                }
                if (b >= 0 && b < 10) {
                    long j = -b;
                    long j2 = 10;
                    long j3 = Long.MIN_VALUE / j2;
                    while (true) {
                        if (i2 >= str.length()) {
                            if (i == 0) {
                                if (j != Long.MIN_VALUE) {
                                    lValueOf = Long.valueOf(-j);
                                    break;
                                }
                                break;
                            }
                            lValueOf = Long.valueOf(j);
                            break;
                        }
                        int i3 = i2 + 1;
                        char cCharAt2 = str.charAt(i2);
                        if (cCharAt2 < 128) {
                            b2 = com.google.common.primitives.O_0009.f3728O_0001[cCharAt2];
                        } else {
                            byte[] bArr2 = com.google.common.primitives.O_0009.f3728O_0001;
                            b2 = -1;
                        }
                        if (b2 >= 0 && b2 < 10 && j >= j3) {
                            long j4 = j * j2;
                            long j5 = b2;
                            if (j4 >= j5 - Long.MIN_VALUE) {
                                j = j4 - j5;
                                i2 = i3;
                            }
                        }
                        lValueOf = null;
                        break;
                    }
                }
                lValueOf = null;
                return null;
            }
            lValueOf = null;
            return null;
        }
        lValueOf = null;
        return null;
        if (lValueOf == null || lValueOf.longValue() != lValueOf.intValue()) {
            return null;
        }
        return Integer.valueOf(lValueOf.intValue());
    }

    public static Throwable O_0018(Throwable th) {
        if (th == null) {
            throw new IllegalArgumentException("Cannot unwrap null throwable");
        }
        Throwable th2 = th;
        while (th != null) {
            th2 = th;
            th = th.getCause();
        }
        return th2;
    }
}
