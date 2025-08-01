/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 */
package com.ironsource.sdk.a;

import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;

public final class a {
    public HashMap<String, Object> a = new HashMap();

    public final a a(String string, Object object) {
        if (object != null) {
            this.a.put((Object)string, (Object)SDKUtils.encodeString((String)object.toString()));
        }
        return this;
    }
}

