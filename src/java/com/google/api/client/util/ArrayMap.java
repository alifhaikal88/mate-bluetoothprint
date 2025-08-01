/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Objects
 *  java.lang.CloneNotSupportedException
 *  java.lang.Cloneable
 *  java.lang.IllegalArgumentException
 *  java.lang.IndexOutOfBoundsException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.AbstractMap
 *  java.util.AbstractSet
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.NoSuchElementException
 *  java.util.Set
 */
package com.google.api.client.util;

import com.google.api.client.util.Objects;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

public class ArrayMap<K, V>
extends AbstractMap<K, V>
implements Cloneable {
    private Object[] data;
    int size;

    public static <K, V> ArrayMap<K, V> create() {
        return new ArrayMap<K, V>();
    }

    public static <K, V> ArrayMap<K, V> create(int n2) {
        ArrayMap<K, V> arrayMap = ArrayMap.create();
        arrayMap.ensureCapacity(n2);
        return arrayMap;
    }

    private int getDataIndexOfKey(Object object) {
        int n2 = this.size << 1;
        Object[] arrobject = this.data;
        for (int i2 = 0; i2 < n2; i2 += 2) {
            Object object2 = arrobject[i2];
            if (!(object == null ? object2 == null : object.equals(object2))) continue;
            return i2;
        }
        return -2;
    }

    public static /* varargs */ <K, V> ArrayMap<K, V> of(Object ... arrobject) {
        ArrayMap<K, V> arrayMap = ArrayMap.create(1);
        int n2 = arrobject.length;
        if (1 != n2 % 2) {
            arrayMap.size = arrobject.length / 2;
            Object[] arrobject2 = new Object[n2];
            arrayMap.data = arrobject2;
            System.arraycopy((Object)arrobject, (int)0, (Object)arrobject2, (int)0, (int)n2);
            return arrayMap;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("missing value for last key: ");
        stringBuilder.append(arrobject[n2 - 1]);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private V removeFromDataIndexOfKey(int n2) {
        int n3 = this.size << 1;
        if (n2 >= 0) {
            if (n2 >= n3) {
                return null;
            }
            V v2 = this.valueAtDataIndex(n2 + 1);
            Object[] arrobject = this.data;
            int n4 = -2 + (n3 - n2);
            if (n4 != 0) {
                System.arraycopy((Object)arrobject, (int)(n2 + 2), (Object)arrobject, (int)n2, (int)n4);
            }
            this.size = -1 + this.size;
            this.setData(n3 - 2, null, null);
            return v2;
        }
        return null;
    }

    private void setData(int n2, K k2, V v2) {
        Object[] arrobject = this.data;
        arrobject[n2] = k2;
        arrobject[n2 + 1] = v2;
    }

    private void setDataCapacity(int n2) {
        if (n2 == 0) {
            this.data = null;
            return;
        }
        int n3 = this.size;
        Object[] arrobject = this.data;
        if (n3 == 0 || n2 != arrobject.length) {
            Object[] arrobject2 = new Object[n2];
            this.data = arrobject2;
            if (n3 != 0) {
                System.arraycopy((Object)arrobject, (int)0, (Object)arrobject2, (int)0, (int)(n3 << 1));
            }
        }
    }

    private V valueAtDataIndex(int n2) {
        if (n2 < 0) {
            return null;
        }
        return (V)this.data[n2];
    }

    public final void add(K k2, V v2) {
        this.set(this.size, k2, v2);
    }

    public void clear() {
        this.size = 0;
        this.data = null;
    }

    public ArrayMap<K, V> clone() {
        ArrayMap arrayMap;
        block3 : {
            Object[] arrobject;
            try {
                arrayMap = (ArrayMap)((Object)super.clone());
                arrobject = this.data;
                if (arrobject == null) break block3;
            }
            catch (CloneNotSupportedException cloneNotSupportedException) {
                return null;
            }
            int n2 = arrobject.length;
            Object[] arrobject2 = new Object[n2];
            arrayMap.data = arrobject2;
            System.arraycopy((Object)arrobject, (int)0, (Object)arrobject2, (int)0, (int)n2);
        }
        return arrayMap;
    }

    public final boolean containsKey(Object object) {
        return -2 != this.getDataIndexOfKey(object);
    }

    public final boolean containsValue(Object object) {
        int n2 = this.size << 1;
        Object[] arrobject = this.data;
        for (int i2 = 1; i2 < n2; i2 += 2) {
            Object object2 = arrobject[i2];
            if (!(object == null ? object2 == null : object.equals(object2))) continue;
            return true;
        }
        return false;
    }

    public final void ensureCapacity(int n2) {
        if (n2 >= 0) {
            int n3 = n2 << 1;
            Object[] arrobject = this.data;
            int n4 = arrobject == null ? 0 : arrobject.length;
            if (n3 > n4) {
                int n5 = 1 + 3 * (n4 / 2);
                if (n5 % 2 != 0) {
                    ++n5;
                }
                if (n5 >= n3) {
                    n3 = n5;
                }
                this.setDataCapacity(n3);
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }

    public final Set<Map.Entry<K, V>> entrySet() {
        return new EntrySet();
    }

    public final V get(Object object) {
        return this.valueAtDataIndex(1 + this.getDataIndexOfKey(object));
    }

    public final int getIndexOfKey(K k2) {
        return this.getDataIndexOfKey(k2) >> 1;
    }

    public final K getKey(int n2) {
        if (n2 >= 0 && n2 < this.size) {
            return (K)this.data[n2 << 1];
        }
        return null;
    }

    public final V getValue(int n2) {
        if (n2 >= 0 && n2 < this.size) {
            return this.valueAtDataIndex(1 + (n2 << 1));
        }
        return null;
    }

    public final V put(K k2, V v2) {
        int n2 = this.getIndexOfKey(k2);
        if (n2 == -1) {
            n2 = this.size;
        }
        return this.set(n2, k2, v2);
    }

    public final V remove(int n2) {
        return this.removeFromDataIndexOfKey(n2 << 1);
    }

    public final V remove(Object object) {
        return this.removeFromDataIndexOfKey(this.getDataIndexOfKey(object));
    }

    public final V set(int n2, V v2) {
        int n3 = this.size;
        if (n2 >= 0 && n2 < n3) {
            int n4 = 1 + (n2 << 1);
            V v3 = this.valueAtDataIndex(n4);
            this.data[n4] = v2;
            return v3;
        }
        throw new IndexOutOfBoundsException();
    }

    public final V set(int n2, K k2, V v2) {
        if (n2 >= 0) {
            int n3 = n2 + 1;
            this.ensureCapacity(n3);
            int n4 = n2 << 1;
            V v3 = this.valueAtDataIndex(n4 + 1);
            this.setData(n4, k2, v2);
            if (n3 > this.size) {
                this.size = n3;
            }
            return v3;
        }
        throw new IndexOutOfBoundsException();
    }

    public final int size() {
        return this.size;
    }

    public final void trim() {
        this.setDataCapacity(this.size << 1);
    }

    final class Entry
    implements Map.Entry<K, V> {
        private int index;

        Entry(int n2) {
            this.index = n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry)object;
            return Objects.equal(this.getKey(), (Object)entry.getKey()) && Objects.equal(this.getValue(), (Object)entry.getValue());
        }

        public K getKey() {
            return ArrayMap.this.getKey(this.index);
        }

        public V getValue() {
            return ArrayMap.this.getValue(this.index);
        }

        public int hashCode() {
            K k2 = this.getKey();
            V v2 = this.getValue();
            int n2 = k2 != null ? k2.hashCode() : 0;
            int n3 = 0;
            if (v2 != null) {
                n3 = v2.hashCode();
            }
            return n2 ^ n3;
        }

        public V setValue(V v2) {
            return ArrayMap.this.set(this.index, v2);
        }
    }

    final class EntryIterator
    implements Iterator<Map.Entry<K, V>> {
        private int nextIndex;
        private boolean removed;

        EntryIterator() {
        }

        public boolean hasNext() {
            return this.nextIndex < ArrayMap.this.size;
        }

        public Map.Entry<K, V> next() {
            int n2 = this.nextIndex;
            if (n2 != ArrayMap.this.size) {
                this.nextIndex = 1 + this.nextIndex;
                this.removed = false;
                return new Entry(n2);
            }
            throw new NoSuchElementException();
        }

        public void remove() {
            int n2 = this.nextIndex - 1;
            if (!this.removed && n2 >= 0) {
                ArrayMap.this.remove(n2);
                --this.nextIndex;
                this.removed = true;
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    final class EntrySet
    extends AbstractSet<Map.Entry<K, V>> {
        EntrySet() {
        }

        public Iterator<Map.Entry<K, V>> iterator() {
            return new EntryIterator();
        }

        public int size() {
            return ArrayMap.this.size;
        }
    }

}

