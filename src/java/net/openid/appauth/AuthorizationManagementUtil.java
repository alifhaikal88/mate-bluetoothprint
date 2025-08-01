/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.net.Uri
 *  android.util.Base64
 *  dalvik.annotation.MethodParameters
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.security.SecureRandom
 *  net.openid.appauth.AuthorizationManagementRequest
 *  net.openid.appauth.AuthorizationManagementResponse
 *  net.openid.appauth.AuthorizationRequest
 *  net.openid.appauth.AuthorizationResponse
 *  net.openid.appauth.AuthorizationResponse$Builder
 *  net.openid.appauth.EndSessionRequest
 *  net.openid.appauth.EndSessionResponse
 *  net.openid.appauth.EndSessionResponse$Builder
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import dalvik.annotation.MethodParameters;
import java.security.SecureRandom;
import net.openid.appauth.AuthorizationManagementRequest;
import net.openid.appauth.AuthorizationManagementResponse;
import net.openid.appauth.AuthorizationRequest;
import net.openid.appauth.AuthorizationResponse;
import net.openid.appauth.EndSessionRequest;
import net.openid.appauth.EndSessionResponse;
import net.openid.appauth.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

class AuthorizationManagementUtil {
    public static final String REQUEST_TYPE_AUTHORIZATION = "authorization";
    public static final String REQUEST_TYPE_END_SESSION = "end_session";
    private static final int STATE_LENGTH = 16;

    AuthorizationManagementUtil() {
    }

    static String generateRandomState() {
        SecureRandom secureRandom = new SecureRandom();
        byte[] arrby = new byte[16];
        secureRandom.nextBytes(arrby);
        return Base64.encodeToString((byte[])arrby, (int)11);
    }

    @MethodParameters(accessFlags={0, 0}, names={"jsonStr", "type"})
    static AuthorizationManagementRequest requestFrom(String string2, String string3) throws JSONException {
        Preconditions.checkNotNull(string2, "jsonStr can not be null");
        JSONObject jSONObject = new JSONObject(string2);
        if (REQUEST_TYPE_AUTHORIZATION.equals((Object)string3)) {
            return AuthorizationRequest.jsonDeserialize((JSONObject)jSONObject);
        }
        if (REQUEST_TYPE_END_SESSION.equals((Object)string3)) {
            return EndSessionRequest.jsonDeserialize((JSONObject)jSONObject);
        }
        throw new IllegalArgumentException("No AuthorizationManagementRequest found matching to this json schema");
    }

    @MethodParameters(accessFlags={0}, names={"request"})
    static String requestTypeFor(AuthorizationManagementRequest authorizationManagementRequest) {
        if (authorizationManagementRequest instanceof AuthorizationRequest) {
            return REQUEST_TYPE_AUTHORIZATION;
        }
        if (authorizationManagementRequest instanceof EndSessionRequest) {
            return REQUEST_TYPE_END_SESSION;
        }
        return null;
    }

    @MethodParameters(accessFlags={0}, names={"dataIntent"})
    static AuthorizationManagementResponse responseFrom(Intent intent) {
        if (EndSessionResponse.containsEndSessionResponse((Intent)intent)) {
            return EndSessionResponse.fromIntent((Intent)intent);
        }
        if (AuthorizationResponse.containsAuthorizationResponse((Intent)intent)) {
            return AuthorizationResponse.fromIntent((Intent)intent);
        }
        throw new IllegalArgumentException("Malformed intent");
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "uri"})
    static AuthorizationManagementResponse responseWith(AuthorizationManagementRequest authorizationManagementRequest, Uri uri) {
        if (authorizationManagementRequest instanceof AuthorizationRequest) {
            return new AuthorizationResponse.Builder((AuthorizationRequest)authorizationManagementRequest).fromUri(uri).build();
        }
        if (authorizationManagementRequest instanceof EndSessionRequest) {
            return new EndSessionResponse.Builder((EndSessionRequest)authorizationManagementRequest).fromUri(uri).build();
        }
        throw new IllegalArgumentException("Malformed request or uri");
    }
}

