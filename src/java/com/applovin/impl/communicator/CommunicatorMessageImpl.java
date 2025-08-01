/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.os.Bundle
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.ref.WeakReference
 *  java.util.UUID
 */
package com.applovin.impl.communicator;

import android.content.Intent;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import java.lang.ref.WeakReference;
import java.util.UUID;

public abstract class CommunicatorMessageImpl
extends Intent {
    private final String a = UUID.randomUUID().toString();
    protected final Bundle data;
    protected final WeakReference<AppLovinCommunicatorPublisher> publisherRef;

    public CommunicatorMessageImpl(Bundle bundle, String string2, AppLovinCommunicatorPublisher appLovinCommunicatorPublisher) {
        super(string2);
        this.publisherRef = new WeakReference((Object)appLovinCommunicatorPublisher);
        this.data = bundle;
    }

    public static AppLovinCommunicatorMessage create(Bundle bundle, String string2, AppLovinCommunicatorPublisher appLovinCommunicatorPublisher) {
        return new AppLovinCommunicatorMessage(bundle, string2, appLovinCommunicatorPublisher);
    }

    public abstract Bundle getMessageData();

    public abstract String getPublisherId();

    public abstract String getTopic();

    public String getUniqueId() {
        return this.a;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinCommunicatorMessage{publisherId=");
        stringBuilder.append(this.getPublisherId());
        stringBuilder.append(", topic=");
        stringBuilder.append(this.getTopic());
        stringBuilder.append('\'');
        stringBuilder.append(", uniqueId='");
        stringBuilder.append(this.a);
        stringBuilder.append('\'');
        stringBuilder.append(", data=");
        stringBuilder.append((Object)this.data);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

