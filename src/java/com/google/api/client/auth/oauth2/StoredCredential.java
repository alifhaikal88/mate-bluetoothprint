/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.auth.oauth2.Credential
 *  com.google.api.client.util.Objects
 *  com.google.api.client.util.Objects$ToStringHelper
 *  com.google.api.client.util.store.DataStore
 *  com.google.api.client.util.store.DataStoreFactory
 *  java.io.IOException
 *  java.io.Serializable
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.concurrent.locks.Lock
 *  java.util.concurrent.locks.ReentrantLock
 */
package com.google.api.client.auth.oauth2;

import com.google.api.client.auth.oauth2.Credential;
import com.google.api.client.util.Objects;
import com.google.api.client.util.store.DataStore;
import com.google.api.client.util.store.DataStoreFactory;
import java.io.IOException;
import java.io.Serializable;
import java.util.Arrays;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class StoredCredential
implements Serializable {
    public static final String DEFAULT_DATA_STORE_ID = "StoredCredential";
    private static final long serialVersionUID = 1L;
    private String accessToken;
    private Long expirationTimeMilliseconds;
    private final Lock lock = new ReentrantLock();
    private String refreshToken;

    public StoredCredential() {
    }

    public StoredCredential(Credential credential) {
        this.setAccessToken(credential.getAccessToken());
        this.setRefreshToken(credential.getRefreshToken());
        this.setExpirationTimeMilliseconds(credential.getExpirationTimeMilliseconds());
    }

    public static DataStore<StoredCredential> getDefaultDataStore(DataStoreFactory dataStoreFactory) throws IOException {
        return dataStoreFactory.getDataStore(DEFAULT_DATA_STORE_ID);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof StoredCredential)) {
            return false;
        }
        StoredCredential storedCredential = (StoredCredential)object;
        return Objects.equal((Object)this.getAccessToken(), (Object)storedCredential.getAccessToken()) && Objects.equal((Object)this.getRefreshToken(), (Object)storedCredential.getRefreshToken()) && Objects.equal((Object)this.getExpirationTimeMilliseconds(), (Object)storedCredential.getExpirationTimeMilliseconds());
    }

    public String getAccessToken() {
        this.lock.lock();
        try {
            String string2 = this.accessToken;
            return string2;
        }
        finally {
            this.lock.unlock();
        }
    }

    public Long getExpirationTimeMilliseconds() {
        this.lock.lock();
        try {
            Long l2 = this.expirationTimeMilliseconds;
            return l2;
        }
        finally {
            this.lock.unlock();
        }
    }

    public String getRefreshToken() {
        this.lock.lock();
        try {
            String string2 = this.refreshToken;
            return string2;
        }
        finally {
            this.lock.unlock();
        }
    }

    public int hashCode() {
        Object[] arrobject = new Object[]{this.getAccessToken(), this.getRefreshToken(), this.getExpirationTimeMilliseconds()};
        return Arrays.hashCode((Object[])arrobject);
    }

    public StoredCredential setAccessToken(String string2) {
        this.lock.lock();
        try {
            this.accessToken = string2;
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public StoredCredential setExpirationTimeMilliseconds(Long l2) {
        this.lock.lock();
        try {
            this.expirationTimeMilliseconds = l2;
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public StoredCredential setRefreshToken(String string2) {
        this.lock.lock();
        try {
            this.refreshToken = string2;
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public String toString() {
        return Objects.toStringHelper(StoredCredential.class).add("accessToken", (Object)this.getAccessToken()).add("refreshToken", (Object)this.getRefreshToken()).add("expirationTimeMilliseconds", (Object)this.getExpirationTimeMilliseconds()).toString();
    }
}

