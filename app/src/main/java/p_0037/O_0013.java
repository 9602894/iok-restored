package p_0037;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.res.ResourcesCompat;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.player.ku9pz.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0013 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1118O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ int f1119O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ Object f1120O_0003;

    public /* synthetic */ O_0013(Object obj, int i, int i2) {
        this.f1118O_0001 = i2;
        this.f1120O_0003 = obj;
        this.f1119O_0002 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1118O_0001) {
            case 0:
                O_0011 o_0011 = (O_0011) this.f1120O_0003;
                int i = o_0011.f1124O_0001;
                o_0011.f1124O_0001 = this.f1119O_0002;
                if (i != -1) {
                    o_0011.notifyItemChanged(i);
                }
                int i2 = o_0011.f1124O_0001;
                if (i2 != -1) {
                    o_0011.notifyItemChanged(i2);
                }
                break;
            case 1:
                O_0043 o_0043 = (O_0043) this.f1120O_0003;
                int i3 = o_0043.f1171O_0001;
                o_0043.f1171O_0001 = this.f1119O_0002;
                if (i3 != -1) {
                    o_0043.notifyItemChanged(i3);
                }
                int i4 = o_0043.f1171O_0001;
                if (i4 != -1) {
                    o_0043.notifyItemChanged(i4);
                }
                break;
            case 2:
                O_0053 o_0053 = (O_0053) this.f1120O_0003;
                int i5 = o_0053.f1183O_0001;
                o_0053.f1183O_0001 = this.f1119O_0002;
                if (i5 != -1) {
                    o_0053.notifyItemChanged(i5);
                }
                int i6 = o_0053.f1183O_0001;
                if (i6 != -1) {
                    o_0053.notifyItemChanged(i6);
                }
                break;
            case 3:
                O_0061 o_0061 = (O_0061) this.f1120O_0003;
                int i7 = o_0061.f1196O_0001;
                o_0061.f1196O_0001 = this.f1119O_0002;
                if (i7 != -1) {
                    o_0061.notifyItemChanged(i7);
                }
                int i8 = o_0061.f1196O_0001;
                if (i8 != -1) {
                    o_0061.notifyItemChanged(i8);
                }
                break;
            case 4:
                O_0076 o_0076 = (O_0076) this.f1120O_0003;
                int i9 = o_0076.f1220O_0001;
                o_0076.f1220O_0001 = this.f1119O_0002;
                if (i9 != -1) {
                    o_0076.notifyItemChanged(i9);
                }
                int i10 = o_0076.f1220O_0001;
                if (i10 != -1) {
                    o_0076.notifyItemChanged(i10);
                }
                break;
            case 5:
                O_0042 o_0042 = (O_0042) this.f1120O_0003;
                int i11 = o_0042.f1233O_0002;
                o_0042.f1233O_0002 = this.f1119O_0002;
                if (i11 != -1) {
                    o_0042.notifyItemChanged(i11);
                }
                int i12 = o_0042.f1233O_0002;
                if (i12 != -1) {
                    o_0042.notifyItemChanged(i12);
                }
                break;
            case 6:
                O_0044 o_0044 = (O_0044) this.f1120O_0003;
                int i13 = o_0044.f1250O_0001;
                o_0044.f1250O_0001 = this.f1119O_0002;
                if (i13 != -1) {
                    o_0044.notifyItemChanged(i13);
                }
                int i14 = o_0044.f1250O_0001;
                if (i14 != -1) {
                    o_0044.notifyItemChanged(i14);
                }
                break;
            case 7:
                CustomRecyclerView.O_0001((CustomRecyclerView) this.f1120O_0003, this.f1119O_0002);
                break;
            case 8:
                Object obj = this.f1120O_0003;
                int i15 = this.f1119O_0002;
                App app = App.f2953O_0001;
                if (p_0023.O_0011.f1423O_0055 != null) {
                    p_0023.O_0011.f1423O_0055.cancel();
                    p_0023.O_0011.f1423O_0055 = null;
                }
                View viewInflate = LayoutInflater.from(app).inflate(R.layout.dialog_toast_stytle, (ViewGroup) null);
                TextView textView = (TextView) viewInflate.findViewById(R.id.ToastText);
                ImageView imageView = (ImageView) viewInflate.findViewById(R.id.ToastStytle);
                LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.ToastDrawable);
                textView.setText(obj + "");
                if (i15 == 0) {
                    linearLayout.setBackgroundResource(R.drawable.shape_toast_success_drawable);
                    textView.setTextColor(Color.parseColor("#ff67c23a"));
                    imageView.setImageResource(R.drawable.icon_toast_success);
                } else if (i15 == 1) {
                    linearLayout.setBackgroundResource(R.drawable.shape_toast_erreo_drawable);
                    textView.setTextColor(Color.parseColor("#fff56c6c"));
                    imageView.setImageResource(R.drawable.icon_toast_error);
                } else if (i15 == 2) {
                    linearLayout.setBackgroundResource(R.drawable.shape_toast_hint_drawable);
                    textView.setTextColor(Color.parseColor("#ffe6a23c"));
                    imageView.setImageResource(R.drawable.icon_toast_hint);
                }
                Toast toast = new Toast(app);
                toast.setDuration(0);
                toast.setView(viewInflate);
                p_0023.O_0011.f1423O_0055 = toast;
                p_0023.O_0011.f1423O_0055.show();
                break;
            case 9:
                ((ResourcesCompat.FontCallback) this.f1120O_0003).lambda$callbackFailAsync$1(this.f1119O_0002);
                break;
            case 10:
                ((AudioRendererEventListener.EventDispatcher) this.f1120O_0003).lambda$audioSessionIdChanged$12(this.f1119O_0002);
                break;
            case 11:
                O_0007 o_0007 = (O_0007) this.f1120O_0003;
                int i16 = o_0007.f1321O_0003;
                o_0007.f1321O_0003 = this.f1119O_0002;
                if (i16 != -1) {
                    o_0007.notifyItemChanged(i16);
                }
                int i17 = o_0007.f1321O_0003;
                if (i17 != -1) {
                    o_0007.notifyItemChanged(i17);
                }
                break;
            case 12:
                O_0067 o_0067 = ((com.github.tvbox.osc.ui.dialog.O_0060) this.f1120O_0003).f3308O_0002;
                int i18 = o_0067.f1301O_0002;
                o_0067.f1301O_0002 = this.f1119O_0002;
                if (i18 != -1) {
                    o_0067.notifyItemChanged(i18);
                }
                int i19 = o_0067.f1301O_0002;
                if (i19 != -1) {
                    o_0067.notifyItemChanged(i19);
                }
                break;
            default:
                O_0048 o_0048 = ((com.github.tvbox.osc.ui.dialog.O_0037) this.f1120O_0003).f3310O_0002;
                int i20 = o_0048.f1309O_0003;
                o_0048.f1309O_0003 = this.f1119O_0002;
                if (i20 != -1) {
                    o_0048.notifyItemChanged(i20);
                }
                int i21 = o_0048.f1309O_0003;
                if (i21 != -1) {
                    o_0048.notifyItemChanged(i21);
                }
                break;
        }
    }
}
