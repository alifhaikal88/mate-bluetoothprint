/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint.network;

import java.io.Serializable;

public abstract class Metric<T extends Serializable> {
    private final String name;

    public Metric(String string2) {
        this.name = string2;
    }

    public String getName() {
        return this.name;
    }

    public abstract T getValue();
}

