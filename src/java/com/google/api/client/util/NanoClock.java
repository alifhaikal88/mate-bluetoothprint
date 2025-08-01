/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.System
 */
package com.google.api.client.util;

public interface NanoClock {
    public static final NanoClock SYSTEM = new NanoClock(){

        @Override
        public long nanoTime() {
            return System.nanoTime();
        }
    };

    public long nanoTime();

}

