/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.ironsource.sdk.utils;

import java.util.HashMap;
import java.util.Map;

public class IronSourceQaProperties {
    private static IronSourceQaProperties a;
    private static Map<String, String> b;

    static {
        b = new HashMap();
    }

    private IronSourceQaProperties() {
    }

    public static IronSourceQaProperties getInstance() {
        if (a == null) {
            a = new IronSourceQaProperties();
        }
        return a;
    }

    public static boolean isInitialized() {
        return a != null;
    }

    public Map<String, String> getParameters() {
        return b;
    }

    public void setQaParameter(String string2, String string3) {
        if (string2 != null) {
            if (string3 == null) {
                return;
            }
            b.put((Object)string2, (Object)string3);
        }
    }
}

