/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.n;

public class b {
    public static String a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE IF NOT EXISTS ");
        stringBuilder.append("trackurl");
        stringBuilder.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT,");
        stringBuilder.append("id");
        stringBuilder.append(" TEXT UNIQUE,");
        stringBuilder.append("url");
        stringBuilder.append(" TEXT ,");
        stringBuilder.append("replaceholder");
        stringBuilder.append(" INTEGER default 0, ");
        stringBuilder.append("retry");
        stringBuilder.append(" INTEGER default 0");
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

