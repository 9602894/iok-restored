package com.google.common.collect;

import java.util.Arrays;
import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0084 implements BinaryOperator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3448O_0001;

    public /* synthetic */ O_0084(int i) {
        this.f3448O_0001 = i;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f3448O_0001) {
            case 0:
                O_0165 o_0165 = (O_0165) obj;
                o_0165.getClass();
                for (O_0036 o_0036 : (Iterable<O_0036>) ((O_0165) obj2).f3551O_0001) {
                    if (o_0036.isEmpty()) {
                        throw new IllegalArgumentException(p_0050.O_0003.O_0015("range must not be empty, but was %s", o_0036));
                    }
                    o_0165.f3551O_0001.add(o_0036);
                }
                return o_0165;
            case 1:
                O_0066 o_0066 = (O_0066) obj;
                O_0066 o_00662 = (O_0066) obj2;
                o_0066.getClass();
                o_0066.O_0009(o_00662.f3509O_0002, o_00662.f3508O_0001);
                return o_0066;
            case 2:
                return ((O_0108) obj).O_0004((O_0108) obj2);
            case 3:
                O_0098 o_0098 = (O_0098) obj;
                o_0098.addAll((O_0098) obj2);
                return o_0098;
            case 4:
                O_0093 o_0093 = (O_0093) obj;
                O_0093 o_00932 = (O_0093) obj2;
                o_0093.getClass();
                o_00932.getClass();
                o_0093.O_0002(o_0093.f3520O_0002 + o_00932.f3520O_0002);
                System.arraycopy(o_00932.f3519O_0001, 0, o_0093.f3519O_0001, o_0093.f3520O_0002 * 2, o_00932.f3520O_0002 * 2);
                o_0093.f3520O_0002 += o_00932.f3520O_0002;
                return o_0093;
            case 5:
                O_0140 o_0140 = (O_0140) obj;
                o_0140.O_0017((O_0140) obj2);
                return o_0140;
            case 6:
                O_0095 o_0095 = (O_0095) obj;
                o_0095.O_0001((O_0095) obj2);
                return o_0095;
            case 7:
                O_0152 o_0152 = (O_0152) obj;
                o_0152.O_0001((O_0152) obj2);
                return o_0152;
            case 8:
                O_0130 o_0130 = (O_0130) obj;
                O_0130 o000OOoOOo00oOo000OoOoOoOOOoO0OoOOOO00O1 = (O_0130) obj2;
                int i = o_0130.f3520O_0002 + o000OOoOOo00oOo000OoOoOoOOOoO0OoOOOO00O1.f3520O_0002;
                Object[] objArr = o_0130.f3565O_0006;
                if (i > objArr.length) {
                    int iO_0003 = O_0128.O_0003(objArr.length, i);
                    o_0130.f3565O_0006 = Arrays.copyOf(o_0130.f3565O_0006, iO_0003);
                    o_0130.f3566O_0005 = Arrays.copyOf(o_0130.f3566O_0005, iO_0003);
                }
                System.arraycopy(o000OOoOOo00oOo000OoOoOoOOOoO0OoOOOO00O1.f3565O_0006, 0, o_0130.f3565O_0006, o_0130.f3520O_0002, o000OOoOOo00oOo000OoOoOoOOOoO0OoOOOO00O1.f3520O_0002);
                System.arraycopy(o000OOoOOo00oOo000OoOoOoOOOoO0OoOOOO00O1.f3566O_0005, 0, o_0130.f3566O_0005, o_0130.f3520O_0002, o000OOoOOo00oOo000OoOoOoOOOoO0OoOOOO00O1.f3520O_0002);
                o_0130.f3520O_0002 += o000OOoOOo00oOo000OoOoOoOOOoO0OoOOOO00O1.f3520O_0002;
                return o_0130;
            default:
                O_0088 o_0088 = (O_0088) obj;
                o_0088.putAll((O_0088) obj2);
                return o_0088;
        }
    }
}
