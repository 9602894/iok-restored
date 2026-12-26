package kotlin.sequences;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0004 implements Iterable, p_0119.O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ kotlin.text.O_0003 f4042O_0001;

    public O_0004(kotlin.text.O_0003 o_0003) {
        this.f4042O_0001 = o_0003;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new kotlin.text.O_0002(this.f4042O_0001);
    }
}
