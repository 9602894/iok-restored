package p_0042;

import p_0004.O_0007;
import fi.iki.elonen.O_0012;
import fi.iki.elonen.O_0004;
import java.util.HashMap;
import org.fourthline.cling.model.Namespace;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public O_0005 f1056O_0001;

    @Override // p_0042.O_0009
    public final O_0012 O_0001(String str, HashMap map) {
        O_0007 o_0007 = this.f1056O_0001.f1065O_0014;
        str.getClass();
        if (!str.equals(Namespace.CONTROL)) {
            return O_0004.O_0003(fi.iki.elonen.O_0007.NOT_FOUND, "text/plain", "Error 404, file not found.");
        }
        if (map.get("do") != null && o_0007 != null) {
            String str2 = (String) map.get("do");
            str2.getClass();
            if (str2.equals("newUrl")) {
                p_0080.O_0006.O_0002().O_0009(new p_0073.O_0001(2, ((String) map.get("url")).trim()));
            } else if (str2.equals("newName")) {
                p_0080.O_0006.O_0002().O_0009(new p_0073.O_0001(1, ((String) map.get("name")).trim()));
            }
        }
        return O_0004.O_0003(fi.iki.elonen.O_0007.OK, "text/plain", "ok");
    }

    @Override // p_0042.O_0009
    public final boolean O_0002(fi.iki.elonen.O_0005 o_0005, String str) {
        if (o_0005.f3971O_0008 != fi.iki.elonen.O_0009.POST) {
            return false;
        }
        str.getClass();
        return str.equals(Namespace.CONTROL);
    }
}
