/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.out;

public interface WebLoadListener {
    public void onFailed(String var1, int var2, int var3, int var4, String var5, String var6);

    public void onProgress(String var1, int var2, int var3, int var4, String var5, String var6);

    public void onSucess(String var1, int var2, int var3, int var4, String var5, String var6);
}

