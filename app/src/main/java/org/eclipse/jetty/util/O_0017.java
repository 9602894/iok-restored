package org.eclipse.jetty.util;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
// Jetty ArrayTrie. The decompiled trie put() was broken (index -1
// ArrayIndexOutOfBoundsException in <clinit> of HttpVersion, crashing
// the DLNA/cling threads), so this is a HashMap-backed implementation
// preserving the public API, including getBestEntry prefix lookup.
public final class O_0017 extends AbstractMap implements Externalizable {
    public static final boolean CASE_INSENSTIVE = true;
    protected static final int __HASH_WIDTH = 17;
    protected HashSet _entrySet;
    protected boolean _ignoreCase;
    protected O_0016 _nullEntry;
    protected Object _nullValue;
    protected O_0015 _root;
    protected Set _umEntrySet;
    protected int _width;
    private final HashMap<String, O_0015> _map = new HashMap<>();

    public O_0017() {
        this._width = 17;
        this._root = new O_0015();
        this._ignoreCase = false;
        this._nullEntry = null;
        this._nullValue = null;
        HashSet hashSet = new HashSet(3);
        this._entrySet = hashSet;
        this._umEntrySet = Collections.unmodifiableSet(hashSet);
    }

    public O_0017(boolean z) {
        this();
        this._ignoreCase = z;
    }

    public O_0017(boolean z, int i) {
        this();
        this._ignoreCase = z;
        this._width = i;
    }

    private String norm(String str) {
        return this._ignoreCase ? str.toLowerCase() : str;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        this._root = new O_0015();
        this._nullEntry = null;
        this._nullValue = null;
        this._entrySet.clear();
        this._map.clear();
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (obj == null) {
            return this._nullEntry != null;
        }
        return getEntry(obj.toString(), 0, obj.toString().length()) != null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        return this._umEntrySet;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        if (obj == null) {
            return this._nullValue;
        }
        return obj instanceof String ? get((String) obj) : get(obj.toString());
    }

    public Object get(String str) {
        if (str == null) {
            return this._nullValue;
        }
        Map.Entry entry = getEntry(str, 0, str.length());
        return entry == null ? null : entry.getValue();
    }

    public Map.Entry getBestEntry(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            return this._nullEntry;
        }
        String str = new String(bArr, i, i2);
        O_0015 best = null;
        for (O_0015 node : this._map.values()) {
            String key = node.f4488O_0005;
            if (key == null || key.length() > str.length()) {
                continue;
            }
            boolean match = this._ignoreCase
                    ? str.regionMatches(true, 0, key, 0, key.length())
                    : str.startsWith(key);
            if (match && (best == null || key.length() > best.f4488O_0005.length())) {
                best = node;
            }
        }
        return best;
    }

    public Map.Entry getEntry(String str, int i, int i2) {
        if (str == null) {
            return this._nullEntry;
        }
        return this._map.get(norm(str.substring(i, i + i2)));
    }

    public Map.Entry getEntry(char[] cArr, int i, int i2) {
        if (cArr == null) {
            return this._nullEntry;
        }
        return getEntry(new String(cArr, i, i2), 0, i2);
    }

    public int getWidth() {
        return this._width;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        return this._entrySet.isEmpty();
    }

    public boolean isIgnoreCase() {
        return this._ignoreCase;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        return obj == null ? put((String) null, obj2) : put(obj.toString(), obj2);
    }

    public Object put(String str, Object obj) {
        if (str == null) {
            Object obj2 = this._nullValue;
            this._nullValue = obj;
            if (this._nullEntry == null) {
                O_0016 o_0016 = new O_0016(this);
                this._nullEntry = o_0016;
                this._entrySet.add(o_0016);
            }
            return obj2;
        }
        String key = norm(str);
        O_0015 node = this._map.get(key);
        if (node == null) {
            node = new O_0015();
            node.f4484O_0001 = str.toCharArray();
            node.f4485O_0002 = str.toCharArray();
            this._map.put(key, node);
            this._entrySet.add(node);
            // Keep _root non-empty so setIgnoreCase checks behave.
            if (this._root.f4487O_0006 == null) {
                this._root.f4487O_0006 = new O_0015[this._width];
            }
        }
        Object old = node.f4489O_0009;
        node.f4488O_0005 = str;
        node.f4489O_0009 = obj;
        return old;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        return obj == null ? remove((String) null) : remove(obj.toString());
    }

    public Object remove(String str) {
        if (str == null) {
            Object obj = this._nullValue;
            O_0016 o_0016 = this._nullEntry;
            if (o_0016 != null) {
                this._entrySet.remove(o_0016);
                this._nullEntry = null;
                this._nullValue = null;
            }
            return obj;
        }
        O_0015 node = this._map.remove(norm(str));
        if (node == null) {
            return null;
        }
        this._entrySet.remove(node);
        Object old = node.f4489O_0009;
        node.f4489O_0009 = null;
        node.f4488O_0005 = null;
        return old;
    }

    public void setIgnoreCase(boolean z) {
        if (this._root.f4487O_0006 != null) {
            throw new IllegalStateException("Must be set before first put");
        }
        this._ignoreCase = z;
    }

    public void setWidth(int i) {
        this._width = i;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        return this._entrySet.size();
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException {
        boolean z = objectInput.readBoolean();
        HashMap map = null;
        try { map = (HashMap) objectInput.readObject(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        setIgnoreCase(z);
        putAll(map);
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        HashMap map = new HashMap(this);
        objectOutput.writeBoolean(this._ignoreCase);
        objectOutput.writeObject(map);
    }
}
