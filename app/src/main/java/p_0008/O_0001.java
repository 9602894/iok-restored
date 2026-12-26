package p_0008;

import p_0023.O_0011;
import p_0023.O_0018;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.orhanobut.hawk.Hawk;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0001 {
    public static float O_0001(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    public static View O_0002(ViewGroup viewGroup, int i, ViewGroup viewGroup2, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i, viewGroup2, z);
    }

    public static Object O_0003(List list, int i) {
        return list.get(list.size() - i);
    }

    public static String O_0006(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String O_0005(int i, String str) {
        return str + i;
    }

    public static String O_0009(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String O_0008(Class cls, String str) {
        return str + cls;
    }

    public static String O_0010(String str, long j) {
        return str + j;
    }

    public static String O_0007(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    public static String O_0012(String str, String str2) {
        return str + str2;
    }

    public static String O_0014(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String O_0013(StringBuilder sb, char c, String str) {
        sb.append(c);
        String string = sb.toString();
        O_0007.O_0006(string, str);
        return string;
    }

    public static String O_0004(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static String O_0011(StringBuilder sb, String str, int i) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String O_0015(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder O_0016(int i, int i2, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder O_0017(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder O_0022(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder O_0018(CharSequence charSequence, String str, CharSequence charSequence2, String str2, CharSequence charSequence3) {
        O_0007.O_0005(charSequence, str);
        O_0007.O_0005(charSequence2, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence3);
        return sb;
    }

    public static StringBuilder O_0021(CharSequence charSequence, String str, Function1 function1, String str2, CharSequence charSequence2) {
        O_0007.O_0005(charSequence, str);
        O_0007.O_0005(function1, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        return sb;
    }

    public static StringBuilder O_0019(CharSequence charSequence, String str, Function2 function2, String str2, CharSequence charSequence2) {
        O_0007.O_0005(charSequence, str);
        O_0007.O_0005(function2, str2);
        StringBuilder sb = new StringBuilder();
        sb.append(charSequence2);
        return sb;
    }

    public static StringBuilder O_0020(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    public static StringBuilder O_0025(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder O_0031(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void O_0040(int i, int i2, Function1 function1) {
        function1.invoke(Integer.valueOf(i + i2));
    }

    public static void O_0026(Exception exc, StringBuilder sb, int i) {
        sb.append(exc.getMessage());
        O_0011.O_0016(i, sb.toString());
    }

    public static void O_0028(String str, boolean z) {
        O_0018.O_0004().getClass();
        Hawk.put(str, Boolean.valueOf(z));
    }

    public static String O_0029(String str, String str2) {
        return str + str2;
    }

    public static String O_0030(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static void O_0038(int i, String tag, String message, Throwable th) {
        O_0007.O_0005(tag, "tag");
        O_0007.O_0005(message, "message");
        if (th != null) {
            if (i == 10) {
                Log.v(tag, message.toString(), th);
                return;
            }
            if (i == 20) {
                Log.d(tag, message.toString(), th);
                return;
            }
            if (i == 30) {
                Log.i(tag, message.toString(), th);
                return;
            } else if (i == 40) {
                Log.w(tag, message.toString(), th);
                return;
            } else {
                if (i != 50) {
                    return;
                }
                Log.e(tag, message.toString(), th);
                return;
            }
        }
        if (i == 10) {
            Log.v(tag, message.toString());
            return;
        }
        if (i == 20) {
            Log.d(tag, message.toString());
            return;
        }
        if (i == 30) {
            Log.i(tag, message.toString());
        } else if (i == 40) {
            Log.w(tag, message.toString());
        } else {
            if (i != 50) {
                return;
            }
            Log.e(tag, message.toString());
        }
    }
}
