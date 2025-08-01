/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.bytedance.sdk.openadsdk.api.model;

public class PAGErrorModel {
    private final int a;
    private final String b;

    public PAGErrorModel(int n2, String string) {
        this.a = n2;
        this.b = string;
    }

    public int getErrorCode() {
        return this.a;
    }

    public String getErrorMessage() {
        return this.b;
    }
}

