package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0039 extends kotlinx.coroutines.internal.O_0002 {

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0073 f4114O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0060 f4115O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ O_0042 f4116O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final /* synthetic */ O_0057 f4117O_0005;

    public O_0039(O_0073 o_0073, O_0042 o_0042, O_0057 o_0057) {
        this.f4116O_0006 = o_0042;
        this.f4117O_0005 = o_0057;
        this.f4114O_0002 = o_0073;
    }

    @Override // kotlinx.coroutines.internal.O_0002
    public final void O_0002(Object obj, Object obj2) {
        kotlinx.coroutines.internal.O_0009 o_0009 = (kotlinx.coroutines.internal.O_0009) obj;
        boolean z = obj2 == null;
        O_0073 o_0073 = this.f4114O_0002;
        O_0057 o_0057 = z ? o_0073 : this.f4115O_0003;
        if (o_0057 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = kotlinx.coroutines.internal.O_0009.f4140O_0001;
            while (!atomicReferenceFieldUpdater.compareAndSet(o_0009, this, o_0057)) {
                if (atomicReferenceFieldUpdater.get(o_0009) != this) {
                    return;
                }
            }
            if (z) {
                O_0060 o_0060 = this.f4115O_0003;
                kotlin.jvm.internal.O_0007.O_0002(o_0060);
                o_0073.O_0006(o_0060);
            }
        }
    }

    @Override // kotlinx.coroutines.internal.O_0002
    public final p_0008.O_0002 O_0003(Object obj) {
        if (this.f4116O_0006.O_0016() == this.f4117O_0005) {
            return null;
        }
        return kotlinx.coroutines.internal.O_0001.f4129O_0006;
    }
}
