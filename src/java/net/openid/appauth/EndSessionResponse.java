/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.net.Uri
 *  dalvik.annotation.MethodParameters
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  net.openid.appauth.AuthorizationManagementResponse
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.content.Intent;
import android.net.Uri;
import dalvik.annotation.MethodParameters;
import net.openid.appauth.AuthorizationManagementResponse;
import net.openid.appauth.EndSessionRequest;
import net.openid.appauth.JsonUtil;
import net.openid.appauth.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

public class EndSessionResponse
extends AuthorizationManagementResponse {
    public static final String EXTRA_RESPONSE = "net.openid.appauth.EndSessionResponse";
    static final String KEY_REQUEST = "request";
    static final String KEY_STATE = "state";
    public final EndSessionRequest request;
    public final String state;

    @MethodParameters(accessFlags={0, 0}, names={"request", "state"})
    private EndSessionResponse(EndSessionRequest endSessionRequest, String string2) {
        this.request = endSessionRequest;
        this.state = string2;
    }

    @MethodParameters(accessFlags={0}, names={"intent"})
    static boolean containsEndSessionResponse(Intent intent) {
        return intent.hasExtra(EXTRA_RESPONSE);
    }

    @MethodParameters(accessFlags={0}, names={"dataIntent"})
    public static EndSessionResponse fromIntent(Intent intent) {
        Preconditions.checkNotNull(intent, "dataIntent must not be null");
        if (!intent.hasExtra(EXTRA_RESPONSE)) {
            return null;
        }
        try {
            EndSessionResponse endSessionResponse = EndSessionResponse.jsonDeserialize(intent.getStringExtra(EXTRA_RESPONSE));
            return endSessionResponse;
        }
        catch (JSONException jSONException) {
            throw new IllegalArgumentException("Intent contains malformed auth response", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0}, names={"jsonStr"})
    public static EndSessionResponse jsonDeserialize(String string2) throws JSONException {
        return EndSessionResponse.jsonDeserialize(new JSONObject(string2));
    }

    @MethodParameters(accessFlags={0}, names={"json"})
    public static EndSessionResponse jsonDeserialize(JSONObject jSONObject) throws JSONException {
        if (jSONObject.has(KEY_REQUEST)) {
            return new EndSessionResponse(EndSessionRequest.jsonDeserialize(jSONObject.getJSONObject(KEY_REQUEST)), JsonUtil.getStringIfDefined(jSONObject, KEY_STATE));
        }
        throw new IllegalArgumentException("authorization request not provided and not found in JSON");
    }

    public String getState() {
        return this.state;
    }

    public JSONObject jsonSerialize() {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.put(jSONObject, KEY_REQUEST, this.request.jsonSerialize());
        JsonUtil.putIfNotNull(jSONObject, KEY_STATE, this.state);
        return jSONObject;
    }

    public Intent toIntent() {
        Intent intent = new Intent();
        intent.putExtra(EXTRA_RESPONSE, this.jsonSerializeString());
        return intent;
    }

    public static final class Builder {
        private EndSessionRequest mRequest;
        private String mState;

        @MethodParameters(accessFlags={0}, names={"request"})
        public Builder(EndSessionRequest endSessionRequest) {
            this.setRequest(endSessionRequest);
        }

        public EndSessionResponse build() {
            return new EndSessionResponse(this.mRequest, this.mState);
        }

        @MethodParameters(accessFlags={0}, names={"uri"})
        Builder fromUri(Uri uri) {
            this.setState(uri.getQueryParameter(EndSessionResponse.KEY_STATE));
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"request"})
        public Builder setRequest(EndSessionRequest endSessionRequest) {
            this.mRequest = Preconditions.checkNotNull(endSessionRequest, "request cannot be null");
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"state"})
        public Builder setState(String string2) {
            this.mState = Preconditions.checkNullOrNotEmpty(string2, "state must not be empty");
            return this;
        }
    }

}

