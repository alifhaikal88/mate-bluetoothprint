/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.store.DataStore
 *  java.io.IOException
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.concurrent.locks.Lock
 *  java.util.concurrent.locks.ReentrantLock
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.google.api.client.util.store;

import com.google.api.client.util.Maps;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.store.DataStore;
import com.google.api.client.util.store.DataStoreFactory;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public abstract class AbstractDataStoreFactory
implements DataStoreFactory {
    private static final Pattern ID_PATTERN = Pattern.compile((String)"\\w{1,30}");
    private final Map<String, DataStore<? extends Serializable>> dataStoreMap = Maps.newHashMap();
    private final Lock lock = new ReentrantLock();

    protected abstract <V extends Serializable> DataStore<V> createDataStore(String var1) throws IOException;

    @Override
    public final <V extends Serializable> DataStore<V> getDataStore(String string) throws IOException {
        DataStore<V> dataStore;
        block4 : {
            Pattern pattern = ID_PATTERN;
            Preconditions.checkArgument((boolean)pattern.matcher((CharSequence)string).matches(), (String)"%s does not match pattern %s", (Object[])new Object[]{string, pattern});
            this.lock.lock();
            dataStore = (DataStore<V>)this.dataStoreMap.get((Object)string);
            if (dataStore != null) break block4;
            dataStore = this.createDataStore(string);
            this.dataStoreMap.put((Object)string, dataStore);
        }
        return dataStore;
        finally {
            this.lock.unlock();
        }
    }
}

