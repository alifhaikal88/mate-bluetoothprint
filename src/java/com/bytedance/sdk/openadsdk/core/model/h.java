/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.bytedance.sdk.openadsdk.core.model;

public class h {
    public boolean a = true;
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;
    public boolean e = true;
    public boolean f = true;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ClickArea{clickUpperContentArea=");
        stringBuilder.append(this.a);
        stringBuilder.append(", clickUpperNonContentArea=");
        stringBuilder.append(this.b);
        stringBuilder.append(", clickLowerContentArea=");
        stringBuilder.append(this.c);
        stringBuilder.append(", clickLowerNonContentArea=");
        stringBuilder.append(this.d);
        stringBuilder.append(", clickButtonArea=");
        stringBuilder.append(this.e);
        stringBuilder.append(", clickVideoArea=");
        stringBuilder.append(this.f);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

