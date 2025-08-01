/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  dalvik.annotation.MethodParameters
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.TimeUnit
 *  net.openid.appauth.AdditionalParamsProcessor
 *  net.openid.appauth.JsonUtil
 *  net.openid.appauth.RegistrationRequest
 *  net.openid.appauth.SystemClock
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.net.Uri;
import dalvik.annotation.MethodParameters;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import net.openid.appauth.AdditionalParamsProcessor;
import net.openid.appauth.Clock;
import net.openid.appauth.JsonUtil;
import net.openid.appauth.Preconditions;
import net.openid.appauth.RegistrationRequest;
import net.openid.appauth.SystemClock;
import org.json.JSONException;
import org.json.JSONObject;

public class RegistrationResponse {
    private static final Set<String> BUILT_IN_PARAMS = new HashSet((Collection)Arrays.asList((Object[])new String[]{"client_id", "client_secret", "client_secret_expires_at", "registration_access_token", "registration_client_uri", "client_id_issued_at", "token_endpoint_auth_method"}));
    static final String KEY_ADDITIONAL_PARAMETERS = "additionalParameters";
    static final String KEY_REQUEST = "request";
    static final String PARAM_CLIENT_ID = "client_id";
    static final String PARAM_CLIENT_ID_ISSUED_AT = "client_id_issued_at";
    static final String PARAM_CLIENT_SECRET = "client_secret";
    static final String PARAM_CLIENT_SECRET_EXPIRES_AT = "client_secret_expires_at";
    static final String PARAM_REGISTRATION_ACCESS_TOKEN = "registration_access_token";
    static final String PARAM_REGISTRATION_CLIENT_URI = "registration_client_uri";
    static final String PARAM_TOKEN_ENDPOINT_AUTH_METHOD = "token_endpoint_auth_method";
    public final Map<String, String> additionalParameters;
    public final String clientId;
    public final Long clientIdIssuedAt;
    public final String clientSecret;
    public final Long clientSecretExpiresAt;
    public final String registrationAccessToken;
    public final Uri registrationClientUri;
    public final RegistrationRequest request;
    public final String tokenEndpointAuthMethod;

