package p_0041;

import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f788O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final WeakReference f789O_0002;

    public O_0006(O_0005 o_0005) {
        this.f789O_0002 = new WeakReference(o_0005);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        try {
            return onPreDrawImpl();
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private boolean onPreDrawImpl() throws Throwable {
        switch (this.f788O_0001) {
            case 0:
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                O_0005 o_0005 = (O_0005) this.f789O_0002.get();
                if (o_0005 != null) {
                    ArrayList arrayList = o_0005.f792O_0002;
                    if (!arrayList.isEmpty()) {
                        ImageView imageView = o_0005.f791O_0001;
                        int paddingRight = imageView.getPaddingRight() + imageView.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        int iO_0001 = o_0005.O_0001(imageView.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
                        int paddingBottom = imageView.getPaddingBottom() + imageView.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                        int iO_00012 = o_0005.O_0001(imageView.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
                        if (iO_0001 > 0 || iO_0001 == Integer.MIN_VALUE) {
                            if (iO_00012 > 0 || iO_00012 == Integer.MIN_VALUE) {
                                Iterator it = new ArrayList(arrayList).iterator();
                                while (it.hasNext()) {
                                    ((p_0038.O_0010) ((O_0008) it.next())).O_0004(iO_0001, iO_00012);
                                }
                                ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
                                if (viewTreeObserver.isAlive()) {
                                    viewTreeObserver.removeOnPreDrawListener(o_0005.f793O_0003);
                                }
                                o_0005.f793O_0003 = null;
                                arrayList.clear();
                            }
                        }
                        break;
                    }
                }
                break;
            default:
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                O_0007 o_0007 = (O_0007) this.f789O_0002.get();
                if (o_0007 != null) {
                    ArrayList arrayList2 = o_0007.f799O_0002;
                    if (!arrayList2.isEmpty()) {
                        ImageView imageView2 = o_0007.f798O_0001;
                        int paddingRight2 = imageView2.getPaddingRight() + imageView2.getPaddingLeft();
                        ViewGroup.LayoutParams layoutParams3 = imageView2.getLayoutParams();
                        int iO_00013 = o_0007.O_0001(imageView2.getWidth(), layoutParams3 != null ? layoutParams3.width : 0, paddingRight2);
                        int paddingBottom2 = imageView2.getPaddingBottom() + imageView2.getPaddingTop();
                        ViewGroup.LayoutParams layoutParams4 = imageView2.getLayoutParams();
                        int iO_00014 = o_0007.O_0001(imageView2.getHeight(), layoutParams4 != null ? layoutParams4.height : 0, paddingBottom2);
                        if (iO_00013 > 0 || iO_00013 == Integer.MIN_VALUE) {
                            if (iO_00014 > 0 || iO_00014 == Integer.MIN_VALUE) {
                                Iterator it2 = new ArrayList(arrayList2).iterator();
                                while (it2.hasNext()) {
                                    ((p_0038.O_0010) ((O_0008) it2.next())).O_0004(iO_00013, iO_00014);
                                }
                                ViewTreeObserver viewTreeObserver2 = imageView2.getViewTreeObserver();
                                if (viewTreeObserver2.isAlive()) {
                                    viewTreeObserver2.removeOnPreDrawListener(o_0007.f800O_0003);
                                }
                                o_0007.f800O_0003 = null;
                                arrayList2.clear();
                            }
                        }
                        break;
                    }
                }
                break;
        }
        return true;
    }

    public O_0006(O_0007 o_0007) {
        this.f789O_0002 = new WeakReference(o_0007);
    }
}
