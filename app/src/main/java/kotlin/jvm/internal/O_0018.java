package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0018 {
    public static String O_0001(FunctionBase functionBase) {
        String string = functionBase.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
