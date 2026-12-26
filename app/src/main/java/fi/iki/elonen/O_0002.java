package fi.iki.elonen;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0002 {

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public static final Pattern f3954O_0005 = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public static final Pattern f3955O_0009 = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public static final Pattern f3956O_0008 = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f3957O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final String f3958O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final String f3959O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final String f3960O_0006;

    public O_0002(String str) {
        this.f3957O_0001 = str;
        if (str != null) {
            Matcher matcher = f3954O_0005.matcher(str);
            this.f3958O_0002 = matcher.find() ? matcher.group(1) : "";
            Matcher matcher2 = f3955O_0009.matcher(str);
            this.f3959O_0003 = matcher2.find() ? matcher2.group(2) : null;
        } else {
            this.f3958O_0002 = "";
            this.f3959O_0003 = "UTF-8";
        }
        if (!"multipart/form-data".equalsIgnoreCase(this.f3958O_0002)) {
            this.f3960O_0006 = null;
        } else {
            Matcher matcher3 = f3956O_0008.matcher(str);
            this.f3960O_0006 = matcher3.find() ? matcher3.group(2) : null;
        }
    }

    public final String O_0001() {
        String str = this.f3959O_0003;
        return str == null ? "US-ASCII" : str;
    }
}
