package androidx.core.location;

import android.location.Location;
import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0002 {
    public static void O_0002(LocationListenerCompat locationListenerCompat, List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            locationListenerCompat.onLocationChanged((Location) list.get(i));
        }
    }

    public static void O_0001(LocationListenerCompat locationListenerCompat, int i) {
    }

    public static void O_0003(LocationListenerCompat locationListenerCompat, String str) {
    }

    public static void O_0006(LocationListenerCompat locationListenerCompat, String str) {
    }

    public static void O_0005(LocationListenerCompat locationListenerCompat, String str, int i, Bundle bundle) {
    }
}
