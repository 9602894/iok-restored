package androidx.collection;

import p_0008.O_0001;
import p_0048.O_0013;
import p_0123.O_0006;
import android.support.v4.media.MediaDescriptionCompat;
import androidx.annotation.IntRange;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.O_0005;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public abstract class IntList {
    public int _size;
    public int[] content;

    public /* synthetic */ IntList(int i, O_0005 o_0005) {
        this(i);
    }

    public static /* synthetic */ void getContent$annotations() {
    }

    public static /* synthetic */ void get_size$annotations() {
    }

    public static /* synthetic */ String joinToString$default(IntList intList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
        }
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) == 0 ? charSequence3 : "";
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        return intList.joinToString(charSequence, charSequence5, charSequence6, i3, charSequence4);
    }

    public final boolean any() {
        return isNotEmpty();
    }

    public final boolean contains(int i) {
        int[] iArr = this.content;
        int i2 = this._size;
        for (int i3 = 0; i3 < i2; i3++) {
            if (iArr[i3] == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean containsAll(IntList elements) {
        O_0007.O_0005(elements, "elements");
        O_0006 o_0006O_0032 = org.eclipse.jetty.util.O_0007.O_0032(0, elements._size);
        int i = o_0006O_0032.f1692O_0001;
        int i2 = o_0006O_0032.f1693O_0002;
        if (i > i2) {
            return true;
        }
        while (contains(elements.get(i))) {
            if (i == i2) {
                return true;
            }
            i++;
        }
        return false;
    }

    public final int count() {
        return this._size;
    }

    public final int elementAt(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
        if (i >= 0 && i < this._size) {
            return this.content[i];
        }
        StringBuilder sbO_0017 = O_0001.O_0017(i, "Index ", " must be in 0..");
        sbO_0017.append(this._size - 1);
        throw new IndexOutOfBoundsException(sbO_0017.toString());
    }

    public final int elementAtOrElse(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i, Function1<? super Integer, Integer> defaultValue) {
        O_0007.O_0005(defaultValue, "defaultValue");
        return (i < 0 || i >= this._size) ? defaultValue.invoke(Integer.valueOf(i)).intValue() : this.content[i];
    }

    public boolean equals(Object obj) {
        if (obj instanceof IntList) {
            IntList intList = (IntList) obj;
            int i = intList._size;
            int i2 = this._size;
            if (i == i2) {
                int[] iArr = this.content;
                int[] iArr2 = intList.content;
                O_0006 o_0006O_0032 = org.eclipse.jetty.util.O_0007.O_0032(0, i2);
                int i3 = o_0006O_0032.f1692O_0001;
                int i4 = o_0006O_0032.f1693O_0002;
                if (i3 > i4) {
                    return true;
                }
                while (iArr[i3] == iArr2[i3]) {
                    if (i3 == i4) {
                        return true;
                    }
                    i3++;
                }
                return false;
            }
        }
        return false;
    }

    public final int first() {
        if (isEmpty()) {
            throw new NoSuchElementException("IntList is empty.");
        }
        return this.content[0];
    }

    public final <R> R fold(R r, Function2<? super R, ? super Integer, ? extends R> operation) {
        O_0007.O_0005(operation, "operation");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            r = operation.invoke(r, Integer.valueOf(iArr[i2]));
        }
        return r;
    }

    public final <R> R foldIndexed(R r, Function3<? super Integer, ? super R, ? super Integer, ? extends R> operation) {
        O_0007.O_0005(operation, "operation");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            R r2 = r;
            r = operation.invoke(Integer.valueOf(i2), r2, Integer.valueOf(iArr[i2]));
        }
        return r;
    }

    public final <R> R foldRight(R r, Function2<? super Integer, ? super R, ? extends R> operation) {
        O_0007.O_0005(operation, "operation");
        int[] iArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = operation.invoke(Integer.valueOf(iArr[i]), r);
        }
    }

    public final <R> R foldRightIndexed(R r, Function3<? super Integer, ? super Integer, ? super R, ? extends R> operation) {
        O_0007.O_0005(operation, "operation");
        int[] iArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = operation.invoke(Integer.valueOf(i), Integer.valueOf(iArr[i]), r);
        }
    }

    public final void forEach(Function1<? super Integer, O_0013> block) {
        O_0007.O_0005(block, "block");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            block.invoke(Integer.valueOf(iArr[i2]));
        }
    }

    public final void forEachIndexed(Function2<? super Integer, ? super Integer, O_0013> block) {
        O_0007.O_0005(block, "block");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            block.invoke(Integer.valueOf(i2), Integer.valueOf(iArr[i2]));
        }
    }

    public final void forEachReversed(Function1<? super Integer, O_0013> block) {
        O_0007.O_0005(block, "block");
        int[] iArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                block.invoke(Integer.valueOf(iArr[i]));
            }
        }
    }

    public final void forEachReversedIndexed(Function2<? super Integer, ? super Integer, O_0013> block) {
        O_0007.O_0005(block, "block");
        int[] iArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                block.invoke(Integer.valueOf(i), Integer.valueOf(iArr[i]));
            }
        }
    }

    public final int get(@IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED) int i) {
        if (i >= 0 && i < this._size) {
            return this.content[i];
        }
        StringBuilder sbO_0017 = O_0001.O_0017(i, "Index ", " must be in 0..");
        sbO_0017.append(this._size - 1);
        throw new IndexOutOfBoundsException(sbO_0017.toString());
    }

    public final O_0006 getIndices() {
        return org.eclipse.jetty.util.O_0007.O_0032(0, this._size);
    }

    @IntRange(from = -1)
    public final int getLastIndex() {
        return this._size - 1;
    }

    @IntRange(from = MediaDescriptionCompat.BT_FOLDER_TYPE_MIXED)
    public final int getSize() {
        return this._size;
    }

    public int hashCode() {
        int[] iArr = this.content;
        int i = this._size;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3] * 31;
        }
        return i2;
    }

    public final int indexOf(int i) {
        int[] iArr = this.content;
        int i2 = this._size;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i == iArr[i3]) {
                return i3;
            }
        }
        return -1;
    }

    public final int indexOfFirst(Function1<? super Integer, Boolean> predicate) {
        O_0007.O_0005(predicate, "predicate");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (predicate.invoke(Integer.valueOf(iArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public final int indexOfLast(Function1<? super Integer, Boolean> predicate) {
        O_0007.O_0005(predicate, "predicate");
        int[] iArr = this.content;
        int i = this._size;
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!predicate.invoke(Integer.valueOf(iArr[i])).booleanValue());
        return i;
    }

    public final boolean isEmpty() {
        return this._size == 0;
    }

    public final boolean isNotEmpty() {
        return this._size != 0;
    }

    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, 31, null);
    }

    public final int last() {
        if (isEmpty()) {
            throw new NoSuchElementException("IntList is empty.");
        }
        return this.content[this._size - 1];
    }

    public final int lastIndexOf(int i) {
        int[] iArr = this.content;
        int i2 = this._size;
        do {
            i2--;
            if (-1 >= i2) {
                return -1;
            }
        } while (iArr[i2] != i);
        return i2;
    }

    public final boolean none() {
        return isEmpty();
    }

    public final boolean reversedAny(Function1<? super Integer, Boolean> predicate) {
        O_0007.O_0005(predicate, "predicate");
        int[] iArr = this.content;
        for (int i = this._size - 1; -1 < i; i--) {
            if (predicate.invoke(Integer.valueOf(iArr[i])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, null, 25, null);
    }

    private IntList(int i) {
        this.content = i == 0 ? IntSetKt.getEmptyIntArray() : new int[i];
    }

    public final boolean any(Function1<? super Integer, Boolean> predicate) {
        O_0007.O_0005(predicate, "predicate");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (predicate.invoke(Integer.valueOf(iArr[i2])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final int count(Function1<? super Integer, Boolean> predicate) {
        O_0007.O_0005(predicate, "predicate");
        int[] iArr = this.content;
        int i = this._size;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (predicate.invoke(Integer.valueOf(iArr[i3])).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    public final String joinToString(CharSequence separator) {
        O_0007.O_0005(separator, "separator");
        return joinToString$default(this, separator, null, null, 0, null, 30, null);
    }

    public final String joinToString(CharSequence separator, CharSequence prefix) {
        O_0007.O_0005(separator, "separator");
        O_0007.O_0005(prefix, "prefix");
        return joinToString$default(this, separator, prefix, null, 0, null, 28, null);
    }

    public final int first(Function1<? super Integer, Boolean> predicate) {
        O_0007.O_0005(predicate, "predicate");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (predicate.invoke(Integer.valueOf(i3)).booleanValue()) {
                return i3;
            }
        }
        throw new NoSuchElementException("IntList contains no element matching the predicate.");
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence postfix) {
        O_0007.O_0005(separator, "separator");
        O_0007.O_0005(prefix, "prefix");
        O_0007.O_0005(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, 0, null, 24, null);
    }

    public static /* synthetic */ String joinToString$default(IntList intList, CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence charSequence, Function1 function1, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 1) != 0) {
                separator = ", ";
            }
            if ((i2 & 2) != 0) {
                prefix = "";
            }
            if ((i2 & 4) != 0) {
                postfix = "";
            }
            if ((i2 & 8) != 0) {
                i = -1;
            }
            if ((i2 & 16) != 0) {
                charSequence = "...";
            }
            O_0007.O_0005(separator, "separator");
            O_0007.O_0005(prefix, "prefix");
            O_0007.O_0005(postfix, "postfix");
            StringBuilder sbO_0021 = O_0001.O_0021(charSequence, "truncated", function1, "transform", prefix);
            int[] iArr = intList.content;
            int i3 = intList._size;
            for (int i4 = 0; i4 < i3; i4++) {
                int i5 = iArr[i4];
                if (i4 == i) {
                    sbO_0021.append(charSequence);
                    String string = sbO_0021.toString();
                    O_0007.O_0006(string, "StringBuilder().apply(builderAction).toString()");
                    return string;
                }
                if (i4 != 0) {
                    sbO_0021.append(separator);
                }
                sbO_0021.append((CharSequence) function1.invoke(Integer.valueOf(i5)));
            }
            sbO_0021.append(postfix);
            String string2 = sbO_0021.toString();
            O_0007.O_0006(string2, "StringBuilder().apply(builderAction).toString()");
            return string2;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: joinToString");
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence postfix, int i) {
        O_0007.O_0005(separator, "separator");
        O_0007.O_0005(prefix, "prefix");
        O_0007.O_0005(postfix, "postfix");
        return joinToString$default(this, separator, prefix, postfix, i, null, 16, null);
    }

    public final int last(Function1<? super Integer, Boolean> predicate) {
        int i;
        O_0007.O_0005(predicate, "predicate");
        int[] iArr = this.content;
        int i2 = this._size;
        do {
            i2--;
            if (-1 < i2) {
                i = iArr[i2];
            } else {
                throw new NoSuchElementException("IntList contains no element matching the predicate.");
            }
        } while (!predicate.invoke(Integer.valueOf(i)).booleanValue());
        return i;
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence charSequence, int i, CharSequence charSequence2) {
        O_0007.O_0005(separator, "separator");
        O_0007.O_0005(prefix, "prefix");
        StringBuilder sbO_0018 = O_0001.O_0018(charSequence, "postfix", charSequence2, "truncated", prefix);
        int[] iArr = this.content;
        int i2 = this._size;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i3 == i) {
                sbO_0018.append(charSequence2);
                String string = sbO_0018.toString();
                O_0007.O_0006(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sbO_0018.append(separator);
            }
            sbO_0018.append(i4);
        }
        sbO_0018.append(charSequence);
        String string2 = sbO_0018.toString();
        O_0007.O_0006(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence postfix, int i, CharSequence charSequence, Function1<? super Integer, ? extends CharSequence> function1) {
        O_0007.O_0005(separator, "separator");
        O_0007.O_0005(prefix, "prefix");
        O_0007.O_0005(postfix, "postfix");
        StringBuilder sbO_0021 = O_0001.O_0021(charSequence, "truncated", function1, "transform", prefix);
        int[] iArr = this.content;
        int i2 = this._size;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i3 == i) {
                sbO_0021.append(charSequence);
                String string = sbO_0021.toString();
                O_0007.O_0006(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sbO_0021.append(separator);
            }
            sbO_0021.append(function1.invoke(Integer.valueOf(i4)));
        }
        sbO_0021.append(postfix);
        String string2 = sbO_0021.toString();
        O_0007.O_0006(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence charSequence, int i, Function1<? super Integer, ? extends CharSequence> function1) {
        O_0007.O_0005(separator, "separator");
        O_0007.O_0005(prefix, "prefix");
        StringBuilder sbO_0021 = O_0001.O_0021(charSequence, "postfix", function1, "transform", prefix);
        int[] iArr = this.content;
        int i2 = this._size;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i3 == i) {
                sbO_0021.append((CharSequence) "...");
                String string = sbO_0021.toString();
                O_0007.O_0006(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sbO_0021.append(separator);
            }
            sbO_0021.append(function1.invoke(Integer.valueOf(i4)));
        }
        sbO_0021.append(charSequence);
        String string2 = sbO_0021.toString();
        O_0007.O_0006(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final String joinToString(CharSequence separator, CharSequence prefix, CharSequence charSequence, Function1<? super Integer, ? extends CharSequence> function1) {
        O_0007.O_0005(separator, "separator");
        O_0007.O_0005(prefix, "prefix");
        StringBuilder sbO_0021 = O_0001.O_0021(charSequence, "postfix", function1, "transform", prefix);
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i2 == -1) {
                sbO_0021.append((CharSequence) "...");
                String string = sbO_0021.toString();
                O_0007.O_0006(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i2 != 0) {
                sbO_0021.append(separator);
            }
            sbO_0021.append(function1.invoke(Integer.valueOf(i3)));
        }
        sbO_0021.append(charSequence);
        String string2 = sbO_0021.toString();
        O_0007.O_0006(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final String joinToString(CharSequence separator, CharSequence charSequence, Function1<? super Integer, ? extends CharSequence> function1) {
        O_0007.O_0005(separator, "separator");
        StringBuilder sbO_0021 = O_0001.O_0021(charSequence, "prefix", function1, "transform", charSequence);
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i2 == -1) {
                sbO_0021.append((CharSequence) "...");
                String string = sbO_0021.toString();
                O_0007.O_0006(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i2 != 0) {
                sbO_0021.append(separator);
            }
            sbO_0021.append(function1.invoke(Integer.valueOf(i3)));
        }
        sbO_0021.append((CharSequence) "");
        String string2 = sbO_0021.toString();
        O_0007.O_0006(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final String joinToString(CharSequence separator, Function1<? super Integer, ? extends CharSequence> transform) {
        O_0007.O_0005(separator, "separator");
        O_0007.O_0005(transform, "transform");
        StringBuilder sb = new StringBuilder("");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                O_0007.O_0006(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i2 != 0) {
                sb.append(separator);
            }
            sb.append(transform.invoke(Integer.valueOf(i3)));
        }
        sb.append((CharSequence) "");
        String string2 = sb.toString();
        O_0007.O_0006(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public final String joinToString(Function1<? super Integer, ? extends CharSequence> transform) {
        O_0007.O_0005(transform, "transform");
        StringBuilder sb = new StringBuilder("");
        int[] iArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                O_0007.O_0006(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(transform.invoke(Integer.valueOf(i3)));
        }
        sb.append((CharSequence) "");
        String string2 = sb.toString();
        O_0007.O_0006(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }
}
