/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.accounts.Account
 *  android.content.Context
 *  android.content.Intent
 *  com.google.android.gms.auth.GoogleAuthException
 *  com.google.android.gms.auth.GoogleAuthUtil
 *  com.google.android.gms.auth.GooglePlayServicesAvailabilityException
 *  com.google.android.gms.auth.UserRecoverableAuthException
 *  com.google.android.gms.common.AccountPicker
 *  com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAuthIOException
 *  com.google.api.client.googleapis.extensions.android.gms.auth.GooglePlayServicesAvailabilityIOException
 *  com.google.api.client.googleapis.extensions.android.gms.auth.UserRecoverableAuthIOException
 *  com.google.api.client.http.HttpExecuteInterceptor
 *  com.google.api.client.http.HttpHeaders
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.http.HttpUnsuccessfulResponseHandler
 *  com.google.api.client.util.BackOff
 *  com.google.api.client.util.Preconditions
 *  com.google.api.client.util.Sleeper
 *  java.io.IOException
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Collection
 *  java.util.Iterator
 */
package com.google.api.client.googleapis.extensions.android.gms.auth;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.auth.GoogleAuthException;
import com.google.android.gms.auth.GoogleAuthUtil;
import com.google.android.gms.auth.GooglePlayServicesAvailabilityException;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.android.gms.common.AccountPicker;
import com.google.api.client.googleapis.extensions.android.accounts.GoogleAccountManager;
import com.google.api.client.googleapis.extensions.android.gms.auth.GoogleAuthIOException;
import com.google.api.client.googleapis.extensions.android.gms.auth.GooglePlayServicesAvailabilityIOException;
import com.google.api.client.googleapis.extensions.android.gms.auth.UserRecoverableAuthIOException;
import com.google.api.client.http.HttpExecuteInterceptor;
import com.google.api.client.http.HttpHeaders;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpUnsuccessfulResponseHandler;
import com.google.api.client.util.BackOff;
import com.google.api.client.util.Joiner;
import com.google.api.client.util.Preconditions;
import com.google.api.client.util.Sleeper;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

public class GoogleAccountCredential
implements HttpRequestInitializer {
    private final GoogleAccountManager accountManager;
    private String accountName;
    private BackOff backOff;
    final Context context;
    final String scope;
    private Account selectedAccount;
    private Sleeper sleeper = Sleeper.DEFAULT;

    public GoogleAccountCredential(Context context, String string) {
        this.accountManager = new GoogleAccountManager(context);
        this.context = context;
        this.scope = string;
    }

    public static GoogleAccountCredential usingAudience(Context context, String string) {
        boolean bl = string.length() != 0;
        Preconditions.checkArgument((boolean)bl);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("audience:");
        stringBuilder.append(string);
        return new GoogleAccountCredential(context, stringBuilder.toString());
    }

    public static GoogleAccountCredential usingOAuth2(Context context, Collection<String> collection) {
        boolean bl = collection != null && collection.iterator().hasNext();
        Preconditions.checkArgument((boolean)bl);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("oauth2: ");
        stringBuilder.append(Joiner.on(' ').join((Iterable<?>)collection));
        return new GoogleAccountCredential(context, stringBuilder.toString());
    }

    public final Account[] getAllAccounts() {
        return this.accountManager.getAccounts();
    }

    public BackOff getBackOff() {
        return this.backOff;
    }

    public final Context getContext() {
        return this.context;
    }

    public final GoogleAccountManager getGoogleAccountManager() {
        return this.accountManager;
    }

    public final String getScope() {
        return this.scope;
    }

    public final Account getSelectedAccount() {
        return this.selectedAccount;
    }

    public final String getSelectedAccountName() {
        return this.accountName;
    }

    public final Sleeper getSleeper() {
        return this.sleeper;
    }

    /*
     * Exception decompiling
     */
    public String getToken() throws IOException, GoogleAuthException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void initialize(HttpRequest httpRequest) {
        RequestHandler requestHandler = new RequestHandler();
        httpRequest.setInterceptor((HttpExecuteInterceptor)requestHandler);
        httpRequest.setUnsuccessfulResponseHandler((HttpUnsuccessfulResponseHandler)requestHandler);
    }

    public final Intent newChooseAccountIntent() {
        return AccountPicker.newChooseAccountIntent((Account)this.selectedAccount, null, (String[])new String[]{"com.google"}, (boolean)true, null, null, null, null);
    }

    public GoogleAccountCredential setBackOff(BackOff backOff) {
        this.backOff = backOff;
        return this;
    }

    public final GoogleAccountCredential setSelectedAccount(Account account) {
        this.selectedAccount = account;
        String string = account == null ? null : account.name;
        this.accountName = string;
        return this;
    }

    public final GoogleAccountCredential setSelectedAccountName(String string) {
        Account account;
        this.selectedAccount = account = this.accountManager.getAccountByName(string);
        if (account == null) {
            string = null;
        }
        this.accountName = string;
        return this;
    }

    public final GoogleAccountCredential setSleeper(Sleeper sleeper) {
        this.sleeper = (Sleeper)Preconditions.checkNotNull((Object)sleeper);
        return this;
    }

    class RequestHandler
    implements HttpExecuteInterceptor,
    HttpUnsuccessfulResponseHandler {
        boolean received401;
        String token;

        RequestHandler() {
        }

        public boolean handleResponse(HttpRequest httpRequest, HttpResponse httpResponse, boolean bl) {
            if (httpResponse.getStatusCode() == 401 && !this.received401) {
                this.received401 = true;
                GoogleAuthUtil.invalidateToken((Context)GoogleAccountCredential.this.context, (String)this.token);
                return true;
            }
            return false;
        }

        public void intercept(HttpRequest httpRequest) throws IOException {
            try {
                this.token = GoogleAccountCredential.this.getToken();
                HttpHeaders httpHeaders = httpRequest.getHeaders();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Bearer ");
                stringBuilder.append(this.token);
                httpHeaders.setAuthorization(stringBuilder.toString());
                return;
            }
            catch (GoogleAuthException googleAuthException) {
                throw new GoogleAuthIOException(googleAuthException);
            }
            catch (UserRecoverableAuthException userRecoverableAuthException) {
                throw new UserRecoverableAuthIOException(userRecoverableAuthException);
            }
            catch (GooglePlayServicesAvailabilityException googlePlayServicesAvailabilityException) {
                throw new GooglePlayServicesAvailabilityIOException(googlePlayServicesAvailabilityException);
            }
        }
    }

}

