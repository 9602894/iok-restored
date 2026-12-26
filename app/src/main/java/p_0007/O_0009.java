package p_0007;

import p_0015.O_0035;
import p_0015.O_0045;
import p_0018.O_0018;
import p_0020.O_0026;
import p_0020.O_0030;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.Base64;
import androidx.collection.ArrayMap;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.support.lastchange.EventedValue;

/* JADX INFO: loaded from: classes.dex */
public final class O_0009 implements O_0017, com.bumptech.glide.load.data.O_0006, p_0004.O_0015, p_0020.O_0017, p_0092.O_0003, p_0065.O_0008 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f81O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f82O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Object f83O_0003;

    public /* synthetic */ O_0009(int i, boolean z) {
        this.f81O_0001 = i;
    }

    public static void O_0007(String str, int i, byte[] bArr) {
        if (bArr.length == i) {
            return;
        }
        throw new IllegalStateException(str + " should be " + i + " bytes long but is " + bArr.length);
    }

    public static O_0030 O_0004(ImageDecoder.Source source, int i, int i2, p_0004.O_0013 o_0013) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new p_0019.O_0003(i, i2, o_0013));
        if (p_0019.O_0001.O_0040(drawableDecodeDrawable)) {
            return new O_0030(p_0019.O_0001.O_0014(drawableDecodeDrawable), 2);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    @Override // p_0004.O_0015
    public p_0004.O_0003 O_0001(p_0004.O_0013 o_0013) {
        return p_0004.O_0003.TRANSFORMED;
    }

    @Override // p_0007.O_0017
    public void O_0002(String str, EventedValue eventedValue) {
        if (((O_0010) this.f82O_0002).f86O_0002) {
            return;
        }
        ((O_0011) this.f83O_0003).getClass();
    }

    @Override // com.bumptech.glide.load.data.O_0006
    public void O_0003(Exception exc) {
        O_0045 o_0045 = (O_0045) this.f83O_0003;
        O_0018 o_0018 = (O_0018) this.f82O_0002;
        O_0018 o_00182 = o_0045.f404O_0009;
        if (o_00182 == null || o_00182 != o_0018) {
            return;
        }
        O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = (O_0045) this.f83O_0003;
        O_0018 o_00183 = (O_0018) this.f82O_0002;
        p_0015.O_0015 o_0015 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f400O_0002;
        p_0015.O_0009 o_0009 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f405O_0008;
        com.bumptech.glide.load.data.O_0005 o_0005 = o_00183.f514O_0003;
        o_0015.O_0001(o_0009, exc, o_0005, o_0005.getDataSource());
    }

    @Override // p_0007.O_0017
    public void O_0006() {
        if (((O_0010) this.f82O_0002).f86O_0002) {
            return;
        }
        com.github.tvbox.osc.ui.dialog.O_0022 o_0022 = (com.github.tvbox.osc.ui.dialog.O_0022) ((O_0011) this.f83O_0003);
        o_0022.f3115O_0002.O_0001(o_0022.f3116O_0003.f2970O_0003.getmUrl(), LivePlayActivity.f2958O_0069.f3097O_0043.f942O_0006, o_0022);
        p_0023.O_0011.O_0016(0, "连接成功！");
    }

    @Override // p_0007.O_0017
    public void O_0005() {
        if (((O_0010) this.f82O_0002).f86O_0002) {
            return;
        }
        ((com.github.tvbox.osc.ui.dialog.O_0022) ((O_0011) this.f83O_0003)).getClass();
        p_0023.O_0011.O_0016(1, "无法连接！");
    }

    @Override // com.bumptech.glide.load.data.O_0006
    public void O_0009(Object obj) {
        O_0045 o_0045 = (O_0045) this.f83O_0003;
        O_0018 o_0018 = (O_0018) this.f82O_0002;
        O_0018 o_00182 = o_0045.f404O_0009;
        if (o_00182 == null || o_00182 != o_0018) {
            return;
        }
        O_0045 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = (O_0045) this.f83O_0003;
        O_0018 o_00183 = (O_0018) this.f82O_0002;
        p_0015.O_0017 o_0017 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f399O_0001.f250O_0016;
        if (obj != null && o_0017.O_0001(o_00183.f514O_0003.getDataSource())) {
            o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f403O_0005 = obj;
            o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f400O_0002.O_0015(p_0015.O_0004.SWITCH_TO_SOURCE_SERVICE);
        } else {
            p_0015.O_0015 o_0015 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f400O_0002;
            p_0004.O_0010 o_0010 = o_00183.f512O_0001;
            com.bumptech.glide.load.data.O_0005 o_0005 = o_00183.f514O_0003;
            o_0015.O_0003(o_0010, obj, o_0005, o_0005.getDataSource(), o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f405O_0008);
        }
    }

    @Override // p_0020.O_0017
    public void O_0008() {
        O_0026 o_0026 = (O_0026) this.f82O_0002;
        synchronized (o_0026) {
            o_0026.f630O_0003 = o_0026.f628O_0001.length;
        }
    }

    @Override // p_0007.O_0017
    public void O_0010() {
        if (((O_0010) this.f82O_0002).f86O_0002) {
            return;
        }
        ((com.github.tvbox.osc.ui.dialog.O_0022) ((O_0011) this.f83O_0003)).getClass();
        p_0023.O_0011.O_0016(1, "无法连接！");
    }

    @Override // p_0004.O_0006
    public boolean O_0012(Object obj, File file, p_0004.O_0013 o_0013) {
        try { return ((p_0020.O_0002) this.f83O_0003).O_0012(new p_0020.O_0006((p_0016.O_0002) this.f82O_0002, ((BitmapDrawable) ((O_0035) obj).get()).getBitmap()), file, o_0013); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // p_0020.O_0017
    public void O_0014(p_0016.O_0002 o_0002, Bitmap bitmap) {
        try {
            O_0014Impl(o_0002, bitmap);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void O_0014Impl(p_0016.O_0002 o_0002, Bitmap bitmap) throws IOException {
        IOException iOException = ((p_0032.O_0009) this.f83O_0003).f815O_0002;
        if (iOException != null) {
            if (bitmap == null) {
                throw iOException;
            }
            o_0002.O_0006(bitmap);
            throw iOException;
        }
    }

    public void O_0013() {
        ArrayList<fi.iki.elonen.O_0006> arrayList = (ArrayList) this.f83O_0003;
        for (fi.iki.elonen.O_0006 o_0006 : arrayList) {
            try {
                fi.iki.elonen.O_0004.O_0006(o_0006.f3964O_0002);
                File file = o_0006.f3963O_0001;
                if (!file.delete()) {
                    throw new Exception("could not delete temporary file: " + file.getAbsolutePath());
                }
            } catch (Exception e) {
                fi.iki.elonen.O_0004.f3997O_0010.log(Level.WARNING, "could not delete file ", (Throwable) e);
            }
        }
        arrayList.clear();
    }

    public synchronized void O_0011(p_0080.O_0007 o_0007) {
        try {
            p_0080.O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = (p_0080.O_0007) this.f83O_0003;
            if (o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 != null) {
                o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f2107O_0003 = o_0007;
                this.f83O_0003 = o_0007;
            } else {
                if (((p_0080.O_0007) this.f82O_0002) != null) {
                    throw new IllegalStateException("Head present, but no tail");
                }
                this.f83O_0003 = o_0007;
                this.f82O_0002 = o_0007;
            }
            notifyAll();
        } catch (Throwable th) {
            throw th;
        }
    }

    public Object O_0015(p_0016.O_0007 o_0007) {
        HashMap map = (HashMap) this.f83O_0003;
        p_0016.O_0006 o_0006 = (p_0016.O_0006) map.get(o_0007);
        if (o_0006 == null) {
            o_0006 = new p_0016.O_0006(o_0007);
            map.put(o_0007, o_0006);
        } else {
            o_0007.O_0001();
        }
        p_0016.O_0006 o_00062 = o_0006.f411O_0006;
        o_00062.f410O_0003 = o_0006.f410O_0003;
        o_0006.f410O_0003.f411O_0006 = o_00062;
        p_0016.O_0006 o_00063 = (p_0016.O_0006) this.f82O_0002;
        o_0006.f411O_0006 = o_00063;
        p_0016.O_0006 o_00064 = o_00063.f410O_0003;
        o_0006.f410O_0003 = o_00064;
        o_00064.f411O_0006 = o_0006;
        o_0006.f411O_0006.f410O_0003 = o_0006;
        ArrayList arrayList = o_0006.f409O_0002;
        int size = arrayList != null ? arrayList.size() : 0;
        if (size > 0) {
            return o_0006.f409O_0002.remove(size - 1);
        }
        return null;
    }

    public byte[] O_0016() {
        byte[] bArr;
        byte[] bArrDecode;
        p_0050.O_0006 o_0006 = (p_0050.O_0006) this.f82O_0002;
        synchronized (o_0006) {
            try {
                if (!o_0006.f847O_0005) {
                    int i = o_0006.f843O_0001.keyLength;
                    SharedPreferences sharedPreferences = o_0006.f844O_0002;
                    String string = sharedPreferences.getString("cipher_key", null);
                    if (string == null) {
                        bArrDecode = new byte[i];
                        o_0006.f845O_0003.nextBytes(bArrDecode);
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString("cipher_key", Base64.encodeToString(bArrDecode, 0));
                        editorEdit.commit();
                    } else {
                        bArrDecode = Base64.decode(string, 0);
                    }
                    o_0006.f846O_0006 = bArrDecode;
                }
                o_0006.f847O_0005 = true;
                bArr = o_0006.f846O_0006;
            } catch (Throwable th) {
                throw th;
            }
        }
        O_0007("Key", ((p_0061.O_0002) this.f83O_0003).keyLength, bArr);
        return bArr;
    }

    public synchronized List O_0017(String str) {
        List arrayList;
        if (!((ArrayList) this.f82O_0002).contains(str)) {
            ((ArrayList) this.f82O_0002).add(str);
        }
        arrayList = (List) ((HashMap) this.f83O_0003).get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
            ((HashMap) this.f83O_0003).put(str, arrayList);
        }
        return arrayList;
    }

    public synchronized ArrayList O_0022(Class cls, Class cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.f82O_0002).iterator();
        while (it.hasNext()) {
            List<p_0030.O_0003> list = (List) ((HashMap) this.f83O_0003).get((String) it.next());
            if (list != null) {
                for (p_0030.O_0003 o_0003 : list) {
                    if ((o_0003.f714O_0001.isAssignableFrom(cls) && cls2.isAssignableFrom(o_0003.f715O_0002)) && !arrayList.contains(o_0003.f715O_0002)) {
                        arrayList.add(o_0003.f715O_0002);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized p_0080.O_0007 O_0018() {
        p_0080.O_0007 o_0007;
        o_0007 = (p_0080.O_0007) this.f82O_0002;
        if (o_0007 != null) {
            p_0080.O_0007 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o_0007.f2107O_0003;
            this.f82O_0002 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
            if (o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 == null) {
                this.f83O_0003 = null;
            }
        }
        return o_0007;
    }

    public synchronized p_0080.O_0007 O_0021() {
        try {
            if (((p_0080.O_0007) this.f82O_0002) == null) {
                wait(1000);
            }
        } catch (Throwable th) {
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
        return O_0018();
    }

    public void O_0019(p_0016.O_0007 o_0007, Object obj) {
        HashMap map = (HashMap) this.f83O_0003;
        p_0016.O_0006 o_0006 = (p_0016.O_0006) map.get(o_0007);
        if (o_0006 == null) {
            o_0006 = new p_0016.O_0006(o_0007);
            o_0006.f411O_0006 = o_0006;
            p_0016.O_0006 o_00062 = (p_0016.O_0006) this.f82O_0002;
            o_0006.f411O_0006 = o_00062.f411O_0006;
            o_0006.f410O_0003 = o_00062;
            o_00062.f411O_0006 = o_0006;
            o_0006.f411O_0006.f410O_0003 = o_0006;
            map.put(o_0007, o_0006);
        } else {
            o_0007.O_0001();
        }
        if (o_0006.f409O_0002 == null) {
            o_0006.f409O_0002 = new ArrayList();
        }
        o_0006.f409O_0002.add(obj);
    }

    public void O_0020(Class cls, Class cls2, Class cls3, List list) {
        synchronized (((ArrayMap) this.f83O_0003)) {
            ((ArrayMap) this.f83O_0003).put(new p_0032.O_0011(cls, cls2, cls3), list);
        }
    }

    public void O_0025(String str) {
        p_0017.O_0002 o_0002;
        synchronized (this) {
            try {
                Object obj = ((HashMap) this.f82O_0002).get(str);
                p_0032.O_0010.O_0003(obj, "Argument must not be null");
                o_0002 = (p_0017.O_0002) obj;
                int i = o_0002.f445O_0002;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + o_0002.f445O_0002);
                }
                int i2 = i - 1;
                o_0002.f445O_0002 = i2;
                if (i2 == 0) {
                    p_0017.O_0002 o_00022 = (p_0017.O_0002) ((HashMap) this.f82O_0002).remove(str);
                    if (!o_00022.equals(o_0002)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + o_0002 + ", but actually removed: " + o_00022 + ", safeKey: " + str);
                    }
                    ((p_0050.O_0001) this.f83O_0003).O_0010(o_00022);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        o_0002.f444O_0001.unlock();
    }

    public Object O_0031() {
        p_0016.O_0006 o_0006 = (p_0016.O_0006) this.f82O_0002;
        p_0016.O_0006 o_00062 = o_0006.f411O_0006;
        while (true) {
            if (o_00062.equals(o_0006)) {
                return null;
            }
            ArrayList arrayList = o_00062.f409O_0002;
            int size = arrayList != null ? arrayList.size() : 0;
            Object objRemove = size > 0 ? o_00062.f409O_0002.remove(size - 1) : null;
            if (objRemove != null) {
                return objRemove;
            }
            p_0016.O_0006 o_00063 = o_00062.f411O_0006;
            o_00063.f410O_0003 = o_00062.f410O_0003;
            o_00062.f410O_0003.f411O_0006 = o_00063;
            HashMap map = (HashMap) this.f83O_0003;
            p_0016.O_0007 o_0007 = o_00062.f408O_0001;
            map.remove(o_0007);
            o_0007.O_0001();
            o_00062 = o_00062.f411O_0006;
        }
    }

    public Object clone() {
        switch (this.f81O_0001) {
            case 13:
                return new O_0009((com.lzy.okgo.request.base.O_0005) this.f83O_0003);
            default:
                try { return super.clone(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // p_0065.O_0008
    public String getInitParameter(String str) {
        HashMap map = ((org.eclipse.jetty.servlet.O_0004) this.f82O_0002).f4412O_0003;
        if (map == null) {
            return null;
        }
        return (String) map.get(str);
    }

    @Override // p_0065.O_0008
    public Enumeration getInitParameterNames() {
        HashMap map = ((org.eclipse.jetty.servlet.O_0004) this.f82O_0002).f4412O_0003;
        return map == null ? Collections.enumeration(Collections.EMPTY_LIST) : Collections.enumeration(map.keySet());
    }

    @Override // p_0065.O_0008
    public p_0065.O_0010 getServletContext() {
        return ((org.eclipse.jetty.servlet.O_0004) this.f82O_0002).f4417O_0010.f4425O_0012;
    }

    @Override // p_0065.O_0008
    public String getServletName() {
        return ((org.eclipse.jetty.servlet.O_0004) this.f83O_0003).f4416O_0008;
    }

    public String toString() {
        switch (this.f81O_0001) {
            case 3:
                StringBuilder sb = new StringBuilder("GroupedLinkedMap( ");
                p_0016.O_0006 o_0006 = (p_0016.O_0006) this.f82O_0002;
                p_0016.O_0006 o_00062 = o_0006.f410O_0003;
                boolean z = false;
                while (!o_00062.equals(o_0006)) {
                    sb.append('{');
                    sb.append(o_00062.f408O_0001);
                    sb.append(':');
                    ArrayList arrayList = o_00062.f409O_0002;
                    sb.append(arrayList != null ? arrayList.size() : 0);
                    sb.append("}, ");
                    o_00062 = o_00062.f410O_0003;
                    z = true;
                }
                if (z) {
                    sb.delete(sb.length() - 2, sb.length());
                }
                sb.append(" )");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ O_0009(p_0015.O_0010 o_0010, Object obj, int i) {
        this.f81O_0001 = i;
        this.f83O_0003 = o_0010;
        this.f82O_0002 = obj;
    }

    public /* synthetic */ O_0009(Object obj, Object obj2, int i) {
        this.f81O_0001 = i;
        this.f82O_0002 = obj;
        this.f83O_0003 = obj2;
    }

    public O_0009(int i) {
        this.f81O_0001 = i;
        switch (i) {
            case 4:
                this.f82O_0002 = new HashMap();
                this.f83O_0003 = new p_0050.O_0001(1);
                break;
            case 9:
                this.f82O_0002 = new AtomicReference();
                this.f83O_0003 = new ArrayMap();
                break;
            case 10:
                this.f82O_0002 = new ArrayList();
                this.f83O_0003 = new HashMap();
                break;
            case 12:
                this.f82O_0002 = new Handler();
                this.f83O_0003 = new HashMap();
                break;
            case 16:
                File file = new File(System.getProperty("java.io.tmpdir"));
                this.f82O_0002 = file;
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.f83O_0003 = new ArrayList();
                break;
            default:
                this.f82O_0002 = new p_0016.O_0006(null);
                this.f83O_0003 = new HashMap();
                break;
        }
    }

    public O_0009(com.bumptech.glide.manager.O_0001 o_0001) {
        this.f81O_0001 = 15;
        this.f82O_0002 = new HashMap();
        this.f83O_0003 = o_0001;
    }

    public O_0009(O_0010 o_0010, O_0011 o_0011, Device device) {
        this.f81O_0001 = 0;
        this.f82O_0002 = o_0010;
        this.f83O_0003 = o_0011;
    }

    public O_0009(com.lzy.okgo.request.base.O_0005 o_0005) {
        this.f81O_0001 = 13;
        this.f82O_0002 = null;
        this.f83O_0003 = o_0005;
        int i = p_0092.O_0002.f1621O_0001[o_0005.getCacheMode().ordinal()];
        if (i == 1) {
            this.f82O_0002 = new p_0100.O_0002(o_0005, 0);
        } else if (i == 2) {
            this.f82O_0002 = new p_0100.O_0002(o_0005, 2);
        } else if (i == 3) {
            this.f82O_0002 = new p_0100.O_0002(o_0005, 3);
        } else if (i == 4) {
            this.f82O_0002 = new p_0100.O_0002(o_0005, 1);
        } else if (i == 5) {
            this.f82O_0002 = new p_0100.O_0002(o_0005, 4);
        }
        if (o_0005.getCachePolicy() != null) {
            this.f82O_0002 = o_0005.getCachePolicy();
        }
        p_0124.O_0001.O_0001((p_0100.O_0001) this.f82O_0002, "policy == null");
        this.f82O_0002 = (p_0100.O_0001) this.f82O_0002;
    }

    public O_0009(org.eclipse.jetty.servlet.O_0004 o_0004) {
        this.f81O_0001 = 18;
        this.f83O_0003 = o_0004;
        this.f82O_0002 = o_0004;
    }
}
