package p_0087;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0025 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public boolean f1948O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public int f1949O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public String f1950O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public boolean f1951O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public ServerSocket f1952O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0020 f1953O_0009;

    public static void O_0001(O_0025 o_0025, String str, Object[] objArr) {
        if (o_0025.f1948O_0001) {
            System.err.printf("[ShutdownMonitor] " + str + "%n", objArr);
        }
    }

    public static void O_0002(O_0025 o_0025, Socket socket) {
        o_0025.getClass();
        if (socket == null) {
            return;
        }
        try {
            socket.close();
        } catch (IOException unused) {
        }
    }

    public final String toString() {
        return String.format("%s[port=%d]", O_0025.class.getName(), Integer.valueOf(this.f1949O_0002));
    }
}
