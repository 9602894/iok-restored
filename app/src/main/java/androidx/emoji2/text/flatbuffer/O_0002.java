package androidx.emoji2.text.flatbuffer;

import com.google.common.collect.O_0089;
import com.google.common.collect.O_0027;
import com.google.common.collect.O_0034;
import com.google.common.collect.O_0093;
import com.google.common.collect.O_0111;
import com.google.common.collect.O_0058;
import com.google.common.collect.O_0121;
import com.google.common.collect.O_0219;
import com.google.common.collect.O_0266;
import com.google.common.collect.O_0251;
import com.google.common.collect.O_0192;
import java.util.LinkedHashMap;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Supplier {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2235O_0001;

    public /* synthetic */ O_0002(int i) {
        this.f2235O_0001 = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f2235O_0001) {
            case 0:
                return Utf8Old.lambda$static$0();
            case 1:
                return O_0027.builder();
            case 2:
                return O_0111.builder();
            case 3:
                return O_0058.builder();
            case 4:
                return O_0219.create();
            case 5:
                return new O_0192(O_0089.createWithExpectedSize(8), new O_0266(2));
            case 6:
                return new O_0093(4);
            case 7:
                return O_0034.builder();
            case 8:
                return O_0121.builder();
            default:
                return new LinkedHashMap();
        }
    }

    public /* synthetic */ O_0002(O_0251 o_0251) {
        this.f2235O_0001 = 5;
    }
}
