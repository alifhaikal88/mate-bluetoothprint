/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  org.json.JSONObject
 */
package com.ironsource.sdk.h;

import java.io.File;
import org.json.JSONObject;

public final class c
extends File {
    public c(String string) {
        super(string);
    }

    public c(String string, String string2) {
        super(string, string2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", (Object)this.getName());
        jSONObject.put("path", (Object)this.getPath());
        jSONObject.put("lastModified", this.lastModified());
        if (this.isFile()) {
            jSONObject.put("size", this.length());
        }
        return jSONObject;
    }

    public final String toString() {
        StringBuilder stringBuilder = new StringBuilder("ISNFile(name: ");
        stringBuilder.append(this.getName());
        stringBuilder.append(", path: ");
        stringBuilder.append(this.getPath());
        stringBuilder.append(", isFile: ");
        stringBuilder.append(this.isFile());
        stringBuilder.append(", isDirectory: ");
        stringBuilder.append(this.isDirectory());
        stringBuilder.append(", lastModified: ");
        stringBuilder.append(this.lastModified());
        stringBuilder.append(", length: ");
        stringBuilder.append(this.length());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

