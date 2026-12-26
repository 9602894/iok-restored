package com.bumptech.glide;

import android.os.Handler;
import android.view.View;
import com.tencent.smtt.sdk.TbsListener;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.logging.LogManager;
import java.util.logging.Logger;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0006 {
    public static final String O_0001(Number number, Number number2) {
        return "Random range is empty: [" + number + ", " + number2 + ").";
    }

    public static void O_0002(View view) {
        view.setClickable(false);
        new Handler().postDelayed(new p_0015.O_0001(view, 4), TbsListener.ErrorCode.INFO_CODE_MINIQB);
    }

    public static boolean O_0003() {
        try {
            String property = System.getProperty("os.name");
            return property != null && property.trim().toLowerCase().startsWith("mac");
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void O_0006(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static long[] O_0005(long[]... jArr) {
        long length = 0;
        for (long[] jArr2 : jArr) {
            length += (long) jArr2.length;
        }
        int i = (int) length;
        org.eclipse.jetty.util.O_0007.O_0003("the total number of elements (%s) in the arrays must fit in an int", length, length == ((long) i));
        long[] jArr3 = new long[i];
        int length2 = 0;
        for (long[] jArr4 : jArr) {
            System.arraycopy(jArr4, 0, jArr3, length2, jArr4.length);
            length2 += jArr4.length;
        }
        return jArr3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kotlin.coroutines.O_0008 O_0009(Function1 function1, kotlin.coroutines.O_0008 completion) {
        kotlin.jvm.internal.O_0007.O_0005(function1, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(completion, "completion");
        if (function1 instanceof p_0081.O_0001) {
            return ((p_0081.O_0001) function1).create(completion);
        }
        kotlin.coroutines.O_0004 context = completion.getContext();
        return context == kotlin.coroutines.O_0011.INSTANCE ? new kotlin.coroutines.intrinsics.O_0002(completion, function1) : new kotlin.coroutines.intrinsics.O_0003(completion, context, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static kotlin.coroutines.O_0008 O_0008(Function2 function2, Object obj, kotlin.coroutines.O_0008 completion) {
        kotlin.jvm.internal.O_0007.O_0005(function2, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(completion, "completion");
        if (function2 instanceof p_0081.O_0001) {
            return ((p_0081.O_0001) function2).create(obj, completion);
        }
        kotlin.coroutines.O_0004 context = completion.getContext();
        return context == kotlin.coroutines.O_0011.INSTANCE ? new kotlin.coroutines.intrinsics.O_0006(completion, function2, obj) : new kotlin.coroutines.intrinsics.O_0005(completion, context, function2, obj);
    }

    public static boolean O_0010(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static int O_0007(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public static kotlin.coroutines.O_0008 O_0012(kotlin.coroutines.O_0008 o_0008) {
        kotlin.coroutines.O_0008 o_0008Intercepted;
        kotlin.jvm.internal.O_0007.O_0005(o_0008, "<this>");
        p_0081.O_0003 o_0003 = o_0008 instanceof p_0081.O_0003 ? (p_0081.O_0003) o_0008 : null;
        return (o_0003 == null || (o_0008Intercepted = o_0003.intercepted()) == null) ? o_0008 : o_0008Intercepted;
    }

    public static int O_0014(int i) {
        int i2 = i % 65536;
        return i2 >= 0 ? i2 : i2 + 65536;
    }

    public static void O_0013(java.util.logging.Handler... handlerArr) {
        Logger logger = LogManager.getLogManager().getLogger("");
        for (java.util.logging.Handler handler : logger.getHandlers()) {
            logger.removeHandler(handler);
        }
        for (java.util.logging.Handler handler2 : handlerArr) {
            if (handler2 != null) {
                LogManager.getLogManager().getLogger("").addHandler(handler2);
            }
        }
    }

    public static byte[] O_0004(Object obj) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ObjectOutputStream objectOutputStream;
        ObjectOutputStream objectOutputStream2 = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    try {
                        objectOutputStream.writeObject(obj);
                        objectOutputStream.flush();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        O_0006(objectOutputStream);
                        O_0006(byteArrayOutputStream);
                        return byteArray;
                    } catch (Throwable th) {
                        th = th;
                        objectOutputStream2 = objectOutputStream;
                        O_0006(objectOutputStream2);
                        O_0006(byteArrayOutputStream);
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    O_0006(objectOutputStream);
                    O_0006(byteArrayOutputStream);
                    return null;
                }
            } catch (IOException e2) {
                e = e2;
                objectOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                O_0006(objectOutputStream2);
                O_0006(byteArrayOutputStream);
                throw th;
            }
        } catch (IOException e3) {
            e = e3;
            byteArrayOutputStream = null;
            objectOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
    }

    public static Object O_0011(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        if (bArr == null) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    try {
                        Object object = objectInputStream.readObject();
                        O_0006(objectInputStream);
                        O_0006(byteArrayInputStream);
                        return object;
                    } catch (Throwable th2) {
                        th = th2;
                        O_0006(objectInputStream);
                        O_0006(byteArrayInputStream);
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    O_0006(objectInputStream);
                    O_0006(byteArrayInputStream);
                    return null;
                }
            } catch (Exception e2) {
                e = e2;
                objectInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
                O_0006(objectInputStream);
                O_0006(byteArrayInputStream);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            objectInputStream = null;
            byteArrayInputStream = null;
        } catch (Throwable th4) {
            byteArrayInputStream = null;
            th = th4;
            objectInputStream = null;
        }
    }
}
