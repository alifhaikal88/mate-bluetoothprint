/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.store.DataStore
 *  java.io.IOException
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.Set
 */
package com.google.api.client.util.store;

import com.google.api.client.util.Preconditions;
import com.google.api.client.util.store.DataStore;
import com.google.api.client.util.store.DataStoreFactory;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Set;

public abstract class AbstractDataStore<V extends Serializable>
implements DataStore<V> {
    private final DataStoreFactory dataStoreFactory;
    private final String id;

    protected AbstractDataStore(DataStoreFactory dataStoreFactory, String string) {
        this.dataStoreFactory = (DataStoreFactory)Preconditions.checkNotNull((Object)dataStoreFactory);
        this.id = (String)Preconditions.checkNotNull((Object)string);
    }

    public boolean containsKey(String string) throws IOException {
        return this.get(string) != null;
    }

    public boolean containsValue(V v2) throws IOException {
        return this.values().contains(v2);
    }

    public DataStoreFactory getDataStoreFactory() {
        return this.dataStoreFactory;
    }

    public final String getId() {
        return this.id;
    }

    public boolean isEmpty() throws IOException {
        return this.size() == 0;
    }

    public int size() throws IOException {
        return this.keySet().size();
    }
}

