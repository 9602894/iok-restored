package p_0087;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 extends p_0065.O_0002 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final p_0065.O_0010 f1889O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final O_0010 f1890O_0006;

    public O_0008(O_0007 o_0007, p_0065.O_0010 o_0010, p_0065.O_0014 o_0014, p_0065.O_0004 o_0004) {
        this.f1670O_0001 = o_0014;
        this.f1671O_0002 = o_0004;
        this.f1890O_0006 = new O_0010(o_0007);
        this.f1889O_0003 = o_0010;
        O_0017 o_0017 = o_0007.f1893O_0001.f1873O_0012;
        if (o_0017.O_0003("javax.servlet.async.request_uri") == null) {
            String str = (String) o_0017.O_0003("javax.servlet.forward.request_uri");
            if (str != null) {
                o_0017.O_0014(str, "javax.servlet.async.request_uri");
                o_0017.O_0014(o_0017.O_0003("javax.servlet.forward.context_path"), "javax.servlet.async.context_path");
                o_0017.O_0014(o_0017.O_0003("javax.servlet.forward.servlet_path"), "javax.servlet.async.servlet_path");
                o_0017.O_0014(o_0017.O_0003("javax.servlet.forward.path_info"), "javax.servlet.async.path_info");
                o_0017.O_0014(o_0017.O_0003("javax.servlet.forward.query_string"), "javax.servlet.async.query_string");
                return;
            }
            o_0017.O_0014(o_0017.O_0008(), "javax.servlet.async.request_uri");
            o_0017.O_0014(o_0017.f1913O_0008, "javax.servlet.async.context_path");
            o_0017.O_0014(o_0017.O_0007(), "javax.servlet.async.servlet_path");
            o_0017.O_0014(o_0017.f1919O_0004, "javax.servlet.async.path_info");
            o_0017.O_0014(o_0017.O_0009(), "javax.servlet.async.query_string");
        }
    }
}
