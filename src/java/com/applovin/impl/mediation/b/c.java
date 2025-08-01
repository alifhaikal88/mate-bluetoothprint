/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.impl.mediation.b;

import com.applovin.impl.sdk.c.d;

public class c<T>
extends d<T> {
    public static final c<String> a = new c<T>("com.applovin.taboola.api.user_id", String.class);
    public static final c<Long> b = new c<T>("com.applovin.taboola.api.user_id_creation_date", Long.class);
    public static final c<String> c = new c<T>("com.applovin.nimbus.instance_id", String.class);

    public c(String string2, Class class_) {
        super(string2, class_);
    }
}

