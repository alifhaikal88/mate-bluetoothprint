/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package com.applovin.sdk;

public interface AppLovinCFError {
    public static final int ERROR_CODE_FLOW_ALREADY_IN_PROGRESS = -200;
    public static final int ERROR_CODE_INVALID_INTEGRATION = -100;
    public static final int ERROR_CODE_NOT_IN_GDPR_REGION = -300;
    public static final int ERROR_CODE_UNSPECIFIED = -1;

    public int getCode();

    public String getMessage();
}

