/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.sdk.AppLovinUserSegment
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.sdk;

import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.y;
import com.applovin.sdk.AppLovinUserSegment;

class i
implements AppLovinUserSegment {
    private String a;

    i() {
    }

    public String getName() {
        return this.a;
    }

    public void setName(String string) {
        if (string != null) {
            if (string.length() > 32) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Setting name greater than 32 characters: ");
                stringBuilder.append(string);
                y.j("AppLovinUserSegment", stringBuilder.toString());
            }
            if (!StringUtils.isAlphaNumeric(string)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Setting name that is not alphanumeric: ");
                stringBuilder.append(string);
                y.j("AppLovinUserSegment", stringBuilder.toString());
            }
        }
        this.a = string;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinUserSegment{name=");
        stringBuilder.append(this.getName());
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}

