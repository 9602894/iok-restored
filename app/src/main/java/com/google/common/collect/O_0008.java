package com.google.common.collect;

import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class O_0008 implements Iterator {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3397O_0001 = 0;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Iterator f3398O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public Object f3399O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f3400O_0006;

    public O_0008(O_0015 o_0015) {
        this.f3400O_0006 = o_0015;
        Collection collection = o_0015.f3412O_0002;
        this.f3399O_0003 = collection;
        this.f3398O_0002 = O_0019.access$100(collection);
    }

    public void O_0001() {
        O_0015 o_0015 = (O_0015) this.f3400O_0006;
        o_0015.O_0002();
        if (o_0015.f3412O_0002 != ((Collection) this.f3399O_0003)) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3397O_0001) {
            case 0:
                break;
            case 1:
                break;
            default:
                O_0001();
                break;
        }
        return this.f3398O_0002.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3397O_0001) {
            case 0:
                Map.Entry entry = (Map.Entry) this.f3398O_0002.next();
                this.f3399O_0003 = (Collection) entry.getValue();
                return ((O_0010) this.f3400O_0006).O_0001(entry);
            case 1:
                Map.Entry entry2 = (Map.Entry) this.f3398O_0002.next();
                this.f3399O_0003 = entry2;
                return entry2.getKey();
            default:
                O_0001();
                return this.f3398O_0002.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3397O_0001) {
            case 0:
                org.eclipse.jetty.util.O_0007.O_0013(((Collection) this.f3399O_0003) != null, "no calls to next() since the last call to remove()");
                this.f3398O_0002.remove();
                O_0019.access$220(((O_0010) this.f3400O_0006).f3404O_0006, ((Collection) this.f3399O_0003).size());
                ((Collection) this.f3399O_0003).clear();
                this.f3399O_0003 = null;
                break;
            case 1:
                org.eclipse.jetty.util.O_0007.O_0013(((Map.Entry) this.f3399O_0003) != null, "no calls to next() since the last call to remove()");
                Collection collection = (Collection) ((Map.Entry) this.f3399O_0003).getValue();
                this.f3398O_0002.remove();
                O_0019.access$220(((O_0007) this.f3400O_0006).f3405O_0002, collection.size());
                collection.clear();
                this.f3399O_0003 = null;
                break;
            default:
                this.f3398O_0002.remove();
                O_0015 o_0015 = (O_0015) this.f3400O_0006;
                O_0019.access$210(o_0015.f3415O_0005);
                o_0015.O_0003();
                break;
        }
    }

    public O_0008(O_0015 o_0015, Iterator it) {
        this.f3400O_0006 = o_0015;
        this.f3399O_0003 = o_0015.f3412O_0002;
        this.f3398O_0002 = it;
    }

    public O_0008(O_0007 o_0007, Iterator it) {
        this.f3398O_0002 = it;
        this.f3400O_0006 = o_0007;
    }

    public O_0008(O_0010 o_0010) {
        this.f3400O_0006 = o_0010;
        this.f3398O_0002 = o_0010.f3403O_0003.entrySet().iterator();
    }
}
