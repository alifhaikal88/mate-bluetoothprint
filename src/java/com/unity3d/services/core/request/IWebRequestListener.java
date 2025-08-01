/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.unity3d.services.core.request;

import java.util.List;
import java.util.Map;

public interface IWebRequestListener {
    public void onComplete(String var1, String var2, int var3, Map<String, List<String>> var4);

    public void onFailed(String var1, String var2);
}

