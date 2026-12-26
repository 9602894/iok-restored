package androidx.activity;

import android.view.View;
import kotlin.jvm.internal.O_0007;

/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeFullyDrawnReporterOwner {
    public static final FullyDrawnReporterOwner get(View view) {
        O_0007.O_0005(view, "<this>");
        return (FullyDrawnReporterOwner) kotlin.sequences.O_0007.O_0035(kotlin.sequences.O_0007.O_0050(kotlin.sequences.O_0007.O_0053(view, ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$1.INSTANCE), ViewTreeFullyDrawnReporterOwner$findViewTreeFullyDrawnReporterOwner$2.INSTANCE));
    }

    public static final void set(View view, FullyDrawnReporterOwner fullyDrawnReporterOwner) {
        O_0007.O_0005(view, "<this>");
        O_0007.O_0005(fullyDrawnReporterOwner, "fullyDrawnReporterOwner");
        view.setTag(R.id.report_drawn, fullyDrawnReporterOwner);
    }
}
