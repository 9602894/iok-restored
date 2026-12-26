package p_0041;

import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class O_0005 {

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static Integer f790O_0006;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ImageView f791O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ArrayList f792O_0002 = new ArrayList();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public O_0006 f793O_0003;

    public O_0005(ImageView imageView) {
        this.f791O_0001 = imageView;
    }

    public final int O_0001(int i, int i2, int i3) {
        int i4 = i2 - i3;
        if (i4 > 0) {
            return i4;
        }
        int i5 = i - i3;
        if (i5 > 0) {
            return i5;
        }
        ImageView imageView = this.f791O_0001;
        if (imageView.isLayoutRequested() || i2 != -2) {
            return 0;
        }
        if (Log.isLoggable("CustomViewTarget", 4)) {
            Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
        }
        Context context = imageView.getContext();
        if (f790O_0006 == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            p_0032.O_0010.O_0003(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f790O_0006 = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f790O_0006.intValue();
    }
}
