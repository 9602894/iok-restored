package p_0028;

import p_0004.O_0013;
import p_0015.O_0035;
import p_0020.O_0030;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Bitmap.CompressFormat f701O_0001 = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f702O_0002 = 100;

    @Override // p_0028.O_0002
    public final O_0035 O_0007(O_0035 o_0035, O_0013 o_0013) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) o_0035.get()).compress(this.f701O_0001, this.f702O_0002, byteArrayOutputStream);
        o_0035.recycle();
        return new O_0030(byteArrayOutputStream.toByteArray());
    }
}
