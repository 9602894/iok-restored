package p_0038;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements O_0005, O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final Object f738O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final O_0005 f739O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile O_0003 f740O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public volatile O_0003 f741O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public O_0006 f742O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0006 f743O_0009;

    public O_0002(Object obj, O_0005 o_0005) {
        O_0006 o_0006 = O_0006.CLEARED;
        this.f742O_0005 = o_0006;
        this.f743O_0009 = o_0006;
        this.f738O_0001 = obj;
        this.f739O_0002 = o_0005;
    }

    @Override // p_0038.O_0005, p_0038.O_0003
    public final boolean O_0001() {
        boolean z;
        synchronized (this.f738O_0001) {
            try {
                z = this.f740O_0003.O_0001() || this.f741O_0006.O_0001();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [p_0038.O_0005, java.lang.Object] */
    @Override // p_0038.O_0005
    public final void O_0002(O_0003 o_0003) {
        synchronized (this.f738O_0001) {
            try {
                if (o_0003.equals(this.f741O_0006)) {
                    this.f743O_0009 = O_0006.FAILED;
                    var r3 = this.f739O_0002;
                    if (r3 != null) {
                        r3.O_0002(this);
                    }
                    return;
                }
                this.f742O_0005 = O_0006.FAILED;
                O_0006 o_0006 = this.f743O_0009;
                O_0006 o_00062 = O_0006.RUNNING;
                if (o_0006 != o_00062) {
                    this.f743O_0009 = o_00062;
                    this.f741O_0006.O_0007();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0038.O_0003
    public final boolean O_0003(O_0003 o_0003) {
        if (!(o_0003 instanceof O_0002)) {
            return false;
        }
        O_0002 o_0002 = (O_0002) o_0003;
        return this.f740O_0003.O_0003(o_0002.f740O_0003) && this.f741O_0006.O_0003(o_0002.f741O_0006);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p_0038.O_0005, java.lang.Object] */
    @Override // p_0038.O_0005
    public final boolean O_0006(O_0003 o_0003) {
        boolean z;
        boolean zEquals;
        O_0006 o_0006;
        synchronized (this.f738O_0001) {
            var r1 = this.f739O_0002;
            z = false;
            if (r1 == null || r1.O_0006(this)) {
                O_0006 o_00062 = this.f742O_0005;
                O_0006 o_00063 = O_0006.FAILED;
                if (o_00062 != o_00063) {
                    zEquals = o_0003.equals(this.f740O_0003);
                } else {
                    zEquals = o_0003.equals(this.f741O_0006) && ((o_0006 = this.f743O_0009) == O_0006.SUCCESS || o_0006 == o_00063);
                }
                if (zEquals) {
                    z = true;
                }
            }
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p_0038.O_0005, java.lang.Object] */
    @Override // p_0038.O_0005
    public final boolean O_0005(O_0003 o_0003) {
        boolean z;
        synchronized (this.f738O_0001) {
            var r1 = this.f739O_0002;
            z = (r1 == null || r1.O_0005(this)) && o_0003.equals(this.f740O_0003);
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final boolean O_0009() {
        boolean z;
        synchronized (this.f738O_0001) {
            try {
                O_0006 o_0006 = this.f742O_0005;
                O_0006 o_00062 = O_0006.CLEARED;
                z = o_0006 == o_00062 && this.f743O_0009 == o_00062;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [p_0038.O_0005, java.lang.Object] */
    @Override // p_0038.O_0005
    public final void O_0008(O_0003 o_0003) {
        synchronized (this.f738O_0001) {
            try {
                if (o_0003.equals(this.f740O_0003)) {
                    this.f742O_0005 = O_0006.SUCCESS;
                } else if (o_0003.equals(this.f741O_0006)) {
                    this.f743O_0009 = O_0006.SUCCESS;
                }
                var r3 = this.f739O_0002;
                if (r3 != null) {
                    r3.O_0008(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [p_0038.O_0005, java.lang.Object] */
    @Override // p_0038.O_0005
    public final boolean O_0010(O_0003 o_0003) {
        boolean z;
        synchronized (this.f738O_0001) {
            var r0 = this.f739O_0002;
            z = r0 == null || r0.O_0010(this);
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final void O_0007() {
        synchronized (this.f738O_0001) {
            try {
                O_0006 o_0006 = this.f742O_0005;
                O_0006 o_00062 = O_0006.RUNNING;
                if (o_0006 != o_00062) {
                    this.f742O_0005 = o_00062;
                    this.f740O_0003.O_0007();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0038.O_0003
    public final boolean O_0012() {
        boolean z;
        synchronized (this.f738O_0001) {
            try {
                O_0006 o_0006 = this.f742O_0005;
                O_0006 o_00062 = O_0006.SUCCESS;
                z = o_0006 == o_00062 || this.f743O_0009 == o_00062;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final void clear() {
        synchronized (this.f738O_0001) {
            try {
                O_0006 o_0006 = O_0006.CLEARED;
                this.f742O_0005 = o_0006;
                this.f740O_0003.clear();
                if (this.f743O_0009 != o_0006) {
                    this.f743O_0009 = o_0006;
                    this.f741O_0006.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [p_0038.O_0005, java.lang.Object] */
    @Override // p_0038.O_0005
    public final O_0005 getRoot() {
        O_0005 root;
        synchronized (this.f738O_0001) {
            try {
                var r1 = this.f739O_0002;
                root = r1 != null ? r1.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // p_0038.O_0003
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f738O_0001) {
            try {
                O_0006 o_0006 = this.f742O_0005;
                O_0006 o_00062 = O_0006.RUNNING;
                z = o_0006 == o_00062 || this.f743O_0009 == o_00062;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final void pause() {
        synchronized (this.f738O_0001) {
            try {
                O_0006 o_0006 = this.f742O_0005;
                O_0006 o_00062 = O_0006.RUNNING;
                if (o_0006 == o_00062) {
                    this.f742O_0005 = O_0006.PAUSED;
                    this.f740O_0003.pause();
                }
                if (this.f743O_0009 == o_00062) {
                    this.f743O_0009 = O_0006.PAUSED;
                    this.f741O_0006.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
