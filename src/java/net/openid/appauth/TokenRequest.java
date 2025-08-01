/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  dalvik.annotation.MethodParameters
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  net.openid.appauth.AdditionalParamsProcessor
 *  net.openid.appauth.AsciiStringListUtil
 *  net.openid.appauth.AuthorizationServiceConfiguration
 *  net.openid.appauth.CodeVerifierUtil
 *  net.openid.appauth.JsonUtil
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.net.Uri;
import android.text.TextUtils;
import dalvik.annotation.MethodParameters;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.openid.appauth.AdditionalParamsProcessor;
import net.openid.appauth.AsciiStringListUtil;
import net.openid.appauth.AuthorizationServiceConfiguration;
import net.openid.appauth.CodeVerifierUtil;
import net.openid.appauth.JsonUtil;
import net.openid.appauth.Preconditions;
import org.json.JSONException;
import org.json.JSONObject;

public class TokenRequest {
    private static final Set<String> BUILT_IN_PARAMS = Collections.unmodifiableSet((Set)new HashSet((Collection)Arrays.asList((Object[])new String[]{"client_id", "code", "code_verifier", "grant_type", "redirect_uri", "refresh_token", "scope"})));
    public static final String GRANT_TYPE_CLIENT_CREDENTIALS = "client_credentials";
    public static final String GRANT_TYPE_PASSWORD = "password";
    static final String KEY_ADDITIONAL_PARAMETERS = "additionalParameters";
    static final String KEY_AUTHORIZATION_CODE = "authorizationCode";
    static final String KEY_CLIENT_ID = "clientId";
    static final String KEY_CODE_VERIFIER = "codeVerifier";
    static final String KEY_CONFIGURATION = "configuration";
    static final String KEY_GRANT_TYPE = "grantType";
    static final String KEY_NONCE = "nonce";
    static final String KEY_REDIRECT_URI = "redirectUri";
    static final String KEY_REFRESH_TOKEN = "refreshToken";
    static final String KEY_SCOPE = "scope";
    public static final String PARAM_CLIENT_ID = "client_id";
    static final String PARAM_CODE = "code";
    static final String PARAM_CODE_VERIFIER = "code_verifier";
    static final String PARAM_GRANT_TYPE = "grant_type";
    static final String PARAM_REDIRECT_URI = "redirect_uri";
    static final String PARAM_REFRESH_TOKEN = "refresh_token";
    static final String PARAM_SCOPE = "scope";
    public final Map<String, String> additionalParameters;
    public final String authorizationCode;
    public final String clientId;
    public final String codeVerifier;
    public final AuthorizationServiceConfiguration configuration;
    public final String grantType;
    public final String nonce;
    public final Uri redirectUri;
    public final String refreshToken;
    public final String scope;

