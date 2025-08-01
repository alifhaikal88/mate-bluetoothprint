/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.os.AsyncTask
 *  dalvik.annotation.MethodParameters
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.net.HttpURLConnection
 *  net.openid.appauth.AuthorizationServiceDiscovery
 *  net.openid.appauth.AuthorizationServiceDiscovery$MissingArgumentException
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.net.Uri;
import android.os.AsyncTask;
import dalvik.annotation.MethodParameters;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import net.openid.appauth.AuthorizationException;
import net.openid.appauth.AuthorizationServiceDiscovery;
import net.openid.appauth.JsonUtil;
import net.openid.appauth.Preconditions;
import net.openid.appauth.Utils;
import net.openid.appauth.connectivity.ConnectionBuilder;
import net.openid.appauth.connectivity.DefaultConnectionBuilder;
import net.openid.appauth.internal.Logger;
import org.json.JSONException;
import org.json.JSONObject;

public class AuthorizationServiceConfiguration {
    private static final String KEY_AUTHORIZATION_ENDPOINT = "authorizationEndpoint";
    private static final String KEY_DISCOVERY_DOC = "discoveryDoc";
    private static final String KEY_END_SESSION_ENPOINT = "endSessionEndpoint";
    private static final String KEY_REGISTRATION_ENDPOINT = "registrationEndpoint";
    private static final String KEY_TOKEN_ENDPOINT = "tokenEndpoint";
    public static final String OPENID_CONFIGURATION_RESOURCE = "openid-configuration";
    public static final String WELL_KNOWN_PATH = ".well-known";
    public final Uri authorizationEndpoint;
    public final AuthorizationServiceDiscovery discoveryDoc;
    public final Uri endSessionEndpoint;
    public final Uri registrationEndpoint;
    public final Uri tokenEndpoint;

