package p_0089;

import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class O_0001 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public static final /* synthetic */ int f1608O_0001 = 0;

    static {
        Pattern.compile("^http.*\\.(js|txt|json|m3u)$", 10);
    }

    public static void O_0001(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        O_0001(file2);
                    }
                }
                file.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
