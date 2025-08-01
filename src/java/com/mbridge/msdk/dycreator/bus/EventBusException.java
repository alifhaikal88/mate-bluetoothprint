/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.mbridge.msdk.dycreator.bus;

public class EventBusException
extends RuntimeException {
    public EventBusException(String string2) {
        super(string2);
    }

    public EventBusException(String string2, Throwable throwable) {
        super(string2, throwable);
    }

    public EventBusException(Throwable throwable) {
        super(throwable);
    }
}

