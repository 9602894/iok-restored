package p_0007;

import p_0015.O_0025;
import p_0015.O_0029;
import p_0015.O_0030;
import p_0015.O_0035;
import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.ReferenceQueue;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.UnsignedIntegerTwoBytes;
import org.fourthline.cling.support.model.Res;
import org.fourthline.cling.support.model.item.VideoItem;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 implements O_0002 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f77O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f78O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Object f79O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Object f80O_0006;

    public O_0005(Context context) {
        this.f77O_0001 = new UnsignedIntegerTwoBytes(0L);
        Object systemService = context.getSystemService("audio");
        kotlin.jvm.internal.O_0007.O_0003(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.f78O_0002 = audioManager;
        this.f79O_0003 = new UnsignedIntegerTwoBytes((((long) audioManager.getStreamVolume(3)) * 100) / ((long) audioManager.getStreamMaxVolume(3)));
        this.f80O_0006 = new p_0008.O_0002("AudioRenderController", 0);
    }

    @Override // p_0007.O_0002
    public void O_0001(String uri, String title, O_0015 o_0015) {
        Object obj = this.f78O_0002;
        kotlin.jvm.internal.O_0007.O_0005(uri, "uri");
        kotlin.jvm.internal.O_0007.O_0005(title, "title");
        p_0008.O_0002 o_0002 = (p_0008.O_0002) this.f80O_0006;
        p_0008.O_0002.O_0002(o_0002, "SetAVTransportURI: " + title + ", " + uri);
        Service service = (Service) obj;
        boolean z = (service != null ? service.getAction("SetAVTransportURI") : null) == null;
        if (z) {
            p_0008.O_0002.O_0003(o_0002, "[Unsupported]".concat("SetAVTransportURI"));
        }
        if (z) {
            if (o_0015 != null) {
                p_0005.O_0001 o_0001 = new p_0005.O_0001(o_0015, "Service not support this action.", 2);
                if (kotlin.jvm.internal.O_0007.O_0001(Looper.myLooper(), Looper.getMainLooper())) {
                    o_0001.run();
                    return;
                } else {
                    ((Handler) this.f79O_0003).post(o_0001);
                    return;
                }
            }
            return;
        }
        VideoItem videoItem = new VideoItem(title, "-1", title, (String) null, new Res[0]);
        StringBuilder sb = new StringBuilder();
        sb.append("<item id=\"" + title + "\" parentID=\"-1\" restricted=\"1\">");
        sb.append("<dc:title>" + title + "</dc:title>");
        sb.append("<upnp:class>" + videoItem.getClazz().getValue() + "</upnp:class>");
        sb.append("<res protocolInfo=\"http-get:*:video/mp4:*;DLNA.ORG_OP=01;\">" + uri + "</res>");
        sb.append("</item>");
        String string = sb.toString();
        kotlin.jvm.internal.O_0007.O_0006(string, "toString(...)");
        String str = String.format("<?xml version=\"1.0\"?><DIDL-Lite xmlns=\"urn:schemas-upnp-org:metadata-1-0/DIDL-Lite/\" xmlns:dc=\"http://purl.org/dc/elements/1.1/\" xmlns:upnp=\"urn:schemas-upnp-org:metadata-1-0/upnp/\">%s</DIDL-Lite>", Arrays.copyOf(new Object[]{string}, 1));
        p_0008.O_0002.O_0002(o_0002, "SetAVTransportURI: ".concat(str));
        ((ControlPoint) this.f77O_0001).execute(new O_0001(new O_0006(uri, str, this, o_0015, (Service) obj), true));
    }

    public synchronized void O_0002(O_0029 o_0029, O_0030 o_0030) {
        p_0015.O_0003 o_0003 = (p_0015.O_0003) ((HashMap) this.f78O_0002).put(o_0029, new p_0015.O_0003(o_0029, o_0030, (ReferenceQueue) this.f79O_0003));
        if (o_0003 != null) {
            o_0003.f219O_0003 = null;
            o_0003.clear();
        }
    }

    public void O_0003(p_0015.O_0003 o_0003) {
        O_0035 o_0035;
        synchronized (this) {
            ((HashMap) this.f78O_0002).remove(o_0003.f217O_0001);
            if (o_0003.f218O_0002 && (o_0035 = o_0003.f219O_0003) != null) {
                ((O_0025) this.f80O_0006).O_0009(o_0003.f217O_0001, new O_0030(o_0035, true, false, o_0003.f217O_0001, (O_0025) this.f80O_0006));
            }
        }
    }

    public void O_0006(long j) {
        long jAddAndGet = ((AtomicLong) this.f78O_0002).addAndGet(j);
        long jIncrementAndGet = ((AtomicLong) this.f79O_0003).incrementAndGet();
        if (jIncrementAndGet > 1) {
            long j2 = (10 * j) - ((jAddAndGet * 10) / jIncrementAndGet);
            ((AtomicLong) this.f80O_0006).addAndGet(j2 * j2);
        }
        AtomicLong atomicLong = (AtomicLong) this.f77O_0001;
        for (long j3 = atomicLong.get(); j > j3 && !atomicLong.compareAndSet(j3, j); j3 = atomicLong.get()) {
        }
    }

    public void O_0005(String channelName, UnsignedIntegerTwoBytes desiredVolume) {
        kotlin.jvm.internal.O_0007.O_0005(channelName, "channelName");
        kotlin.jvm.internal.O_0007.O_0005(desiredVolume, "desiredVolume");
        p_0008.O_0002.O_0002((p_0008.O_0002) this.f80O_0006, "setVolume: " + desiredVolume.getValue());
        this.f79O_0003 = desiredVolume;
        int iLongValue = (int) desiredVolume.getValue().longValue();
        AudioManager audioManager = (AudioManager) this.f78O_0002;
        audioManager.setStreamVolume(3, (audioManager.getStreamMaxVolume(3) * iLongValue) / 100, 5);
    }

    public O_0005(int i) {
        switch (i) {
            case 2:
                this.f77O_0001 = new AtomicLong();
                this.f78O_0002 = new AtomicLong();
                this.f79O_0003 = new AtomicLong();
                this.f80O_0006 = new AtomicLong();
                break;
            default:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new p_0015.O_0002());
                this.f78O_0002 = new HashMap();
                this.f79O_0003 = new ReferenceQueue();
                this.f77O_0001 = executorServiceNewSingleThreadExecutor;
                executorServiceNewSingleThreadExecutor.execute(new p_0015.O_0001(this, 1));
                break;
        }
    }

    public O_0005(ControlPoint controlPoint, Service service) {
        this.f77O_0001 = controlPoint;
        this.f78O_0002 = service;
        this.f79O_0003 = new Handler(Looper.getMainLooper());
        this.f80O_0006 = new p_0008.O_0002("AvTransportService", 0);
    }
}
