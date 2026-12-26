package p_0032;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0006 extends ArrayMap {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public int f810O_0001;

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final void clear() {
        this.f810O_0001 = 0;
        super.clear();
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final int hashCode() {
        if (this.f810O_0001 == 0) {
            this.f810O_0001 = super.hashCode();
        }
        return this.f810O_0001;
    }

    @Override // androidx.collection.SimpleArrayMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f810O_0001 = 0;
        return super.put(obj, obj2);
    }

    @Override // androidx.collection.SimpleArrayMap
    public final void putAll(SimpleArrayMap simpleArrayMap) {
        this.f810O_0001 = 0;
        super.putAll(simpleArrayMap);
    }

    @Override // androidx.collection.SimpleArrayMap
    public final Object removeAt(int i) {
        this.f810O_0001 = 0;
        return super.removeAt(i);
    }

    @Override // androidx.collection.SimpleArrayMap
    public final Object setValueAt(int i, Object obj) {
        this.f810O_0001 = 0;
        return super.setValueAt(i, obj);
    }
}