    @MethodParameters(accessFlags={0, 0, 0, 0, 0, 0, 0, 0, 0}, names={"request", "clientId", "clientIdIssuedAt", "clientSecret", "clientSecretExpiresAt", "registrationAccessToken", "registrationClientUri", "tokenEndpointAuthMethod", "additionalParameters"})
    private RegistrationResponse(RegistrationRequest registrationRequest, String string2, Long l2, String string3, Long l3, String string4, Uri uri, String string5, Map<String, String> map) {
        this.request = registrationRequest;
        this.clientId = string2;
        this.clientIdIssuedAt = l2;
        this.clientSecret = string3;
        this.clientSecretExpiresAt = l3;
        this.registrationAccessToken = string4;
        this.registrationClientUri = uri;
        this.tokenEndpointAuthMethod = string5;
        this.additionalParameters = map;
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "jsonStr"})
    public static RegistrationResponse fromJson(RegistrationRequest registrationRequest, String string2) throws JSONException, MissingArgumentException {
        Preconditions.checkNotEmpty(string2, "jsonStr cannot be null or empty");
        return RegistrationResponse.fromJson(registrationRequest, new JSONObject(string2));
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "json"})
    public static RegistrationResponse fromJson(RegistrationRequest registrationRequest, JSONObject jSONObject) throws JSONException, MissingArgumentException {
        Preconditions.checkNotNull(registrationRequest, "registration request cannot be null");
        return new Builder(registrationRequest).fromResponseJson(jSONObject).build();
    }

    @MethodParameters(accessFlags={0}, names={"jsonStr"})
    public static RegistrationResponse jsonDeserialize(String string2) throws JSONException {
        Preconditions.checkNotEmpty(string2, "jsonStr cannot be null or empty");
        return RegistrationResponse.jsonDeserialize(new JSONObject(string2));
    }

    @MethodParameters(accessFlags={0}, names={"json"})
    public static RegistrationResponse jsonDeserialize(JSONObject jSONObject) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json cannot be null");
        if (jSONObject.has(KEY_REQUEST)) {
            RegistrationResponse registrationResponse = new RegistrationResponse(RegistrationRequest.jsonDeserialize((JSONObject)jSONObject.getJSONObject(KEY_REQUEST)), JsonUtil.getString((JSONObject)jSONObject, (String)PARAM_CLIENT_ID), JsonUtil.getLongIfDefined((JSONObject)jSONObject, (String)PARAM_CLIENT_ID_ISSUED_AT), JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)PARAM_CLIENT_SECRET), JsonUtil.getLongIfDefined((JSONObject)jSONObject, (String)PARAM_CLIENT_SECRET_EXPIRES_AT), JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)PARAM_REGISTRATION_ACCESS_TOKEN), JsonUtil.getUriIfDefined((JSONObject)jSONObject, (String)PARAM_REGISTRATION_CLIENT_URI), JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)PARAM_TOKEN_ENDPOINT_AUTH_METHOD), (Map<String, String>)JsonUtil.getStringMap((JSONObject)jSONObject, (String)KEY_ADDITIONAL_PARAMETERS));
            return registrationResponse;
        }
        throw new IllegalArgumentException("registration request not found in JSON");
    }

    public boolean hasClientSecretExpired() {
        return this.hasClientSecretExpired((Clock)SystemClock.INSTANCE);
    }

    @MethodParameters(accessFlags={0}, names={"clock"})
    boolean hasClientSecretExpired(Clock clock) {
        Long l2 = TimeUnit.MILLISECONDS.toSeconds(Preconditions.checkNotNull(clock).getCurrentTimeMillis());
        return this.clientSecretExpiresAt != null && l2 > this.clientSecretExpiresAt;
    }

    public JSONObject jsonSerialize() {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.put((JSONObject)jSONObject, (String)KEY_REQUEST, (JSONObject)this.request.jsonSerialize());
        JsonUtil.put((JSONObject)jSONObject, (String)PARAM_CLIENT_ID, (String)this.clientId);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)PARAM_CLIENT_ID_ISSUED_AT, (Long)this.clientIdIssuedAt);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)PARAM_CLIENT_SECRET, (String)this.clientSecret);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)PARAM_CLIENT_SECRET_EXPIRES_AT, (Long)this.clientSecretExpiresAt);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)PARAM_REGISTRATION_ACCESS_TOKEN, (String)this.registrationAccessToken);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)PARAM_REGISTRATION_CLIENT_URI, (Uri)this.registrationClientUri);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)PARAM_TOKEN_ENDPOINT_AUTH_METHOD, (String)this.tokenEndpointAuthMethod);
        JsonUtil.put((JSONObject)jSONObject, (String)KEY_ADDITIONAL_PARAMETERS, (JSONObject)JsonUtil.mapToJsonObject(this.additionalParameters));
        return jSONObject;
    }

    public String jsonSerializeString() {
        return this.jsonSerialize().toString();
    }

    public static final class Builder {
        private Map<String, String> mAdditionalParameters = Collections.emptyMap();
        private String mClientId;
        private Long mClientIdIssuedAt;
        private String mClientSecret;
        private Long mClientSecretExpiresAt;
        private String mRegistrationAccessToken;
        private Uri mRegistrationClientUri;
        private RegistrationRequest mRequest;
        private String mTokenEndpointAuthMethod;

        @MethodParameters(accessFlags={0}, names={"request"})
        public Builder(RegistrationRequest registrationRequest) {
            this.setRequest(registrationRequest);
        }

        public RegistrationResponse build() {
            RegistrationResponse registrationResponse = new RegistrationResponse(this.mRequest, this.mClientId, this.mClientIdIssuedAt, this.mClientSecret, this.mClientSecretExpiresAt, this.mRegistrationAccessToken, this.mRegistrationClientUri, this.mTokenEndpointAuthMethod, this.mAdditionalParameters);
            return registrationResponse;
        }

        @MethodParameters(accessFlags={0}, names={"json"})
        public Builder fromResponseJson(JSONObject jSONObject) throws JSONException, MissingArgumentException {
            String string2;
            this.setClientId(JsonUtil.getString((JSONObject)jSONObject, (String)RegistrationResponse.PARAM_CLIENT_ID));
            this.setClientIdIssuedAt(JsonUtil.getLongIfDefined((JSONObject)jSONObject, (String)RegistrationResponse.PARAM_CLIENT_ID_ISSUED_AT));
            if (jSONObject.has(RegistrationResponse.PARAM_CLIENT_SECRET)) {
                if (jSONObject.has(RegistrationResponse.PARAM_CLIENT_SECRET_EXPIRES_AT)) {
                    this.setClientSecret(jSONObject.getString(RegistrationResponse.PARAM_CLIENT_SECRET));
                    this.setClientSecretExpiresAt(jSONObject.getLong(RegistrationResponse.PARAM_CLIENT_SECRET_EXPIRES_AT));
                } else {
                    throw new MissingArgumentException(RegistrationResponse.PARAM_CLIENT_SECRET_EXPIRES_AT);
                }
            }
            if (jSONObject.has(string2 = RegistrationResponse.PARAM_REGISTRATION_ACCESS_TOKEN) != jSONObject.has(RegistrationResponse.PARAM_REGISTRATION_CLIENT_URI)) {
                if (jSONObject.has(string2)) {
                    string2 = RegistrationResponse.PARAM_REGISTRATION_CLIENT_URI;
                }
                throw new MissingArgumentException(string2);
            }
            this.setRegistrationAccessToken(JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)string2));
            this.setRegistrationClientUri(JsonUtil.getUriIfDefined((JSONObject)jSONObject, (String)RegistrationResponse.PARAM_REGISTRATION_CLIENT_URI));
            this.setTokenEndpointAuthMethod(JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)RegistrationResponse.PARAM_TOKEN_ENDPOINT_AUTH_METHOD));
            this.setAdditionalParameters((Map<String, String>)AdditionalParamsProcessor.extractAdditionalParams((JSONObject)jSONObject, (Set)BUILT_IN_PARAMS));
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"jsonStr"})
        public Builder fromResponseJsonString(String string2) throws JSONException, MissingArgumentException {
            Preconditions.checkNotEmpty(string2, "json cannot be null or empty");
            return this.fromResponseJson(new JSONObject(string2));
        }

        @MethodParameters(accessFlags={0}, names={"additionalParameters"})
        public Builder setAdditionalParameters(Map<String, String> map) {
            this.mAdditionalParameters = AdditionalParamsProcessor.checkAdditionalParams(map, (Set)BUILT_IN_PARAMS);
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"clientId"})
        public Builder setClientId(String string2) {
            Preconditions.checkNotEmpty(string2, "client ID cannot be null or empty");
            this.mClientId = string2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"clientIdIssuedAt"})
        public Builder setClientIdIssuedAt(Long l2) {
            this.mClientIdIssuedAt = l2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"clientSecret"})
        public Builder setClientSecret(String string2) {
            this.mClientSecret = string2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"clientSecretExpiresAt"})
        public Builder setClientSecretExpiresAt(Long l2) {
            this.mClientSecretExpiresAt = l2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"registrationAccessToken"})
        public Builder setRegistrationAccessToken(String string2) {
            this.mRegistrationAccessToken = string2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"registrationClientUri"})
        public Builder setRegistrationClientUri(Uri uri) {
            this.mRegistrationClientUri = uri;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"request"})
        public Builder setRequest(RegistrationRequest registrationRequest) {
            this.mRequest = Preconditions.checkNotNull(registrationRequest, "request cannot be null");
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"tokenEndpointAuthMethod"})
        public Builder setTokenEndpointAuthMethod(String string2) {
            this.mTokenEndpointAuthMethod = string2;
            return this;
        }
    }

    public static class MissingArgumentException
    extends Exception {
        private String mMissingField;

        @MethodParameters(accessFlags={0}, names={"field"})
        public MissingArgumentException(String string2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Missing mandatory registration field: ");
            stringBuilder.append(string2);
            super(stringBuilder.toString());
            this.mMissingField = string2;
        }

        public String getMissingField() {
            return this.mMissingField;
        }
    }

}

