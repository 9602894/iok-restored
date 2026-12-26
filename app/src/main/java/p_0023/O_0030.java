package p_0023;

import com.quickjs.JSArray;
import com.quickjs.JSFunction;
import com.quickjs.JSObject;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;

/* JADX INFO: loaded from: classes.dex */
public final class O_0030 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static O_0030 f1540O_0006;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public ConcurrentHashMap f1541O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public OkHttpClient f1542O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public p_0007.O_0009 f1543O_0003;

    public static O_0030 O_0002() {
        if (f1540O_0006 == null) {
            O_0030 o_0030 = new O_0030();
            o_0030.f1541O_0001 = new ConcurrentHashMap();
            o_0030.f1542O_0002 = new OkHttpClient.Builder().build();
            o_0030.f1543O_0003 = new p_0007.O_0009(12);
            f1540O_0006 = o_0030;
        }
        return f1540O_0006;
    }

    public final void O_0001(JSObject jSObject, WebSocket webSocket, final O_0029 o_0029) {
        int i = 0;
        jSObject.O_0005("send", new JSFunction(jSObject.getContext(), new O_0019(webSocket, 0)));
        jSObject.O_0005(p_0074.O_0001.HEAD_VALUE_CONNECTION_CLOSE, new JSFunction(jSObject.getContext(), new O_0020(this, webSocket, i)));
        jSObject.O_0005("task", new JSFunction(jSObject.getContext(), new O_0025(this, i, o_0029, webSocket)));
        jSObject.O_0005("removetask", new JSFunction(jSObject.getContext(), new O_0020(this, o_0029, 1)));
        final int i2 = 0;
        jSObject.O_0005("message", new JSFunction(jSObject.getContext(), new com.quickjs.O_0019() { // from class: O_0023.O_0031
            @Override // com.quickjs.O_0019
            public final Object O_0001(JSObject jSObject2, JSArray jSArray) {
                switch (i2) {
                    case 0:
                        return new JSArray(jSObject2.getContext(), o_0029.f1538O_0003);
                    case 1:
                        return Integer.valueOf(o_0029.f1536O_0001);
                    default:
                        return o_0029.f1537O_0002;
                }
            }
        }));
        final int i3 = 1;
        jSObject.O_0005("status", new JSFunction(jSObject.getContext(), new com.quickjs.O_0019() { // from class: O_0023.O_0031
            @Override // com.quickjs.O_0019
            public final Object O_0001(JSObject jSObject2, JSArray jSArray) {
                switch (i3) {
                    case 0:
                        return new JSArray(jSObject2.getContext(), o_0029.f1538O_0003);
                    case 1:
                        return Integer.valueOf(o_0029.f1536O_0001);
                    default:
                        return o_0029.f1537O_0002;
                }
            }
        }));
        final int i4 = 2;
        jSObject.O_0005("log", new JSFunction(jSObject.getContext(), new com.quickjs.O_0019() { // from class: O_0023.O_0031
            @Override // com.quickjs.O_0019
            public final Object O_0001(JSObject jSObject2, JSArray jSArray) {
                switch (i4) {
                    case 0:
                        return new JSArray(jSObject2.getContext(), o_0029.f1538O_0003);
                    case 1:
                        return Integer.valueOf(o_0029.f1536O_0001);
                    default:
                        return o_0029.f1537O_0002;
                }
            }
        }));
    }
}
