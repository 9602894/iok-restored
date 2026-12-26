package p_0056;

import android.graphics.Bitmap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0002 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1596O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Bitmap f1597O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ String f1598O_0003;

    public /* synthetic */ O_0002(Bitmap bitmap, String str, int i) {
        this.f1596O_0001 = i;
        this.f1597O_0002 = bitmap;
        this.f1598O_0003 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f1598O_0003;
        Bitmap bitmap = this.f1597O_0002;
        switch (this.f1596O_0001) {
            case 0:
                HashMap map = O_0005.f1601O_0001;
                File file = new File(p_0023.O_0001.f1331O_0008);
                if (!file.exists()) {
                    file.mkdirs();
                }
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(file, p_0008.O_0001.O_0015(new StringBuilder(), str, ".png")));
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                        return;
                    } catch (Throwable th) {
                        try {
                            fileOutputStream.close();
                            break;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    return;
                }
            default:
                O_0005.O_0001(str, bitmap);
                return;
        }
    }
}
