/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.bytedance.sdk.component.e.a.a.e
 *  com.bytedance.sdk.component.e.a.d.b.a
 *  com.bytedance.sdk.component.e.a.i
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.component.e.a.a.a.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.a.a.a.a;
import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.i;

public class d
extends a {
    public d(Context context, com.bytedance.sdk.component.e.a.d.b.a a2) {
        super(context, a2);
    }

    public static String g() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE IF NOT EXISTS ");
        stringBuilder.append(i.e().b().a());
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

    @Override
    public String b() {
        e e2 = i.e().b();
        if (e2 != null) {
            return e2.a();
        }
        return null;
    }

    @Override
    public byte c() {
        return 1;
    }

    @Override
    public byte d() {
        return 0;
    }
}

