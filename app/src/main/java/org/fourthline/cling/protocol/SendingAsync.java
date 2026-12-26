package org.fourthline.cling.protocol;

import com.bumptech.glide.O_0003;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.fourthline.cling.UpnpService;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SendingAsync implements Runnable {
    private static final Logger log = Logger.getLogger(UpnpService.class.getName());
    private final UpnpService upnpService;

    public SendingAsync(UpnpService upnpService) {
        this.upnpService = upnpService;
    }

    public abstract void execute();

    public UpnpService getUpnpService() {
        return this.upnpService;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            execute();
        } catch (Exception e) {
            Throwable thO_0018 = O_0003.O_0018(e);
            if (!(thO_0018 instanceof InterruptedException)) {
                throw new RuntimeException("Fatal error while executing protocol '" + getClass().getSimpleName() + "': " + e, e);
            }
            log.log(Level.INFO, "Interrupted protocol '" + getClass().getSimpleName() + "': " + e, thO_0018);
        }
    }

    public String toString() {
        return "(" + getClass().getSimpleName() + ")";
    }
}
