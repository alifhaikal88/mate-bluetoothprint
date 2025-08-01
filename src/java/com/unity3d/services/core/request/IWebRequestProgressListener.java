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

public interface IWebRequestProgressListener {
    public void onRequestProgress(String var1, long var2, long var4);

    public void onRequestStart(String var1, long var2, int var4, Map<String, List<String>> var5);
}

