/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.applovin.impl.sdk;

public class AppLovinError {
    public static final AppLovinError NO_FILL = new AppLovinError(204, "No Fill");
    private final int a;
    private final String b;

    public AppLovinError(int n2, String string2) {
        this.a = n2;
        this.b = string2;
    }

    protected boolean canEqual(Object object) {
        return object instanceof AppLovinError;
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof AppLovinError)) {
            return false;
        }
        AppLovinError appLovinError = (AppLovinError)object;
        if (!appLovinError.canEqual(this)) {
            return false;
        }
        if (this.getCode() != appLovinError.getCode()) {
            return false;
        }
        String string2 = this.getMessage();
        String string3 = appLovinError.getMessage();
        return !(string2 == null ? string3 != null : !string2.equals((Object)string3));
    }

    public int getCode() {
        return this.a;
    }

    public String getMessage() {
        return this.b;
    }

    public int hashCode() {
        int n2 = 59 + this.getCode();
        String string2 = this.getMessage();
        int n3 = n2 * 59;
        int n4 = string2 == null ? 43 : string2.hashCode();
        return n3 + n4;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppLovinError(code=");
        stringBuilder.append(this.getCode());
        stringBuilder.append(", message=");
        stringBuilder.append(this.getMessage());
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

