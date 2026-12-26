package com.google.common.collect;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0288 implements O_0097 {
    public boolean equals(@CheckForNull Object obj) {
        if (!(obj instanceof O_0097)) {
            return false;
        }
        O_0097 o_0097 = (O_0097) obj;
        return getCount() == o_0097.getCount() && com.bumptech.glide.O_0006.O_0010(getElement(), o_0097.getElement());
    }

    public int hashCode() {
        Object element = getElement();
        return (element == null ? 0 : element.hashCode()) ^ getCount();
    }

    public String toString() {
        String strValueOf = String.valueOf(getElement());
        int count = getCount();
        if (count == 1) {
            return strValueOf;
        }
        return strValueOf + " x " + count;
    }
}
