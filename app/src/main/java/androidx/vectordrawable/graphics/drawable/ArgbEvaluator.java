package androidx.vectordrawable.graphics.drawable;

import p_0008.O_0001;
import android.animation.TypeEvaluator;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class ArgbEvaluator implements TypeEvaluator {
    private static final ArgbEvaluator sInstance = new ArgbEvaluator();

    public static ArgbEvaluator getInstance() {
        return sInstance;
    }

    @Override // android.animation.TypeEvaluator
    public Object evaluate(float f, Object obj, Object obj2) {
        int iIntValue = ((Integer) obj).intValue();
        float f2 = ((iIntValue >> 24) & 255) / 255.0f;
        int iIntValue2 = ((Integer) obj2).intValue();
        float f3 = ((iIntValue2 >> 24) & 255) / 255.0f;
        float fPow = (float) Math.pow(((iIntValue >> 16) & 255) / 255.0f, 2.2d);
        float fPow2 = (float) Math.pow(((iIntValue >> 8) & 255) / 255.0f, 2.2d);
        float fPow3 = (float) Math.pow((iIntValue & 255) / 255.0f, 2.2d);
        float fPow4 = (float) Math.pow(((iIntValue2 >> 16) & 255) / 255.0f, 2.2d);
        float fPow5 = (float) Math.pow(((iIntValue2 >> 8) & 255) / 255.0f, 2.2d);
        float fPow6 = (float) Math.pow((iIntValue2 & 255) / 255.0f, 2.2d);
        float fO_0001 = O_0001.O_0001(f3, f2, f, f2);
        float fO_00012 = O_0001.O_0001(fPow4, fPow, f, fPow);
        float fO_00013 = O_0001.O_0001(fPow5, fPow2, f, fPow2);
        float fO_00014 = O_0001.O_0001(fPow6, fPow3, f, fPow3);
        float fPow7 = ((float) Math.pow(fO_00012, 0.45454545454545453d)) * 255.0f;
        float fPow8 = ((float) Math.pow(fO_00013, 0.45454545454545453d)) * 255.0f;
        return Integer.valueOf(Math.round(((float) Math.pow(fO_00014, 0.45454545454545453d)) * 255.0f) | (Math.round(fPow7) << 16) | (Math.round(fO_0001 * 255.0f) << 24) | (Math.round(fPow8) << 8));
    }
}
