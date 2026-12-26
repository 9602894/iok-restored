package androidx.core.view;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
@p_0081.O_0005(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_AVAILABLE, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_FINAL_REASON}, m = "invokeSuspend")
public final class ViewKt$allViews$1 extends p_0081.O_0010 implements Function2<kotlin.sequences.O_0010, kotlin.coroutines.O_0008, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, kotlin.coroutines.O_0008 o_0008) {
        super(2, o_0008);
        this.$this_allViews = view;
    }

    @Override // p_0081.O_0001
    public final kotlin.coroutines.O_0008 create(Object obj, kotlin.coroutines.O_0008 o_0008) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, o_0008);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    @Override // p_0081.O_0001
    public final Object invokeSuspend(Object obj) throws Throwable {
        kotlin.sequences.O_0010 o_0010;
        Object obj2;
        kotlin.coroutines.intrinsics.O_0001 o_0001 = kotlin.coroutines.intrinsics.O_0001.COROUTINE_SUSPENDED;
        int i = this.label;
        p_0048.O_0013 o_0013 = p_0048.O_0013.f1681O_0001;
        if (i != 0) {
            if (i == 1) {
                o_0010 = (kotlin.sequences.O_0010) this.L$0;
                p_0047.O_0001.O_0029(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p_0047.O_0001.O_0029(obj);
            }
            return o_0013;
        }
        p_0047.O_0001.O_0029(obj);
        o_0010 = (kotlin.sequences.O_0010) this.L$0;
        View view = this.$this_allViews;
        this.L$0 = o_0010;
        this.label = 1;
        if (o_0010.O_0001(view, this) == o_0001) {
            return o_0001;
        }
        View view2 = this.$this_allViews;
        if (view2 instanceof ViewGroup) {
            kotlin.sequences.O_0009 descendants = ViewGroupKt.getDescendants((ViewGroup) view2);
            this.L$0 = null;
            this.label = 2;
            o_0010.getClass();
            Iterator it = descendants.iterator();
            kotlin.sequences.O_0008 o_0008 = (kotlin.sequences.O_0008) o_0010;
            if (it.hasNext()) {
                o_0008.f4038O_0003 = it;
                o_0008.f4036O_0001 = 2;
                o_0008.f4039O_0006 = this;
                obj2 = o_0001;
            } else {
                obj2 = o_0013;
            }
            if (obj2 != o_0001) {
                obj2 = o_0013;
            }
            if (obj2 == o_0001) {
                return o_0001;
            }
        }
        return o_0013;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlin.sequences.O_0010 o_0010, kotlin.coroutines.O_0008 o_0008) {
        try { return ((ViewKt$allViews$1) create(o_0010, o_0008)).invokeSuspend(p_0048.O_0013.f1681O_0001); } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
    }
}
