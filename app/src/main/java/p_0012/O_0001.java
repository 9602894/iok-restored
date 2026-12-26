package p_0012;

import android.os.Parcel;
import android.os.Parcelable;
import com.android.cast.dlna.dmr.CastAction;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        O_0007.O_0005(parcel, "parcel");
        return new CastAction(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), 16);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new CastAction[i];
    }
}
