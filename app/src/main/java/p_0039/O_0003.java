package p_0039;

import android.content.Context;
import android.view.SurfaceHolder;
import xyz.doikki.videoplayer.render.IRenderView;
import xyz.doikki.videoplayer.render.MeasureHelper;
import xyz.doikki.videoplayer.render.RenderViewFactory;

/* JADX INFO: loaded from: classes.dex */
public final class O_0003 extends RenderViewFactory {
    @Override // xyz.doikki.videoplayer.render.RenderViewFactory
    public final IRenderView createRenderView(Context context) {
        O_0002 o_0002 = new O_0002(context);
        o_0002.f1046O_0001 = new MeasureHelper();
        SurfaceHolder holder = o_0002.getHolder();
        o_0002.f1048O_0003 = holder;
        holder.addCallback(o_0002);
        holder.setFormat(1);
        return o_0002;
    }
}
