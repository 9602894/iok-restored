package androidx.emoji2.text.flatbuffer;

import android.app.NotificationChannel;
import android.media.AudioFocusRequest;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class O_0001 {
    public static /* synthetic */ NotificationChannel O_0005(int i, String str, String str2) {
        return new NotificationChannel(str, str2, i);
    }

    public static /* synthetic */ AudioFocusRequest.Builder O_0010(int i) {
        return new AudioFocusRequest.Builder(i);
    }


    public static /* synthetic */ void O_0022() {
    }
}
