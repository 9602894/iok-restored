package androidx.media3.common;

import androidx.media3.common.util.Log;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0003 {
    public static int O_0001(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static String O_0002(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static String O_0003(String str, Exception exc) {
        return str + exc;
    }

    public static void O_0006(int i, String str, String str2) {
        Log.w(str2, str + i);
    }

    public static void O_0005(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static /* synthetic */ void O_0009(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void O_0008(String str, String str2, String str3) {
        Log.w(str3, str + str2);
    }
}
