package com.github.tvbox.osc.ui.tv.CustomView;

import p_0037.O_0013;
import p_0044.O_0006;
import p_0044.O_0005;
import p_0044.O_0009;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.R$styleable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class CustomRecyclerView extends RecyclerView implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public boolean f3334O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f3335O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public int f3336O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public O_0009 f3337O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public final int f3338O_0005;

    public CustomRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3334O_0001 = true;
        this.f3335O_0002 = true;
        this.f3336O_0003 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.CustomRecyclerView);
        this.f3338O_0005 = typedArrayObtainStyledAttributes.getLayoutDimension(0, this.f3338O_0005);
        typedArrayObtainStyledAttributes.recycle();
        setItemViewCacheSize(10);
        setItemAnimator(null);
        setHasFixedSize(true);
        setDescendantFocusability(262144);
        setChildrenDrawingOrderEnabled(true);
        setFocusable(true);
        setLayoutManager(new CustomLayoutManager(context));
        setDrawingCacheEnabled(true);
    }

    public static /* synthetic */ void O_0001(CustomRecyclerView customRecyclerView, int i) {
        if (customRecyclerView.getAdapter() == null || i < 0 || i >= customRecyclerView.getItemCount()) {
            return;
        }
        View viewFindViewByPosition = customRecyclerView.getLayoutManager() != null ? customRecyclerView.getLayoutManager().findViewByPosition(i) : null;
        if (viewFindViewByPosition != null) {
            if (!customRecyclerView.hasFocus()) {
                customRecyclerView.onFocusChanged(true, 130, null);
            }
            viewFindViewByPosition.requestFocus();
        }
    }

    public final void O_0002(int i) {
        View viewFindViewByPosition;
        CustomLayoutManager customLayoutManager = (CustomLayoutManager) getLayoutManager();
        if (customLayoutManager == null || (viewFindViewByPosition = customLayoutManager.findViewByPosition(i)) == null) {
            return;
        }
        scrollBy(((viewFindViewByPosition.getWidth() / 2) + viewFindViewByPosition.getLeft()) - (getWidth() / 2), 0);
    }

    public final void O_0003(int i) {
        View viewFindViewByPosition;
        CustomLayoutManager customLayoutManager = (CustomLayoutManager) getLayoutManager();
        if (customLayoutManager == null || (viewFindViewByPosition = customLayoutManager.findViewByPosition(i)) == null) {
            return;
        }
        scrollBy(0, ((viewFindViewByPosition.getHeight() / 2) + viewFindViewByPosition.getTop()) - (getHeight() / 2));
    }

    public final void O_0006(int i) {
        CustomLayoutManager customLayoutManager = (CustomLayoutManager) getLayoutManager();
        if (customLayoutManager == null || i == -1) {
            return;
        }
        customLayoutManager.scrollToPositionWithOffset(i, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        View viewFindViewByPosition;
        if (hasFocus() || this.f3336O_0003 < 0 || (viewFindViewByPosition = getLayoutManager().findViewByPosition(this.f3336O_0003)) == null) {
            super.addFocusables(arrayList, i, i2);
        } else if (viewFindViewByPosition.isFocusable()) {
            arrayList.add(viewFindViewByPosition);
        } else {
            super.addFocusables(arrayList, i, i2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        View viewFocusSearch = super.focusSearch(view, i);
        if (view != null && viewFocusSearch != null && findContainingItemView(viewFocusSearch) == null) {
            if (!this.f3334O_0001 && (i == 130 || i == 33)) {
                return view;
            }
            if (!this.f3335O_0002 && (i == 17 || i == 66)) {
                return view;
            }
        }
        return viewFocusSearch;
    }

    public int getItemCount() {
        if (getAdapter() != null) {
            return getAdapter().getItemCount();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void onChildAttachedToWindow(View view) {
        if (view.isFocusable() && view.getOnFocusChangeListener() == null) {
            view.setOnFocusChangeListener(this);
        }
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        O_0009 o_0009;
        if (view != null) {
            int childAdapterPosition = getChildAdapterPosition(view);
            boolean z2 = view instanceof RecyclerView;
            if (!z2) {
                view.setSelected(z);
            }
            if (!z || z2 || (o_0009 = this.f3337O_0006) == null) {
                return;
            }
            o_0009.O_0001(childAdapterPosition);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        int i3 = this.f3338O_0005;
        if (i3 != 0 && i2 > (iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE))) {
            i2 = iMakeMeasureSpec;
        }
        super.onMeasure(i, i2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        hasFocus();
        super.requestChildFocus(view, view2);
        this.f3336O_0003 = getChildViewHolder(view).getAdapterPosition();
    }

    public void setCanFocusOutHorizontal(boolean z) {
        this.f3335O_0002 = z;
    }

    public void setCanFocusOutVertical(boolean z) {
        this.f3334O_0001 = z;
    }

    public void setOnItemListener(O_0009 o_0009) {
        this.f3337O_0006 = o_0009;
    }

    public void setSelection(int i) {
        post(new O_0013(this, i, 7));
    }

    public void setmCurrentFocusPosition(int i) {
        this.f3336O_0003 = i;
    }

    public void setFocusLostListener(O_0005 o_0005) {
    }

    public void setGainFocusListener(O_0006 o_0006) {
    }
}
