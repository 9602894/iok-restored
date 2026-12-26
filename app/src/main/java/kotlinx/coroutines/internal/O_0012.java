package kotlinx.coroutines.internal;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0012 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final p_0147.O_0003 f4152O_0001;

    static {
        String property;
        int i = O_0015.f4155O_0001;
        Object next = null;
        try {
            property = System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            Boolean.parseBoolean(property);
        }
        try {
            Iterator it = Arrays.asList(new p_0147.O_0001()).iterator();
            kotlin.jvm.internal.O_0007.O_0005(it, "<this>");
            Iterator it2 = kotlin.sequences.O_0007.O_0061(new kotlin.sequences.O_0001(new kotlin.sequences.O_0012(it, 1))).iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    int iO_0001 = ((p_0147.O_0001) next).O_0001();
                    do {
                        Object next2 = it2.next();
                        int iO_00012 = ((p_0147.O_0001) next2).O_0001();
                        if (iO_0001 < iO_00012) {
                            next = next2;
                            iO_0001 = iO_00012;
                        }
                    } while (it2.hasNext());
                }
            }
            p_0147.O_0001 o_0001 = (p_0147.O_0001) next;
            if (o_0001 == null) {
                throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
            }
            try {
                o_0001.getClass();
                Looper mainLooper = Looper.getMainLooper();
                if (mainLooper == null) {
                    throw new IllegalStateException("The main looper is not available");
                }
                f4152O_0001 = new p_0147.O_0003(p_0147.O_0006.O_0001(mainLooper));
            } catch (Throwable th) {
                o_0001.getClass();
                throw th;
            }
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
