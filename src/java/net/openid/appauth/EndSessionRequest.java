/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  dalvik.annotation.MethodParameters
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  net.openid.appauth.AdditionalParamsProcessor
 *  net.openid.appauth.AuthorizationManagementRequest
 *  net.openid.appauth.AuthorizationServiceConfiguration
 *  net.openid.appauth.internal.UriUtil
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.net.Uri;
import dalvik.annotation.MethodParameters;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import net.openid.appauth.AdditionalParamsProcessor;
import net.openid.appauth.AsciiStringListUtil;
import net.openid.appauth.AuthorizationManagementRequest;
import net.openid.appauth.AuthorizationManagementUtil;
import net.openid.appauth.AuthorizationServiceConfiguration;
import net.openid.appauth.JsonUtil;
import net.openid.appauth.Preconditions;
import net.openid.appauth.internal.UriUtil;
import org.json.JSONException;
import org.json.JSONObject;

public class EndSessionRequest
implements AuthorizationManagementRequest {
    private static final Set<String> BUILT_IN_PARAMS = AdditionalParamsProcessor.builtInParams((String[])new String[]{"id_token_hint", "post_logout_redirect_uri", "state", "ui_locales"});
    private static final String KEY_ADDITIONAL_PARAMETERS = "additionalParameters";
    private static final String KEY_CONFIGURATION = "configuration";
    private static final String KEY_ID_TOKEN_HINT = "id_token_hint";
    private static final String KEY_POST_LOGOUT_REDIRECT_URI = "post_logout_redirect_uri";
    private static final String KEY_STATE = "state";
    private static final String KEY_UI_LOCALES = "ui_locales";
    static final String PARAM_ID_TOKEN_HINT = "id_token_hint";
    static final String PARAM_POST_LOGOUT_REDIRECT_URI = "post_logout_redirect_uri";
    static final String PARAM_STATE = "state";
    static final String PARAM_UI_LOCALES = "ui_locales";
    public final Map<String, String> additionalParameters;
    public final AuthorizationServiceConfiguration configuration;
    public final String idTokenHint;
    public final Uri postLogoutRedirectUri;
    public final String state;
    public final String uiLocales;

    @MethodParameters(accessFlags={0, 0, 0, 0, 0, 0}, names={"configuration", "idTokenHint", "postLogoutRedirectUri", "state", "uiLocales", "additionalParameters"})
    private EndSessionRequest(AuthorizationServiceConfiguration authorizationServiceConfiguration, String string2, Uri uri, String string3, String string4, Map<String, String> map) {
        this.configuration = authorizationServiceConfiguration;
        this.idTokenHint = string2;
        this.postLogoutRedirectUri = uri;
        this.state = string3;
        this.uiLocales = string4;
        this.additionalParameters = map;
    }

    @MethodParameters(accessFlags={0}, names={"jsonStr"})
    public static EndSessionRequest jsonDeserialize(String string2) throws JSONException {
        Preconditions.checkNotNull(string2, "json string cannot be null");
        return EndSessionRequest.jsonDeserialize(new JSONObject(string2));
    }

    @MethodParameters(accessFlags={0}, names={"json"})
    public static EndSessionRequest jsonDeserialize(JSONObject jSONObject) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json cannot be null");
        EndSessionRequest endSessionRequest = new EndSessionRequest(AuthorizationServiceConfiguration.fromJson((JSONObject)jSONObject.getJSONObject(KEY_CONFIGURATION)), JsonUtil.getStringIfDefined(jSONObject, "id_token_hint"), JsonUtil.getUriIfDefined(jSONObject, "post_logout_redirect_uri"), JsonUtil.getStringIfDefined(jSONObject, "state"), JsonUtil.getStringIfDefined(jSONObject, "ui_locales"), JsonUtil.getStringMap(jSONObject, KEY_ADDITIONAL_PARAMETERS));
        return endSessionRequest;
    }

    public String getState() {
        return this.state;
    }

    public Set<String> getUiLocales() {
        return AsciiStringListUtil.stringToSet(this.uiLocales);
    }

    public JSONObject jsonSerialize() {
        JSONObject jSONObject = new JSONObject();
        JsonUtil.put(jSONObject, KEY_CONFIGURATION, this.configuration.toJson());
        JsonUtil.putIfNotNull(jSONObject, "id_token_hint", this.idTokenHint);
        JsonUtil.putIfNotNull(jSONObject, "post_logout_redirect_uri", this.postLogoutRedirectUri);
        JsonUtil.putIfNotNull(jSONObject, "state", this.state);
        JsonUtil.putIfNotNull(jSONObject, "ui_locales", this.uiLocales);
        JsonUtil.put(jSONObject, KEY_ADDITIONAL_PARAMETERS, JsonUtil.mapToJsonObject(this.additionalParameters));
        return jSONObject;
    }

    public String jsonSerializeString() {
        return this.jsonSerialize().toString();
    }

    public Uri toUri() {
        Uri.Builder builder = this.configuration.endSessionEndpoint.buildUpon();
        UriUtil.appendQueryParameterIfNotNull((Uri.Builder)builder, (String)"id_token_hint", (Object)this.idTokenHint);
        UriUtil.appendQueryParameterIfNotNull((Uri.Builder)builder, (String)"state", (Object)this.state);
        UriUtil.appendQueryParameterIfNotNull((Uri.Builder)builder, (String)"ui_locales", (Object)this.uiLocales);
        Uri uri = this.postLogoutRedirectUri;
        if (uri != null) {
            builder.appendQueryParameter("post_logout_redirect_uri", uri.toString());
        }
        for (Map.Entry entry : this.additionalParameters.entrySet()) {
            builder.appendQueryParameter((String)entry.getKey(), (String)entry.getValue());
        }
        return builder.build();
    }

    public static final class Builder {
        private Map<String, String> mAdditionalParameters = new HashMap();
        private AuthorizationServiceConfiguration mConfiguration;
        private String mIdTokenHint;
        private Uri mPostLogoutRedirectUri;
        private String mState;
        private String mUiLocales;

        @MethodParameters(accessFlags={0}, names={"configuration"})
        public Builder(AuthorizationServiceConfiguration authorizationServiceConfiguration) {
            this.setAuthorizationServiceConfiguration(authorizationServiceConfiguration);
            this.setState(AuthorizationManagementUtil.generateRandomState());
        }

        public EndSessionRequest build() {
            EndSessionRequest endSessionRequest = new EndSessionRequest(this.mConfiguration, this.mIdTokenHint, this.mPostLogoutRedirectUri, this.mState, this.mUiLocales, Collections.unmodifiableMap((Map)new HashMap(this.mAdditionalParameters)));
            return endSessionRequest;
        }

        @MethodParameters(accessFlags={0}, names={"additionalParameters"})
        public Builder setAdditionalParameters(Map<String, String> map) {
            this.mAdditionalParameters = AdditionalParamsProcessor.checkAdditionalParams(map, (Set)BUILT_IN_PARAMS);
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"configuration"})
        public Builder setAuthorizationServiceConfiguration(AuthorizationServiceConfiguration authorizationServiceConfiguration) {
            this.mConfiguration = Preconditions.checkNotNull(authorizationServiceConfiguration, "configuration cannot be null");
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"idTokenHint"})
        public Builder setIdTokenHint(String string2) {
            this.mIdTokenHint = Preconditions.checkNullOrNotEmpty(string2, "idTokenHint must not be empty");
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"postLogoutRedirectUri"})
        public Builder setPostLogoutRedirectUri(Uri uri) {
            this.mPostLogoutRedirectUri = uri;
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"state"})
        public Builder setState(String string2) {
            this.mState = Preconditions.checkNullOrNotEmpty(string2, "state must not be empty");
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"uiLocales"})
        public Builder setUiLocales(String string2) {
            this.mUiLocales = Preconditions.checkNullOrNotEmpty(string2, "uiLocales must be null or not empty");
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"uiLocalesValues"})
        public Builder setUiLocalesValues(Iterable<String> iterable) {
            this.mUiLocales = AsciiStringListUtil.iterableToString(iterable);
            return this;
        }

        @MethodParameters(accessFlags={0}, names={"uiLocalesValues"})
        public /* varargs */ Builder setUiLocalesValues(String ... arrstring) {
            if (arrstring == null) {
                this.mUiLocales = null;
                return this;
            }
            return this.setUiLocalesValues((Iterable<String>)Arrays.asList((Object[])arrstring));
        }
    }

}