    @MethodParameters(accessFlags={0, 0}, names={"authorizationEndpoint", "tokenEndpoint"})
    public AuthorizationServiceConfiguration(Uri uri, Uri uri2) {
        this(uri, uri2, null);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"authorizationEndpoint", "tokenEndpoint", "registrationEndpoint"})
    public AuthorizationServiceConfiguration(Uri uri, Uri uri2, Uri uri3) {
        this(uri, uri2, uri3, null);
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"authorizationEndpoint", "tokenEndpoint", "registrationEndpoint", "endSessionEndpoint"})
    public AuthorizationServiceConfiguration(Uri uri, Uri uri2, Uri uri3, Uri uri4) {
        this.authorizationEndpoint = Preconditions.checkNotNull(uri);
        this.tokenEndpoint = Preconditions.checkNotNull(uri2);
        this.registrationEndpoint = uri3;
        this.endSessionEndpoint = uri4;
        this.discoveryDoc = null;
    }

    @MethodParameters(accessFlags={0}, names={"discoveryDoc"})
    public AuthorizationServiceConfiguration(AuthorizationServiceDiscovery authorizationServiceDiscovery) {
        Preconditions.checkNotNull(authorizationServiceDiscovery, "docJson cannot be null");
        this.discoveryDoc = authorizationServiceDiscovery;
        this.authorizationEndpoint = authorizationServiceDiscovery.getAuthorizationEndpoint();
        this.tokenEndpoint = authorizationServiceDiscovery.getTokenEndpoint();
        this.registrationEndpoint = authorizationServiceDiscovery.getRegistrationEndpoint();
        this.endSessionEndpoint = authorizationServiceDiscovery.getEndSessionEndpoint();
    }

    @MethodParameters(accessFlags={0}, names={"openIdConnectIssuerUri"})
    static Uri buildConfigurationUriFromIssuer(Uri uri) {
        return uri.buildUpon().appendPath(WELL_KNOWN_PATH).appendPath(OPENID_CONFIGURATION_RESOURCE).build();
    }

    @MethodParameters(accessFlags={0, 0}, names={"openIdConnectIssuerUri", "callback"})
    public static void fetchFromIssuer(Uri uri, RetrieveConfigurationCallback retrieveConfigurationCallback) {
        AuthorizationServiceConfiguration.fetchFromUrl(AuthorizationServiceConfiguration.buildConfigurationUriFromIssuer(uri), retrieveConfigurationCallback);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"openIdConnectIssuerUri", "callback", "connectionBuilder"})
    public static void fetchFromIssuer(Uri uri, RetrieveConfigurationCallback retrieveConfigurationCallback, ConnectionBuilder connectionBuilder) {
        AuthorizationServiceConfiguration.fetchFromUrl(AuthorizationServiceConfiguration.buildConfigurationUriFromIssuer(uri), retrieveConfigurationCallback, connectionBuilder);
    }

    @MethodParameters(accessFlags={0, 0}, names={"openIdConnectDiscoveryUri", "callback"})
    public static void fetchFromUrl(Uri uri, RetrieveConfigurationCallback retrieveConfigurationCallback) {
        AuthorizationServiceConfiguration.fetchFromUrl(uri, retrieveConfigurationCallback, DefaultConnectionBuilder.INSTANCE);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"openIdConnectDiscoveryUri", "callback", "connectionBuilder"})
    public static void fetchFromUrl(Uri uri, RetrieveConfigurationCallback retrieveConfigurationCallback, ConnectionBuilder connectionBuilder) {
        Preconditions.checkNotNull(uri, "openIDConnectDiscoveryUri cannot be null");
        Preconditions.checkNotNull(retrieveConfigurationCallback, "callback cannot be null");
        Preconditions.checkNotNull(connectionBuilder, "connectionBuilder must not be null");
        new ConfigurationRetrievalAsyncTask(uri, connectionBuilder, retrieveConfigurationCallback).execute((Object[])new Void[0]);
    }

    @MethodParameters(accessFlags={0}, names={"jsonStr"})
    public static AuthorizationServiceConfiguration fromJson(String string) throws JSONException {
        Preconditions.checkNotNull(string, "json cannot be null");
        return AuthorizationServiceConfiguration.fromJson(new JSONObject(string));
    }

    @MethodParameters(accessFlags={0}, names={"json"})
    public static AuthorizationServiceConfiguration fromJson(JSONObject jSONObject) throws JSONException {
        Preconditions.checkNotNull(jSONObject, "json object cannot be null");
        if (jSONObject.has(KEY_DISCOVERY_DOC)) {
            try {
                AuthorizationServiceConfiguration authorizationServiceConfiguration = new AuthorizationServiceConfiguration(new AuthorizationServiceDiscovery(jSONObject.optJSONObject(KEY_DISCOVERY_DOC)));
                return authorizationServiceConfiguration;
            }
            catch (AuthorizationServiceDiscovery.MissingArgumentException missingArgumentException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Missing required field in discovery doc: ");
                stringBuilder.append(missingArgumentException.getMissingField());
                throw new JSONException(stringBuilder.toString());
            }
        }
        Preconditions.checkArgument(jSONObject.has(KEY_AUTHORIZATION_ENDPOINT), "missing authorizationEndpoint");
        Preconditions.checkArgument(jSONObject.has(KEY_TOKEN_ENDPOINT), "missing tokenEndpoint");
        return new AuthorizationServiceConfiguration(JsonUtil.getUri(jSONObject, KEY_AUTHORIZATION_ENDPOINT), JsonUtil.getUri(jSONObject, KEY_TOKEN_ENDPOINT), JsonUtil.getUriIfDefined(jSONObject, KEY_REGISTRATION_ENDPOINT), JsonUtil.getUriIfDefined(jSONObject, KEY_END_SESSION_ENPOINT));
    }

    public JSONObject toJson() {
        Uri uri;
        AuthorizationServiceDiscovery authorizationServiceDiscovery;
        JSONObject jSONObject = new JSONObject();
        JsonUtil.put(jSONObject, KEY_AUTHORIZATION_ENDPOINT, this.authorizationEndpoint.toString());
        JsonUtil.put(jSONObject, KEY_TOKEN_ENDPOINT, this.tokenEndpoint.toString());
        Uri uri2 = this.registrationEndpoint;
        if (uri2 != null) {
            JsonUtil.put(jSONObject, KEY_REGISTRATION_ENDPOINT, uri2.toString());
        }
        if ((uri = this.endSessionEndpoint) != null) {
            JsonUtil.put(jSONObject, KEY_END_SESSION_ENPOINT, uri.toString());
        }
        if ((authorizationServiceDiscovery = this.discoveryDoc) != null) {
            JsonUtil.put(jSONObject, KEY_DISCOVERY_DOC, authorizationServiceDiscovery.docJson);
        }
        return jSONObject;
    }

    public String toJsonString() {
        return this.toJson().toString();
    }

    private static class ConfigurationRetrievalAsyncTask
    extends AsyncTask<Void, Void, AuthorizationServiceConfiguration> {
        private RetrieveConfigurationCallback mCallback;
        private ConnectionBuilder mConnectionBuilder;
        private AuthorizationException mException;
        private Uri mUri;

        @MethodParameters(accessFlags={0, 0, 0}, names={"uri", "connectionBuilder", "callback"})
        ConfigurationRetrievalAsyncTask(Uri uri, ConnectionBuilder connectionBuilder, RetrieveConfigurationCallback retrieveConfigurationCallback) {
            this.mUri = uri;
            this.mConnectionBuilder = connectionBuilder;
            this.mCallback = retrieveConfigurationCallback;
            this.mException = null;
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        @MethodParameters(accessFlags={0}, names={"voids"})
        protected /* varargs */ AuthorizationServiceConfiguration doInBackground(Void ... arrvoid) {
            InputStream inputStream;
            block15 : {
                void var2_12;
                block13 : {
                    void var5_9;
                    block12 : {
                        Throwable throwable;
                        block14 : {
                            block11 : {
                                AuthorizationServiceConfiguration authorizationServiceConfiguration;
                                HttpURLConnection httpURLConnection = this.mConnectionBuilder.openConnection(this.mUri);
                                httpURLConnection.setRequestMethod("GET");
                                httpURLConnection.setDoInput(true);
                                httpURLConnection.connect();
                                inputStream = httpURLConnection.getInputStream();
                                try {
                                    authorizationServiceConfiguration = new AuthorizationServiceConfiguration(new AuthorizationServiceDiscovery(new JSONObject(Utils.readInputStream(inputStream))));
                                }
                                catch (AuthorizationServiceDiscovery.MissingArgumentException missingArgumentException) {
                                    break block11;
                                }
                                catch (JSONException jSONException) {
                                    break block12;
                                }
                                catch (IOException iOException) {
                                    break block13;
                                }
                                Utils.closeQuietly(inputStream);
                                return authorizationServiceConfiguration;
                                catch (Throwable throwable2) {
                                    throwable = throwable2;
                                    inputStream = null;
                                    break block14;
                                }
                                catch (AuthorizationServiceDiscovery.MissingArgumentException missingArgumentException) {
                                    inputStream = null;
                                }
                            }
                            try {
                                void var6_7;
                                Logger.errorWithStack((Throwable)var6_7, "Malformed discovery document", new Object[0]);
                                this.mException = AuthorizationException.fromTemplate(AuthorizationException.GeneralErrors.INVALID_DISCOVERY_DOCUMENT, (Throwable)var6_7);
                                break block15;
                            }
                            catch (Throwable throwable3) {
                                // empty catch block
                            }
                        }
                        Utils.closeQuietly(inputStream);
                        throw throwable;
                        catch (JSONException jSONException) {
                            inputStream = null;
                        }
                    }
                    Logger.errorWithStack((Throwable)var5_9, "Error parsing discovery document", new Object[0]);
                    this.mException = AuthorizationException.fromTemplate(AuthorizationException.GeneralErrors.JSON_DESERIALIZATION_ERROR, (Throwable)var5_9);
                    break block15;
                    catch (IOException iOException) {
                        inputStream = null;
                    }
                }
                Logger.errorWithStack((Throwable)var2_12, "Network error when retrieving discovery document", new Object[0]);
                this.mException = AuthorizationException.fromTemplate(AuthorizationException.GeneralErrors.NETWORK_ERROR, (Throwable)var2_12);
            }
            Utils.closeQuietly(inputStream);
            return null;
        }

        @MethodParameters(accessFlags={0}, names={"configuration"})
        protected void onPostExecute(AuthorizationServiceConfiguration authorizationServiceConfiguration) {
            AuthorizationException authorizationException = this.mException;
            if (authorizationException != null) {
                this.mCallback.onFetchConfigurationCompleted(null, authorizationException);
                return;
            }
            this.mCallback.onFetchConfigurationCompleted(authorizationServiceConfiguration, null);
        }
    }

    public static interface RetrieveConfigurationCallback {
        @MethodParameters(accessFlags={0, 0}, names={"serviceConfiguration", "ex"})
        public void onFetchConfigurationCompleted(AuthorizationServiceConfiguration var1, AuthorizationException var2);
    }

}

