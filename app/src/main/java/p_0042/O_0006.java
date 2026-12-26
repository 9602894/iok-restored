package p_0042;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 implements Comparator {
    public O_0006(int arg0) {}


    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f1061O_0001;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f1061O_0001) {
            case 0:
                File file = (File) obj;
                File file2 = (File) obj2;
                if (file.isDirectory() && file2.isFile()) {
                    return -1;
                }
                if (file.isFile() && file2.isDirectory()) {
                    return 1;
                }
                return file.getName().compareTo(file2.getName());
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                boolean zMatches = str.matches("\\d+#.*");
                boolean zMatches2 = str2.matches("\\d+#.*");
                if (zMatches && zMatches2) {
                    int i = Integer.parseInt(str.split("#")[0]);
                    int i2 = Integer.parseInt(str2.split("#")[0]);
                    return i == i2 ? str.split("#")[1].compareTo(str2.split("#")[1]) : Integer.compare(i, i2);
                }
                if (zMatches) {
                    return -1;
                }
                if (zMatches2) {
                    return 1;
                }
                return str.compareTo(str2);
            case 2:
                return Long.compare(((p_0033.O_0003) obj).f902O_0010, ((p_0033.O_0003) obj2).f902O_0010);
            case 3:
                File file3 = (File) obj;
                File file4 = (File) obj2;
                if (file3.isDirectory() && file4.isFile()) {
                    return -1;
                }
                if (file3.isFile() && file4.isDirectory()) {
                    return 1;
                }
                return file4.getName().compareTo(file3.getName());
            default:
                return ((String) obj).compareToIgnoreCase((String) obj2);
        }
    }
}
