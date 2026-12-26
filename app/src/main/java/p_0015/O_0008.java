package p_0015;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
public class O_0008 implements p_0028.O_0002, org.eclipse.jetty.client.O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f231O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public Object f232O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Object f233O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Object f234O_0006;

    public /* synthetic */ O_0008(int i, boolean z) {
        this.f231O_0001 = i;
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0001() {
        org.eclipse.jetty.client.O_0016 o_0016 = (org.eclipse.jetty.client.O_0016) this.f232O_0002;
        org.eclipse.jetty.client.O_0004 o_0004 = (org.eclipse.jetty.client.O_0004) this.f233O_0003;
        o_0016.setEventListener(o_0004);
        o_0004.O_0001();
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0002(Exception exc) {
        org.eclipse.jetty.client.O_0016 o_0016 = (org.eclipse.jetty.client.O_0016) this.f232O_0002;
        org.eclipse.jetty.client.O_0004 o_0004 = (org.eclipse.jetty.client.O_0004) this.f233O_0003;
        o_0016.setEventListener(o_0004);
        o_0004.O_0002(exc);
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0006() {
        org.eclipse.jetty.client.O_0004 o_0004 = (org.eclipse.jetty.client.O_0004) this.f233O_0003;
        org.eclipse.jetty.client.O_0016 o_0016 = (org.eclipse.jetty.client.O_0016) this.f232O_0002;
        o_0016.setEventListener(o_0004);
        o_0016.setStatus(4);
        ((org.eclipse.jetty.client.O_0002) this.f234O_0006).f4208O_0009.O_0010();
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0005(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        ((org.eclipse.jetty.client.O_0004) this.f233O_0003).O_0005(o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0009(Throwable th) {
        org.eclipse.jetty.client.O_0016 o_0016 = (org.eclipse.jetty.client.O_0016) this.f232O_0002;
        org.eclipse.jetty.client.O_0004 o_0004 = (org.eclipse.jetty.client.O_0004) this.f233O_0003;
        o_0016.setEventListener(o_0004);
        o_0004.O_0009(th);
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0010() {
        ((org.eclipse.jetty.client.O_0004) this.f233O_0003).O_0010();
    }

    @Override // p_0028.O_0002
    public O_0035 O_0007(O_0035 o_0035, p_0004.O_0013 o_0013) {
        Drawable drawable = (Drawable) o_0035.get();
        if (drawable instanceof BitmapDrawable) {
            return ((p_0028.O_0001) this.f233O_0003).O_0007(p_0020.O_0006.O_0002((p_0016.O_0002) this.f232O_0002, ((BitmapDrawable) drawable).getBitmap()), o_0013);
        }
        if (drawable instanceof p_0026.O_0003) {
            return ((p_0028.O_0005) this.f234O_0006).O_0007(o_0035, o_0013);
        }
        return null;
    }

    public p_0024.O_0010 O_0013(int i, String str) {
        ArrayList arrayList;
        p_0024.O_0010 o_0010 = new p_0024.O_0010(str, i);
        ((HashMap) this.f232O_0002).put(o_0010, o_0010);
        ((org.eclipse.jetty.util.O_0017) this.f233O_0003).put(str, (Object) o_0010);
        while (true) {
            arrayList = (ArrayList) this.f234O_0006;
            if (i - arrayList.size() < 0) {
                break;
            }
            arrayList.add(null);
        }
        if (arrayList.get(i) == null) {
            arrayList.add(i, o_0010);
        }
        return o_0010;
    }

    public Bitmap O_0004(BitmapFactory.Options options) {
        switch (this.f231O_0001) {
            case 3:
                return BitmapFactory.decodeStream(new p_0032.O_0001(p_0032.O_0003.O_0003((ByteBuffer) this.f232O_0002)), null, options);
            case 4:
                p_0020.O_0026 o_0026 = (p_0020.O_0026) ((com.bumptech.glide.load.data.O_0010) this.f232O_0002).f2901O_0002;
                o_0026.reset();
                return BitmapFactory.decodeStream(o_0026, null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.O_0010) this.f234O_0006).O_0005().getFileDescriptor(), null, options);
        }
    }

    public p_0024.O_0010 O_0011(String str) {
        return (p_0024.O_0010) ((org.eclipse.jetty.util.O_0017) this.f233O_0003).get(str);
    }

    public p_0024.O_0010 O_0015(byte[] bArr, int i, int i2) {
        Map.Entry bestEntry = ((org.eclipse.jetty.util.O_0017) this.f233O_0003).getBestEntry(bArr, i, i2);
        if (bestEntry != null) {
            return (p_0024.O_0010) bestEntry.getValue();
        }
        return null;
    }

    public ImageHeaderParser$ImageType O_0016() {
        switch (this.f231O_0001) {
            case 3:
                return p_0050.O_0003.O_0011((ArrayList) this.f233O_0003, p_0032.O_0003.O_0003((ByteBuffer) this.f232O_0002));
            case 4:
                p_0020.O_0026 o_0026 = (p_0020.O_0026) ((com.bumptech.glide.load.data.O_0010) this.f232O_0002).f2901O_0002;
                o_0026.reset();
                try { return p_0050.O_0003.O_0004((ArrayList) this.f234O_0006, o_0026, (p_0016.O_0008) this.f233O_0003); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            default:
                com.bumptech.glide.load.data.O_0010 o_0010 = (com.bumptech.glide.load.data.O_0010) this.f234O_0006;
                p_0016.O_0008 o_0008 = (p_0016.O_0008) this.f232O_0002;
                ArrayList arrayList = (ArrayList) this.f233O_0003;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    p_0004.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = (p_0004.O_0008) arrayList.get(i);
                    p_0020.O_0026 o_00262 = null;
                    try {
                        p_0020.O_0026 o_00263 = new p_0020.O_0026(new FileInputStream(o_0010.O_0005().getFileDescriptor()), o_0008);
                        try {
                            ImageHeaderParser$ImageType imageHeaderParser$ImageTypeO_0002 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.O_0002(o_00263);
                            o_00263.O_0002();
                            o_0010.O_0005();
                            if (imageHeaderParser$ImageTypeO_0002 != ImageHeaderParser$ImageType.UNKNOWN) {
                                return imageHeaderParser$ImageTypeO_0002;
                            }
                        } catch (Throwable th) {
                            o_00262 = o_00263;
                            if (o_00262 != null) {
                                o_00262.O_0002();
                            }
                            o_0010.O_0005();
                            throw th;
                        }
                    } catch (Throwable th2) {
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public int O_0017(p_0024.O_0008 o_0008) {
        if (o_0008 instanceof p_0024.O_0010) {
            return ((p_0024.O_0010) o_0008).f1727O_0011;
        }
        p_0024.O_0008 o_0008O_0018 = O_0018(o_0008);
        if (o_0008O_0018 == null || !(o_0008O_0018 instanceof p_0024.O_0010)) {
            return -1;
        }
        return ((p_0024.O_0010) o_0008O_0018).f1727O_0011;
    }

    public int O_0022(String str) {
        p_0024.O_0010 o_0010 = (p_0024.O_0010) ((org.eclipse.jetty.util.O_0017) this.f233O_0003).get(str);
        if (o_0010 == null) {
            return -1;
        }
        return o_0010.f1727O_0011;
    }

    public p_0024.O_0008 O_0018(p_0024.O_0008 o_0008) {
        if (o_0008 instanceof p_0024.O_0010) {
            return o_0008;
        }
        p_0024.O_0010 o_0010 = (p_0024.O_0010) ((HashMap) this.f232O_0002).get(o_0008);
        if (o_0010 != null) {
            return o_0010;
        }
        if (o_0008 instanceof p_0024.O_0009) {
            return o_0008;
        }
        p_0024.O_0001 o_0001 = (p_0024.O_0001) o_0008;
        return new p_0024.O_0013(0, o_0001.O_0020(), 0, o_0001.O_0017());
    }

    public p_0024.O_0010 O_0021(String str) {
        p_0024.O_0010 o_0010O_0011 = O_0011(str);
        return o_0010O_0011 == null ? new p_0024.O_0010(str, -1) : o_0010O_0011;
    }

    public String toString() {
        switch (this.f231O_0001) {
            case 10:
                return "CACHE[bufferMap=" + ((HashMap) this.f232O_0002) + ",stringMap=" + ((org.eclipse.jetty.util.O_0017) this.f233O_0003) + ",index=" + ((ArrayList) this.f234O_0006) + "]";
            case 13:
                StringBuilder sb = new StringBuilder(32);
                sb.append((String) this.f232O_0002);
                sb.append('{');
                O_0008 o_0008 = (O_0008) ((O_0008) this.f233O_0003).f234O_0006;
                String str = "";
                while (o_0008 != null) {
                    Object obj = o_0008.f233O_0003;
                    boolean z = o_0008 instanceof com.google.common.base.O_0016;
                    sb.append(str);
                    String str2 = (String) o_0008.f232O_0002;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    o_0008 = (O_0008) o_0008.f234O_0006;
                    str = ", ";
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ O_0008(Object obj, int i, Object obj2, Object obj3) {
        this.f231O_0001 = i;
        this.f232O_0002 = obj;
        this.f233O_0003 = obj2;
        this.f234O_0006 = obj3;
    }

    public O_0008(LivePlayActivity livePlayActivity) {
        this.f231O_0001 = 8;
        this.f233O_0003 = new HashSet();
        this.f234O_0006 = new p_0076.O_0002(this);
        this.f232O_0002 = livePlayActivity;
    }

    public O_0008(int i) {
        this.f231O_0001 = i;
        switch (i) {
            case 11:
                this.f232O_0002 = new AtomicLong();
                this.f233O_0003 = new AtomicLong();
                this.f234O_0006 = new AtomicLong();
                break;
            default:
                this.f232O_0002 = new HashMap();
                this.f233O_0003 = new org.eclipse.jetty.util.O_0017(true);
                this.f234O_0006 = new ArrayList();
                break;
        }
    }

    public O_0008(String str) {
        this.f231O_0001 = 13;
        O_0008 o_0008 = new O_0008(12, false);
        this.f233O_0003 = o_0008;
        this.f234O_0006 = o_0008;
        this.f232O_0002 = str;
    }

    public O_0008(p_0032.O_0004 o_0004, ArrayList arrayList, p_0016.O_0008 o_0008) {
        this.f231O_0001 = 4;
        p_0032.O_0010.O_0003(o_0008, "Argument must not be null");
        this.f233O_0003 = o_0008;
        p_0032.O_0010.O_0003(arrayList, "Argument must not be null");
        this.f234O_0006 = arrayList;
        this.f232O_0002 = new com.bumptech.glide.load.data.O_0010(o_0004, o_0008);
    }

    private final void O_0019() {
    }

    private final void O_0020() {
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0003() {
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0012() {
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0008(p_0024.O_0001 o_0001) {
    }

    public O_0008(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, p_0016.O_0008 o_0008) {
        this.f231O_0001 = 5;
        p_0032.O_0010.O_0003(o_0008, "Argument must not be null");
        this.f232O_0002 = o_0008;
        p_0032.O_0010.O_0003(arrayList, "Argument must not be null");
        this.f233O_0003 = arrayList;
        this.f234O_0006 = new com.bumptech.glide.load.data.O_0010(parcelFileDescriptor);
    }

    public O_0008(O_0025 o_0025, p_0038.O_0010 o_0010, O_0028 o_0028) {
        this.f231O_0001 = 2;
        this.f234O_0006 = o_0025;
        this.f233O_0003 = o_0010;
        this.f232O_0002 = o_0028;
    }

    public O_0008(org.eclipse.jetty.client.O_0002 o_0002, org.eclipse.jetty.client.O_0016 o_0016) {
        this.f231O_0001 = 14;
        this.f234O_0006 = o_0002;
        this.f232O_0002 = o_0016;
        this.f233O_0003 = o_0016.getEventListener();
    }

    @Override // org.eclipse.jetty.client.O_0004
    public void O_0014(p_0024.O_0008 o_0008, int i, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
    }
}
