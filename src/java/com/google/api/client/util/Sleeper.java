/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Thread
 */
package com.google.api.client.util;

public interface Sleeper {
    public static final Sleeper DEFAULT = new Sleeper(){

        @Override
        public void sleep(long l2) throws InterruptedException {
            Thread.sleep((long)l2);
        }
    };

    public void sleep(long var1) throws InterruptedException;

}

