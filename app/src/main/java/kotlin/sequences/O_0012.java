package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0012 implements O_0009 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f4040O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f4041O_0002;

    public /* synthetic */ O_0012(Object obj, int i) {
        this.f4040O_0001 = i;
        this.f4041O_0002 = obj;
    }

    @Override // kotlin.sequences.O_0009
    public final Iterator iterator() {
        switch (this.f4040O_0001) {
            case 0:
                return org.eclipse.jetty.util.O_0007.O_0040((Function2) this.f4041O_0002);
            default:
                return (Iterator) this.f4041O_0002;
        }
    }
}
