/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.dycreator.bus;

import com.mbridge.msdk.dycreator.bus.SubscriberMethod;

final class Subscription {
    final Object a;
    final SubscriberMethod b;

    Subscription(Object object, SubscriberMethod subscriberMethod) {
        this.a = object;
        this.b = subscriberMethod;
    }

    public final boolean equals(Object object) {
        boolean bl = object instanceof Subscription;
        boolean bl2 = false;
        if (bl) {
            Subscription subscription = (Subscription)object;
            Object object2 = this.a;
            Object object3 = subscription.a;
            bl2 = false;
            if (object2 == object3) {
                boolean bl3 = this.b.equals(subscription.b);
                bl2 = false;
                if (bl3) {
                    bl2 = true;
                }
            }
        }
        return bl2;
    }

    public final int hashCode() {
        return this.a.hashCode() + this.b.d.hashCode();
    }
}

