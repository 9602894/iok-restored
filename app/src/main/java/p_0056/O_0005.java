package p_0056;

import p_0015.O_0017;
import p_0023.O_0016;
import p_0023.O_0018;
import p_0023.O_0050;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.bumptech.glide.O_0015;
import com.bumptech.glide.O_0022;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final HashMap f1601O_0001 = new HashMap();

    public static void O_0001(String str, Bitmap bitmap) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "logo.png");
        if (file2.exists()) {
            file2.delete();
        }
        if (bitmap == null) {
            return;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.close();
            } catch (Throwable th) {
                try {
                    fileOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int O_0002(String str) {
        int iAbs = Math.abs(str.hashCode());
        return Color.HSVToColor(new float[]{iAbs % 360, (((iAbs >> 8) % 25) / 100.0f) + 0.55f, (((iAbs >> 16) % 10) / 100.0f) + 0.75f});
    }

    public static void O_0003(p_0033.O_0009 o_0009, ImageView imageView, boolean z) {
        Drawable drawable;
        HashMap map;
        String[] strArrO_0002;
        HashMap map2;
        if (o_0009 == null || imageView == null || TextUtils.isEmpty(o_0009.f942O_0006)) {
            return;
        }
        String lowerCase = o_0009.f942O_0006.toLowerCase();
        p_0051.O_0001.O_0002().getClass();
        String strO_0002 = null;
        if (!TextUtils.isEmpty(o_0009.f942O_0006)) {
            String lowerCase2 = o_0009.f942O_0006.toLowerCase();
            HashMap map3 = O_0016.f1428O_0001;
            if (map3 != null && map3.containsKey(lowerCase2)) {
                strO_0002 = (String) map3.get(lowerCase2);
            }
            if ((TextUtils.isEmpty(strO_0002) || "null".equals(strO_0002)) && (map = O_0016.f1429O_0002) != null && map.containsKey(lowerCase2)) {
                strO_0002 = (String) map.get(lowerCase2);
            }
            for (String str : ((Boolean) Hawk.get("M3U图标优先", Boolean.valueOf(O_0018.O_0004().f1485O_0071))).booleanValue() ? new String[]{"m3u", "epg"} : new String[]{"epg", "m3u"}) {
                if (TextUtils.isEmpty(strO_0002) || "null".equals(strO_0002)) {
                    if ("m3u".equals(str) && !TextUtils.isEmpty(o_0009.f955O_0017)) {
                        strO_0002 = o_0009.f955O_0017;
                    } else if ("epg".equals(str) && (map2 = O_0050.f1579O_0007) != null && map2.containsKey(lowerCase2)) {
                        strO_0002 = (String) map2.get(lowerCase2);
                    }
                }
            }
            if ((TextUtils.isEmpty(strO_0002) || "null".equals(strO_0002)) && (strArrO_0002 = p_0023.O_0005.O_0002(o_0009.f942O_0006)) != null) {
                strO_0002 = strArrO_0002[0];
            }
            if (o_0009.f951O_0004) {
                strO_0002 = o_0009.O_0002();
            }
        }
        App app = App.f2953O_0001;
        HashMap map4 = f1601O_0001;
        try {
            String str2 = O_0018.O_0004().f1516O_0171;
            if (((Boolean) Hawk.get("图标首字", Boolean.valueOf(O_0018.O_0004().f1490O_0039))).booleanValue()) {
                drawable = (Drawable) map4.get(lowerCase);
                if (drawable == null) {
                    int iO_0002 = (TextUtils.isEmpty(str2) || "null".equals(str2)) ? O_0002(lowerCase) : Color.parseColor(str2);
                    String upperCase = String.valueOf(lowerCase.charAt(0)).toUpperCase();
                    p_0009.O_0001 O_00012 = p_0009.O_0002.O_0001();
                    O_00012.f39O_0003 = (int) app.getResources().getDimension(R.dimen.tv_channel_logo_drawable_width);
                    O_00012.f40O_0006 = (int) app.getResources().getDimension(R.dimen.tv_channel_logo_drawable_height);
                    drawable = O_00012.O_0001(iO_0002, (int) app.getResources().getDimension(R.dimen.tv_channel_logo_radius), upperCase);
                    map4.put(lowerCase, drawable);
                }
            } else {
                drawable = ContextCompat.getDrawable(app, R.drawable.img_logo);
            }
            O_0022 o_0022O_0005 = com.bumptech.glide.O_0002.O_0005(app);
            o_0022O_0005.getClass();
            ((O_0015) ((O_0015) ((O_0015) ((O_0015) ((O_0015) ((O_0015) ((O_0015) ((O_0015) new O_0015(o_0022O_0005.f2880O_0001, o_0022O_0005, Bitmap.class, o_0022O_0005.f2881O_0002).O_0017(O_0022.f2879O_0014).O_0031(p_0004.O_0002.PREFER_RGB_565)).O_0051(strO_0002).O_0038(z ? imageView.getDrawable() : drawable)).O_0025(drawable)).O_0021(O_0017.f295O_0002)).O_0035(false)).O_0029(Integer.MIN_VALUE, Integer.MIN_VALUE)).O_0032(new p_0043.O_0002(O_0006()))).O_0019()).O_0075(new O_0003(lowerCase)).O_0084(imageView);
        } catch (Resources.NotFoundException e) {
            e = e;
            e.printStackTrace();
        } catch (IllegalArgumentException e2) {
            e = e2;
            e.printStackTrace();
        } catch (NullPointerException e3) {
            e = e3;
            e.printStackTrace();
        } catch (OutOfMemoryError unused) {
            map4.clear();
            com.bumptech.glide.O_0002.O_0002(App.f2953O_0001).O_0001();
            System.gc();
        }
    }

    public static String O_0006() {
        String str = LoginActivity.f3027O_0010;
        return str != null ? str : new SimpleDateFormat("yyyyMMddHHmmss", Locale.CHINESE).format(new Date());
    }
}
