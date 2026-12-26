package com.google.common.collect;

import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0070 implements BiConsumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3447O_0001;

    public /* synthetic */ O_0070(int i) {
        this.f3447O_0001 = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f3447O_0001) {
            case 0:
                O_0165 o_0165 = (O_0165) obj;
                O_0036 o_0036 = (O_0036) obj2;
                o_0165.getClass();
                if (o_0036.isEmpty()) {
                    throw new IllegalArgumentException(p_0050.O_0003.O_0015("range must not be empty, but was %s", o_0036));
                }
                o_0165.f3551O_0001.add(o_0036);
                return;
            case 1:
                ((O_0066) obj).O_0006(obj2);
                return;
            case 2:
                ((O_0108) obj).O_0001(obj2);
                return;
            default:
                ((O_0140) obj).O_0015(obj2);
                return;
        }
    }
}
