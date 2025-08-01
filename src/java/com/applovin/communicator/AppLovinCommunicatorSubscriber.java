/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 */
package com.applovin.communicator;

import com.applovin.communicator.AppLovinCommunicatorEntity;
import com.applovin.communicator.AppLovinCommunicatorMessage;

public interface AppLovinCommunicatorSubscriber
extends AppLovinCommunicatorEntity {
    public void onMessageReceived(AppLovinCommunicatorMessage var1);
}

