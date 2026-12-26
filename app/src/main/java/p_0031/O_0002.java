package p_0031;

import p_0007.O_0009;
import p_0013.O_0006;
import p_0015.O_0055;
import p_0015.O_0035;
import p_0016.O_0008;
import p_0026.O_0005;
import p_0026.O_0007;
import p_0032.O_0010;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.O_0022;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements O_0035, O_0055 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Drawable f650O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f651O_0002;

    public O_0002(Drawable drawable, int i) {
        this.f651O_0002 = i;
        O_0010.O_0003(drawable, "Argument must not be null");
        this.f650O_0001 = drawable;
    }

    @Override // p_0015.O_0035
    public final Class O_0001() {
        switch (this.f651O_0002) {
            case 0:
                return this.f650O_0001.getClass();
            default:
                return p_0026.O_0003.class;
        }
    }

    @Override // p_0015.O_0035
    public final Object get() {
        Drawable drawable = this.f650O_0001;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    @Override // p_0015.O_0035
    public final int getSize() {
        switch (this.f651O_0002) {
            case 0:
                Drawable drawable = this.f650O_0001;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                O_0007 o_0007 = ((p_0026.O_0003) this.f650O_0001).f662O_0001.f661O_0001;
                O_0006 o_0006 = o_0007.f680O_0001;
                return (o_0006.f174O_0012.length * 4) + o_0006.f168O_0006.limit() + o_0006.f173O_0007.length + o_0007.f693O_0011;
        }
    }

    @Override // p_0015.O_0055
    public void initialize() {
        switch (this.f651O_0002) {
            case 1:
                ((p_0026.O_0003) this.f650O_0001).f662O_0001.f661O_0001.f691O_0013.prepareToDraw();
                break;
            default:
                Drawable drawable = this.f650O_0001;
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof p_0026.O_0003) {
                    ((p_0026.O_0003) drawable).f662O_0001.f661O_0001.f691O_0013.prepareToDraw();
                }
                break;
        }
    }

    @Override // p_0015.O_0035
    public final void recycle() {
        O_0008 o_0008;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
        O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002;
        switch (this.f651O_0002) {
            case 0:
                break;
            default:
                p_0026.O_0003 o_0003 = (p_0026.O_0003) this.f650O_0001;
                o_0003.stop();
                o_0003.f665O_0006 = true;
                O_0007 o_0007 = o_0003.f662O_0001.f661O_0001;
                o_0007.f682O_0003.clear();
                Bitmap bitmap = o_0007.f691O_0013;
                if (bitmap != null) {
                    o_0007.f684O_0005.O_0006(bitmap);
                    o_0007.f691O_0013 = null;
                }
                o_0007.f685O_0009 = false;
                O_0005 o_0005 = o_0007.f688O_0007;
                O_0022 o_0022 = o_0007.f683O_0006;
                if (o_0005 != null) {
                    o_0022.O_0007(o_0005);
                    o_0007.f688O_0007 = null;
                }
                O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o_0007.f690O_0014;
                if (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 != null) {
                    o_0022.O_0007(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1);
                    o_0007.f690O_0014 = null;
                }
                O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = o_0007.f692O_0004;
                if (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 != null) {
                    o_0022.O_0007(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2);
                    o_0007.f692O_0004 = null;
                }
                O_0006 o_0006 = o_0007.f680O_0001;
                o_0006.f176O_0013 = null;
                byte[] bArr = o_0006.f173O_0007;
                O_0009 o_0009 = o_0006.f167O_0003;
                if (bArr != null && (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002 = (O_0008) o_0009.f83O_0003) != null) {
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo002.O_0010(bArr);
                }
                int[] iArr = o_0006.f174O_0012;
                if (iArr != null && (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = (O_0008) o_0009.f83O_0003) != null) {
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.O_0010(iArr);
                }
                Bitmap bitmap2 = o_0006.f177O_0004;
                if (bitmap2 != null) {
                    ((p_0016.O_0002) o_0009.f82O_0002).O_0006(bitmap2);
                }
                o_0006.f177O_0004 = null;
                o_0006.f168O_0006 = null;
                o_0006.f183O_0018 = null;
                byte[] bArr2 = o_0006.f169O_0005;
                if (bArr2 != null && (o_0008 = (O_0008) o_0009.f83O_0003) != null) {
                    o_0008.O_0010(bArr2);
                }
                o_0007.f689O_0012 = true;
                break;
        }
    }

    private final void O_0002() {
    }
}
