package org.eclipse.jetty.client;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final String f4214O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final int f4215O_0002;

    public O_0003(String str, int i) {
        if (str == null) {
            throw new IllegalArgumentException("Host is null");
        }
        this.f4214O_0001 = str.trim();
        this.f4215O_0002 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O_0003.class != obj.getClass()) {
            return false;
        }
        O_0003 o_0003 = (O_0003) obj;
        return this.f4214O_0001.equals(o_0003.f4214O_0001) && this.f4215O_0002 == o_0003.f4215O_0002;
    }

    public final int hashCode() {
        return (this.f4214O_0001.hashCode() * 31) + this.f4215O_0002;
    }

    public final String toString() {
        return this.f4214O_0001 + ":" + this.f4215O_0002;
    }
}
