package p_0076;

import android.text.TextUtils;
import androidx.media3.common.text.Cue;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0005 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f988O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ String f989O_0002;

    public /* synthetic */ O_0005(String str, int i) {
        this.f988O_0001 = i;
        this.f989O_0002 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f988O_0001) {
            case 0:
                String str = this.f989O_0002;
                if (!TextUtils.isEmpty(str)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new Cue.Builder().setText(str).build());
                    LivePlayActivity.f2960O_0092.setCues(arrayList);
                    LivePlayActivity.f2960O_0092.setVisibility(0);
                } else {
                    LivePlayActivity.f2960O_0092.setVisibility(8);
                }
                break;
            default:
                p_0056.O_0005.O_0001(this.f989O_0002, null);
                break;
        }
    }
}
