package p_0015;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class O_0038 implements Appendable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Appendable f367O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public boolean f368O_0002 = true;

    public O_0038(Appendable appendable) {
        this.f367O_0001 = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c) throws IOException {
        boolean z = this.f368O_0002;
        Appendable appendable = this.f367O_0001;
        if (z) {
            this.f368O_0002 = false;
            appendable.append("  ");
        }
        this.f368O_0002 = c == '\n';
        appendable.append(c);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z = this.f368O_0002;
        Appendable appendable = this.f367O_0001;
        boolean z2 = false;
        if (z) {
            this.f368O_0002 = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i2 - 1) == '\n') {
            z2 = true;
        }
        this.f368O_0002 = z2;
        appendable.append(charSequence, i, i2);
        return this;
    }
}
