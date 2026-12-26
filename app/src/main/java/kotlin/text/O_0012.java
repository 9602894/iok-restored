package kotlin.text;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 extends kotlin.jvm.internal.O_0012 implements Function2<CharSequence, Integer, p_0048.O_0005> {
    final /* synthetic */ List<String> $delimitersList;
    final /* synthetic */ boolean $ignoreCase;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O_0012(List<String> list, boolean z) {
        super(2);
        this.$delimitersList = list;
        this.$ignoreCase = z;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c8 A[EDGE_INSN: B:53:0x00c8->B:54:0x00c9 BREAK  A[LOOP:0: B:27:0x0062->B:38:0x0092]] */
    public final p_0048.O_0005 invoke(CharSequence $receiver, Integer i) {
        Object next;
        p_0048.O_0005 o_0005;
        String str;
        Object next2;
        String str2;
        kotlin.jvm.internal.O_0007.O_0005($receiver, "$this$$receiver");
        List<String> list = this.$delimitersList;
        boolean z = this.$ignoreCase;
        if (z || list.size() != 1) {
            if (i < 0) {
                i = 0;
            }
            boolean z2 = $receiver instanceof String;
            int i2 = new p_0123.O_0006(i, $receiver.length(), 1).f1693O_0002;
            if (!z2) {
                if (i <= i2) {
                    while (true) {
                        Iterator<String> it = list.iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            str = (String) next;
                        } while (!O_0014.O_0040(str, $receiver, i, str.length(), z));
                        String str3 = (String) next;
                        if (str3 == null) {
                            if (i == i2) {
                                o_0005 = null;
                                break;
                            }
                            i++;
                        } else {
                            o_0005 = new p_0048.O_0005(Integer.valueOf(i), str3);
                            break;
                        }
                    }
                } else {
                    o_0005 = null;
                    return null;
                }
            } else if (i <= i2) {
                while (true) {
                    Iterator<String> it2 = list.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it2.next();
                        str2 = (String) next2;
                    } while (!O_0014.O_0031(str2, (String) $receiver, i, str2.length(), z));
                    String str4 = (String) next2;
                    if (str4 == null) {
                        if (i == i2) {
                            o_0005 = null;
                            break;
                        }
                        i++;
                    } else {
                        o_0005 = new p_0048.O_0005(Integer.valueOf(i), str4);
                        break;
                    }
                }
            } else {
                o_0005 = null;
                return null;
            }
        } else {
            int size = list.size();
            if (size == 0) {
                throw new NoSuchElementException("List is empty.");
            }
            if (size != 1) {
                throw new IllegalArgumentException("List has more than one element.");
            }
            String str5 = list.get(0);
            if ((4 & 2) != 0) {
                i = 0;
            }
            int iO_0025 = O_0014.O_0025($receiver, str5, i, false);
            if (iO_0025 < 0) {
                o_0005 = null;
                return null;
            }
            o_0005 = new p_0048.O_0005(Integer.valueOf(iO_0025), str5);
        }
        if (o_0005 != null) {
            return new p_0048.O_0005(o_0005.getFirst(), Integer.valueOf(((String) o_0005.getSecond()).length()));
        }
        return null;
    }

}
