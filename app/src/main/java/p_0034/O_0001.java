package p_0034;

import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0001 implements O_0006 {
    public final O_0006 O_0001(String str) {
        if (str != null) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                if (!Character.isWhitespace(str.charAt(i))) {
                    O_0005 o_0005 = (O_0005) this;
                    String str2 = o_0005.f1998O_0005;
                    int length2 = str2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        if (!Character.isWhitespace(str2.charAt(i2))) {
                            O_0003.O_0002();
                            if (O_0003.f1987O_0005 == this) {
                                break;
                            }
                            str = p_0008.O_0001.O_0030(str2, ".", str);
                            break;
                        }
                    }
                    ConcurrentHashMap concurrentHashMap = O_0003.f1986O_0006;
                    O_0006 o_0006 = (O_0006) Collections.unmodifiableMap(concurrentHashMap).get(str);
                    if (o_0006 != null) {
                        return o_0006;
                    }
                    O_0005 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = new O_0005(str);
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1997O_0006 = o_0005.f1997O_0006;
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1996O_0003 = o_0005.f1996O_0003;
                    int i3 = o_0005.f1994O_0001;
                    if (i3 != o_0005.f1995O_0002) {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1994O_0001 = i3;
                    }
                    O_0006 o_00062 = (O_0006) concurrentHashMap.putIfAbsent(str, o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1);
                    return o_00062 == null ? o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 : o_00062;
                }
            }
        }
        return this;
    }
}
