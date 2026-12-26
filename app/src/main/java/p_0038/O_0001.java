package p_0038;

import p_0004.O_0014;
import p_0004.O_0013;
import p_0015.O_0017;
import p_0020.O_0015;
import p_0020.O_0022;
import p_0020.O_0019;
import p_0026.O_0012;
import p_0032.O_0016;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.collection.SimpleArrayMap;
import com.player.ku9pz.R;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0001 implements Cloneable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f719O_0001;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Drawable f722O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f723O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public Drawable f724O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public int f725O_0008;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public boolean f730O_0013;

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public boolean f734O_0016;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public boolean f735O_0017;

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public boolean f737O_0018;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public O_0017 f720O_0002 = O_0017.f297O_0006;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.bumptech.glide.O_0008 f721O_0003 = com.bumptech.glide.O_0008.NORMAL;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public boolean f726O_0010 = true;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public int f727O_0007 = -1;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public int f728O_0012 = -1;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public p_0004.O_0010 f729O_0014 = p_0043.O_0001.f802O_0002;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public O_0013 f731O_0004 = new O_0013();

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public p_0032.O_0006 f732O_0011 = new p_0032.O_0006();

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public Class f733O_0015 = Object.class;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public boolean f736O_0022 = true;

    public static boolean O_0026(int i, int i2) {
        return (i & i2) != 0;
    }

    public O_0001 O_0017(O_0001 o_0001) {
        if (this.f735O_0017) {
            return clone().O_0017(o_0001);
        }
        int i = o_0001.f719O_0001;
        if (O_0026(o_0001.f719O_0001, 1048576)) {
            this.f737O_0018 = o_0001.f737O_0018;
        }
        if (O_0026(o_0001.f719O_0001, 4)) {
            this.f720O_0002 = o_0001.f720O_0002;
        }
        if (O_0026(o_0001.f719O_0001, 8)) {
            this.f721O_0003 = o_0001.f721O_0003;
        }
        if (O_0026(o_0001.f719O_0001, 16)) {
            this.f722O_0006 = o_0001.f722O_0006;
            this.f723O_0005 = 0;
            this.f719O_0001 &= -33;
        }
        if (O_0026(o_0001.f719O_0001, 32)) {
            this.f723O_0005 = o_0001.f723O_0005;
            this.f722O_0006 = null;
            this.f719O_0001 &= -17;
        }
        if (O_0026(o_0001.f719O_0001, 64)) {
            this.f724O_0009 = o_0001.f724O_0009;
            this.f725O_0008 = 0;
            this.f719O_0001 &= -129;
        }
        if (O_0026(o_0001.f719O_0001, 128)) {
            this.f725O_0008 = o_0001.f725O_0008;
            this.f724O_0009 = null;
            this.f719O_0001 &= -65;
        }
        if (O_0026(o_0001.f719O_0001, 256)) {
            this.f726O_0010 = o_0001.f726O_0010;
        }
        if (O_0026(o_0001.f719O_0001, 512)) {
            this.f728O_0012 = o_0001.f728O_0012;
            this.f727O_0007 = o_0001.f727O_0007;
        }
        if (O_0026(o_0001.f719O_0001, 1024)) {
            this.f729O_0014 = o_0001.f729O_0014;
        }
        if (O_0026(o_0001.f719O_0001, 4096)) {
            this.f733O_0015 = o_0001.f733O_0015;
        }
        if (O_0026(o_0001.f719O_0001, 8192)) {
            this.f719O_0001 &= -16385;
        }
        if (O_0026(o_0001.f719O_0001, 16384)) {
            this.f719O_0001 &= -8193;
        }
        if (O_0026(o_0001.f719O_0001, 131072)) {
            this.f730O_0013 = o_0001.f730O_0013;
        }
        if (O_0026(o_0001.f719O_0001, 2048)) {
            this.f732O_0011.putAll((Map) o_0001.f732O_0011);
            this.f736O_0022 = o_0001.f736O_0022;
        }
        this.f719O_0001 |= o_0001.f719O_0001;
        this.f731O_0004.f201O_0002.putAll((SimpleArrayMap) o_0001.f731O_0004.f201O_0002);
        O_0055();
        return this;
    }

    @Override // 
    /* JADX INFO: renamed from: O_0022, reason: merged with bridge method [inline-methods] */
    public O_0001 clone() {
        try {
            O_0001 o_0001 = (O_0001) super.clone();
            O_0013 o_0013 = new O_0013();
            o_0001.f731O_0004 = o_0013;
            o_0013.f201O_0002.putAll((SimpleArrayMap) this.f731O_0004.f201O_0002);
            p_0032.O_0006 o_0006 = new p_0032.O_0006();
            o_0001.f732O_0011 = o_0006;
            o_0006.putAll((Map) this.f732O_0011);
            o_0001.f734O_0016 = false;
            o_0001.f735O_0017 = false;
            return o_0001;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public final O_0001 O_0018(Class cls) {
        if (this.f735O_0017) {
            return clone().O_0018(cls);
        }
        this.f733O_0015 = cls;
        this.f719O_0001 |= 4096;
        O_0055();
        return this;
    }

    public final O_0001 O_0021(O_0017 o_0017) {
        if (this.f735O_0017) {
            return clone().O_0021(o_0017);
        }
        this.f720O_0002 = o_0017;
        this.f719O_0001 |= 4;
        O_0055();
        return this;
    }

    public final O_0001 O_0019() {
        return O_0043(O_0012.f697O_0002, Boolean.TRUE);
    }

    public final O_0001 O_0020() {
        if (this.f735O_0017) {
            return clone().O_0020();
        }
        this.f723O_0005 = R.drawable.exit_image;
        int i = this.f719O_0001 | 32;
        this.f722O_0006 = null;
        this.f719O_0001 = i & (-17);
        O_0055();
        return this;
    }

    public final O_0001 O_0025(Drawable drawable) {
        if (this.f735O_0017) {
            return clone().O_0025(drawable);
        }
        this.f722O_0006 = drawable;
        int i = this.f719O_0001 | 16;
        this.f723O_0005 = 0;
        this.f719O_0001 = i & (-33);
        O_0055();
        return this;
    }

    public final O_0001 O_0031(p_0004.O_0002 o_0002) {
        p_0032.O_0010.O_0002(o_0002);
        return O_0043(O_0022.f604O_0009, o_0002).O_0043(O_0012.f696O_0001, o_0002);
    }

    public final boolean O_0040(O_0001 o_0001) {
        o_0001.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && this.f723O_0005 == o_0001.f723O_0005 && O_0016.O_0002(this.f722O_0006, o_0001.f722O_0006) && this.f725O_0008 == o_0001.f725O_0008 && O_0016.O_0002(this.f724O_0009, o_0001.f724O_0009) && O_0016.O_0002(null, null) && this.f726O_0010 == o_0001.f726O_0010 && this.f727O_0007 == o_0001.f727O_0007 && this.f728O_0012 == o_0001.f728O_0012 && this.f730O_0013 == o_0001.f730O_0013 && this.f720O_0002.equals(o_0001.f720O_0002) && this.f721O_0003 == o_0001.f721O_0003 && this.f731O_0004.equals(o_0001.f731O_0004) && this.f732O_0011.equals(o_0001.f732O_0011) && this.f733O_0015.equals(o_0001.f733O_0015) && this.f729O_0014.equals(o_0001.f729O_0014) && O_0016.O_0002(null, null);
    }

    public final O_0001 O_0028(O_0015 o_0015, p_0020.O_0005 o_0005) {
        if (this.f735O_0017) {
            return clone().O_0028(o_0015, o_0005);
        }
        O_0043(O_0015.f600O_0008, o_0015);
        return O_0053(o_0005, false);
    }

    public final O_0001 O_0029(int i, int i2) {
        if (this.f735O_0017) {
            return clone().O_0029(i, i2);
        }
        this.f728O_0012 = i;
        this.f727O_0007 = i2;
        this.f719O_0001 |= 512;
        O_0055();
        return this;
    }

    public final O_0001 O_0030() {
        if (this.f735O_0017) {
            return clone().O_0030();
        }
        this.f725O_0008 = R.drawable.exit_image;
        int i = this.f719O_0001 | 128;
        this.f724O_0009 = null;
        this.f719O_0001 = i & (-65);
        O_0055();
        return this;
    }

    public final O_0001 O_0038(Drawable drawable) {
        if (this.f735O_0017) {
            return clone().O_0038(drawable);
        }
        this.f724O_0009 = drawable;
        int i = this.f719O_0001 | 64;
        this.f725O_0008 = 0;
        this.f719O_0001 = i & (-129);
        O_0055();
        return this;
    }

    public final O_0001 O_0041(com.bumptech.glide.O_0008 o_0008) {
        if (this.f735O_0017) {
            return clone().O_0041(o_0008);
        }
        p_0032.O_0010.O_0003(o_0008, "Argument must not be null");
        this.f721O_0003 = o_0008;
        this.f719O_0001 |= 8;
        O_0055();
        return this;
    }

    public final void O_0055() {
        if (this.f734O_0016) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public final O_0001 O_0043(O_0014 o_0014, Object obj) {
        if (this.f735O_0017) {
            return clone().O_0043(o_0014, obj);
        }
        p_0032.O_0010.O_0002(o_0014);
        p_0032.O_0010.O_0002(obj);
        this.f731O_0004.f201O_0002.put(o_0014, obj);
        O_0055();
        return this;
    }

    public final O_0001 O_0032(p_0043.O_0002 o_0002) {
        if (this.f735O_0017) {
            return clone().O_0032(o_0002);
        }
        this.f729O_0014 = o_0002;
        this.f719O_0001 |= 1024;
        O_0055();
        return this;
    }

    public final O_0001 O_0035(boolean z) {
        if (this.f735O_0017) {
            return clone().O_0035(true);
        }
        this.f726O_0010 = !z;
        this.f719O_0001 |= 256;
        O_0055();
        return this;
    }

    public final O_0001 O_0053(p_0004.O_0016 o_0016, boolean z) {
        if (this.f735O_0017) {
            return clone().O_0053(o_0016, z);
        }
        O_0019 o_0019 = new O_0019(o_0016, z);
        O_0050(Bitmap.class, o_0016, z);
        O_0050(Drawable.class, o_0019, z);
        O_0050(BitmapDrawable.class, o_0019, z);
        O_0050(p_0026.O_0003.class, new p_0026.O_0006(o_0016), z);
        O_0055();
        return this;
    }

    public final O_0001 O_0050(Class cls, p_0004.O_0016 o_0016, boolean z) {
        if (this.f735O_0017) {
            return clone().O_0050(cls, o_0016, z);
        }
        p_0032.O_0010.O_0002(o_0016);
        this.f732O_0011.put(cls, o_0016);
        int i = this.f719O_0001;
        this.f719O_0001 = 67584 | i;
        this.f736O_0022 = false;
        if (z) {
            this.f719O_0001 = i | 198656;
            this.f730O_0013 = true;
        }
        O_0055();
        return this;
    }

    public final O_0001 O_0061() {
        if (this.f735O_0017) {
            return clone().O_0061();
        }
        this.f737O_0018 = true;
        this.f719O_0001 |= 1048576;
        O_0055();
        return this;
    }

    public boolean equals(Object obj) {
        if (obj instanceof O_0001) {
            return O_0040((O_0001) obj);
        }
        return false;
    }

    public int hashCode() {
        char[] cArr = O_0016.f831O_0001;
        return O_0016.O_0010(O_0016.O_0010(O_0016.O_0010(O_0016.O_0010(O_0016.O_0010(O_0016.O_0010(O_0016.O_0010(O_0016.O_0008(0, O_0016.O_0008(0, O_0016.O_0008(1, O_0016.O_0008(this.f730O_0013 ? 1 : 0, O_0016.O_0008(this.f728O_0012, O_0016.O_0008(this.f727O_0007, O_0016.O_0008(this.f726O_0010 ? 1 : 0, O_0016.O_0010(O_0016.O_0008(0, O_0016.O_0010(O_0016.O_0008(this.f725O_0008, O_0016.O_0010(O_0016.O_0008(this.f723O_0005, O_0016.O_0008(Float.floatToIntBits(1.0f), 17)), this.f722O_0006)), this.f724O_0009)), null)))))))), this.f720O_0002), this.f721O_0003), this.f731O_0004), this.f732O_0011), this.f733O_0015), this.f729O_0014), null);
    }
}
