/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.b;

public class m {
    public static String a() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE IF NOT EXISTS ");
        stringBuilder.append("logstatsbatch");
        stringBuilder.append(" (_id INTEGER PRIMARY KEY AUTOINCREMENT,");
        stringBuilder.append("id");
        stringBuilder.append(" TEXT UNIQUE,");
        stringBuilder.append("value");
        stringBuilder.append(" TEXT ,");
        stringBuilder.append("gen_time");
        stringBuilder.append(" TEXT , ");
        stringBuilder.append("retry");
        stringBuilder.append(" INTEGER default 0 , ");
        stringBuilder.append("encrypt");
        stringBuilder.append(" INTEGER default 0");
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public static String b() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ALTER TABLE ");
        stringBuilder.append("logstatsbatch");
        stringBuilder.append(" ADD COLUMN ");
        stringBuilder.append("encrypt");
        stringBuilder.append(" INTEGER default 0");
        return stringBuilder.toString();
    }
}

