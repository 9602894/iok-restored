package com.google.common.collect;

import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0051 implements Function {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3450O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Function f3451O_0002;

    public /* synthetic */ O_0051(Function function, int i) {
        this.f3450O_0001 = i;
        this.f3451O_0002 = function;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f3450O_0001) {
            case 0:
                Object objApply = this.f3451O_0002.apply(obj);
                objApply.getClass();
                return objApply;
            case 1:
                return ((Stream) Objects.requireNonNull(this.f3451O_0002.apply(obj))).peek(new O_0073());
            case 2:
                Object objApply2 = this.f3451O_0002.apply(obj);
                objApply2.getClass();
                return objApply2;
            default:
                return ((Stream) Objects.requireNonNull(this.f3451O_0002.apply(obj))).peek(new O_0073());
        }
    }
}
