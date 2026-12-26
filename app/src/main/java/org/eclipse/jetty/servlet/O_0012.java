package org.eclipse.jetty.servlet;

import p_0065.O_0015;
import p_0024.O_0018;
import p_0087.O_0017;
import p_0087.O_0021;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Properties;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import org.eclipse.jetty.http.O_0025;
import org.eclipse.jetty.http.O_0031;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 extends p_0095.O_0008 {

    /* JADX INFO: renamed from: O_0025, reason: collision with root package name */
    public static final p_0034.O_0006 f4422O_0025;

    /* JADX INFO: renamed from: O_0031, reason: collision with root package name */
    public static final p_0034.O_0006 f4423O_0031;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public O_0010 f4424O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public O_0008 f4425O_0012;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public O_0003[] f4427O_0013;

    /* JADX INFO: renamed from: O_0015, reason: collision with root package name */
    public O_0011[] f4430O_0015;

    /* JADX INFO: renamed from: O_0017, reason: collision with root package name */
    public ArrayList f4432O_0017;

    /* JADX INFO: renamed from: O_0022, reason: collision with root package name */
    public org.eclipse.jetty.util.O_0013 f4433O_0022;

    /* JADX INFO: renamed from: O_0021, reason: collision with root package name */
    public O_0031 f4435O_0021;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public O_0001[] f4426O_0014 = new O_0001[0];

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public final boolean f4428O_0004 = true;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public O_0004[] f4429O_0011 = new O_0004[0];

    /* JADX INFO: renamed from: O_0016, reason: collision with root package name */
    public final HashMap f4431O_0016 = new HashMap();

    /* JADX INFO: renamed from: O_0018, reason: collision with root package name */
    public final HashMap f4434O_0018 = new HashMap();

    /* JADX INFO: renamed from: O_0019, reason: collision with root package name */
    public final ConcurrentMap[] f4436O_0019 = new ConcurrentMap[31];

    /* JADX INFO: renamed from: O_0020, reason: collision with root package name */
    public final Queue[] f4437O_0020 = new Queue[31];

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        p_0034.O_0006 o_0006O_0001 = p_0034.O_0003.O_0001(O_0012.class.getName());
        f4422O_0025 = o_0006O_0001;
        f4423O_0031 = ((p_0034.O_0001) o_0006O_0001).O_0001("unhandled");
    }

    public static void O_0020(p_0104.O_0002 o_0002) {
        p_0034.O_0005 o_0005 = (p_0034.O_0005) f4422O_0025;
        if (o_0005.O_0004()) {
            o_0005.O_0006("Not Found " + ((O_0017) o_0002).O_0008(), new Object[0]);
        }
    }

    @Override // p_0095.O_0009, p_0087.O_0004
    public final void O_0001(O_0021 o_0021) {
        O_0021 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = this.f1962O_0003;
        if (o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 != null && o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 != o_0021) {
            o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1.f1941O_0009.O_0009(this, this.f4426O_0014, null, "filter", true);
            this.f1962O_0003.f1941O_0009.O_0009(this, this.f4427O_0013, null, "filterMapping", true);
            this.f1962O_0003.f1941O_0009.O_0009(this, this.f4429O_0011, null, "servlet", true);
            this.f1962O_0003.f1941O_0009.O_0009(this, this.f4430O_0015, null, "servletMapping", true);
        }
        super.O_0001(o_0021);
        if (o_0021 == null || o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 == o_0021) {
            return;
        }
        o_0021.f1941O_0009.O_0009(this, null, this.f4426O_0014, "filter", true);
        o_0021.f1941O_0009.O_0009(this, null, this.f4427O_0013, "filterMapping", true);
        o_0021.f1941O_0009.O_0009(this, null, this.f4429O_0011, "servlet", true);
        o_0021.f1941O_0009.O_0009(this, null, this.f4430O_0015, "servletMapping", true);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01ab A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01cb A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x01cf A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x01d8 A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01de A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01e4 A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ea A[Catch: all -> 0x00bc, TRY_LEAVE, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:121:0x020c A[Catch: all -> 0x00bc, TRY_ENTER, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0210 A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x0214 A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x021d  */
    /* JADX WARN: Code duplicated, block: B:133:0x0221  */
    /* JADX WARN: Code duplicated, block: B:135:0x022c  */
    /* JADX WARN: Code duplicated, block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:89:0x013d A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0141 A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0145 A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x014e A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0168 A[Catch: all -> 0x00bc, TryCatch #5 {all -> 0x00bc, blocks: (B:44:0x008d, B:46:0x00af, B:49:0x00bf, B:51:0x00cf, B:52:0x00d3, B:87:0x0139, B:89:0x013d, B:91:0x0141, B:93:0x0145, B:95:0x014e, B:105:0x01b8, B:107:0x01cb, B:109:0x01cf, B:111:0x01d8, B:112:0x01de, B:113:0x01e4, B:114:0x01ea, B:96:0x0168, B:98:0x016c, B:101:0x0171, B:103:0x01a1, B:104:0x01ab, B:121:0x020c, B:122:0x020f, B:123:0x0210, B:124:0x0213, B:125:0x0214, B:126:0x0217), top: B:138:0x0050 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:114:0x01ea, please report this as an issue */
    @Override // p_0095.O_0008
    public final void O_0016(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) {
        try {
            O_0016Impl(str, o_0017, o_0002, o_0003);
        } catch (Throwable th) {
            throw O_0012.<RuntimeException>sneakyThrow(th);
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable th) throws T {
        throw (T) th;
    }

    private void O_0016Impl(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) throws Throwable {
        O_0003[] o_0003Arr;
        O_0007 o_0007O_0018;
        O_0017 o_00172;
        Throwable th;
        O_0017 o_00173;
        O_0003[] o_0003Arr2;
        p_0065.O_0006 o_0006 = o_0017.f1914O_0010;
        O_0004 o_0004 = (O_0004) o_0017.f1926O_0021;
        Exception exc = null;
        if (str.startsWith(ServiceReference.DELIMITER)) {
            if (o_0004 == null || (o_0003Arr2 = this.f4427O_0013) == null || o_0003Arr2.length <= 0) {
                o_0007O_0018 = null;
            } else {
                o_0007O_0018 = O_0018(o_0017, str, o_0004);
            }
        } else if (o_0004 == null || (o_0003Arr = this.f4427O_0013) == null || o_0003Arr.length <= 0) {
            o_0007O_0018 = null;
        } else {
            o_0007O_0018 = O_0018(o_0017, null, o_0004);
        }
        Object[] objArr = {o_0007O_0018};
        p_0034.O_0006 o_00062 = f4422O_0025;
        ((p_0034.O_0005) o_00062).O_0006("chain={}", objArr);
        try {
            try {
                try {
                    try {
                        try {
                            if (o_0004 != null) {
                                o_0004.O_0011(o_0017, o_0002, o_0003);
                            } else if (this.f1979O_0005 == null) {
                                O_0020(o_0002);
                            } else {
                                O_0022(str, o_0017, o_0002, o_0003);
                            }
                            if (o_0004 != null) {
                                o_0017.f1916O_0012 = true;
                            }
                        } catch (p_0024.O_0017 e) {
                            throw e;
                        } catch (O_0018 e2) {
                            throw e2;
                        }
                    } catch (p_0062.O_0001 e3) {
                        throw e3;
                    } catch (Error e4) {
                        if (!p_0065.O_0006.REQUEST.equals(o_0006) && !p_0065.O_0006.ASYNC.equals(o_0006)) {
                            throw e4;
                        }
                        StringBuilder sb = new StringBuilder("Error for ");
                        o_00172 = (O_0017) o_0002;
                        sb.append(o_00172.O_0008());
                        ((p_0034.O_0005) o_00062).O_0011(sb.toString(), e4);
                        if (((p_0034.O_0005) o_00062).O_0004()) {
                            ((p_0034.O_0005) o_00062).O_0006(o_00172.toString(), new Object[0]);
                        }
                        o_00172.O_0014(e4.getClass(), "javax.servlet.error.exception_type");
                        o_00172.O_0014(e4, "javax.servlet.error.exception");
                        if (o_0003.O_0012()) {
                            ((p_0034.O_0005) o_00062).O_0003("Response already committed for handling ", e4);
                        } else {
                            o_0003.O_0009(TbsListener.ErrorCode.INFO_CODE_MINIQB);
                        }
                        if (o_0004 != null) {
                            o_0017.f1916O_0012 = true;
                        }
                        if (!o_00172.f1907O_0001.O_0014()) {
                            return;
                        }
                        o_00172.O_0001().O_0009();
                    }
                } catch (Exception e5) {
                    if (!p_0065.O_0006.REQUEST.equals(o_0006) && !p_0065.O_0006.ASYNC.equals(o_0006)) {
                        if (e5 instanceof IOException) {
                            throw ((IOException) e5);
                        }
                        if (e5 instanceof RuntimeException) {
                            throw ((RuntimeException) e5);
                        }
                        if (e5 instanceof p_0065.O_0007) {
                            throw ((p_0065.O_0007) e5);
                        }
                    }
                    try {
                        if (!(e5 instanceof O_0015)) {
                            if (e5 instanceof p_0065.O_0007) {
                                ((p_0034.O_0005) o_00062).O_0016(e5);
                                Throwable rootCause = ((p_0065.O_0007) e5).getRootCause();
                                if (rootCause != null) {
                                    e5 = (Exception) rootCause;
                                }
                            }
                            if (!(e5 instanceof org.eclipse.jetty.http.O_0005)) {
                                throw ((org.eclipse.jetty.http.O_0005) e5);
                            }
                            if (!(e5 instanceof O_0018)) {
                                throw ((O_0018) e5);
                            }
                            if (!(e5 instanceof p_0024.O_0017)) {
                                throw ((p_0024.O_0017) e5);
                            }
                            if (((p_0034.O_0005) o_00062).O_0004()) {
                                O_0017 o_00174 = (O_0017) o_0002;
                                ((p_0034.O_0005) o_00062).O_0011(o_00174.O_0008(), e5);
                                ((p_0034.O_0005) o_00062).O_0006(o_00174.toString(), new Object[0]);
                            } else if (!(e5 instanceof IOException) || (e5 instanceof O_0015)) {
                                ((p_0034.O_0005) o_00062).O_0003(((O_0017) o_0002).O_0008(), e5);
                            } else {
                                O_0017 o_00175 = (O_0017) o_0002;
                                ((p_0034.O_0005) o_00062).O_0015("Error Processing URI: {} - ({}) {}", o_00175.O_0008(), e5.getClass().getName(), e5.getMessage());
                                p_0034.O_0006 o_00063 = f4423O_0031;
                                if (((p_0034.O_0005) o_00063).O_0004()) {
                                    ((p_0034.O_0005) o_00063).O_0003(o_00175.O_0008(), e5);
                                }
                            }
                            o_00172 = (O_0017) o_0002;
                            o_00172.O_0014(e5.getClass(), "javax.servlet.error.exception_type");
                            o_00172.O_0014(e5, "javax.servlet.error.exception");
                            if (!o_0003.O_0012()) {
                                ((p_0034.O_0005) o_00062).O_0006("Response already committed for handling " + e5, new Object[0]);
                            } else if (e5 instanceof O_0015) {
                                o_0003.O_0009(TbsListener.ErrorCode.INFO_CODE_MINIQB);
                            } else if (((O_0015) e5).isPermanent()) {
                                o_0003.O_0009(TbsListener.ErrorCode.INFO_CORE_NOT_EXIST);
                            } else {
                                o_0003.O_0009(503);
                            }
                            if (o_0004 != null) {
                                o_0017.f1916O_0012 = true;
                            }
                            if (!o_00172.f1907O_0001.O_0014()) {
                                return;
                            }
                            o_00172.O_0001().O_0009();
                        }
                        ((p_0034.O_0005) o_00062).O_0005(e5);
                        
                        if (!(e5 instanceof org.eclipse.jetty.http.O_0005)) {
                            throw ((org.eclipse.jetty.http.O_0005) e5);
                        }
                        if (!(e5 instanceof O_0018)) {
                            throw ((O_0018) e5);
                        }
                        if (!(e5 instanceof p_0024.O_0017)) {
                            throw ((p_0024.O_0017) e5);
                        }
                        if (((p_0034.O_0005) o_00062).O_0004()) {
                            O_0017 o_00176 = (O_0017) o_0002;
                            ((p_0034.O_0005) o_00062).O_0011(o_00176.O_0008(), e5);
                            ((p_0034.O_0005) o_00062).O_0006(o_00176.toString(), new Object[0]);
                        } else if (e5 instanceof IOException) {
                            ((p_0034.O_0005) o_00062).O_0003(((O_0017) o_0002).O_0008(), e5);
                        } else {
                            ((p_0034.O_0005) o_00062).O_0003(((O_0017) o_0002).O_0008(), e5);
                        }
                        o_00172 = (O_0017) o_0002;
                        o_00172.O_0014(e5.getClass(), "javax.servlet.error.exception_type");
                        o_00172.O_0014(e5, "javax.servlet.error.exception");
                        if (!o_0003.O_0012()) {
                            ((p_0034.O_0005) o_00062).O_0006("Response already committed for handling " + e5, new Object[0]);
                        } else if (e5 instanceof O_0015) {
                            o_0003.O_0009(TbsListener.ErrorCode.INFO_CODE_MINIQB);
                        } else if (((O_0015) e5).isPermanent()) {
                            o_0003.O_0009(TbsListener.ErrorCode.INFO_CORE_NOT_EXIST);
                        } else {
                            o_0003.O_0009(503);
                        }
                        if (o_0004 != null) {
                            o_0017.f1916O_0012 = true;
                        }
                        if (!o_00172.f1907O_0001.O_0014()) {
                            return;
                        }
                        o_00172.O_0001().O_0009();
                    } catch (Throwable th2) {
                        e5 = (Exception) th2;
                        exc = e5;
                        if (o_0004 != null) {
                            o_0017.f1916O_0012 = true;
                        }
                        if (exc != null) {
                            o_00173 = (O_0017) o_0002;
                            if (o_00173.f1907O_0001.O_0014()) {
                                o_00173.O_0001().O_0009();
                            }
                        }
                        throw e5;
                    }
                }
            } catch (Throwable th3) {
                
                if (o_0004 != null) {
                    o_0017.f1916O_0012 = true;
                }
                if (exc != null) {
                    o_00173 = (O_0017) o_0002;
                    if (o_00173.f1907O_0001.O_0014()) {
                        o_00173.O_0001().O_0009();
                    }
                }
                throw th3;
            }
        } catch (Throwable th4) {
            
            exc = null;
            if (o_0004 != null) {
                o_0017.f1916O_0012 = true;
            }
            if (exc != null) {
                o_00173 = (O_0017) o_0002;
                if (o_00173.f1907O_0001.O_0014()) {
                    o_00173.O_0001().O_0009();
                }
            }
            throw th4;
        }
    }

    @Override // p_0095.O_0008
    public final void O_0017(String str, O_0017 o_0017, p_0104.O_0002 o_0002, p_0104.O_0003 o_0003) {
        O_0004 o_0004;
        String strO_0007 = o_0017.O_0007();
        String str2 = o_0017.f1919O_0004;
        p_0065.O_0006 o_0006 = o_0017.f1914O_0010;
        if (str.startsWith(ServiceReference.DELIMITER)) {
            O_0031 o_0031 = this.f4435O_0021;
            O_0025 match = o_0031 == null ? null : o_0031.getMatch(str);
            if (match != null) {
                o_0004 = (O_0004) match.f4402O_0002;
                String str3 = match.f4401O_0001;
                String strPathMatch = match.f4403O_0003;
                if (strPathMatch == null) {
                    strPathMatch = O_0031.pathMatch(str3, str);
                }
                String strPathInfo = O_0031.pathInfo(str3, str);
                if (p_0065.O_0006.INCLUDE.equals(o_0006)) {
                    o_0017.O_0014(strPathMatch, "javax.servlet.include.servlet_path");
                    o_0017.O_0014(strPathInfo, "javax.servlet.include.path_info");
                } else {
                    o_0017.f1928O_0020 = strPathMatch;
                    o_0017.f1919O_0004 = strPathInfo;
                }
            } else {
                o_0004 = null;
            }
        } else {
            o_0004 = (O_0004) this.f4434O_0018.get(str);
        }
        p_0034.O_0005 o_0005 = (p_0034.O_0005) f4422O_0025;
        if (o_0005.O_0004()) {
            o_0005.O_0006("servlet {}|{}|{} -> {}", o_0017.f1913O_0008, o_0017.O_0007(), o_0017.f1919O_0004, o_0004);
        }
        try {
            p_0087.O_0031 o_00312 = o_0017.f1926O_0021;
            o_0017.f1926O_0021 = o_0004;
            p_0095.O_0008 o_0008 = this.f1982O_0008;
            if (o_0008 != null) {
                try { o_0008.O_0017(str, o_0017, o_0002, o_0003); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
            } else {
                p_0095.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = this.f1981O_0009;
                if (o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 != null) {
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.O_0016(str, o_0017, o_0002, o_0003);
                } else {
                    O_0016(str, o_0017, o_0002, o_0003);
                }
            }
            if (o_00312 != null) {
                o_0017.f1926O_0021 = o_00312;
            }
        } finally {
            if (0 != 0) {
                o_0017.f1926O_0021 = null;
            }
            if (!p_0065.O_0006.INCLUDE.equals(o_0006)) {
                o_0017.f1928O_0020 = strO_0007;
                o_0017.f1919O_0004 = str2;
            }
        }
    }

    public final O_0007 O_0018(O_0017 o_0017, String str, O_0004 o_0004) {
        org.eclipse.jetty.util.O_0013 o_0013;
        ArrayList arrayList;
        ConcurrentMap[] concurrentMapArr;
        String str2 = str == null ? o_0004.f4416O_0008 : str;
        p_0065.O_0006 o_0006 = o_0017.f1914O_0010;
        int i = O_0002.f4406O_0001[o_0006.ordinal()];
        char c = 1;
        if (i != 1) {
            c = 2;
            if (i == 2) {
                c = 16;
            } else if (i != 3) {
                c = 4;
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalArgumentException(o_0006.toString());
                    }
                    c = '\b';
                }
            }
        }
        if (this.f4428O_0004 && (concurrentMapArr = this.f4436O_0019) != null) {
        }
        if (str != null && (arrayList = this.f4432O_0017) != null && arrayList.size() > 0) {
            this.f4432O_0017.get(0).getClass();
            throw new ClassCastException();
        }
        if (o_0004 == null || (o_0013 = this.f4433O_0022) == null || o_0013.size() <= 0 || this.f4433O_0022.size() <= 0) {
            return null;
        }
        Object obj = this.f4433O_0022.get(o_0004.f4416O_0008);
        if (org.eclipse.jetty.util.O_0010.size(obj) > 0) {
            org.eclipse.jetty.util.O_0010.get(obj, 0).getClass();
            throw new ClassCastException();
        }
        Object obj2 = this.f4433O_0022.get("*");
        if (org.eclipse.jetty.util.O_0010.size(obj2) <= 0) {
            return null;
        }
        org.eclipse.jetty.util.O_0010.get(obj2, 0).getClass();
        throw new ClassCastException();
    }

    public final void O_0021() throws Exception {
        org.eclipse.jetty.util.O_0012 o_0012 = new org.eclipse.jetty.util.O_0012();
        O_0001[] o_0001Arr = this.f4426O_0014;
        if (o_0001Arr != null && o_0001Arr.length > 0) {
            O_0001 o_0001 = o_0001Arr[0];
            throw null;
        }
        O_0004[] o_0004Arr = this.f4429O_0011;
        if (o_0004Arr != null) {
            O_0004[] o_0004Arr2 = (O_0004[]) o_0004Arr.clone();
            Arrays.sort(o_0004Arr2);
            for (int i = 0; i < o_0004Arr2.length; i++) {
                try {
                    O_0004 o_0004 = o_0004Arr2[i];
                    if (o_0004.f4413O_0006 == null) {
                        o_0004.getClass();
                    }
                    o_0004Arr2[i].start();
                } catch (Throwable th) {
                    ((p_0034.O_0005) f4422O_0025).O_0003("EXCEPTION ", th);
                    o_0012.add(th);
                }
            }
            o_0012.ifExceptionThrow();
        }
    }

    public final void O_0019() {
        Queue[] queueArr = this.f4437O_0020;
        Queue queue = queueArr[1];
        if (queue != null) {
            queue.clear();
            queueArr[2].clear();
            queueArr[4].clear();
            queueArr[8].clear();
            queueArr[16].clear();
            ConcurrentMap[] concurrentMapArr = this.f4436O_0019;
            concurrentMapArr[1].clear();
            concurrentMapArr[2].clear();
            concurrentMapArr[4].clear();
            concurrentMapArr[8].clear();
            concurrentMapArr[16].clear();
        }
    }

    public final synchronized void O_0025(O_0004[] o_0004Arr) {
        try {
            O_0021 o_0021 = this.f1962O_0003;
            if (o_0021 != null) {
                o_0021.f1941O_0009.O_0009(this, this.f4429O_0011, o_0004Arr, "servlet", true);
            }
            this.f4429O_0011 = o_0004Arr;
            O_0040();
            O_0019();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x013f A[Catch: all -> 0x000c, Exception -> 0x0133, TRY_LEAVE, TryCatch #1 {Exception -> 0x0133, blocks: (B:48:0x0128, B:50:0x012c, B:59:0x013f, B:55:0x0135, B:57:0x0139), top: B:69:0x0128, outer: #0 }] */
    public final synchronized void O_0031() {
        String[] strArr;
        try {
            if (this.f4427O_0013 == null) {
                this.f4432O_0017 = null;
                this.f4433O_0022 = null;
            } else {
                this.f4432O_0017 = new ArrayList();
                this.f4433O_0022 = new org.eclipse.jetty.util.O_0013();
                O_0003[] o_0003Arr = this.f4427O_0013;
                if (o_0003Arr.length > 0) {
                    O_0003 o_0003 = o_0003Arr[0];
                    throw null;
                }
            }
            if (this.f4430O_0015 == null || this.f4434O_0018 == null) {
                this.f4435O_0021 = null;
            } else {
                O_0031 o_0031 = new O_0031();
                int i = 0;
                while (true) {
                    O_0011[] o_0011Arr = this.f4430O_0015;
                    if (i >= o_0011Arr.length) {
                        this.f4435O_0021 = o_0031;
                        break;
                    }
                    O_0004 o_0004 = (O_0004) this.f4434O_0018.get(o_0011Arr[i].f4449O_0002);
                    if (o_0004 == null) {
                        throw new IllegalStateException("No such servlet: " + this.f4430O_0015[i].f4449O_0002);
                    }
                    if (o_0004.f4446O_0011 && (strArr = this.f4430O_0015[i].f4448O_0001) != null) {
                        for (String str : strArr) {
                            if (str != null) {
                                o_0031.put(str, o_0004);
                            }
                        }
                    }
                    i++;
                }
            }
            ConcurrentMap[] concurrentMapArr = this.f4436O_0019;
            if (concurrentMapArr != null) {
                int length = concurrentMapArr.length;
                while (true) {
                    int i2 = length - 1;
                    if (length <= 0) {
                        break;
                    }
                    ConcurrentMap concurrentMap = this.f4436O_0019[i2];
                    if (concurrentMap != null) {
                        concurrentMap.clear();
                    }
                    length = i2;
                }
            }
            p_0034.O_0006 o_0006 = f4422O_0025;
            if (((p_0034.O_0005) o_0006).O_0004()) {
                ((p_0034.O_0005) o_0006).O_0006("filterNameMap=" + this.f4431O_0016, new Object[0]);
                ((p_0034.O_0005) o_0006).O_0006("pathFilters=" + this.f4432O_0017, new Object[0]);
                ((p_0034.O_0005) o_0006).O_0006("servletFilterMap=" + this.f4433O_0022, new Object[0]);
                ((p_0034.O_0005) o_0006).O_0006("servletPathMap=" + this.f4435O_0021, new Object[0]);
                ((p_0034.O_0005) o_0006).O_0006("servletNameMap=" + this.f4434O_0018, new Object[0]);
            }
            try {
                O_0010 o_0010 = this.f4424O_0007;
                if (o_0010 != null && o_0010.isStarted()) {
                    O_0021();
                } else if (this.f4424O_0007 == null && isStarted()) {
                    O_0021();
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void O_0040() {
        try {
            this.f4431O_0016.clear();
            O_0001[] o_0001Arr = this.f4426O_0014;
            int i = 0;
            if (o_0001Arr != null && o_0001Arr.length > 0) {
                O_0001 o_0001 = o_0001Arr[0];
                throw null;
            }
            this.f4434O_0018.clear();
            if (this.f4429O_0011 != null) {
                while (true) {
                    O_0004[] o_0004Arr = this.f4429O_0011;
                    if (i >= o_0004Arr.length) {
                        break;
                    }
                    HashMap map = this.f4434O_0018;
                    O_0004 o_0004 = o_0004Arr[i];
                    map.put(o_0004.f4416O_0008, o_0004);
                    this.f4429O_0011[i].f4417O_0010 = this;
                    i++;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p_0095.O_0008, p_0095.O_0009, p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final synchronized void doStart() {
        try {
            O_0008 o_0008 = (O_0008) p_0095.O_0003.f1964O_0031.get();
            this.f4425O_0012 = o_0008;
            p_0087.O_0004 o_0004 = null;
            O_0010 o_0010 = o_0008 == null ? null : o_0008.f4418O_0001;
            this.f4424O_0007 = o_0010;
            if (o_0010 != null) {
                Object objO_0011 = o_0010.O_0011(null, p_0231.O_0002.class);
                if (objO_0011 != null) {
                    o_0004 = (p_0087.O_0004) org.eclipse.jetty.util.O_0010.get(objO_0011, 0);
                }
                if (o_0004 != null) {
                    throw new ClassCastException();
                }
            }
            O_0040();
            O_0031();
            if (this.f4428O_0004) {
                this.f4436O_0019[1] = new ConcurrentHashMap();
                this.f4436O_0019[2] = new ConcurrentHashMap();
                this.f4436O_0019[4] = new ConcurrentHashMap();
                this.f4436O_0019[8] = new ConcurrentHashMap();
                this.f4436O_0019[16] = new ConcurrentHashMap();
                this.f4437O_0020[1] = new ConcurrentLinkedQueue();
                this.f4437O_0020[2] = new ConcurrentLinkedQueue();
                this.f4437O_0020[4] = new ConcurrentLinkedQueue();
                this.f4437O_0020[8] = new ConcurrentLinkedQueue();
                this.f4437O_0020[16] = new ConcurrentLinkedQueue();
            }
            super.doStart();
            if (this.f4424O_0007 == null) {
                O_0021();
            }
        } catch (Throwable th) {
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f A[Catch: all -> 0x001d, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0014, B:9:0x001a, B:10:0x001c, B:14:0x0021, B:15:0x002e, B:16:0x002f, B:18:0x0052, B:21:0x0057, B:25:0x0069, B:27:0x0073, B:28:0x007e, B:30:0x0084, B:32:0x0098, B:33:0x009c, B:24:0x0060, B:35:0x00a1), top: B:44:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0052 A[Catch: all -> 0x001d, TRY_LEAVE, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0014, B:9:0x001a, B:10:0x001c, B:14:0x0021, B:15:0x002e, B:16:0x002f, B:18:0x0052, B:21:0x0057, B:25:0x0069, B:27:0x0073, B:28:0x007e, B:30:0x0084, B:32:0x0098, B:33:0x009c, B:24:0x0060, B:35:0x00a1), top: B:44:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0073 A[Catch: all -> 0x001d, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0014, B:9:0x001a, B:10:0x001c, B:14:0x0021, B:15:0x002e, B:16:0x002f, B:18:0x0052, B:21:0x0057, B:25:0x0069, B:27:0x0073, B:28:0x007e, B:30:0x0084, B:32:0x0098, B:33:0x009c, B:24:0x0060, B:35:0x00a1), top: B:44:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0084 A[Catch: all -> 0x001d, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0014, B:9:0x001a, B:10:0x001c, B:14:0x0021, B:15:0x002e, B:16:0x002f, B:18:0x0052, B:21:0x0057, B:25:0x0069, B:27:0x0073, B:28:0x007e, B:30:0x0084, B:32:0x0098, B:33:0x009c, B:24:0x0060, B:35:0x00a1), top: B:44:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x009c A[Catch: all -> 0x001d, TryCatch #2 {, blocks: (B:3:0x0001, B:5:0x0014, B:9:0x001a, B:10:0x001c, B:14:0x0021, B:15:0x002e, B:16:0x002f, B:18:0x0052, B:21:0x0057, B:25:0x0069, B:27:0x0073, B:28:0x007e, B:30:0x0084, B:32:0x0098, B:33:0x009c, B:24:0x0060, B:35:0x00a1), top: B:44:0x0001, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00a1 A[EDGE_INSN: B:45:0x00a1->B:35:0x00a1 BREAK  A[LOOP:0: B:19:0x0053->B:34:0x009f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x0098 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x007e A[SYNTHETIC] */
    @Override // p_0095.O_0009, p_0095.O_0001, org.eclipse.jetty.util.component.O_0003, org.eclipse.jetty.util.component.O_0001
    public final synchronized void doStop() {
        ArrayList arrayList;
        List listArray2List;
        O_0004[] o_0004Arr;
        int length;
        int i;
        O_0004 o_0004;
        ListIterator listIterator;
        super.doStop();
        ArrayList arrayList2 = new ArrayList();
        List listArray2List2 = org.eclipse.jetty.util.O_0010.array2List(this.f4427O_0013);
        O_0001[] o_0001Arr = this.f4426O_0014;
        if (o_0001Arr != null) {
            int length2 = o_0001Arr.length;
            int i2 = length2 - 1;
            if (length2 > 0) {
                try {
                    O_0001 o_0001 = o_0001Arr[i2];
                    throw null;
                } catch (Exception e) {
                    ((p_0034.O_0005) f4422O_0025).O_0011("EXCEPTION ", e);
                    O_0001 o_00012 = this.f4426O_0014[i2];
                    throw null;
                }
            }
            this.f4426O_0014 = (O_0001[]) org.eclipse.jetty.util.O_0010.toArray(arrayList2, O_0001.class);
            this.f4427O_0013 = (O_0003[]) org.eclipse.jetty.util.O_0010.toArray(listArray2List2, O_0003.class);
            arrayList = new ArrayList();
            listArray2List = org.eclipse.jetty.util.O_0010.array2List(this.f4430O_0015);
            o_0004Arr = this.f4429O_0011;
            if (o_0004Arr != null) {
                length = o_0004Arr.length;
                while (true) {
                    i = length - 1;
                    if (length > 0) {
                        break;
                    }
                    try {
                        this.f4429O_0011[i].stop();
                    } catch (Exception e2) {
                        ((p_0034.O_0005) f4422O_0025).O_0011("EXCEPTION ", e2);
                    }
                    o_0004 = this.f4429O_0011[i];
                    if (o_0004.f4410O_0001 != O_0005.EMBEDDED) {
                        this.f4434O_0018.remove(o_0004.f4416O_0008);
                        listIterator = listArray2List.listIterator();
                        while (listIterator.hasNext()) {
                            if (((O_0011) listIterator.next()).f4449O_0002.equals(this.f4429O_0011[i].f4416O_0008)) {
                                listIterator.remove();
                            }
                        }
                    } else {
                        arrayList.add(o_0004);
                    }
                    length = i;
                }
            }
            this.f4429O_0011 = (O_0004[]) org.eclipse.jetty.util.O_0010.toArray(arrayList, O_0004.class);
            this.f4430O_0015 = (O_0011[]) org.eclipse.jetty.util.O_0010.toArray(listArray2List, O_0011.class);
            this.f4432O_0017 = null;
            this.f4433O_0022 = null;
            this.f4435O_0021 = null;
        } else {
            this.f4426O_0014 = (O_0001[]) org.eclipse.jetty.util.O_0010.toArray(arrayList2, O_0001.class);
            this.f4427O_0013 = (O_0003[]) org.eclipse.jetty.util.O_0010.toArray(listArray2List2, O_0003.class);
            arrayList = new ArrayList();
            listArray2List = org.eclipse.jetty.util.O_0010.array2List(this.f4430O_0015);
            o_0004Arr = this.f4429O_0011;
            if (o_0004Arr != null) {
                length = o_0004Arr.length;
                while (true) {
                    i = length - 1;
                    if (length > 0) {
                        break;

                    }
                    try { this.f4429O_0011[i].stop(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
                    o_0004 = this.f4429O_0011[i];
                    if (o_0004.f4410O_0001 != O_0005.EMBEDDED) {
                        this.f4434O_0018.remove(o_0004.f4416O_0008);
                        listIterator = listArray2List.listIterator();
                        while (listIterator.hasNext()) {
                            if (((O_0011) listIterator.next()).f4449O_0002.equals(this.f4429O_0011[i].f4416O_0008)) {
                                listIterator.remove();
                            }
                        }
                    } else {
                        arrayList.add(o_0004);
                    }
                    length = i;
                }
            }
            this.f4429O_0011 = (O_0004[]) org.eclipse.jetty.util.O_0010.toArray(arrayList, O_0004.class);
            this.f4430O_0015 = (O_0011[]) org.eclipse.jetty.util.O_0010.toArray(listArray2List, O_0011.class);
            this.f4432O_0017 = null;
            this.f4433O_0022 = null;
            this.f4435O_0021 = null;
        }
    }
}
