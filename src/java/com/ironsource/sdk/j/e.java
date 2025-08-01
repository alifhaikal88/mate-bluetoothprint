/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.ironsource.sdk.j;

import org.json.JSONObject;

public interface e {
    public void onGetOWCreditsFailed(String var1);

    public void onOWAdClosed();

    public boolean onOWAdCredited(int var1, int var2, boolean var3);

    public void onOWShowFail(String var1);

    public void onOWShowSuccess(String var1);

    public void onOfferwallEventNotificationReceived(String var1, JSONObject var2);

    public void onOfferwallInitFail(String var1);

    public void onOfferwallInitSuccess();
}

