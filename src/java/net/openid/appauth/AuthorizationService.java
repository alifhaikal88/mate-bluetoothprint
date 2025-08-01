/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.PendingIntent
 *  android.content.ActivityNotFoundException
 *  android.content.Context
 *  android.content.ContextWrapper
 *  android.content.Intent
 *  android.net.Uri
 *  android.os.AsyncTask
 *  android.text.TextUtils
 *  androidx.browser.customtabs.CustomTabsIntent
 *  androidx.browser.customtabs.CustomTabsIntent$Builder
 *  com.safedk.android.utils.Logger
 *  dalvik.annotation.MethodParameters
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.net.HttpURLConnection
 *  java.net.URLConnection
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  net.openid.appauth.AppAuthConfiguration
 *  net.openid.appauth.AuthorizationException
 *  net.openid.appauth.AuthorizationException$GeneralErrors
 *  net.openid.appauth.AuthorizationException$RegistrationRequestErrors
 *  net.openid.appauth.AuthorizationException$TokenRequestErrors
 *  net.openid.appauth.AuthorizationManagementActivity
 *  net.openid.appauth.AuthorizationManagementRequest
 *  net.openid.appauth.AuthorizationRequest
 *  net.openid.appauth.AuthorizationServiceConfiguration
 *  net.openid.appauth.ClientAuthentication
 *  net.openid.appauth.EndSessionRequest
 *  net.openid.appauth.IdToken
 *  net.openid.appauth.IdToken$IdTokenException
 *  net.openid.appauth.NoClientAuthentication
 *  net.openid.appauth.RegistrationRequest
 *  net.openid.appauth.SystemClock
 *  net.openid.appauth.TokenResponse
 *  net.openid.appauth.TokenResponse$Builder
 *  net.openid.appauth.Utils
 *  net.openid.appauth.browser.BrowserDescriptor
 *  net.openid.appauth.browser.BrowserMatcher
 *  net.openid.appauth.browser.BrowserSelector
 *  net.openid.appauth.browser.CustomTabManager
 *  net.openid.appauth.connectivity.ConnectionBuilder
 *  net.openid.appauth.internal.Logger
 *  net.openid.appauth.internal.UriUtil
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package net.openid.appauth;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsIntent;
import dalvik.annotation.MethodParameters;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.Map;
import java.util.Set;
import net.openid.appauth.AppAuthConfiguration;
import net.openid.appauth.AuthorizationException;
import net.openid.appauth.AuthorizationManagementActivity;
import net.openid.appauth.AuthorizationManagementRequest;
import net.openid.appauth.AuthorizationRequest;
import net.openid.appauth.AuthorizationServiceConfiguration;
import net.openid.appauth.ClientAuthentication;
import net.openid.appauth.Clock;
import net.openid.appauth.EndSessionRequest;
import net.openid.appauth.IdToken;
import net.openid.appauth.NoClientAuthentication;
import net.openid.appauth.Preconditions;
import net.openid.appauth.RegistrationRequest;
import net.openid.appauth.RegistrationResponse;
import net.openid.appauth.SystemClock;
import net.openid.appauth.TokenRequest;
import net.openid.appauth.TokenResponse;
import net.openid.appauth.Utils;
import net.openid.appauth.browser.BrowserDescriptor;
import net.openid.appauth.browser.BrowserMatcher;
import net.openid.appauth.browser.BrowserSelector;
import net.openid.appauth.browser.CustomTabManager;
import net.openid.appauth.connectivity.ConnectionBuilder;
import net.openid.appauth.internal.Logger;
import net.openid.appauth.internal.UriUtil;
import org.json.JSONException;
import org.json.JSONObject;

public class AuthorizationService {
    private final BrowserDescriptor mBrowser;
    private final AppAuthConfiguration mClientConfiguration;
    Context mContext;
    private final CustomTabManager mCustomTabManager;
    private boolean mDisposed = false;

    @MethodParameters(accessFlags={0}, names={"context"})
    public AuthorizationService(Context context) {
        this(context, AppAuthConfiguration.DEFAULT);
    }

