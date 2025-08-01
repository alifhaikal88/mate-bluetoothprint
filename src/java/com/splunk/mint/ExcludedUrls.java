/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashSet
 */
package com.splunk.mint;

import java.util.HashSet;

public class ExcludedUrls
extends HashSet<String> {
    private static final int MIN_URL_LENGTH = 5;
    private static final long serialVersionUID = -4294368218440708551L;

    public ExcludedUrls(String[] arrstring) {
        int n = arrstring.length;
        for (int i = 0; i < n; ++i) {
            this.addValue(arrstring[i]);
        }
    }

    public void addValue(String string2) {
        if (string2 != null && string2.length() > 5) {
            this.add((Object)string2);
        }
    }
}

