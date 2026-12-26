package p_0016;

import p_0032.O_0016;
import android.graphics.Bitmap;
import android.os.Build;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes.dex */
public final class O_0013 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final Bitmap.Config[] f436O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final Bitmap.Config[] f437O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final Bitmap.Config[] f438O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final Bitmap.Config[] f439O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static final Bitmap.Config[] f440O_0010;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0009 f441O_0001 = new O_0009(1);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0007.O_0009 f442O_0002 = new p_0007.O_0009(3);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final HashMap f443O_0003 = new HashMap();

    static {
        Bitmap.Config[] configArr = {Bitmap.Config.ARGB_8888, null};
        if (Build.VERSION.SDK_INT >= 26) {
            configArr = (Bitmap.Config[]) Arrays.copyOf(configArr, 3);
            configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        }
        f436O_0006 = configArr;
        f437O_0005 = configArr;
        f438O_0009 = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        f439O_0008 = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        f440O_0010 = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    public static String O_0003(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    public final void O_0001(Integer num, Bitmap bitmap) {
        NavigableMap navigableMapO_0006 = O_0006(bitmap.getConfig());
        Integer num2 = (Integer) navigableMapO_0006.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                navigableMapO_0006.remove(num);
                return;
            } else {
                navigableMapO_0006.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + O_0003(O_0016.O_0003(bitmap), bitmap.getConfig()) + ", this: " + this);
    }

    public final Bitmap O_0002(int i, int i2, Bitmap.Config config) {
        Bitmap.Config[] configArr;
        int iO_0006 = O_0016.O_0006(config) * i * i2;
        O_0009 o_0009 = this.f441O_0001;
        O_0007 o_0007O_0006 = (O_0007) ((ArrayDeque) o_0009.f406O_0001).poll();
        if (o_0007O_0006 == null) {
            o_0007O_0006 = o_0009.O_0006();
        }
        O_0014 o_0014 = (O_0014) o_0007O_0006;
        o_0014.f434O_0002 = iO_0006;
        o_0014.f435O_0003 = config;
        if (Build.VERSION.SDK_INT < 26 || !Bitmap.Config.RGBA_F16.equals(config)) {
            int i3 = O_0012.f432O_0001[config.ordinal()];
            if (i3 == 1) {
                configArr = f436O_0006;
            } else if (i3 == 2) {
                configArr = f438O_0009;
            } else if (i3 != 3) {
                configArr = i3 != 4 ? new Bitmap.Config[]{config} : f440O_0010;
            } else {
                configArr = f439O_0008;
            }
        } else {
            configArr = f437O_0005;
        }
        for (Bitmap.Config config2 : configArr) {
            Integer num = (Integer) O_0006(config2).ceilingKey(Integer.valueOf(iO_0006));
            if (num != null && num.intValue() <= iO_0006 * 8) {
                if (num.intValue() == iO_0006 && (config2 != null ? config2.equals(config) : config == null)) {
                    break;

                }
                o_0009.O_0002(o_0014);
                int iIntValue = num.intValue();
                O_0007 o_0007O_00062 = (O_0007) ((ArrayDeque) o_0009.f406O_0001).poll();
                if (o_0007O_00062 == null) {
                    o_0007O_00062 = o_0009.O_0006();
                }
                o_0014 = (O_0014) o_0007O_00062;
                o_0014.f434O_0002 = iIntValue;
                o_0014.f435O_0003 = config2;
                break;
            }
        }
        Bitmap bitmap = (Bitmap) this.f442O_0002.O_0015(o_0014);
        if (bitmap != null) {
            O_0001(Integer.valueOf(o_0014.f434O_0002), bitmap);
            bitmap.reconfigure(i, i2, config);
        }
        return bitmap;
    }

    public final NavigableMap O_0006(Bitmap.Config config) {
        HashMap map = this.f443O_0003;
        NavigableMap navigableMap = (NavigableMap) map.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(config, treeMap);
        return treeMap;
    }

    public final void O_0005(Bitmap bitmap) {
        int iO_0003 = O_0016.O_0003(bitmap);
        Bitmap.Config config = bitmap.getConfig();
        O_0009 o_0009 = this.f441O_0001;
        O_0007 o_0007O_0006 = (O_0007) ((ArrayDeque) o_0009.f406O_0001).poll();
        if (o_0007O_0006 == null) {
            o_0007O_0006 = o_0009.O_0006();
        }
        O_0014 o_0014 = (O_0014) o_0007O_0006;
        o_0014.f434O_0002 = iO_0003;
        o_0014.f435O_0003 = config;
        this.f442O_0002.O_0019(o_0014, bitmap);
        NavigableMap navigableMapO_0006 = O_0006(bitmap.getConfig());
        Integer num = (Integer) navigableMapO_0006.get(Integer.valueOf(o_0014.f434O_0002));
        navigableMapO_0006.put(Integer.valueOf(o_0014.f434O_0002), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    public final String toString() {
        StringBuilder sbO_0020 = p_0008.O_0001.O_0020("SizeConfigStrategy{groupedMap=");
        sbO_0020.append(this.f442O_0002);
        sbO_0020.append(", sortedSizes=(");
        HashMap map = this.f443O_0003;
        for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (map.entrySet())) {
            sbO_0020.append(entry.getKey());
            sbO_0020.append('[');
            sbO_0020.append(entry.getValue());
            sbO_0020.append("], ");
        }
        if (!map.isEmpty()) {
            sbO_0020.replace(sbO_0020.length() - 2, sbO_0020.length(), "");
        }
        sbO_0020.append(")}");
        return sbO_0020.toString();
    }
}
