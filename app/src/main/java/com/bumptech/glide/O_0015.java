package com.bumptech.glide;

import p_0020.O_0025;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ImageView;
import androidx.collection.ArrayMap;
import com.bumptech.glide.manager.O_0021;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class O_0015 extends p_0038.O_0001 {

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public final Context f2867O_0021;

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public final O_0022 f2868O_0019;

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public final Class f2869O_0020;

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public final O_0005 f2870O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public O_0001 f2871O_0031;
    public Object O_0040;

    /* JADX INFO: renamed from: O_0026, reason: collision with root package name */
    public ArrayList f2872O_0026;

    /* JADX INFO: renamed from: O_0028, reason: collision with root package name */
    public O_0015 f2873O_0028;
    public O_0015 O_0029;

    /* JADX INFO: renamed from: O_0030, reason: collision with root package name */
    public final boolean f2874O_0030 = true;

    /* JADX INFO: renamed from: O_0038, reason: collision with root package name */
    public boolean f2875O_0038;

    /* JADX INFO: renamed from: O_0041, reason: collision with root package name */
    public boolean f2876O_0041;

    static {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public O_0015(O_0002 o_0002, O_0022 o_0022, Class cls, Context context) {
        p_0038.O_0009 o_0009;
        this.f2868O_0019 = o_0022;
        this.f2869O_0020 = cls;
        this.f2867O_0021 = context;
        ArrayMap arrayMap = o_0022.f2880O_0001.f2834O_0003.f2847O_0009;
        O_0001 o_0001 = (O_0001) arrayMap.get(cls);
        if (o_0001 == null) {
            Iterator it = arrayMap.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    o_0001 = (O_0001) entry.getValue();
                }
            }
        }
        this.f2871O_0031 = o_0001 == null ? O_0005.f2841O_0014 : o_0001;
        this.f2870O_0025 = o_0002.f2834O_0003;
        Iterator it2 = o_0022.f2888O_0007.iterator();
        while (it2.hasNext()) {
            O_0083((p_0056.O_0003) it2.next());
        }
        synchronized (o_0022) {
            o_0009 = o_0022.f2889O_0012;
        }
        O_0017(o_0009);
    }

    public final O_0015 O_0083(p_0056.O_0003 o_0003) {
        if (this.f735O_0017) {
            return clone().O_0083(o_0003);
        }
        if (o_0003 != null) {
            if (this.f2872O_0026 == null) {
                this.f2872O_0026 = new ArrayList();
            }
            this.f2872O_0026.add(o_0003);
        }
        O_0055();
        return this;
    }

    @Override // p_0038.O_0001
    /* JADX INFO: renamed from: O_0045, reason: merged with bridge method [inline-methods] */
    public final O_0015 O_0017(p_0038.O_0001 o_0001) {
        p_0032.O_0010.O_0002(o_0001);
        return (O_0015) super.O_0017(o_0001);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:50:0x014b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final p_0038.O_0003 O_0086(Object obj, p_0041.O_0010 o_0010, p_0038.O_0005 o_0005, O_0001 o_0001, O_0008 o_0008, int i, int i2, p_0038.O_0001 o_00012) {
        p_0038.O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
        p_0038.O_0005 o_0002;
        p_0038.O_0003 o_00102;
        int i3;
        int i4;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        int i5;
        int i6;
        if (this.O_0029 != null) {
            o_0002 = new p_0038.O_0002(obj, o_0005);
            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0002;
        } else {
            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
            o_0002 = o_0005;
        }
        O_0015 o_0015 = this.f2873O_0028;
        if (o_0015 == null) {
            Object obj2 = this.O_0040;
            ArrayList arrayList = this.f2872O_0026;
            O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = this.f2870O_0025;
            o_00102 = new p_0038.O_0010(this.f2867O_0021, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2, obj, obj2, this.f2869O_0020, o_00012, i, i2, o_0008, o_0010, arrayList, o_0002, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2.f2848O_0008, o_0001.f2829O_0001);
        } else {
            if (this.f2876O_0041) {
                throw new IllegalStateException("You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()");
            }
            O_0001 o_00013 = o_0015.f2874O_0030 ? o_0001 : o_0015.f2871O_0031;
            if (p_0038.O_0001.O_0026(o_0015.f719O_0001, 8)) {
                o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f2873O_0028.f721O_0003;
            } else {
                int i7 = O_0011.f2866O_0002[o_0008.ordinal()];
                if (i7 == 1) {
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0008.NORMAL;
                } else if (i7 == 2) {
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0008.HIGH;
                } else {
                    if (i7 != 3 && i7 != 4) {
                        throw new IllegalArgumentException("unknown priority: " + this.f721O_0003);
                    }
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = O_0008.IMMEDIATE;
                }
            }
            O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
            O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f2873O_0028;
            int i8 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f728O_0012;
            int i9 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f727O_0007;
            if (p_0032.O_0016.O_0007(i, i2)) {
                O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = this.f2873O_0028;
                if (p_0032.O_0016.O_0007(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f728O_0012, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.f727O_0007)) {
                    i5 = i9;
                    i6 = i8;
                } else {
                    i6 = o_00012.f728O_0012;
                    i5 = o_00012.f727O_0007;
                }
            } else {
                i5 = i9;
                i6 = i8;
            }
            p_0038.O_0007 o_0007 = new p_0038.O_0007(obj, o_0002);
            Object obj3 = this.O_0040;
            ArrayList arrayList2 = this.f2872O_0026;
            O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3 = this.f2870O_0025;
            p_0038.O_0010 o_00103 = new p_0038.O_0010(this.f2867O_0021, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3, obj, obj3, this.f2869O_0020, o_00012, i, i2, o_0008, o_0010, arrayList2, o_0007, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3.f2848O_0008, o_0001.f2829O_0001);
            this.f2876O_0041 = true;
            O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03 = this.f2873O_0028;
            p_0038.O_0003 o_0003O_0086 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03.O_0086(obj, o_0010, o_0007, o_00013, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002, i6, i5, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo03);
            this.f2876O_0041 = false;
            o_0007.f775O_0003 = o_00103;
            o_0007.f776O_0006 = o_0003O_0086;
            o_00102 = o_0007;
        }
        p_0038.O_0002 o_00022 = (p_0038.O_0002) (Object) o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
        if (o_00022 == null) {
            return o_00102;
        }
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo04 = this.O_0029;
        int i10 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo04.f728O_0012;
        int i11 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo04.f727O_0007;
        if (p_0032.O_0016.O_0007(i, i2)) {
            O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo05 = this.O_0029;
            if (p_0032.O_0016.O_0007(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo05.f728O_0012, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo05.f727O_0007)) {
                i3 = i11;
                i4 = i10;
            } else {
                i4 = o_00012.f728O_0012;
                i3 = o_00012.f727O_0007;
            }
        } else {
            i3 = i11;
            i4 = i10;
        }
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo06 = this.O_0029;
        p_0038.O_0003 o_0003O0000O0oOoo000OooOOOO00oOoooOO00oOooooo1 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo06.O_0086(obj, o_0010, o_00022, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo06.f2871O_0031, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo06.f721O_0003, i4, i3, o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo06);
        o_00022.f740O_0003 = o_00102;
        o_00022.f741O_0006 = o_0003O0000O0oOoo000OooOOOO00oOoooOO00oOooooo1;
        return o_00022;
    }

    @Override // p_0038.O_0001
    /* JADX INFO: renamed from: O_0057, reason: merged with bridge method [inline-methods] */
    public final O_0015 clone() {
        O_0015 o_0015 = (O_0015) super.clone();
        o_0015.f2871O_0031 = o_0015.f2871O_0031.clone();
        if (o_0015.f2872O_0026 != null) {
            o_0015.f2872O_0026 = new ArrayList(o_0015.f2872O_0026);
        }
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = o_0015.f2873O_0028;
        if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 != null) {
            o_0015.f2873O_0028 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.clone();
        }
        O_0015 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 = o_0015.O_0029;
        if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02 != null) {
            o_0015.O_0029 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo02.clone();
        }
        return o_0015;
    }

    public final void O_0070(p_0041.O_0010 o_0010, p_0038.O_0001 o_0001) {
        p_0032.O_0010.O_0002(o_0010);
        if (!this.f2875O_0038) {
            throw new IllegalArgumentException("You must call #load() before calling #into()");
        }
        p_0038.O_0003 o_0003O_0086 = O_0086(new Object(), o_0010, null, this.f2871O_0031, o_0001.f721O_0003, o_0001.f728O_0012, o_0001.f727O_0007, o_0001);
        p_0038.O_0003 o_0003O_0008 = o_0010.O_0008();
        if (o_0003O_0086.O_0003(o_0003O_0008) && (o_0001.f726O_0010 || !o_0003O_0008.O_0012())) {
            p_0032.O_0010.O_0003(o_0003O_0008, "Argument must not be null");
            if (o_0003O_0008.isRunning()) {
                return;
            }
            o_0003O_0008.O_0007();
            return;
        }
        this.f2868O_0019.O_0007(o_0010);
        o_0010.O_0001(o_0003O_0086);
        O_0022 o_0022 = this.f2868O_0019;
        synchronized (o_0022) {
            o_0022.f2885O_0009.f2950O_0001.add(o_0010);
            O_0021 o_0021 = o_0022.f2883O_0006;
            ((Set) o_0021.f2948O_0003).add(o_0003O_0086);
            if (o_0021.f2947O_0002) {
                o_0003O_0086.clear();
                if (Log.isLoggable("RequestTracker", 2)) {
                    Log.v("RequestTracker", "Paused, delaying request");
                }
                ((HashSet) o_0021.f2949O_0006).add(o_0003O_0086);
            } else {
                o_0003O_0086.O_0007();
            }
        }
    }

    public final void O_0084(ImageView imageView) {
        p_0038.O_0001 o_0001O_0028;
        p_0041.O_0010 o_0002;
        p_0032.O_0016.O_0001();
        p_0032.O_0010.O_0002(imageView);
        if (!p_0038.O_0001.O_0026(this.f719O_0001, 2048) && imageView.getScaleType() != null) {
            switch (O_0011.f2865O_0001[imageView.getScaleType().ordinal()]) {
                case 1:
                    o_0001O_0028 = clone().O_0028(p_0020.O_0015.f597O_0006, new p_0020.O_0010());
                    break;
                case 2:
                    o_0001O_0028 = clone().O_0028(p_0020.O_0015.f596O_0003, new p_0020.O_0007());
                    o_0001O_0028.f736O_0022 = true;
                    break;
                case 3:
                case 4:
                case 5:
                    o_0001O_0028 = clone().O_0028(p_0020.O_0015.f595O_0002, new O_0025());
                    o_0001O_0028.f736O_0022 = true;
                    break;
                case 6:
                    o_0001O_0028 = clone().O_0028(p_0020.O_0015.f596O_0003, new p_0020.O_0007());
                    o_0001O_0028.f736O_0022 = true;
                    break;
                default:
                    o_0001O_0028 = this;
                    break;
            }
        } else {
            o_0001O_0028 = this;
        }
        this.f2870O_0025.f2844O_0003.getClass();
        Class cls = this.f2869O_0020;
        if (Bitmap.class.equals(cls)) {
            o_0002 = new p_0041.O_0002(imageView, 0);
        } else {
            if (!Drawable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
            }
            o_0002 = new p_0041.O_0002(imageView, 1);
        }
        O_0070(o_0002, o_0001O_0028);
    }

    public final O_0015 O_0075(p_0056.O_0003 o_0003) {
        if (this.f735O_0017) {
            return clone().O_0075(o_0003);
        }
        this.f2872O_0026 = null;
        return O_0083(o_0003);
    }

    public final O_0015 O_0051(Object obj) {
        if (this.f735O_0017) {
            return clone().O_0051(obj);
        }
        this.O_0040 = obj;
        this.f2875O_0038 = true;
        O_0055();
        return this;
    }

    @Override // p_0038.O_0001
    public final boolean equals(Object obj) {
        if (!(obj instanceof O_0015)) {
            return false;
        }
        O_0015 o_0015 = (O_0015) obj;
        if (super.equals(o_0015)) {
            return Objects.equals(this.f2869O_0020, o_0015.f2869O_0020) && this.f2871O_0031.equals(o_0015.f2871O_0031) && Objects.equals(this.O_0040, o_0015.O_0040) && Objects.equals(this.f2872O_0026, o_0015.f2872O_0026) && Objects.equals(this.f2873O_0028, o_0015.f2873O_0028) && Objects.equals(this.O_0029, o_0015.O_0029) && this.f2874O_0030 == o_0015.f2874O_0030 && this.f2875O_0038 == o_0015.f2875O_0038;
        }
        return false;
    }

    @Override // p_0038.O_0001
    public final int hashCode() {
        return p_0032.O_0016.O_0008(this.f2875O_0038 ? 1 : 0, p_0032.O_0016.O_0008(this.f2874O_0030 ? 1 : 0, p_0032.O_0016.O_0010(p_0032.O_0016.O_0010(p_0032.O_0016.O_0010(p_0032.O_0016.O_0010(p_0032.O_0016.O_0010(p_0032.O_0016.O_0010(p_0032.O_0016.O_0010(super.hashCode(), this.f2869O_0020), this.f2871O_0031), this.O_0040), this.f2872O_0026), this.f2873O_0028), this.O_0029), null)));
    }
}
