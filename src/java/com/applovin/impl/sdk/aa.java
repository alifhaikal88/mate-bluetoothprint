/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.LinkedList
 *  java.util.Queue
 */
package com.applovin.impl.sdk;

import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.y;
import java.util.LinkedList;
import java.util.Queue;

class aa {
    private final Queue<AppLovinAdImpl> a = new LinkedList();
    private final Object b = new Object();

    aa() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    int a() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            return this.a.size();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(AppLovinAdImpl appLovinAdImpl) {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            if (this.a() <= 25) {
                this.a.offer((Object)appLovinAdImpl);
            } else {
                y.j("AppLovinSdk", "Maximum queue capacity reached - discarding ad...");
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    boolean b() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            if (this.a() != 0) return false;
            return true;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    AppLovinAdImpl c() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            if (this.b()) return null;
            return (AppLovinAdImpl)this.a.poll();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    AppLovinAdImpl d() {
        Object object;
        Object object2 = object = this.b;
        synchronized (object2) {
            return (AppLovinAdImpl)this.a.peek();
        }
    }
}

