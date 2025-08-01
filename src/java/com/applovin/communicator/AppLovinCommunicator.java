/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collections
 *  java.util.List
 */
package com.applovin.communicator;

import android.content.Context;
import com.applovin.communicator.AppLovinCommunicatorMessagingService;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.communicator.MessagingServiceImpl;
import com.applovin.impl.communicator.a;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.y;
import java.util.Collections;
import java.util.List;

public final class AppLovinCommunicator {
    private static AppLovinCommunicator a;
    private static final Object b;
    private o c;
    private y d;
    private final a e = new a();
    private final MessagingServiceImpl f = new MessagingServiceImpl();

    static {
        b = new Object();
    }

    private void a(String string2) {
        if (this.d != null && y.a()) {
            this.d.b("AppLovinCommunicator", string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static AppLovinCommunicator getInstance(Context context) {
        Object object;
        Object object2 = object = b;
        synchronized (object2) {
            if (a == null) {
                a = new AppLovinCommunicator();
            }
            return a;
        }
    }

    public void a(o o2) {
        this.c = o2;
        this.d = o2.F();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Attached SDK instance: ");
        stringBuilder.append((Object)o2);
        stringBuilder.append("...");
        this.a(stringBuilder.toString());
    }

    public AppLovinCommunicatorMessagingService getMessagingService() {
        return this.f;
    }

    public boolean hasSubscriber(String string2) {
        return this.e.a(string2);
    }

    public boolean respondsToTopic(String string2) {
        return this.c.X().c(string2);
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String string2) {
        this.subscribe(appLovinCommunicatorSubscriber, (List<String>)Collections.singletonList((Object)string2));
    }

    public void subscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String string2 : list) {
            if (this.e.a(appLovinCommunicatorSubscriber, string2)) continue;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unable to subscribe ");
            stringBuilder.append((Object)appLovinCommunicatorSubscriber);
            stringBuilder.append(" to topic: ");
            stringBuilder.append(string2);
            this.a(stringBuilder.toString());
        }
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinCommunicator{sdk=");
        stringBuilder.append((Object)this.c);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, String string2) {
        this.unsubscribe(appLovinCommunicatorSubscriber, (List<String>)Collections.singletonList((Object)string2));
    }

    public void unsubscribe(AppLovinCommunicatorSubscriber appLovinCommunicatorSubscriber, List<String> list) {
        for (String string2 : list) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unsubscribing ");
            stringBuilder.append((Object)appLovinCommunicatorSubscriber);
            stringBuilder.append(" from topic: ");
            stringBuilder.append(string2);
            this.a(stringBuilder.toString());
            this.e.b(appLovinCommunicatorSubscriber, string2);
        }
    }
}

