/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.iab.omid.library.adcolony.c
 *  java.lang.Object
 *  java.lang.String
 */
package com.iab.omid.library.adcolony;

import com.iab.omid.library.adcolony.c;

public final class ScriptInjector {
    private ScriptInjector() {
    }

    public static String injectScriptContentIntoHtml(String string, String string2) {
        return c.a((String)string, (String)string2);
    }
}

