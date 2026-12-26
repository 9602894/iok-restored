package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0071 implements BiConsumer {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3452O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Function f3453O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f3454O_0003;

    public /* synthetic */ O_0071(Function function, Object obj, int i) {
        this.f3452O_0001 = i;
        this.f3453O_0002 = function;
        this.f3454O_0003 = obj;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.google.common.collect.O_0076] */
    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f3452O_0001) {
            case 0:
                ((O_0093) obj).O_0003(this.f3453O_0002.apply(obj2), ((Function) this.f3454O_0003).apply(obj2));
                break;
            case 1:
                ((O_0095) obj).O_0010(this.f3453O_0002.apply(obj2), ((Function) this.f3454O_0003).apply(obj2));
                break;
            case 2:
                ((O_0152) obj).O_0010(this.f3453O_0002.apply(obj2), ((Function) this.f3454O_0003).apply(obj2));
                break;
            case 3:
                Function function = this.f3453O_0002;
                Function function2 = (Function) this.f3454O_0003;
                O_0130 o_0130 = (O_0130) obj;
                Object objApply = function.apply(obj2);
                Object objApply2 = function2.apply(obj2);
                int i = o_0130.f3520O_0002 + 1;
                Object[] objArr = o_0130.f3565O_0006;
                if (i > objArr.length) {
                    int iO_0003 = O_0128.O_0003(objArr.length, i);
                    o_0130.f3565O_0006 = Arrays.copyOf(o_0130.f3565O_0006, iO_0003);
                    o_0130.f3566O_0005 = Arrays.copyOf(o_0130.f3566O_0005, iO_0003);
                }
                O_0039.O_0005(objApply, objApply2);
                Object[] objArr2 = o_0130.f3565O_0006;
                int i2 = o_0130.f3520O_0002;
                objArr2[i2] = objApply;
                o_0130.f3566O_0005[i2] = objApply2;
                o_0130.f3520O_0002 = i2 + 1;
                break;
            case 4:
                Function function3 = this.f3453O_0002;
                Function function4 = (Function) this.f3454O_0003;
                final Collection collection = ((O_0088) obj).get(function3.apply(obj2));
                Stream streamO_0022 = androidx.media3.decoder.O_0001.O_0022(function4.apply(obj2));
                Objects.requireNonNull(collection);
                streamO_0022.forEachOrdered(new Consumer() { // from class: com.google.common.collect.O_0076
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        collection.add(obj3);
                    }
                });
                break;
            default:
                Function function5 = this.f3453O_0002;
                ToIntFunction toIntFunction = (ToIntFunction) this.f3454O_0003;
                Object objApply3 = function5.apply(obj2);
                objApply3.getClass();
                ((O_0098) obj).add(objApply3, toIntFunction.applyAsInt(obj2));
                break;
        }
    }
}