    @MethodParameters(accessFlags={0, 0}, names={"context", "clientConfiguration"})
    public AuthorizationService(Context context, AppAuthConfiguration appAuthConfiguration) {
        this(context, appAuthConfiguration, BrowserSelector.select((Context)context, (BrowserMatcher)appAuthConfiguration.getBrowserMatcher()), new CustomTabManager(context));
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"context", "clientConfiguration", "browser", "customTabManager"})
    AuthorizationService(Context context, AppAuthConfiguration appAuthConfiguration, BrowserDescriptor browserDescriptor, CustomTabManager customTabManager) {
        this.mContext = Preconditions.checkNotNull(context);
        this.mClientConfiguration = appAuthConfiguration;
        this.mCustomTabManager = customTabManager;
        this.mBrowser = browserDescriptor;
        if (browserDescriptor != null && browserDescriptor.useCustomTab.booleanValue()) {
            customTabManager.bind(browserDescriptor.packageName);
        }
    }

    private void checkNotDisposed() {
        if (!this.mDisposed) {
            return;
        }
        throw new IllegalStateException("Service has been disposed and rendered inoperable");
    }

    @MethodParameters(accessFlags={0}, names={"context"})
    private boolean isActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return true;
            }
            context = ((ContextWrapper)context).getBaseContext();
        }
        return false;
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"request", "completedIntent", "canceledIntent", "customTabsIntent"})
    private void performAuthManagementRequest(AuthorizationManagementRequest authorizationManagementRequest, PendingIntent pendingIntent, PendingIntent pendingIntent2, CustomTabsIntent customTabsIntent) {
        this.checkNotDisposed();
        Preconditions.checkNotNull(authorizationManagementRequest);
        Preconditions.checkNotNull(pendingIntent);
        Preconditions.checkNotNull(customTabsIntent);
        Intent intent = this.prepareAuthorizationRequestIntent(authorizationManagementRequest, customTabsIntent);
        Intent intent2 = AuthorizationManagementActivity.createStartIntent((Context)this.mContext, (AuthorizationManagementRequest)authorizationManagementRequest, (Intent)intent, (PendingIntent)pendingIntent, (PendingIntent)pendingIntent2);
        if (!this.isActivity(this.mContext)) {
            intent2.addFlags(268435456);
        }
        AuthorizationService.safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(this.mContext, intent2);
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "customTabsIntent"})
    private Intent prepareAuthorizationRequestIntent(AuthorizationManagementRequest authorizationManagementRequest, CustomTabsIntent customTabsIntent) {
        this.checkNotDisposed();
        if (this.mBrowser != null) {
            Uri uri = authorizationManagementRequest.toUri();
            Intent intent = this.mBrowser.useCustomTab != false ? customTabsIntent.intent : new Intent("android.intent.action.VIEW");
            intent.setPackage(this.mBrowser.packageName);
            intent.setData(uri);
            Object[] arrobject = new Object[]{intent.getPackage(), this.mBrowser.useCustomTab.toString()};
            Logger.debug((String)"Using %s as browser for auth, custom tab = %s", (Object[])arrobject);
            return intent;
        }
        throw new ActivityNotFoundException();
    }

    public static void safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Context context, Intent intent) {
        com.safedk.android.utils.Logger.d((String)"SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        context.startActivity(intent);
    }

    @MethodParameters(accessFlags={0}, names={"possibleUris"})
    public /* varargs */ CustomTabsIntent.Builder createCustomTabsIntentBuilder(Uri ... arruri) {
        this.checkNotDisposed();
        return this.mCustomTabManager.createTabBuilder(arruri);
    }

    public void dispose() {
        if (this.mDisposed) {
            return;
        }
        this.mCustomTabManager.dispose();
        this.mDisposed = true;
    }

    @MethodParameters(accessFlags={0}, names={"request"})
    public Intent getAuthorizationRequestIntent(AuthorizationRequest authorizationRequest) {
        return this.getAuthorizationRequestIntent(authorizationRequest, this.createCustomTabsIntentBuilder(new Uri[0]).build());
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "customTabsIntent"})
    public Intent getAuthorizationRequestIntent(AuthorizationRequest authorizationRequest, CustomTabsIntent customTabsIntent) {
        Intent intent = this.prepareAuthorizationRequestIntent((AuthorizationManagementRequest)authorizationRequest, customTabsIntent);
        return AuthorizationManagementActivity.createStartForResultIntent((Context)this.mContext, (AuthorizationManagementRequest)authorizationRequest, (Intent)intent);
    }

    public BrowserDescriptor getBrowserDescriptor() {
        return this.mBrowser;
    }

    public CustomTabManager getCustomTabManager() {
        return this.mCustomTabManager;
    }

    @MethodParameters(accessFlags={0}, names={"request"})
    public Intent getEndSessionRequestIntent(EndSessionRequest endSessionRequest) {
        return this.getEndSessionRequestIntent(endSessionRequest, this.createCustomTabsIntentBuilder(new Uri[0]).build());
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "customTabsIntent"})
    public Intent getEndSessionRequestIntent(EndSessionRequest endSessionRequest, CustomTabsIntent customTabsIntent) {
        Intent intent = this.prepareAuthorizationRequestIntent((AuthorizationManagementRequest)endSessionRequest, customTabsIntent);
        return AuthorizationManagementActivity.createStartForResultIntent((Context)this.mContext, (AuthorizationManagementRequest)endSessionRequest, (Intent)intent);
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "completedIntent"})
    public void performAuthorizationRequest(AuthorizationRequest authorizationRequest, PendingIntent pendingIntent) {
        this.performAuthorizationRequest(authorizationRequest, pendingIntent, null, this.createCustomTabsIntentBuilder(new Uri[0]).build());
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"request", "completedIntent", "canceledIntent"})
    public void performAuthorizationRequest(AuthorizationRequest authorizationRequest, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        this.performAuthorizationRequest(authorizationRequest, pendingIntent, pendingIntent2, this.createCustomTabsIntentBuilder(new Uri[0]).build());
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"request", "completedIntent", "canceledIntent", "customTabsIntent"})
    public void performAuthorizationRequest(AuthorizationRequest authorizationRequest, PendingIntent pendingIntent, PendingIntent pendingIntent2, CustomTabsIntent customTabsIntent) {
        this.performAuthManagementRequest((AuthorizationManagementRequest)authorizationRequest, pendingIntent, pendingIntent2, customTabsIntent);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"request", "completedIntent", "customTabsIntent"})
    public void performAuthorizationRequest(AuthorizationRequest authorizationRequest, PendingIntent pendingIntent, CustomTabsIntent customTabsIntent) {
        this.performAuthorizationRequest(authorizationRequest, pendingIntent, null, customTabsIntent);
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "completedIntent"})
    public void performEndSessionRequest(EndSessionRequest endSessionRequest, PendingIntent pendingIntent) {
        this.performEndSessionRequest(endSessionRequest, pendingIntent, null, this.createCustomTabsIntentBuilder(new Uri[0]).build());
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"request", "completedIntent", "canceledIntent"})
    public void performEndSessionRequest(EndSessionRequest endSessionRequest, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        this.performEndSessionRequest(endSessionRequest, pendingIntent, pendingIntent2, this.createCustomTabsIntentBuilder(new Uri[0]).build());
    }

    @MethodParameters(accessFlags={0, 0, 0, 0}, names={"request", "completedIntent", "canceledIntent", "customTabsIntent"})
    public void performEndSessionRequest(EndSessionRequest endSessionRequest, PendingIntent pendingIntent, PendingIntent pendingIntent2, CustomTabsIntent customTabsIntent) {
        this.performAuthManagementRequest((AuthorizationManagementRequest)endSessionRequest, pendingIntent, pendingIntent2, customTabsIntent);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"request", "completedIntent", "customTabsIntent"})
    public void performEndSessionRequest(EndSessionRequest endSessionRequest, PendingIntent pendingIntent, CustomTabsIntent customTabsIntent) {
        this.performEndSessionRequest(endSessionRequest, pendingIntent, null, customTabsIntent);
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "callback"})
    public void performRegistrationRequest(RegistrationRequest registrationRequest, RegistrationResponseCallback registrationResponseCallback) {
        this.checkNotDisposed();
        Object[] arrobject = new Object[]{registrationRequest.configuration.registrationEndpoint.toString()};
        Logger.debug((String)"Initiating dynamic client registration %s", (Object[])arrobject);
        new RegistrationRequestTask(registrationRequest, this.mClientConfiguration.getConnectionBuilder(), registrationResponseCallback).execute((Object[])new Void[0]);
    }

    @MethodParameters(accessFlags={0, 0}, names={"request", "callback"})
    public void performTokenRequest(TokenRequest tokenRequest, TokenResponseCallback tokenResponseCallback) {
        this.performTokenRequest(tokenRequest, (ClientAuthentication)NoClientAuthentication.INSTANCE, tokenResponseCallback);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"request", "clientAuthentication", "callback"})
    public void performTokenRequest(TokenRequest tokenRequest, ClientAuthentication clientAuthentication, TokenResponseCallback tokenResponseCallback) {
        this.checkNotDisposed();
        Object[] arrobject = new Object[]{tokenRequest.configuration.tokenEndpoint};
        Logger.debug((String)"Initiating code exchange request to %s", (Object[])arrobject);
        TokenRequestTask tokenRequestTask = new TokenRequestTask(tokenRequest, clientAuthentication, this.mClientConfiguration.getConnectionBuilder(), (Clock)SystemClock.INSTANCE, tokenResponseCallback, this.mClientConfiguration.getSkipIssuerHttpsCheck());
        tokenRequestTask.execute((Object[])new Void[0]);
    }

    private static class RegistrationRequestTask
    extends AsyncTask<Void, Void, JSONObject> {
        private RegistrationResponseCallback mCallback;
        private final ConnectionBuilder mConnectionBuilder;
        private AuthorizationException mException;
        private RegistrationRequest mRequest;

        @MethodParameters(accessFlags={0, 0, 0}, names={"request", "connectionBuilder", "callback"})
        RegistrationRequestTask(RegistrationRequest registrationRequest, ConnectionBuilder connectionBuilder, RegistrationResponseCallback registrationResponseCallback) {
            this.mRequest = registrationRequest;
            this.mConnectionBuilder = connectionBuilder;
            this.mCallback = registrationResponseCallback;
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        @MethodParameters(accessFlags={0}, names={"voids"})
        protected /* varargs */ JSONObject doInBackground(Void ... arrvoid) {
            InputStream inputStream;
            block12 : {
                void var3_11;
                block10 : {
                    void var5_15;
                    InputStream inputStream2;
                    block11 : {
                        block9 : {
                            JSONObject jSONObject;
                            String string2 = this.mRequest.toJsonString();
                            HttpURLConnection httpURLConnection = this.mConnectionBuilder.openConnection(this.mRequest.configuration.registrationEndpoint);
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setRequestProperty("Content-Type", "application/json");
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setRequestProperty("Content-Length", String.valueOf((int)string2.length()));
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
                            outputStreamWriter.write(string2);
                            outputStreamWriter.flush();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                jSONObject = new JSONObject(Utils.readInputStream((InputStream)inputStream));
                            }
                            catch (JSONException jSONException) {
                                break block9;
                            }
                            catch (IOException iOException) {
                                break block10;
                            }
                            Utils.closeQuietly((InputStream)inputStream);
                            return jSONObject;
                            catch (Throwable throwable) {
                                inputStream2 = null;
                                break block11;
                            }
                            catch (JSONException jSONException) {
                                inputStream = null;
                            }
                        }
                        try {
                            void var7_9;
                            Logger.debugWithStack((Throwable)var7_9, (String)"Failed to complete registration request", (Object[])new Object[0]);
                            this.mException = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.JSON_DESERIALIZATION_ERROR, (Throwable)var7_9);
                            break block12;
                        }
                        catch (Throwable throwable) {
                            inputStream2 = inputStream;
                        }
                    }
                    Utils.closeQuietly(inputStream2);
                    throw var5_15;
                    catch (IOException iOException) {
                        inputStream = null;
                    }
                }
                Logger.debugWithStack((Throwable)var3_11, (String)"Failed to complete registration request", (Object[])new Object[0]);
                this.mException = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.NETWORK_ERROR, (Throwable)var3_11);
            }
            Utils.closeQuietly(inputStream);
            return null;
        }

        @MethodParameters(accessFlags={0}, names={"json"})
        protected void onPostExecute(JSONObject jSONObject) {
            RegistrationResponse registrationResponse;
            AuthorizationException authorizationException = this.mException;
            if (authorizationException != null) {
                this.mCallback.onRegistrationRequestCompleted(null, authorizationException);
                return;
            }
            if (jSONObject.has("error")) {
                AuthorizationException authorizationException2;
                try {
                    String string2 = jSONObject.getString("error");
                    authorizationException2 = AuthorizationException.fromOAuthTemplate((AuthorizationException)AuthorizationException.RegistrationRequestErrors.byString((String)string2), (String)string2, (String)jSONObject.getString("error_description"), (Uri)UriUtil.parseUriIfAvailable((String)jSONObject.getString("error_uri")));
                }
                catch (JSONException jSONException) {
                    authorizationException2 = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.JSON_DESERIALIZATION_ERROR, (Throwable)jSONException);
                }
                this.mCallback.onRegistrationRequestCompleted(null, authorizationException2);
                return;
            }
            try {
                registrationResponse = new RegistrationResponse.Builder(this.mRequest).fromResponseJson(jSONObject).build();
            }
            catch (RegistrationResponse.MissingArgumentException missingArgumentException) {
                Logger.errorWithStack((Throwable)missingArgumentException, (String)"Malformed registration response", (Object[])new Object[0]);
                this.mException = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.INVALID_REGISTRATION_RESPONSE, (Throwable)missingArgumentException);
                return;
            }
            catch (JSONException jSONException) {
                this.mCallback.onRegistrationRequestCompleted(null, AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.JSON_DESERIALIZATION_ERROR, (Throwable)jSONException));
                return;
            }
            Object[] arrobject = new Object[]{this.mRequest.configuration.registrationEndpoint};
            Logger.debug((String)"Dynamic registration with %s completed", (Object[])arrobject);
            this.mCallback.onRegistrationRequestCompleted(registrationResponse, null);
            return;
        }
    }

    public static interface RegistrationResponseCallback {
        @MethodParameters(accessFlags={0, 0}, names={"response", "ex"})
        public void onRegistrationRequestCompleted(RegistrationResponse var1, AuthorizationException var2);
    }

    private static class TokenRequestTask
    extends AsyncTask<Void, Void, JSONObject> {
        private TokenResponseCallback mCallback;
        private ClientAuthentication mClientAuthentication;
        private Clock mClock;
        private final ConnectionBuilder mConnectionBuilder;
        private AuthorizationException mException;
        private TokenRequest mRequest;
        private boolean mSkipIssuerHttpsCheck;

        @MethodParameters(accessFlags={0, 0, 0, 0, 0, 0}, names={"request", "clientAuthentication", "connectionBuilder", "clock", "callback", "skipIssuerHttpsCheck"})
        TokenRequestTask(TokenRequest tokenRequest, ClientAuthentication clientAuthentication, ConnectionBuilder connectionBuilder, Clock clock, TokenResponseCallback tokenResponseCallback, Boolean bl) {
            this.mRequest = tokenRequest;
            this.mClientAuthentication = clientAuthentication;
            this.mConnectionBuilder = connectionBuilder;
            this.mClock = clock;
            this.mCallback = tokenResponseCallback;
            this.mSkipIssuerHttpsCheck = bl;
        }

        @MethodParameters(accessFlags={0}, names={"conn"})
        private void addJsonToAcceptHeader(URLConnection uRLConnection) {
            if (TextUtils.isEmpty((CharSequence)uRLConnection.getRequestProperty("Accept"))) {
                uRLConnection.setRequestProperty("Accept", "application/json");
            }
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        @MethodParameters(accessFlags={0}, names={"voids"})
        protected /* varargs */ JSONObject doInBackground(Void ... arrvoid) {
            InputStream inputStream;
            block16 : {
                IOException iOException;
                block15 : {
                    InputStream inputStream2;
                    void var4_15;
                    block13 : {
                        JSONException jSONException;
                        block14 : {
                            JSONObject jSONObject;
                            HttpURLConnection httpURLConnection = this.mConnectionBuilder.openConnection(this.mRequest.configuration.tokenEndpoint);
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                            this.addJsonToAcceptHeader((URLConnection)httpURLConnection);
                            httpURLConnection.setDoOutput(true);
                            Map map = this.mClientAuthentication.getRequestHeaders(this.mRequest.clientId);
                            if (map != null) {
                                for (Map.Entry entry : map.entrySet()) {
                                    httpURLConnection.setRequestProperty((String)entry.getKey(), (String)entry.getValue());
                                }
                            }
                            Map<String, String> map2 = this.mRequest.getRequestParameters();
                            Map map3 = this.mClientAuthentication.getRequestParameters(this.mRequest.clientId);
                            if (map3 != null) {
                                map2.putAll(map3);
                            }
                            String string2 = UriUtil.formUrlEncode(map2);
                            httpURLConnection.setRequestProperty("Content-Length", String.valueOf((int)string2.length()));
                            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(httpURLConnection.getOutputStream());
                            outputStreamWriter.write(string2);
                            outputStreamWriter.flush();
                            InputStream inputStream3 = httpURLConnection.getResponseCode() >= 200 && httpURLConnection.getResponseCode() < 300 ? httpURLConnection.getInputStream() : httpURLConnection.getErrorStream();
                            try {
                                jSONObject = new JSONObject(Utils.readInputStream((InputStream)inputStream3));
                            }
                            catch (Throwable throwable) {
                                inputStream2 = inputStream3;
                                break block13;
                            }
                            catch (JSONException jSONException2) {
                                inputStream = inputStream3;
                                jSONException = jSONException2;
                                break block14;
                            }
                            catch (IOException iOException2) {
                                inputStream = inputStream3;
                                iOException = iOException2;
                                break block15;
                            }
                            Utils.closeQuietly((InputStream)inputStream3);
                            return jSONObject;
                            catch (Throwable throwable) {
                                inputStream2 = null;
                                break block13;
                            }
                            catch (JSONException jSONException3) {
                                inputStream = null;
                            }
                        }
                        try {
                            Logger.debugWithStack((Throwable)jSONException, (String)"Failed to complete exchange request", (Object[])new Object[0]);
                            this.mException = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.JSON_DESERIALIZATION_ERROR, (Throwable)jSONException);
                            break block16;
                        }
                        catch (Throwable throwable) {
                            inputStream2 = inputStream;
                        }
                    }
                    Utils.closeQuietly(inputStream2);
                    throw var4_15;
                    catch (IOException iOException3) {
                        inputStream = null;
                    }
                }
                Logger.debugWithStack((Throwable)iOException, (String)"Failed to complete exchange request", (Object[])new Object[0]);
                this.mException = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.NETWORK_ERROR, (Throwable)iOException);
            }
            Utils.closeQuietly(inputStream);
            return null;
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        @MethodParameters(accessFlags={0}, names={"json"})
        protected void onPostExecute(JSONObject jSONObject) {
            TokenResponse tokenResponse;
            block11 : {
                void var6_11;
                AuthorizationException authorizationException = this.mException;
                if (authorizationException != null) {
                    this.mCallback.onTokenRequestCompleted(null, authorizationException);
                    return;
                }
                if (jSONObject.has("error")) {
                    AuthorizationException authorizationException2;
                    try {
                        String string2 = jSONObject.getString("error");
                        authorizationException2 = AuthorizationException.fromOAuthTemplate((AuthorizationException)AuthorizationException.TokenRequestErrors.byString((String)string2), (String)string2, (String)jSONObject.optString("error_description", null), (Uri)UriUtil.parseUriIfAvailable((String)jSONObject.optString("error_uri")));
                    }
                    catch (JSONException jSONException) {
                        authorizationException2 = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.JSON_DESERIALIZATION_ERROR, (Throwable)jSONException);
                    }
                    this.mCallback.onTokenRequestCompleted(null, authorizationException2);
                    return;
                }
                try {
                    tokenResponse = new TokenResponse.Builder(this.mRequest).fromResponseJson(jSONObject).build();
                    if (tokenResponse.idToken == null) break block11;
                }
                catch (JSONException jSONException) {
                    this.mCallback.onTokenRequestCompleted(null, AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.JSON_DESERIALIZATION_ERROR, (Throwable)jSONException));
                    return;
                }
                IdToken idToken = IdToken.from((String)tokenResponse.idToken);
                try {
                    idToken.validate(this.mRequest, this.mClock, this.mSkipIssuerHttpsCheck);
                }
                catch (AuthorizationException authorizationException3) {
                    this.mCallback.onTokenRequestCompleted(null, authorizationException3);
                    return;
                }
                catch (JSONException jSONException) {
                }
                catch (IdToken.IdTokenException idTokenException) {
                    // empty catch block
                }
                this.mCallback.onTokenRequestCompleted(null, AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.ID_TOKEN_PARSING_ERROR, (Throwable)var6_11));
                return;
            }
            Object[] arrobject = new Object[]{this.mRequest.configuration.tokenEndpoint};
            Logger.debug((String)"Token exchange with %s completed", (Object[])arrobject);
            this.mCallback.onTokenRequestCompleted(tokenResponse, null);
        }
    }

    public static interface TokenResponseCallback {
        @MethodParameters(accessFlags={0, 0}, names={"response", "ex"})
        public void onTokenRequestCompleted(TokenResponse var1, AuthorizationException var2);
    }

}

