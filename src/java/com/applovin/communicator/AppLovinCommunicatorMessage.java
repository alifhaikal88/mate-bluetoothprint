/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  com.applovin.communicator.AppLovinCommunicatorPublisher
 *  com.applovin.impl.communicator.CommunicatorMessageImpl
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.ref.WeakReference
 */
package com.applovin.communicator;

import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorPublisher;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import java.lang.ref.WeakReference;

public class AppLovinCommunicatorMessage
extends CommunicatorMessageImpl {
    public AppLovinCommunicatorMessage(Bundle bundle, String string2, AppLovinCommunicatorPublisher appLovinCommunicatorPublisher) {
        super(bundle, string2, appLovinCommunicatorPublisher);
    }

    public Bundle getMessageData() {
        return this.data;
    }

    public String getPublisherId() {
        AppLovinCommunicatorPublisher appLovinCommunicatorPublisher = (AppLovinCommunicatorPublisher)this.publisherRef.get();
        if (appLovinCommunicatorPublisher != null) {
            return appLovinCommunicatorPublisher.getCommunicatorId();
        }
        return "";
    }

    public String getTopic() {
        return this.getAction();
    }
}

