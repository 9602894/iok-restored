package p_0023;

import java.util.Date;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class O_0029 extends WebSocketListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f1536O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public String f1537O_0002 = "";

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final JSONArray f1538O_0003 = new JSONArray();

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final String f1539O_0006;

    public O_0029(String str) {
        this.f1539O_0006 = str;
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosed(WebSocket webSocket, int i, String str) {
        super.onClosed(webSocket, i, str);
        this.f1536O_0001 = 2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1537O_0002);
        sb.append(String.format("[%tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS:%1$tL] [%s] [%s]: %s\n", new Date(), this.f1539O_0006, "onClosed", "关闭完成:" + i + "|" + str));
        this.f1537O_0002 = sb.toString();
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosing(WebSocket webSocket, int i, String str) {
        super.onClosing(webSocket, i, str);
        this.f1536O_0001 = 2;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1537O_0002);
        sb.append(String.format("[%tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS:%1$tL] [%s] [%s]: %s\n", new Date(), this.f1539O_0006, "onClosing", "关闭中" + i + "|" + str));
        this.f1537O_0002 = sb.toString();
    }

    @Override // okhttp3.WebSocketListener
    public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
        super.onFailure(webSocket, th, response);
        this.f1536O_0001 = -1;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1537O_0002);
        sb.append(String.format("[%tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS:%1$tL] [%s] [%s]: %s\n", new Date(), this.f1539O_0006, "onClosed", "遇到错误:" + th));
        this.f1537O_0002 = sb.toString();
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, String str) {
        super.onMessage(webSocket, str);
        this.f1537O_0002 += String.format("[%tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS:%1$tL] [%s] [%s]: %s\n", new Date(), this.f1539O_0006, "onMessage", "收到消息");
        this.f1538O_0003.put(str);
    }

    @Override // okhttp3.WebSocketListener
    public final void onOpen(WebSocket webSocket, Response response) {
        super.onOpen(webSocket, response);
        this.f1536O_0001 = 1;
        this.f1537O_0002 += String.format("[%tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS:%1$tL] [%s] [%s]: %s\n", new Date(), this.f1539O_0006, "onOpen", "打开成功");
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, ByteString byteString) {
        super.onMessage(webSocket, byteString);
        this.f1537O_0002 += String.format("[%tY-%1$tm-%1$td %1$tH:%1$tM:%1$tS:%1$tL] [%s] [%s]: %s\n", new Date(), this.f1539O_0006, "onMessage", "收到消息");
        this.f1538O_0003.put(byteString.hex());
    }
}
