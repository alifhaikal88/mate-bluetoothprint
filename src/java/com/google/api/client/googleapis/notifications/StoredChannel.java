/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.googleapis.notifications.UnparsedNotificationCallback
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.store.DataStore
 *  java.io.IOException
 *  java.io.Serializable
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.locks.Lock
 *  java.util.concurrent.locks.ReentrantLock
 */
package com.google.api.client.googleapis.notifications;

import com.google.api.client.googleapis.notifications.NotificationUtils;
import com.google.api.client.googleapis.notifications.UnparsedNotificationCallback;
import com.google.api.client.util.Objects;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.store.DataStore;
import com.google.api.client.util.store.DataStoreFactory;
import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public final class StoredChannel
implements Serializable {
    public static final String DEFAULT_DATA_STORE_ID = "StoredChannel";
    private static final long serialVersionUID = 1L;
    private String clientToken;
    private Long expiration;
    private final String id;
    private final Lock lock = new ReentrantLock();
    private final UnparsedNotificationCallback notificationCallback;
    private String topicId;

    public StoredChannel(UnparsedNotificationCallback unparsedNotificationCallback) {
        this(unparsedNotificationCallback, NotificationUtils.randomUuidString());
    }

    public StoredChannel(UnparsedNotificationCallback unparsedNotificationCallback, String string) {
        this.notificationCallback = (UnparsedNotificationCallback)Preconditions.checkNotNull((Object)unparsedNotificationCallback);
        this.id = (String)Preconditions.checkNotNull((Object)string);
    }

    public static DataStore<StoredChannel> getDefaultDataStore(DataStoreFactory dataStoreFactory) throws IOException {
        return dataStoreFactory.getDataStore(DEFAULT_DATA_STORE_ID);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof StoredChannel)) {
            return false;
        }
        StoredChannel storedChannel = (StoredChannel)object;
        return this.getId().equals((Object)storedChannel.getId());
    }

    public String getClientToken() {
        this.lock.lock();
        try {
            String string = this.clientToken;
            return string;
        }
        finally {
            this.lock.unlock();
        }
    }

    public Long getExpiration() {
        this.lock.lock();
        try {
            Long l2 = this.expiration;
            return l2;
        }
        finally {
            this.lock.unlock();
        }
    }

    public String getId() {
        this.lock.lock();
        try {
            String string = this.id;
            return string;
        }
        finally {
            this.lock.unlock();
        }
    }

    public UnparsedNotificationCallback getNotificationCallback() {
        this.lock.lock();
        try {
            UnparsedNotificationCallback unparsedNotificationCallback = this.notificationCallback;
            return unparsedNotificationCallback;
        }
        finally {
            this.lock.unlock();
        }
    }

    public String getTopicId() {
        this.lock.lock();
        try {
            String string = this.topicId;
            return string;
        }
        finally {
            this.lock.unlock();
        }
    }

    public int hashCode() {
        return this.getId().hashCode();
    }

    public StoredChannel setClientToken(String string) {
        this.lock.lock();
        try {
            this.clientToken = string;
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public StoredChannel setExpiration(Long l2) {
        this.lock.lock();
        try {
            this.expiration = l2;
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public StoredChannel setTopicId(String string) {
        this.lock.lock();
        try {
            this.topicId = string;
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public StoredChannel store(DataStore<StoredChannel> dataStore) throws IOException {
        this.lock.lock();
        try {
            dataStore.set(this.getId(), (Serializable)this);
            return this;
        }
        finally {
            this.lock.unlock();
        }
    }

    public StoredChannel store(DataStoreFactory dataStoreFactory) throws IOException {
        return this.store(StoredChannel.getDefaultDataStore(dataStoreFactory));
    }

    public String toString() {
        return Objects.toStringHelper(StoredChannel.class).add("notificationCallback", (Object)this.getNotificationCallback()).add("clientToken", this.getClientToken()).add("expiration", (Object)this.getExpiration()).add("id", this.getId()).add("topicId", this.getTopicId()).toString();
    }
}

