package p_0020;

import android.os.Build;
import android.util.Log;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.tencent.smtt.sdk.TbsListener;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final class O_0031 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final boolean f620O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final boolean f621O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final File f622O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public static volatile O_0031 f623O_0010;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f625O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public boolean f626O_0003 = true;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final AtomicBoolean f627O_0006 = new AtomicBoolean(false);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final int f624O_0001 = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;

    static {
        int i = Build.VERSION.SDK_INT;
        f620O_0005 = i < 29;
        f621O_0009 = i >= 28;
        f622O_0008 = new File("/proc/self/fd");
    }

    public static O_0031 O_0001() {
        if (f623O_0010 == null) {
            synchronized (O_0031.class) {
                try {
                    if (f623O_0010 == null) {
                        f623O_0010 = new O_0031();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f623O_0010;
    }

    public final int O_0002() {
        if (Build.VERSION.SDK_INT == 28) {
            Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
            while (it.hasNext()) {
                if (Build.MODEL.startsWith((String) it.next())) {
                    return TbsListener.ErrorCode.INFO_CODE_MINIQB;
                }
            }
        }
        return this.f624O_0001;
    }

    public final boolean O_0003(int i, int i2, boolean z, boolean z2) {
        boolean z3;
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!f621O_0009) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (f620O_0005 && !this.f627O_0006.get()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z2) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        if (i < 0 || i2 < 0) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
            return false;
        }
        synchronized (this) {
            try {
                int i3 = this.f625O_0002 + 1;
                this.f625O_0002 = i3;
                if (i3 >= 50) {
                    this.f625O_0002 = 0;
                    int length = f622O_0008.list().length;
                    long jO_0002 = O_0002();
                    boolean z4 = ((long) length) < jO_0002;
                    this.f626O_0003 = z4;
                    if (!z4 && Log.isLoggable("Downsampler", 5)) {
                        Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jO_0002);
                    }
                }
                z3 = this.f626O_0003;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z3) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }
}
