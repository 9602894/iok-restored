package androidx.media3.extractor.text.ttml;

import p_0047.O_0001;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.common.collect.O_0039;
import com.google.common.collect.O_0058;
import com.google.common.collect.O_0201;
import com.google.common.collect.O_0187;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class TextEmphasis {
    public static final int MARK_SHAPE_AUTO = -1;
    public static final int POSITION_OUTSIDE = -2;
    public final int markFill;
    public final int markShape;
    public final int position;
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");
    private static final O_0058 SINGLE_STYLE_VALUES = O_0058.of(TtmlNode.TEXT_EMPHASIS_AUTO, "none");
    private static final O_0058 MARK_SHAPE_VALUES = O_0058.of(TtmlNode.TEXT_EMPHASIS_MARK_DOT, TtmlNode.TEXT_EMPHASIS_MARK_SESAME, TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
    private static final O_0058 MARK_FILL_VALUES = O_0058.of(TtmlNode.TEXT_EMPHASIS_MARK_FILLED, TtmlNode.TEXT_EMPHASIS_MARK_OPEN);
    private static final O_0058 POSITION_VALUES = O_0058.of(TtmlNode.ANNOTATION_POSITION_AFTER, TtmlNode.ANNOTATION_POSITION_BEFORE, TtmlNode.ANNOTATION_POSITION_OUTSIDE);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Position {
    }

    private TextEmphasis(int i, int i2, int i3) {
        this.markShape = i;
        this.markFill = i2;
        this.position = i3;
    }

    @Nullable
    public static TextEmphasis parse(@Nullable String str) {
        if (str == null) {
            return null;
        }
        String strO_0030 = O_0001.O_0030(str.trim());
        if (strO_0030.isEmpty()) {
            return null;
        }
        return parseWords(O_0058.copyOf(TextUtils.split(strO_0030, WHITESPACE_PATTERN)));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    /* JADX WARN: Code duplicated, block: B:65:0x0109  */
    /* JADX WARN: Code duplicated, block: B:66:0x010b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0111  */
    /* JADX WARN: Code duplicated, block: B:70:0x0114 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0116  */
    /* JADX WARN: Code duplicated, block: B:72:0x0118  */
    private static TextEmphasis parseWords(O_0058 o_0058) {
        byte b;
        int i;
        String str;
        int iHashCode;
        String str2 = (String) O_0039.O_0018(new O_0187(O_0039.O_0025(POSITION_VALUES, o_0058)), TtmlNode.ANNOTATION_POSITION_OUTSIDE);
        int iHashCode2 = str2.hashCode();
        int i2 = -1;
        int i3 = 2;
        int i4 = 1;
        if (iHashCode2 != -1392885889) {
            if (iHashCode2 != -1106037339) {
                if (iHashCode2 == 92734940 && str2.equals(TtmlNode.ANNOTATION_POSITION_AFTER)) {
                    b = 0;
                } else {
                    b = -1;
                }
            } else if (str2.equals(TtmlNode.ANNOTATION_POSITION_OUTSIDE)) {
                b = 1;
            } else {
                b = -1;
            }
        } else if (str2.equals(TtmlNode.ANNOTATION_POSITION_BEFORE)) {
            b = 2;
        } else {
            b = -1;
        }
        if (b != 0) {
            i = b != 1 ? 1 : -2;
        } else {
            i = 2;
        }
        O_0201 o_0201O_0025 = O_0039.O_0025(SINGLE_STYLE_VALUES, o_0058);
        if (!o_0201O_0025.isEmpty()) {
            String str3 = (String) new O_0187(o_0201O_0025).next();
            int iHashCode3 = str3.hashCode();
            if (iHashCode3 == 3005871) {
                str3.equals(TtmlNode.TEXT_EMPHASIS_AUTO);
            } else if (iHashCode3 == 3387192 && str3.equals("none")) {
                i2 = 0;
            }
            return new TextEmphasis(i2, 0, i);
        }
        O_0201 o_0201O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = O_0039.O_0025(MARK_FILL_VALUES, o_0058);
        O_0201 o_0201O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0002 = O_0039.O_0025(MARK_SHAPE_VALUES, o_0058);
        if (o_0201O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.isEmpty() && o_0201O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0002.isEmpty()) {
            return new TextEmphasis(-1, 0, i);
        }
        String str4 = (String) O_0039.O_0018(new O_0187(o_0201O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001), TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        int iHashCode4 = str4.hashCode();
        if (iHashCode4 != -1274499742) {
            i4 = (iHashCode4 == 3417674 && str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_OPEN)) ? 2 : 1;
            str = (String) O_0039.O_0018(new O_0187(o_0201O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0002), TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
            iHashCode = str.hashCode();
            if (iHashCode != -1360216880) {
                if (iHashCode != -905816648) {
                    if (iHashCode == 99657 && str.equals(TtmlNode.TEXT_EMPHASIS_MARK_DOT)) {
                        i2 = 0;
                    }
                } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                    i2 = 1;
                }
            } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE)) {
                i2 = 2;
            }
            if (i2 != 0) {
                if (i2 != 1) {
                    i3 = 1;
                } else {
                    i3 = 3;
                }
            }
            return new TextEmphasis(i3, i4, i);
        }
        str4.equals(TtmlNode.TEXT_EMPHASIS_MARK_FILLED);
        str = (String) O_0039.O_0018(new O_0187(o_0201O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0002), TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE);
        iHashCode = str.hashCode();
        if (iHashCode != -1360216880) {
            if (iHashCode != -905816648) {
                if (iHashCode == 99657) {
                    i2 = 0;
                }
            } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_SESAME)) {
                i2 = 1;
            }
        } else if (str.equals(TtmlNode.TEXT_EMPHASIS_MARK_CIRCLE)) {
            i2 = 2;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                i3 = 1;
            } else {
                i3 = 3;
            }
        }
        return new TextEmphasis(i3, i4, i);
    }
}
