/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Method
 */
package com.mbridge.msdk.dycreator.bus;

import com.mbridge.msdk.dycreator.bus.ThreadMode;
import java.lang.reflect.Method;

final class SubscriberMethod {
    final Method a;
    final ThreadMode b;
    final Class<?> c;
    String d;

    SubscriberMethod(Method method, ThreadMode threadMode, Class<?> class_) {
        this.a = method;
        this.b = threadMode;
        this.c = class_;
    }

    private void a() {
        SubscriberMethod subscriberMethod = this;
        synchronized (subscriberMethod) {
            if (this.d == null) {
                StringBuilder stringBuilder = new StringBuilder(64);
                stringBuilder.append(this.a.getDeclaringClass().getName());
                stringBuilder.append('#');
                stringBuilder.append(this.a.getName());
                stringBuilder.append('(');
                stringBuilder.append(this.c.getName());
                this.d = stringBuilder.toString();
            }
            return;
        }
    }

    public final boolean equals(Object object) {
        if (object instanceof SubscriberMethod) {
            this.a();
            return this.d.equals((Object)((SubscriberMethod)object).d);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}

