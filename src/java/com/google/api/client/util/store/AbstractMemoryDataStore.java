/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.IOUtils
 *  com.google.api.client.util.Lists
 *  com.google.api.client.util.Maps
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.store.AbstractDataStore
 *  com.google.api.client.util.store.DataStore
 *  com.google.api.client.util.store.DataStoreFactory
 *  com.google.api.client.util.store.DataStoreUtils
 *  java.io.IOException
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.locks.Lock
 *  java.util.concurrent.locks.ReentrantLock
 */
package com.google.api.client.util.store;

import com.google.api.client.util.IOUtils;
import com.google.api.client.util.Lists;
import com.google.api.client.util.Maps;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.store.AbstractDataStore;
import com.google.api.client.util.store.DataStore;
import com.google.api.client.util.store.DataStoreFactory;
import com.google.api.client.util.store.DataStoreUtils;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class AbstractMemoryDataStore<V extends Serializable>
extends AbstractDataStore<V> {
    protected HashMap<String, byte[]> keyValueMap = Maps.newHashMap();
    private final Lock lock = new ReentrantLock();

    protected AbstractMemoryDataStore(DataStoreFactory dataStoreFactory, String string2) {
        super(dataStoreFactory, string2);
    }

    public final DataStore<V> clear() throws IOException {
        this.lock.lock();
        try {
            this.keyValueMap.clear();
            this.save();
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public boolean containsKey(String string2) throws IOException {
        if (string2 == null) {
            return false;
        }
        this.lock.lock();
        try {
            boolean bl = this.keyValueMap.containsKey((Object)string2);
            return bl;
        }
        finally {
            this.lock.unlock();
        }
    }

    public boolean containsValue(V v2) throws IOException {
        if (v2 == null) {
            return false;
        }
        this.lock.lock();
        try {
            byte[] arrby = IOUtils.serialize(v2);
            Iterator iterator = this.keyValueMap.values().iterator();
            while (iterator.hasNext()) {
                boolean bl = Arrays.equals((byte[])arrby, (byte[])((byte[])iterator.next()));
                if (!bl) continue;
            }
        }
        catch (Throwable throwable) {
            this.lock.unlock();
            throw throwable;
        }
        {
            this.lock.unlock();
            return true;
        }
        this.lock.unlock();
        return false;
    }

    public DataStore<V> delete(String string2) throws IOException {
        if (string2 == null) {
            return this;
        }
        this.lock.lock();
        try {
            this.keyValueMap.remove((Object)string2);
            this.save();
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public final V get(String string2) throws IOException {
        if (string2 == null) {
            return null;
        }
        this.lock.lock();
        try {
            Serializable serializable = IOUtils.deserialize((byte[])((byte[])this.keyValueMap.get((Object)string2)));
            return (V)serializable;
        }
        finally {
            this.lock.unlock();
        }
    }

    public boolean isEmpty() throws IOException {
        this.lock.lock();
        try {
            boolean bl = this.keyValueMap.isEmpty();
            return bl;
        }
        finally {
            this.lock.unlock();
        }
    }

    public final Set<String> keySet() throws IOException {
        this.lock.lock();
        try {
            Set set = Collections.unmodifiableSet((Set)this.keyValueMap.keySet());
            return set;
        }
        finally {
            this.lock.unlock();
        }
    }

    public void save() throws IOException {
    }

    public final DataStore<V> set(String string2, V v2) throws IOException {
        Preconditions.checkNotNull((Object)string2);
        Preconditions.checkNotNull(v2);
        this.lock.lock();
        try {
            this.keyValueMap.put((Object)string2, (Object)IOUtils.serialize(v2));
            this.save();
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public int size() throws IOException {
        this.lock.lock();
        try {
            int n2 = this.keyValueMap.size();
            return n2;
        }
        finally {
            this.lock.unlock();
        }
    }

    public String toString() {
        return DataStoreUtils.toString((DataStore)this);
    }

    public final Collection<V> values() throws IOException {
        List list;
        this.lock.lock();
        try {
            ArrayList arrayList = Lists.newArrayList();
            Iterator iterator = this.keyValueMap.values().iterator();
            while (iterator.hasNext()) {
                arrayList.add((Object)IOUtils.deserialize((byte[])((byte[])iterator.next())));
            }
            list = Collections.unmodifiableList((List)arrayList);
        }
        catch (Throwable throwable) {
            this.lock.unlock();
            throw throwable;
        }
        this.lock.unlock();
        return list;
    }
}

