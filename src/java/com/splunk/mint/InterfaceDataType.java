/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  java.lang.Object
 *  java.lang.String
 */
package com.splunk.mint;

import android.content.Context;

interface InterfaceDataType {
    public void save();

    public void send(Context var1, boolean var2);

    public void send(boolean var1);

    public String toJsonLine();
}

