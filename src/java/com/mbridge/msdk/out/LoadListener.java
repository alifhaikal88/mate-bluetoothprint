/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import java.io.Serializable;

public abstract class LoadListener
implements Serializable {
    private static final long serialVersionUID = 1L;

    public abstract void onLoadFaild(String var1);

    public abstract void onLoadSucceed();
}

