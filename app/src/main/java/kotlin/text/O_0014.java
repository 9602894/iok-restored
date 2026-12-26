package kotlin.text;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.O_0011;
import kotlin.sequences.O_0004;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0014 extends O_0007 {
    public static final int O_0020(CharSequence charSequence) {
        kotlin.jvm.internal.O_0007.O_0005(charSequence, "<this>");
        return charSequence.length() - 1;
    }

    public static final int O_0025(CharSequence charSequence, String string, int i, boolean z) {
        kotlin.jvm.internal.O_0007.O_0005(charSequence, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(string, "string");
        if (!z && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(string, i);
        }
        int length = charSequence.length();
        if (i < 0) {
            i = 0;
        }
        int length2 = charSequence.length();
        if (length > length2) {
            length = length2;
        }
        p_0123.O_0006 o_0006 = new p_0123.O_0006(i, length, 1);
        boolean z2 = charSequence instanceof String;
        int i2 = o_0006.f1694O_0003;
        int i3 = o_0006.f1693O_0002;
        int i4 = o_0006.f1692O_0001;
        if (z2 && (string instanceof String)) {
            if ((i2 > 0 && i4 <= i3) || (i2 < 0 && i3 <= i4)) {
                while (!O_0031(string, (String) charSequence, i4, string.length(), z)) {
                    if (i4 != i3) {
                        i4 += i2;
                    }
                }
                return i4;
            }
            return -1;
        }
        if ((i2 > 0 && i4 <= i3) || (i2 < 0 && i3 <= i4)) {
            while (!O_0040(string, charSequence, i4, string.length(), z)) {
                if (i4 != i3) {
                    i4 += i2;
                }
            }
            return i4;
        }
        return -1;
    }

    public static final boolean O_0031(String str, String other, int i, int i2, boolean z) {
        kotlin.jvm.internal.O_0007.O_0005(str, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(other, "other");
        return !z ? str.regionMatches(0, other, i, i2) : str.regionMatches(z, 0, other, i, i2);
    }

    public static final boolean O_0040(String str, CharSequence other, int i, int i2, boolean z) {
        char upperCase;
        char upperCase2;
        kotlin.jvm.internal.O_0007.O_0005(str, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(other, "other");
        if (i < 0 || str.length() - i2 < 0 || i > other.length() - i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            char cCharAt2 = other.charAt(i + i3);
            if (cCharAt != cCharAt2 && (!z || ((upperCase = Character.toUpperCase(cCharAt)) != (upperCase2 = Character.toUpperCase(cCharAt2)) && Character.toLowerCase(upperCase) != Character.toLowerCase(upperCase2)))) {
                return false;
            }
        }
        return true;
    }

    public static List O_0026(String str, String[] strArr) {
        if (strArr.length == 1) {
            String str2 = strArr[0];
            if (str2.length() != 0) {
                int iO_0025 = O_0025(str, str2, 0, false);
                if (iO_0025 == -1) {
                    return org.eclipse.jetty.util.O_0007.O_0026(str.toString());
                }
                ArrayList arrayList = new ArrayList(10);
                int length = 0;
                do {
                    arrayList.add(str.subSequence(length, iO_0025).toString());
                    length = str2.length() + iO_0025;
                    iO_0025 = O_0025(str, str2, length, false);
                } while (iO_0025 != -1);
                arrayList.add(str.subSequence(length, str.length()).toString());
                return arrayList;
            }
        }
        List listAsList = Arrays.asList(strArr);
        kotlin.jvm.internal.O_0007.O_0006(listAsList, "asList(this)");
        O_0004 o_0004 = new O_0004(new O_0003(str, 0, 0, new O_0012(listAsList, false)));
        ArrayList arrayList2 = new ArrayList(O_0011.O_0053(o_0004));
        Iterator it = o_0004.iterator();
        while (true) {
            O_0002 o_0002 = (O_0002) it;
            if (!o_0002.hasNext()) {
                return arrayList2;
            }
            p_0123.O_0006 range = (p_0123.O_0006) o_0002.next();
            kotlin.jvm.internal.O_0007.O_0005(range, "range");
            arrayList2.add(str.subSequence(range.f1692O_0001, range.f1693O_0002 + 1).toString());
        }
    }

    public static String O_0028(String missingDelimiterValue) {
        kotlin.jvm.internal.O_0007.O_0005(missingDelimiterValue, "<this>");
        kotlin.jvm.internal.O_0007.O_0005(missingDelimiterValue, "missingDelimiterValue");
        int iLastIndexOf = missingDelimiterValue.lastIndexOf(46, O_0020(missingDelimiterValue));
        if (iLastIndexOf == -1) {
            return missingDelimiterValue;
        }
        String strSubstring = missingDelimiterValue.substring(iLastIndexOf + 1, missingDelimiterValue.length());
        kotlin.jvm.internal.O_0007.O_0006(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
