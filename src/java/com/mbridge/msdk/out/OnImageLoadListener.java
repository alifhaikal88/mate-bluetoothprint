/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.drawable.Drawable
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

import android.graphics.drawable.Drawable;

public interface OnImageLoadListener {
    public void loadError(String var1);

    public void loadSuccess(Drawable var1, int var2);
}

