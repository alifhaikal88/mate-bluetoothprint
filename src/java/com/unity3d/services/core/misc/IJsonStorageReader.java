/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.unity3d.services.core.misc;

import org.json.JSONObject;

public interface IJsonStorageReader {
    public Object get(String var1);

    public JSONObject getData();
}

