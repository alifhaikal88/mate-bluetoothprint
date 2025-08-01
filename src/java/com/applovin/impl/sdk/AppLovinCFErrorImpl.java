/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.sdk.AppLovinCFError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.sdk;

import com.applovin.sdk.AppLovinCFError;

public class AppLovinCFErrorImpl
implements AppLovinCFError {
    private int a;
    private String b;

    public AppLovinCFErrorImpl(int n2, String string2) {
        this.a = n2;
        this.b = string2;
    }

    public int getCode() {
        return this.a;
    }

    public String getMessage() {
        return this.b;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinConsentFlowErrorImpl{code=");
        stringBuilder.append(this.a);
        stringBuilder.append(", message='");
        stringBuilder.append(this.b);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

