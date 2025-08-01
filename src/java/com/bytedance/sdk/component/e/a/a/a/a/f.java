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
import com.bytedance.sdk.component.e.a.a.a.a.g;
import com.bytedance.sdk.component.e.a.a.e;
import com.bytedance.sdk.component.e.a.d.b.a;
import com.bytedance.sdk.component.e.a.i;

public class f
extends g {
    public f(Context context, a a2) {
        super(context, a2);
    }

    public static String d() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CREATE TABLE IF NOT EXISTS ");
        stringBuilder.append(i.e().b().e());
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
    public byte a() {
        return 1;
    }

    @Override
    public String b() {
        return i.e().b().e();
    }

    @Override
    public byte c() {
        return 3;
    }
}

