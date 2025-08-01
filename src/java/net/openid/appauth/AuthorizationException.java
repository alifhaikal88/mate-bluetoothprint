/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Intent
 *  android.net.Uri
 *  androidx.collection.ArrayMap
 *  dalvik.annotation.MethodParameters
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.Map
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.content.Intent;
import android.net.Uri;
import androidx.collection.ArrayMap;
import dalvik.annotation.MethodParameters;
import java.util.Collections;
import java.util.Map;
import net.openid.appauth.JsonUtil;
import net.openid.appauth.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

public final class AuthorizationException
extends Exception {
    public static final String EXTRA_EXCEPTION = "net.openid.appauth.AuthorizationException";
    private static final int HASH_MULTIPLIER = 31;
    static final String KEY_CODE = "code";
    static final String KEY_ERROR = "error";
    static final String KEY_ERROR_DESCRIPTION = "errorDescription";
    static final String KEY_ERROR_URI = "errorUri";
    static final String KEY_TYPE = "type";
    public static final String PARAM_ERROR = "error";
    public static final String PARAM_ERROR_DESCRIPTION = "error_description";
    public static final String PARAM_ERROR_URI = "error_uri";
    public static final int TYPE_GENERAL_ERROR = 0;
    public static final int TYPE_OAUTH_AUTHORIZATION_ERROR = 1;
    public static final int TYPE_OAUTH_REGISTRATION_ERROR = 4;
    public static final int TYPE_OAUTH_TOKEN_ERROR = 2;
    public static final int TYPE_RESOURCE_SERVER_AUTHORIZATION_ERROR = 3;
    public final int code;
    public final String error;
    public final String errorDescription;
    public final Uri errorUri;
    public final int type;

    @MethodParameters(accessFlags={0, 0, 0, 0, 0, 0}, names={"type", "code", "error", "errorDescription", "errorUri", "rootCause"})
    public AuthorizationException(int n, int n2, String string, String string2, Uri uri, Throwable throwable) {
        super(string2, throwable);
        this.type = n;
        this.code = n2;
        this.error = string;
        this.errorDescription = string2;
        this.errorUri = uri;
    }

    @MethodParameters(accessFlags={0, 0}, names={"code", "error"})
    private static AuthorizationException authEx(int n, String string) {
        AuthorizationException authorizationException = new AuthorizationException(1, n, string, null, null, null);
        return authorizationException;
    }

    @MethodParameters(accessFlags={0}, names={"exceptions"})
    private static /* varargs */ Map<String, AuthorizationException> exceptionMapByString(AuthorizationException ... arrauthorizationException) {
        int n = arrauthorizationException != null ? arrauthorizationException.length : 0;
        ArrayMap arrayMap = new ArrayMap(n);
        if (arrauthorizationException != null) {
            for (AuthorizationException authorizationException : arrauthorizationException) {
                String string = authorizationException.error;
                if (string == null) continue;
                arrayMap.put((Object)string, (Object)authorizationException);
            }
        }
        return Collections.unmodifiableMap((Map)arrayMap);
    }

    @MethodParameters(accessFlags={0}, names={"data"})
    public static AuthorizationException fromIntent(Intent intent) {
        Preconditions.checkNotNull(intent);
        if (!intent.hasExtra(EXTRA_EXCEPTION)) {
            return null;
        }
        try {
            AuthorizationException authorizationException = AuthorizationException.fromJson(intent.getStringExtra(EXTRA_EXCEPTION));
            return authorizationException;
        }
        catch (JSONException jSONException) {
            throw new IllegalArgumentException("Intent contains malformed exception data", (Throwable)jSONException);
        }
    }

    @MethodParameters(accessFlags={0}, names={"jsonStr"})
    public static AuthorizationException fromJson(String string) throws JSONException {
        Preconditions.checkNotEmpty(string, "jsonStr cannot be null or empty");
        return AuthorizationException.fromJson(new JSONObject(string));
    }

    @MethodParameters(accessFlags={0}, names={"json"})
    public static AuthorizationException fromJson(JSONObject jSONObject) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json cannot be null");
        AuthorizationException authorizationException = new AuthorizationException(jSONObject.getInt(KEY_TYPE), jSONObject.getInt(KEY_CODE), JsonUtil.getStringIfDefined(jSONObject, "error"), JsonUtil.getStringIfDefined(jSONObject, KEY_ERROR_DESCRIPTION), JsonUtil.getUriIfDefined(jSONObject, KEY_ERROR_URI), null);
        return authorizationException;
    }

    @MethodParameters(accessFlags={0}, names={"redirectUri"})
    public static AuthorizationException fromOAuthRedirect(Uri uri) {
        String string = uri.getQueryParameter("error");
        String string2 = uri.getQueryParameter(PARAM_ERROR_DESCRIPTION);
        String string3 = uri.getQueryParameter(PARAM_ERROR_URI);
        AuthorizationException authorizationException = AuthorizationRequestErrors.byString(string);
        int n = authorizationException.type;
        int n2 = authorizationException.code;
        if (string2 == null) {
            string2 = authorizationException.errorDescription;
        }
        String string4 = string2;
        Uri uri2 = string3 != null ? Uri.parse((String)string3) : authorizationException.errorUri;
        AuthorizationException authorizationException2 = new AuthorizationException(n, n2, string, string4, uri2, null);
        return authorizationException2;
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"ex", "errorOverride", "errorDescriptionOverride", "errorUriOverride"})
    public static AuthorizationException fromOAuthTemplate(AuthorizationException authorizationException, String string, String string2, Uri uri) {
        int n = authorizationException.type;
        int n2 = authorizationException.code;
        if (string == null) {
            string = authorizationException.error;
        }
        String string3 = string;
        if (string2 == null) {
            string2 = authorizationException.errorDescription;
        }
        String string4 = string2;
        if (uri == null) {
            uri = authorizationException.errorUri;
        }
        AuthorizationException authorizationException2 = new AuthorizationException(n, n2, string3, string4, uri, null);
        return authorizationException2;
    }

    @MethodParameters(accessFlags={0, 0}, names={"ex", "rootCause"})
    public static AuthorizationException fromTemplate(AuthorizationException authorizationException, Throwable throwable) {
        AuthorizationException authorizationException2 = new AuthorizationException(authorizationException.type, authorizationException.code, authorizationException.error, authorizationException.errorDescription, authorizationException.errorUri, throwable);
        return authorizationException2;
    }

    @MethodParameters(accessFlags={0, 0}, names={"code", "errorDescription"})
    private static AuthorizationException generalEx(int n, String string) {
        AuthorizationException authorizationException = new AuthorizationException(0, n, null, string, null, null);
        return authorizationException;
    }

    @MethodParameters(accessFlags={0, 0}, names={"code", "error"})
    private static AuthorizationException registrationEx(int n, String string) {
        AuthorizationException authorizationException = new AuthorizationException(4, n, string, null, null, null);
        return authorizationException;
    }

    @MethodParameters(accessFlags={0, 0}, names={"code", "error"})
    private static AuthorizationException tokenEx(int n, String string) {
        AuthorizationException authorizationException = new AuthorizationException(2, n, string, null, null, null);
        return authorizationException;
    }

    @MethodParameters(accessFlags={0}, names={"obj"})
    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (object != null) {
            if (!(object instanceof AuthorizationException)) {
                return false;
            }
            AuthorizationException authorizationException = (AuthorizationException)((Object)object);
            return this.type == authorizationException.type && this.code == authorizationException.code;
        }
        return false;
    }

    public int hashCode() {
        return 31 * (31 + this.type) + this.code;
    }

    public Intent toIntent() {
        Intent intent = new Intent();
        intent.putExtra(EXTRA_EXCEPTION, this.toJsonString());
        return intent;
    }

    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.put(jSONObject, KEY_TYPE, this.type);
        JsonUtil.put(jSONObject, KEY_CODE, this.code);
        JsonUtil.putIfNotNull(jSONObject, "error", this.error);
        JsonUtil.putIfNotNull(jSONObject, KEY_ERROR_DESCRIPTION, this.errorDescription);
        JsonUtil.putIfNotNull(jSONObject, KEY_ERROR_URI, this.errorUri);
        return jSONObject;
    }

    public String toJsonString() {
        return this.toJson().toString();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AuthorizationException: ");
        stringBuilder.append(this.toJsonString());
        return stringBuilder.toString();
    }

    public static final class AuthorizationRequestErrors {
        public static final AuthorizationException ACCESS_DENIED;
        public static final AuthorizationException CLIENT_ERROR;
        public static final AuthorizationException INVALID_REQUEST;
        public static final AuthorizationException INVALID_SCOPE;
        public static final AuthorizationException OTHER;
        public static final AuthorizationException SERVER_ERROR;
        public static final AuthorizationException STATE_MISMATCH;
        private static final Map<String, AuthorizationException> STRING_TO_EXCEPTION;
        public static final AuthorizationException TEMPORARILY_UNAVAILABLE;
        public static final AuthorizationException UNAUTHORIZED_CLIENT;
        public static final AuthorizationException UNSUPPORTED_RESPONSE_TYPE;

        static {
            AuthorizationException authorizationException;
            AuthorizationException authorizationException2;
            AuthorizationException authorizationException3;
            AuthorizationException authorizationException4;
            AuthorizationException authorizationException5;
            AuthorizationException authorizationException6;
            AuthorizationException authorizationException7;
            AuthorizationException authorizationException8;
            AuthorizationException authorizationException9;
            INVALID_REQUEST = authorizationException5 = AuthorizationException.authEx(1000, "invalid_request");
            UNAUTHORIZED_CLIENT = authorizationException2 = AuthorizationException.authEx(1001, "unauthorized_client");
            ACCESS_DENIED = authorizationException6 = AuthorizationException.authEx(1002, "access_denied");
            UNSUPPORTED_RESPONSE_TYPE = authorizationException8 = AuthorizationException.authEx(1003, "unsupported_response_type");
            INVALID_SCOPE = authorizationException3 = AuthorizationException.authEx(1004, "invalid_scope");
            SERVER_ERROR = authorizationException9 = AuthorizationException.authEx(1005, "server_error");
            TEMPORARILY_UNAVAILABLE = authorizationException4 = AuthorizationException.authEx(1006, "temporarily_unavailable");
            CLIENT_ERROR = authorizationException = AuthorizationException.authEx(1007, null);
            OTHER = authorizationException7 = AuthorizationException.authEx(1008, null);
            STATE_MISMATCH = AuthorizationException.generalEx(9, "Response state param did not match request state");
            STRING_TO_EXCEPTION = AuthorizationException.exceptionMapByString(new AuthorizationException[]{authorizationException5, authorizationException2, authorizationException6, authorizationException8, authorizationException3, authorizationException9, authorizationException4, authorizationException, authorizationException7});
        }

        @MethodParameters(accessFlags={0}, names={"error"})
        public static AuthorizationException byString(String string) {
            AuthorizationException authorizationException = (AuthorizationException)((Object)STRING_TO_EXCEPTION.get((Object)string));
            if (authorizationException != null) {
                return authorizationException;
            }
            return OTHER;
        }
    }

    public static final class GeneralErrors {
        public static final AuthorizationException ID_TOKEN_PARSING_ERROR;
        public static final AuthorizationException ID_TOKEN_VALIDATION_ERROR;
        public static final AuthorizationException INVALID_DISCOVERY_DOCUMENT;
        public static final AuthorizationException INVALID_REGISTRATION_RESPONSE;
        public static final AuthorizationException JSON_DESERIALIZATION_ERROR;
        public static final AuthorizationException NETWORK_ERROR;
        public static final AuthorizationException PROGRAM_CANCELED_AUTH_FLOW;
        public static final AuthorizationException SERVER_ERROR;
        public static final AuthorizationException TOKEN_RESPONSE_CONSTRUCTION_ERROR;
        public static final AuthorizationException USER_CANCELED_AUTH_FLOW;

        static {
            INVALID_DISCOVERY_DOCUMENT = AuthorizationException.generalEx(0, "Invalid discovery document");
            USER_CANCELED_AUTH_FLOW = AuthorizationException.generalEx(1, "User cancelled flow");
            PROGRAM_CANCELED_AUTH_FLOW = AuthorizationException.generalEx(2, "Flow cancelled programmatically");
            NETWORK_ERROR = AuthorizationException.generalEx(3, "Network error");
            SERVER_ERROR = AuthorizationException.generalEx(4, "Server error");
            JSON_DESERIALIZATION_ERROR = AuthorizationException.generalEx(5, "JSON deserialization error");
            TOKEN_RESPONSE_CONSTRUCTION_ERROR = AuthorizationException.generalEx(6, "Token response construction error");
            INVALID_REGISTRATION_RESPONSE = AuthorizationException.generalEx(7, "Invalid registration response");
            ID_TOKEN_PARSING_ERROR = AuthorizationException.generalEx(8, "Unable to parse ID Token");
            ID_TOKEN_VALIDATION_ERROR = AuthorizationException.generalEx(9, "Invalid ID Token");
        }
    }

    public static final class RegistrationRequestErrors {
        public static final AuthorizationException CLIENT_ERROR;
        public static final AuthorizationException INVALID_CLIENT_METADATA;
        public static final AuthorizationException INVALID_REDIRECT_URI;
        public static final AuthorizationException INVALID_REQUEST;
        public static final AuthorizationException OTHER;
        private static final Map<String, AuthorizationException> STRING_TO_EXCEPTION;

        static {
            AuthorizationException authorizationException;
            AuthorizationException authorizationException2;
            AuthorizationException authorizationException3;
            AuthorizationException authorizationException4;
            AuthorizationException authorizationException5;
            INVALID_REQUEST = authorizationException3 = AuthorizationException.registrationEx(4000, "invalid_request");
            INVALID_REDIRECT_URI = authorizationException = AuthorizationException.registrationEx(4001, "invalid_redirect_uri");
            INVALID_CLIENT_METADATA = authorizationException4 = AuthorizationException.registrationEx(4002, "invalid_client_metadata");
            CLIENT_ERROR = authorizationException5 = AuthorizationException.registrationEx(4003, null);
            OTHER = authorizationException2 = AuthorizationException.registrationEx(4004, null);
            STRING_TO_EXCEPTION = AuthorizationException.exceptionMapByString(new AuthorizationException[]{authorizationException3, authorizationException, authorizationException4, authorizationException5, authorizationException2});
        }

        @MethodParameters(accessFlags={0}, names={"error"})
        public static AuthorizationException byString(String string) {
            AuthorizationException authorizationException = (AuthorizationException)((Object)STRING_TO_EXCEPTION.get((Object)string));
            if (authorizationException != null) {
                return authorizationException;
            }
            return OTHER;
        }
    }

    public static final class TokenRequestErrors {
        public static final AuthorizationException CLIENT_ERROR;
        public static final AuthorizationException INVALID_CLIENT;
        public static final AuthorizationException INVALID_GRANT;
        public static final AuthorizationException INVALID_REQUEST;
        public static final AuthorizationException INVALID_SCOPE;
        public static final AuthorizationException OTHER;
        private static final Map<String, AuthorizationException> STRING_TO_EXCEPTION;
        public static final AuthorizationException UNAUTHORIZED_CLIENT;
        public static final AuthorizationException UNSUPPORTED_GRANT_TYPE;

        static {
            AuthorizationException authorizationException;
            AuthorizationException authorizationException2;
            AuthorizationException authorizationException3;
            AuthorizationException authorizationException4;
            AuthorizationException authorizationException5;
            AuthorizationException authorizationException6;
            AuthorizationException authorizationException7;
            AuthorizationException authorizationException8;
            INVALID_REQUEST = authorizationException5 = AuthorizationException.tokenEx(2000, "invalid_request");
            INVALID_CLIENT = authorizationException2 = AuthorizationException.tokenEx(2001, "invalid_client");
            INVALID_GRANT = authorizationException6 = AuthorizationException.tokenEx(2002, "invalid_grant");
            UNAUTHORIZED_CLIENT = authorizationException7 = AuthorizationException.tokenEx(2003, "unauthorized_client");
            UNSUPPORTED_GRANT_TYPE = authorizationException3 = AuthorizationException.tokenEx(2004, "unsupported_grant_type");
            INVALID_SCOPE = authorizationException8 = AuthorizationException.tokenEx(2005, "invalid_scope");
            CLIENT_ERROR = authorizationException4 = AuthorizationException.tokenEx(2006, null);
            OTHER = authorizationException = AuthorizationException.tokenEx(2007, null);
            STRING_TO_EXCEPTION = AuthorizationException.exceptionMapByString(new AuthorizationException[]{authorizationException5, authorizationException2, authorizationException6, authorizationException7, authorizationException3, authorizationException8, authorizationException4, authorizationException});
        }

        @MethodParameters(accessFlags={0}, names={"error"})
        public static AuthorizationException byString(String string) {
            AuthorizationException authorizationException = (AuthorizationException)((Object)STRING_TO_EXCEPTION.get((Object)string));
            if (authorizationException != null) {
                return authorizationException;
            }
            return OTHER;
        }
    }

}

