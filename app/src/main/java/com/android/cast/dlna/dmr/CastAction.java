package com.android.cast.dlna.dmr;

import p_0012.O_0001;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class CastAction implements Parcelable {
    public static final O_0001 CREATOR = new O_0001();

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public String f2801O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public String f2802O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public String f2803O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public String f2804O_0006;

    public CastAction(String str, String str2, String str3, String str4, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        str4 = (i & 8) != 0 ? null : str4;
        this.f2801O_0001 = str;
        this.f2802O_0002 = str2;
        this.f2803O_0003 = str3;
        this.f2804O_0006 = str4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        O_0007.O_0005(parcel, "parcel");
        parcel.writeString(this.f2801O_0001);
        parcel.writeString(this.f2802O_0002);
        parcel.writeString(this.f2803O_0003);
        parcel.writeString(this.f2804O_0006);
    }
}
