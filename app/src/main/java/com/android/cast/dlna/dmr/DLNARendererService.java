package com.android.cast.dlna.dmr;

import p_0008.O_0002;
import p_0007.O_0005;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import com.android.cast.dlna.dmr.service.O_0003;
import com.android.cast.dlna.dmr.service.O_0006;
import java.util.UUID;
import kotlin.collections.O_0013;
import kotlin.jvm.internal.O_0007;
import kotlin.text.O_0001;
import kotlin.text.O_0014;
import org.fourthline.cling.UpnpServiceConfiguration;
import org.fourthline.cling.android.AndroidUpnpServiceImpl;
import org.fourthline.cling.binding.annotations.AnnotationLocalServiceBinder;
import org.fourthline.cling.model.meta.DeviceDetails;
import org.fourthline.cling.model.meta.DeviceIdentity;
import org.fourthline.cling.model.meta.Icon;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.LocalService;
import org.fourthline.cling.model.meta.ManufacturerDetails;
import org.fourthline.cling.model.meta.ModelDetails;
import org.fourthline.cling.model.types.UDADeviceType;
import org.fourthline.cling.model.types.UDN;
import org.fourthline.cling.support.avtransport.lastchange.AVTransportLastChangeParser;
import org.fourthline.cling.support.renderingcontrol.lastchange.RenderingControlLastChangeParser;

/* JADX INFO: loaded from: classes.dex */
public class DLNARendererService extends AndroidUpnpServiceImpl {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0002 f2805O_0001 = new O_0002("RendererService", 0);

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final p_0012.O_0002 f2806O_0002 = new p_0012.O_0002(this);

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public com.android.cast.dlna.dmr.service.O_0002 f2807O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0005 f2808O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public LocalDevice f2809O_0005;

    public final LocalDevice O_0001(String baseUrl) {
        String string;
        UDN udn;
        int i = 0;
        int i2 = 1;
        O_0007.O_0005(baseUrl, "baseUrl");
        try {
            string = getApplicationContext().getPackageManager().getApplicationLabel(getApplicationContext().getApplicationInfo()).toString();
        } catch (Exception unused) {
            string = "";
        }
        try {
            byte[] bytes = ("DLNA_MediaPlayer-" + baseUrl + "-" + Build.MODEL + "-" + Build.MANUFACTURER).getBytes(O_0001.f4045O_0001);
            O_0007.O_0006(bytes, "this as java.lang.String).getBytes(charset)");
            udn = new UDN(UUID.nameUUIDFromBytes(bytes));
        } catch (Exception unused2) {
            udn = new UDN(UUID.randomUUID());
        }
        String identifierString = udn.getIdentifierString();
        O_0007.O_0006(identifierString, "getIdentifierString(...)");
        O_0002.O_0002(this.f2805O_0001, "create local device: [MediaRenderer][" + O_0013.O_0061(O_0014.O_0026(identifierString, new String[]{"-"})) + "](" + baseUrl + ")");
        DeviceIdentity deviceIdentity = new DeviceIdentity(udn);
        UDADeviceType uDADeviceType = new UDADeviceType("MediaRenderer", 1);
        String str = Build.MODEL;
        AnnotationLocalServiceBinder annotationLocalServiceBinder = new AnnotationLocalServiceBinder();
        LocalService localService = annotationLocalServiceBinder.read(O_0003.class);
        O_0007.O_0003(localService, "null cannot be cast to non-null type org.fourthline.cling.model.meta.LocalService<com.android.cast.dlna.dmr.service.AVTransportServiceImpl>");
        localService.setManager(new p_0012.O_0003(localService, this, new AVTransportLastChangeParser(), i));
        LocalService localService2 = annotationLocalServiceBinder.read(O_0006.class);
        O_0007.O_0003(localService2, "null cannot be cast to non-null type org.fourthline.cling.model.meta.LocalService<com.android.cast.dlna.dmr.service.AudioRenderServiceImpl>");
        localService2.setManager(new p_0012.O_0003(localService2, this, new RenderingControlLastChangeParser(), i2));
        try { return new LocalDevice(deviceIdentity, uDADeviceType, new DeviceDetails(string + " DMR (" + str + ")", new ManufacturerDetails(Build.MANUFACTURER), new ModelDetails(str, "MPI MediaPlayer", "v1", baseUrl)), new Icon[0], new LocalService[]{localService, localService2}); } catch (org.fourthline.cling.model.ValidationException __ve) { throw new RuntimeException(__ve); }
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl
    public final UpnpServiceConfiguration createConfiguration() {
        return new p_0010.O_0003(1);
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl, android.app.Service
    public final IBinder onBind(Intent intent) {
        O_0007.O_0005(intent, "intent");
        return this.f2806O_0002;
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl, android.app.Service
    public final void onCreate() {
        O_0002.O_0002(this.f2805O_0001, "DLNARendererService create.");
        super.onCreate();
        Context applicationContext = getApplicationContext();
        O_0007.O_0006(applicationContext, "getApplicationContext(...)");
        this.f2807O_0003 = new com.android.cast.dlna.dmr.service.O_0002(applicationContext);
        Context applicationContext2 = getApplicationContext();
        O_0007.O_0006(applicationContext2, "getApplicationContext(...)");
        this.f2808O_0006 = new O_0005(applicationContext2);
        try {
            Context applicationContext3 = getApplicationContext();
            O_0007.O_0006(applicationContext3, "getApplicationContext(...)");
            this.f2809O_0005 = O_0001(p_0008.O_0006.O_0001(applicationContext3));
            this.upnpService.getRegistry().addDevice(this.f2809O_0005);
        } catch (Exception e) {
            e.printStackTrace();
            stopSelf();
        }
    }

    @Override // org.fourthline.cling.android.AndroidUpnpServiceImpl, android.app.Service
    public final void onDestroy() {
        O_0002.O_0003(this.f2805O_0001, "DLNARendererService destroy.");
        LocalDevice localDevice = this.f2809O_0005;
        if (localDevice != null) {
            this.upnpService.getRegistry().removeDevice(localDevice);
        }
        com.android.cast.dlna.dmr.service.O_0002 o_0002 = this.f2807O_0003;
        if (o_0002 == null) {
            O_0007.O_0010("avTransportControl");
            throw null;
        }
        o_0002.O_0003(null);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        return 1;
    }
}
