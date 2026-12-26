package p_0018;

/* JADX INFO: loaded from: classes.dex */
public final class O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f501O_0001;

    public O_0004(String str) {
        this.f501O_0001 = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof O_0004) {
            return this.f501O_0001.equals(((O_0004) obj).f501O_0001);
        }
        return false;
    }

    public final int hashCode() {
        return this.f501O_0001.hashCode();
    }

    public final String toString() {
        return p_0008.O_0001.O_0015(new StringBuilder("StringHeaderFactory{value='"), this.f501O_0001, "'}");
    }
}
