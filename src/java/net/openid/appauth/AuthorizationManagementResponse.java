/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.content.Intent;
import org.json.JSONObject;

public abstract class AuthorizationManagementResponse {
    public abstract String getState();

    public abstract JSONObject jsonSerialize();

    public String jsonSerializeString() {
        return this.jsonSerialize().toString();
    }

    public abstract Intent toIntent();
}

