/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.PendingIntent
 *  android.app.PendingIntent$CanceledException
 *  android.content.ActivityNotFoundException
 *  android.content.Context
 *  android.content.Intent
 *  android.net.Uri
 *  android.os.Bundle
 *  android.os.Parcelable
 *  androidx.appcompat.app.AppCompatActivity
 *  com.safedk.android.utils.Logger
 *  dalvik.annotation.MethodParameters
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Set
 *  net.openid.appauth.AuthorizationException
 *  net.openid.appauth.AuthorizationException$AuthorizationRequestErrors
 *  net.openid.appauth.AuthorizationException$GeneralErrors
 *  net.openid.appauth.AuthorizationManagementRequest
 *  net.openid.appauth.AuthorizationManagementResponse
 *  org.json.JSONException
 */
package net.openid.appauth;

import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import dalvik.annotation.MethodParameters;
import java.util.Set;
import net.openid.appauth.AuthorizationException;
import net.openid.appauth.AuthorizationManagementRequest;
import net.openid.appauth.AuthorizationManagementResponse;
import net.openid.appauth.AuthorizationManagementUtil;
import net.openid.appauth.internal.Logger;
import org.json.JSONException;

public class AuthorizationManagementActivity
extends AppCompatActivity {
    static final String KEY_AUTHORIZATION_STARTED = "authStarted";
    static final String KEY_AUTH_INTENT = "authIntent";
    static final String KEY_AUTH_REQUEST = "authRequest";
    static final String KEY_AUTH_REQUEST_TYPE = "authRequestType";
    static final String KEY_CANCEL_INTENT = "cancelIntent";
    static final String KEY_COMPLETE_INTENT = "completeIntent";
    private Intent mAuthIntent;
    private AuthorizationManagementRequest mAuthRequest;
    private boolean mAuthorizationStarted = false;
    private PendingIntent mCancelIntent;
    private PendingIntent mCompleteIntent;

    @MethodParameters(accessFlags={0}, names={"context"})
    private static Intent createBaseIntent(Context context) {
        return new Intent(context, AuthorizationManagementActivity.class);
    }

    @MethodParameters(accessFlags={0, 0}, names={"context", "responseUri"})
    public static Intent createResponseHandlingIntent(Context context, Uri uri) {
        Intent intent = AuthorizationManagementActivity.createBaseIntent(context);
        intent.setData(uri);
        intent.addFlags(603979776);
        return intent;
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"context", "request", "authIntent"})
    public static Intent createStartForResultIntent(Context context, AuthorizationManagementRequest authorizationManagementRequest, Intent intent) {
        return AuthorizationManagementActivity.createStartIntent(context, authorizationManagementRequest, intent, null, null);
    }

    @MethodParameters(accessFlags={0, 0, 0, 0, 0}, names={"context", "request", "authIntent", "completeIntent", "cancelIntent"})
    public static Intent createStartIntent(Context context, AuthorizationManagementRequest authorizationManagementRequest, Intent intent, PendingIntent pendingIntent, PendingIntent pendingIntent2) {
        Intent intent2 = AuthorizationManagementActivity.createBaseIntent(context);
        intent2.putExtra(KEY_AUTH_INTENT, (Parcelable)intent);
        intent2.putExtra(KEY_AUTH_REQUEST, authorizationManagementRequest.jsonSerializeString());
        intent2.putExtra(KEY_AUTH_REQUEST_TYPE, AuthorizationManagementUtil.requestTypeFor(authorizationManagementRequest));
        intent2.putExtra(KEY_COMPLETE_INTENT, (Parcelable)pendingIntent);
        intent2.putExtra(KEY_CANCEL_INTENT, (Parcelable)pendingIntent2);
        return intent2;
    }

    @MethodParameters(accessFlags={0}, names={"responseUri"})
    private Intent extractResponseData(Uri uri) {
        if (uri.getQueryParameterNames().contains((Object)"error")) {
            return AuthorizationException.fromOAuthRedirect((Uri)uri).toIntent();
        }
        AuthorizationManagementResponse authorizationManagementResponse = AuthorizationManagementUtil.responseWith(this.mAuthRequest, uri);
        if (this.mAuthRequest.getState() == null && authorizationManagementResponse.getState() != null || this.mAuthRequest.getState() != null && !this.mAuthRequest.getState().equals((Object)authorizationManagementResponse.getState())) {
            Object[] arrobject = new Object[]{authorizationManagementResponse.getState(), this.mAuthRequest.getState()};
            Logger.warn("State returned in authorization response (%s) does not match state from request (%s) - discarding response", arrobject);
            return AuthorizationException.AuthorizationRequestErrors.STATE_MISMATCH.toIntent();
        }
        return authorizationManagementResponse.toIntent();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @MethodParameters(accessFlags={0}, names={"state"})
    private void extractState(Bundle bundle) {
        if (bundle == null) {
            Logger.warn("No stored state - unable to handle response", new Object[0]);
            this.finish();
            return;
        }
        this.mAuthIntent = (Intent)bundle.getParcelable(KEY_AUTH_INTENT);
        this.mAuthorizationStarted = bundle.getBoolean(KEY_AUTHORIZATION_STARTED, false);
        this.mCompleteIntent = (PendingIntent)bundle.getParcelable(KEY_COMPLETE_INTENT);
        this.mCancelIntent = (PendingIntent)bundle.getParcelable(KEY_CANCEL_INTENT);
        try {
            String string2 = bundle.getString(KEY_AUTH_REQUEST, null);
            String string3 = bundle.getString(KEY_AUTH_REQUEST_TYPE, null);
            AuthorizationManagementRequest authorizationManagementRequest = null;
            if (string2 != null) {
                authorizationManagementRequest = AuthorizationManagementUtil.requestFrom(string2, string3);
            }
            this.mAuthRequest = authorizationManagementRequest;
            return;
        }
        catch (JSONException jSONException) {
            this.sendResult(this.mCancelIntent, AuthorizationException.AuthorizationRequestErrors.INVALID_REQUEST.toIntent(), 0);
            return;
        }
    }

    private void handleAuthorizationCanceled() {
        Logger.debug("Authorization flow canceled by user", new Object[0]);
        Intent intent = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.USER_CANCELED_AUTH_FLOW, null).toIntent();
        this.sendResult(this.mCancelIntent, intent, 0);
    }

    private void handleAuthorizationComplete() {
        Uri uri = this.getIntent().getData();
        Intent intent = this.extractResponseData(uri);
        if (intent == null) {
            Logger.error("Failed to extract OAuth2 response from redirect", new Object[0]);
            return;
        }
        intent.setData(uri);
        this.sendResult(this.mCompleteIntent, intent, -1);
    }

    private void handleBrowserNotFound() {
        Logger.debug("Authorization flow canceled due to missing browser", new Object[0]);
        Intent intent = AuthorizationException.fromTemplate((AuthorizationException)AuthorizationException.GeneralErrors.PROGRAM_CANCELED_AUTH_FLOW, null).toIntent();
        this.sendResult(this.mCancelIntent, intent, 0);
    }

    public static void safedk_AuthorizationManagementActivity_startActivity_b5c7df72cdcf08b1a20f580e5a5ac059(AuthorizationManagementActivity authorizationManagementActivity, Intent intent) {
        com.safedk.android.utils.Logger.d((String)"SafeDK-Special|SafeDK: Call> Lnet/openid/appauth/AuthorizationManagementActivity;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        authorizationManagementActivity.startActivity(intent);
    }

    @MethodParameters(accessFlags={0, 0, 0}, names={"callback", "cancelData", "resultCode"})
    private void sendResult(PendingIntent pendingIntent, Intent intent, int n2) {
        if (pendingIntent != null) {
            try {
                pendingIntent.send((Context)this, 0, intent);
                return;
            }
            catch (PendingIntent.CanceledException canceledException) {
                Logger.error("Failed to send cancel intent", new Object[]{canceledException});
                return;
            }
        }
        this.setResult(n2, intent);
    }

    @MethodParameters(accessFlags={0}, names={"savedInstanceState"})
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            this.extractState(this.getIntent().getExtras());
            return;
        }
        this.extractState(bundle);
    }

    @MethodParameters(accessFlags={0}, names={"intent"})
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        this.setIntent(intent);
    }

    protected void onResume() {
        super.onResume();
        if (!this.mAuthorizationStarted) {
            try {
                AuthorizationManagementActivity.safedk_AuthorizationManagementActivity_startActivity_b5c7df72cdcf08b1a20f580e5a5ac059(this, this.mAuthIntent);
                this.mAuthorizationStarted = true;
                return;
            }
            catch (ActivityNotFoundException activityNotFoundException) {
                this.handleBrowserNotFound();
                this.finish();
                return;
            }
        }
        if (this.getIntent().getData() != null) {
            this.handleAuthorizationComplete();
        } else {
            this.handleAuthorizationCanceled();
        }
        this.finish();
    }

    @MethodParameters(accessFlags={0}, names={"outState"})
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(KEY_AUTHORIZATION_STARTED, this.mAuthorizationStarted);
        bundle.putParcelable(KEY_AUTH_INTENT, (Parcelable)this.mAuthIntent);
        bundle.putString(KEY_AUTH_REQUEST, this.mAuthRequest.jsonSerializeString());
        bundle.putString(KEY_AUTH_REQUEST_TYPE, AuthorizationManagementUtil.requestTypeFor(this.mAuthRequest));
        bundle.putParcelable(KEY_COMPLETE_INTENT, (Parcelable)this.mCompleteIntent);
        bundle.putParcelable(KEY_CANCEL_INTENT, (Parcelable)this.mCancelIntent);
    }
}

