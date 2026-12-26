package p_0038;

/* JADX INFO: loaded from: classes.dex */
public final class O_0007 implements O_0005, O_0003 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final O_0005 f773O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f774O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public volatile O_0010 f775O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public volatile O_0003 f776O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public O_0006 f777O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public O_0006 f778O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public boolean f779O_0008;

    public O_0007(Object obj, O_0005 o_0005) {
        O_0006 o_0006 = O_0006.CLEARED;
        this.f777O_0005 = o_0006;
        this.f778O_0009 = o_0006;
        this.f774O_0002 = obj;
        this.f773O_0001 = o_0005;
    }

    @Override // p_0038.O_0005, p_0038.O_0003
    public final boolean O_0001() {
        boolean z;
        synchronized (this.f774O_0002) {
            try {
                z = this.f776O_0006.O_0001() || this.f775O_0003.O_0001();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0038.O_0005
    public final void O_0002(O_0003 o_0003) {
        synchronized (this.f774O_0002) {
            try {
                if (!o_0003.equals(this.f775O_0003)) {
                    this.f778O_0009 = O_0006.FAILED;
                    return;
                }
                this.f777O_0005 = O_0006.FAILED;
                O_0005 o_0005 = this.f773O_0001;
                if (o_0005 != null) {
                    o_0005.O_0002(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0038.O_0003
    public final boolean O_0003(O_0003 o_0003) {
        if (!(o_0003 instanceof O_0007)) {
            return false;
        }
        O_0007 o_0007 = (O_0007) o_0003;
        if (this.f775O_0003 == null) {
            if (o_0007.f775O_0003 != null) {
                return false;
            }
        } else if (!this.f775O_0003.O_0003(o_0007.f775O_0003)) {
            return false;
        }
        if (this.f776O_0006 == null) {
            if (o_0007.f776O_0006 != null) {
                return false;
            }
        } else if (!this.f776O_0006.O_0003(o_0007.f776O_0006)) {
            return false;
        }
        return true;
    }

    @Override // p_0038.O_0005
    public final boolean O_0006(O_0003 o_0003) {
        boolean z;
        synchronized (this.f774O_0002) {
            try {
                O_0005 o_0005 = this.f773O_0001;
                z = (o_0005 == null || o_0005.O_0006(this)) && o_0003.equals(this.f775O_0003) && !O_0001();
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0038.O_0005
    public final boolean O_0005(O_0003 o_0003) {
        boolean z;
        synchronized (this.f774O_0002) {
            try {
                O_0005 o_0005 = this.f773O_0001;
                z = (o_0005 == null || o_0005.O_0005(this)) && o_0003.equals(this.f775O_0003) && this.f777O_0005 != O_0006.PAUSED;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final boolean O_0009() {
        boolean z;
        synchronized (this.f774O_0002) {
            z = this.f777O_0005 == O_0006.CLEARED;
        }
        return z;
    }

    @Override // p_0038.O_0005
    public final void O_0008(O_0003 o_0003) {
        synchronized (this.f774O_0002) {
            try {
                if (o_0003.equals(this.f776O_0006)) {
                    this.f778O_0009 = O_0006.SUCCESS;
                    return;
                }
                this.f777O_0005 = O_0006.SUCCESS;
                O_0005 o_0005 = this.f773O_0001;
                if (o_0005 != null) {
                    o_0005.O_0008(this);
                }
                if (!this.f778O_0009.isComplete()) {
                    this.f776O_0006.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p_0038.O_0005
    public final boolean O_0010(O_0003 o_0003) {
        boolean z;
        synchronized (this.f774O_0002) {
            try {
                O_0005 o_0005 = this.f773O_0001;
                z = (o_0005 == null || o_0005.O_0010(this)) && (o_0003.equals(this.f775O_0003) || this.f777O_0005 != O_0006.SUCCESS);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final void O_0007() {
        synchronized (this.f774O_0002) {
            try {
                this.f779O_0008 = true;
                try {
                    if (this.f777O_0005 != O_0006.SUCCESS) {
                        O_0006 o_0006 = this.f778O_0009;
                        O_0006 o_00062 = O_0006.RUNNING;
                        if (o_0006 != o_00062) {
                            this.f778O_0009 = o_00062;
                            this.f776O_0006.O_0007();
                        }
                    }
                    if (this.f779O_0008) {
                        O_0006 o_00063 = this.f777O_0005;
                        O_0006 o_00064 = O_0006.RUNNING;
                        if (o_00063 != o_00064) {
                            this.f777O_0005 = o_00064;
                            this.f775O_0003.O_0007();
                        }
                    }
                    this.f779O_0008 = false;
                } catch (Throwable th) {
                    this.f779O_0008 = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p_0038.O_0003
    public final boolean O_0012() {
        boolean z;
        synchronized (this.f774O_0002) {
            z = this.f777O_0005 == O_0006.SUCCESS;
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final void clear() {
        synchronized (this.f774O_0002) {
            this.f779O_0008 = false;
            O_0006 o_0006 = O_0006.CLEARED;
            this.f777O_0005 = o_0006;
            this.f778O_0009 = o_0006;
            this.f776O_0006.clear();
            this.f775O_0003.clear();
        }
    }

    @Override // p_0038.O_0005
    public final O_0005 getRoot() {
        O_0005 root;
        synchronized (this.f774O_0002) {
            try {
                O_0005 o_0005 = this.f773O_0001;
                root = o_0005 != null ? o_0005.getRoot() : this;
            } catch (Throwable th) {
                throw th;
            }
        }
        return root;
    }

    @Override // p_0038.O_0003
    public final boolean isRunning() {
        boolean z;
        synchronized (this.f774O_0002) {
            z = this.f777O_0005 == O_0006.RUNNING;
        }
        return z;
    }

    @Override // p_0038.O_0003
    public final void pause() {
        synchronized (this.f774O_0002) {
            try {
                if (!this.f778O_0009.isComplete()) {
                    this.f778O_0009 = O_0006.PAUSED;
                    this.f776O_0006.pause();
                }
                if (!this.f777O_0005.isComplete()) {
                    this.f777O_0005 = O_0006.PAUSED;
                    this.f775O_0003.pause();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