    @MethodParameters(accessFlags={0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, names={"configuration", "clientId", "nonce", "grantType", "redirectUri", "scope", "authorizationCode", "refreshToken", "codeVerifier", "additionalParameters"})
    private TokenRequest(AuthorizationServiceConfiguration authorizationServiceConfiguration, String string2, String string3, String string4, Uri uri, String string5, String string6, String string7, String string8, Map<String, String> map) {
        this.configuration = authorizationServiceConfiguration;
        this.clientId = string2;
        this.nonce = string3;
        this.grantType = string4;
        this.redirectUri = uri;
        this.scope = string5;
        this.authorizationCode = string6;
        this.refreshToken = string7;
        this.codeVerifier = string8;
        this.additionalParameters = map;
    }

    @MethodParameters(accessFlags={0}, names={"json"})
    public static TokenRequest jsonDeserialize(String string2) throws JSONException {
        Preconditions.checkNotNull(string2, "json string cannot be null");
        return TokenRequest.jsonDeserialize(new JSONObject(string2));
    }

    @MethodParameters(accessFlags={0}, names={"json"})
    public static TokenRequest jsonDeserialize(JSONObject jSONObject) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json object cannot be null");
        TokenRequest tokenRequest = new TokenRequest(AuthorizationServiceConfiguration.fromJson((JSONObject)jSONObject.getJSONObject(KEY_CONFIGURATION)), JsonUtil.getString((JSONObject)jSONObject, (String)KEY_CLIENT_ID), JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)KEY_NONCE), JsonUtil.getString((JSONObject)jSONObject, (String)KEY_GRANT_TYPE), JsonUtil.getUriIfDefined((JSONObject)jSONObject, (String)KEY_REDIRECT_URI), JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)"scope"), JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)KEY_AUTHORIZATION_CODE), JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)KEY_REFRESH_TOKEN), JsonUtil.getStringIfDefined((JSONObject)jSONObject, (String)KEY_CODE_VERIFIER), (Map<String, String>)JsonUtil.getStringMap((JSONObject)jSONObject, (String)KEY_ADDITIONAL_PARAMETERS));
        return tokenRequest;
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"map", "key", "value"})
    private void putIfNotNull(Map<String, String> map, String string2, Object object) {
        if (object != null) {
            map.put((Object)string2, (Object)object.toString());
        }
    }

    public Map<String, String> getRequestParameters() {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)PARAM_GRANT_TYPE, (Object)this.grantType);
        this.putIfNotNull((Map<String, String>)hashMap, PARAM_REDIRECT_URI, (Object)this.redirectUri);
        this.putIfNotNull((Map<String, String>)hashMap, PARAM_CODE, this.authorizationCode);
        this.putIfNotNull((Map<String, String>)hashMap, PARAM_REFRESH_TOKEN, this.refreshToken);
        this.putIfNotNull((Map<String, String>)hashMap, PARAM_CODE_VERIFIER, this.codeVerifier);
        this.putIfNotNull((Map<String, String>)hashMap, "scope", this.scope);
        for (Map.Entry entry : this.additionalParameters.entrySet()) {
            hashMap.put((Object)((String)entry.getKey()), (Object)((String)entry.getValue()));
        }
        return hashMap;
    }

    public Set<String> getScopeSet() {
        return AsciiStringListUtil.stringToSet((String)this.scope);
    }

    public JSONObject jsonSerialize() {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.put((JSONObject)jSONObject, (String)KEY_CONFIGURATION, (JSONObject)this.configuration.toJson());
        JsonUtil.put((JSONObject)jSONObject, (String)KEY_CLIENT_ID, (String)this.clientId);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)KEY_NONCE, (String)this.nonce);
        JsonUtil.put((JSONObject)jSONObject, (String)KEY_GRANT_TYPE, (String)this.grantType);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)KEY_REDIRECT_URI, (Uri)this.redirectUri);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)"scope", (String)this.scope);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)KEY_AUTHORIZATION_CODE, (String)this.authorizationCode);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)KEY_REFRESH_TOKEN, (String)this.refreshToken);
        JsonUtil.putIfNotNull((JSONObject)jSONObject, (String)KEY_CODE_VERIFIER, (String)this.codeVerifier);
        JsonUtil.put((JSONObject)jSONObject, (String)KEY_ADDITIONAL_PARAMETERS, (JSONObject)JsonUtil.mapToJsonObject(this.additionalParameters));
        return jSONObject;
    }

    public String jsonSerializeString() {
        return this.jsonSerialize().toString();
    }

    public static final class Builder {
        private Map<String, String> mAdditionalParameters;
        private String mAuthorizationCode;
        private String mClientId;
        private String mCodeVerifier;
        private AuthorizationServiceConfiguration mConfiguration;
        private String mGrantType;
        private String mNonce;
        private Uri mRedirectUri;
        private String mRefreshToken;
        private String mScope;

        @MethodParameters(accessFlags={0, 0}, names={"configuration", "clientId"})
        public Builder(AuthorizationServiceConfiguration authorizationServiceConfiguration, String string2) {
            this.setConfiguration(authorizationServiceConfiguration);
            this.setClientId(string2);
            this.mAdditionalParameters = new LinkedHashMap();
        }

        private String inferGrantType() {
            String string2 = this.mGrantType;
            if (string2 != null) {
                return string2;
            }
            if (this.mAuthorizationCode != null) {
                return "authorization_code";
            }
            if (this.mRefreshToken != null) {
                return TokenRequest.PARAM_REFRESH_TOKEN;
            }
            throw new IllegalStateException("grant type not specified and cannot be inferred");
        }

        public TokenRequest build() {
            String string2 = this.inferGrantType();
            if ("authorization_code".equals((Object)string2)) {
                Preconditions.checkNotNull(this.mAuthorizationCode, "authorization code must be specified for grant_type = authorization_code");
            }
            if (TokenRequest.PARAM_REFRESH_TOKEN.equals((Object)string2)) {
                Preconditions.checkNotNull(this.mRefreshToken, "refresh token must be specified for grant_type = refresh_token");
            }
            if (string2.equals((Object)"authorization_code") && this.mRedirectUri == null) {
                throw new IllegalStateException("no redirect URI specified on token request for code exchange");
            }
            TokenRequest tokenRequest = new TokenRequest(this.mConfiguration, this.mClientId, this.mNonce, string2, this.mRedirectUri, this.mScope, this.mAuthorizationCode, this.mRefreshToken, this.mCodeVerifier, Collections.unmodifiableMap(this.mAdditionalParameters));
            return tokenRequest;
        }

        @MethodParameters(accessFlags={0}, names={"additionalParameters"})
        public Builder setAdditionalParameters(Map<String, String> map) {
            this.mAdditionalParameters = AdditionalParamsProcessor.checkAdditionalParams(map, (Set)BUILT_IN_PARAMS);
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"authorizationCode"})
        public Builder setAuthorizationCode(String string2) {
            Preconditions.checkNullOrNotEmpty(string2, "authorization code must not be empty");
            this.mAuthorizationCode = string2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"clientId"})
        public Builder setClientId(String string2) {
            this.mClientId = Preconditions.checkNotEmpty(string2, "clientId cannot be null or empty");
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"codeVerifier"})
        public Builder setCodeVerifier(String string2) {
            if (string2 != null) {
                CodeVerifierUtil.checkCodeVerifier((String)string2);
            }
            this.mCodeVerifier = string2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"configuration"})
        public Builder setConfiguration(AuthorizationServiceConfiguration authorizationServiceConfiguration) {
            this.mConfiguration = Preconditions.checkNotNull(authorizationServiceConfiguration);
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"grantType"})
        public Builder setGrantType(String string2) {
            this.mGrantType = Preconditions.checkNotEmpty(string2, "grantType cannot be null or empty");
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"nonce"})
        public Builder setNonce(String string2) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                this.mNonce = null;
                return this;
            }
            this.mNonce = string2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"redirectUri"})
        public Builder setRedirectUri(Uri uri) {
            if (uri != null) {
                Preconditions.checkNotNull(uri.getScheme(), "redirectUri must have a scheme");
            }
            this.mRedirectUri = uri;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"refreshToken"})
        public Builder setRefreshToken(String string2) {
            if (string2 != null) {
                Preconditions.checkNotEmpty(string2, "refresh token cannot be empty if defined");
            }
            this.mRefreshToken = string2;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"scope"})
        public Builder setScope(String string2) {
            if (TextUtils.isEmpty((CharSequence)string2)) {
                this.mScope = null;
                return this;
            }
            this.setScopes(string2.split(" +"));
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"scopes"})
        public Builder setScopes(Iterable<String> iterable) {
            this.mScope = AsciiStringListUtil.iterableToString(iterable);
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"scopes"})
        public /* varargs */ Builder setScopes(String ... arrstring) {
            if (arrstring == null) {
                arrstring = new String[]{};
            }
            this.setScopes((Iterable<String>)Arrays.asList((Object[])arrstring));
            return this;
        }
    }

}

