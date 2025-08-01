/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.ComponentName
 *  android.content.Intent
 *  android.content.ServiceConnection
 *  android.content.pm.PackageManager
 *  android.content.pm.ResolveInfo
 *  android.content.pm.ServiceInfo
 *  android.os.Bundle
 *  android.os.IBinder
 *  android.os.RemoteException
 *  android.text.TextUtils
 *  com.applovin.array.apphub.aidl.IAppHubService
 *  com.applovin.array.apphub.aidl.IAppHubService$Stub
 *  com.applovin.impl.sdk.array.ArrayDirectDownloadAd
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.a
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.applovin.impl.sdk.array;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.applovin.array.apphub.aidl.IAppHubDirectDownloadServiceCallback;
import com.applovin.array.apphub.aidl.IAppHubService;
import com.applovin.impl.sdk.a;
import com.applovin.impl.sdk.array.ArrayDataCollector;
import com.applovin.impl.sdk.array.ArrayDirectDownloadAd;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.h;
import com.applovin.impl.sdk.y;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class ArrayService
extends IAppHubDirectDownloadServiceCallback.Stub {
    private static final int MAX_RECONNECT_RETRY_COUNT = 3;
    private static final String SERVICE_INTENT_CLASS_NAME = "com.applovin.oem.am.android.external.AppHubService";
    private static final String SERVICE_INTENT_FILTER_ACTION = "com.applovin.am.intent.action.APPHUB_SERVICE";
    private static final String TAG = "ArrayService";
    private String appHubPackageName;
    private IAppHubService appHubService;
    private final Intent appHubServiceIntent;
    private long appHubVersionCode = -1L;
    private DirectDownloadState currentDownloadState;
    private int currentRetryCount;
    private final ArrayDataCollector dataCollector;
    private Boolean isDirectDownloadEnabled;
    private final y logger;
    private String randomUserToken;
    private final o sdk;

    public ArrayService(o o2) {
        Intent intent;
        this.sdk = o2;
        this.logger = o2.F();
        this.dataCollector = new ArrayDataCollector(o2);
        this.appHubServiceIntent = intent = this.createAppHubServiceIntent();
        if (intent != null) {
            this.bindAppHubService();
        }
        o2.E().a(new com.applovin.impl.sdk.utils.a(){

            public void onActivityStopped(Activity activity) {
                block5 : {
                    DirectDownloadState directDownloadState = ArrayService.this.currentDownloadState;
                    if (ArrayService.this.isAppHubInstalled()) {
                        if (directDownloadState == null) {
                            return;
                        }
                        try {
                            ArrayService.this.logger;
                            if (y.a()) {
                                ArrayService.this.logger.b(ArrayService.TAG, "Dismissing Direct Download Activity");
                            }
                            ArrayService.this.appHubService.dismissDirectDownloadAppDetails(directDownloadState.adToken);
                            directDownloadState.listener.onAppDetailsDismissed();
                            ArrayService.this.currentDownloadState = null;
                            return;
                        }
                        catch (RemoteException remoteException) {
                            ArrayService.this.logger;
                            if (!y.a()) break block5;
                            ArrayService.this.logger.b(ArrayService.TAG, "Failed dismiss Direct Download Activity", remoteException);
                        }
                    }
                }
            }
        });
    }

    private void bindAppHubService() {
        block8 : {
            int n2;
            block7 : {
                if (this.currentRetryCount > 3) {
                    if (y.a()) {
                        this.logger.d(TAG, "Exceeded maximum retry count");
                    }
                    return;
                }
                if (y.a()) {
                    this.logger.b(TAG, "Attempting connection to App Hub service...");
                }
                int n3 = this.currentRetryCount;
                n2 = 1;
                this.currentRetryCount = n3 + n2;
                if (!h.m()) break block7;
                n2 = 513;
            }
            try {
                if (!o.au().bindService(this.appHubServiceIntent, new ServiceConnection(){

                    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        ArrayService.this.logger;
                        if (y.a()) {
                            y y2 = ArrayService.this.logger;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Connection successful: ");
                            stringBuilder.append((Object)componentName);
                            y2.b(ArrayService.TAG, stringBuilder.toString());
                        }
                        ArrayService.this.appHubService = IAppHubService.Stub.asInterface((IBinder)iBinder);
                    }

                    public void onServiceDisconnected(ComponentName componentName) {
                        ArrayService.this.logger;
                        if (y.a()) {
                            y y2 = ArrayService.this.logger;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Service disconnected: ");
                            stringBuilder.append((Object)componentName);
                            y2.e(ArrayService.TAG, stringBuilder.toString());
                        }
                        ArrayService.this.appHubService = null;
                        ArrayService.this.logger;
                        if (y.a()) {
                            ArrayService.this.logger.e(ArrayService.TAG, "Retrying...");
                        }
                        ArrayService.this.bindAppHubService();
                    }
                }, n2) && y.a()) {
                    this.logger.e(TAG, "App Hub not available");
                    return;
                }
            }
            catch (Throwable throwable) {
                if (!y.a()) break block8;
                this.logger.b(TAG, "Failed to bind to service", throwable);
            }
        }
    }

    private Intent createAppHubServiceIntent() {
        Intent intent = new Intent(SERVICE_INTENT_FILTER_ACTION);
        List list = o.au().getPackageManager().queryIntentServices(intent, 0);
        if (list != null && !list.isEmpty()) {
            String string;
            this.appHubPackageName = string = ((ResolveInfo)list.get((int)0)).serviceInfo.packageName;
            intent.setClassName(string, SERVICE_INTENT_CLASS_NAME);
            return intent;
        }
        if (y.a()) {
            this.logger.e(TAG, "App Hub not available");
        }
        return null;
    }

    private boolean isOneClickDownloadEnabled() {
        DirectDownloadState directDownloadState = this.currentDownloadState;
        if (directDownloadState != null) {
            if (directDownloadState.parameters == null) {
                return false;
            }
            return directDownloadState.parameters.getBoolean("array_one_click_download", false);
        }
        return false;
    }

    public void collectAppHubData() {
        if (!this.isAppHubInstalled()) {
            return;
        }
        if (y.a()) {
            this.logger.b(TAG, "Collecting data...");
        }
        if (this.isDirectDownloadEnabled == null && ((Boolean)this.sdk.a(b.aD)).booleanValue()) {
            this.isDirectDownloadEnabled = this.dataCollector.collectDirectDownloadEnabled(this.appHubService);
        }
        if (this.appHubVersionCode == -1L && ((Boolean)this.sdk.a(b.aC)).booleanValue()) {
            this.appHubVersionCode = this.dataCollector.collectAppHubVersionCode(this.appHubService);
        }
        if (TextUtils.isEmpty((CharSequence)this.randomUserToken) && ((Boolean)this.sdk.a(b.aE)).booleanValue()) {
            this.randomUserToken = this.dataCollector.collectRandomUserToken(this.appHubService);
        }
    }

    public String getAppHubPackageName() {
        return this.appHubPackageName;
    }

    public long getAppHubVersionCode() {
        return this.appHubVersionCode;
    }

    public Boolean getIsDirectDownloadEnabled() {
        return this.isDirectDownloadEnabled;
    }

    public String getRandomUserToken() {
        return this.randomUserToken;
    }

    public boolean isAppHubInstalled() {
        return this.appHubService != null;
    }

    @Override
    public void onAppDetailsDismissed(String string) {
        DirectDownloadState directDownloadState;
        if (y.a()) {
            this.logger.b(TAG, "App details dismissed");
        }
        if ((directDownloadState = this.currentDownloadState) == null) {
            return;
        }
        directDownloadState.listener.onAppDetailsDismissed();
        this.currentDownloadState = null;
    }

    @Override
    public void onAppDetailsShown(String string) {
        DirectDownloadState directDownloadState;
        if (y.a()) {
            this.logger.b(TAG, "App details shown");
        }
        if ((directDownloadState = this.currentDownloadState) == null) {
            return;
        }
        directDownloadState.listener.onAppDetailsDisplayed();
    }

    @Override
    public void onDownloadStarted(String string) {
        if (y.a()) {
            this.logger.b(TAG, "Download started");
        }
    }

    @Override
    public void onError(String string, String string2) {
        DirectDownloadState directDownloadState;
        if (y.a()) {
            y y2 = this.logger;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Encountered error: ");
            stringBuilder.append(string2);
            y2.e(TAG, stringBuilder.toString());
        }
        if ((directDownloadState = this.currentDownloadState) == null) {
            return;
        }
        if (directDownloadState.errorCallbackInvoked.compareAndSet(false, true)) {
            directDownloadState.listener.onFailure();
            this.currentDownloadState = null;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void startDirectInstallOrDownloadProcess(ArrayDirectDownloadAd arrayDirectDownloadAd, boolean bl, DirectDownloadListener directDownloadListener) {
        if (!this.isAppHubInstalled()) {
            if (y.a()) {
                this.logger.e(TAG, "Cannot begin Direct Install / Download process - service disconnected");
            }
            directDownloadListener.onFailure();
            return;
        }
        if (!arrayDirectDownloadAd.isDirectDownloadEnabled()) {
            if (y.a()) {
                this.logger.e(TAG, "Cannot begin Direct Install / Download process - missing token");
            }
            directDownloadListener.onFailure();
            return;
        }
        try {
            this.currentDownloadState = new DirectDownloadState(arrayDirectDownloadAd.getDirectDownloadToken(), arrayDirectDownloadAd.getDirectDownloadParameters(), directDownloadListener);
            if (this.appHubVersionCode >= 33L && (this.isOneClickDownloadEnabled() || bl)) {
                if (y.a()) {
                    this.logger.b(TAG, "Starting Direct Install process");
                }
                this.appHubService.directInstall(this.currentDownloadState.adToken, this.currentDownloadState.parameters, (IAppHubDirectDownloadServiceCallback)this);
                if (!y.a()) return;
                this.logger.b(TAG, "Direct Install started");
                return;
            }
            if (y.a()) {
                this.logger.b(TAG, "Starting Direct Download Activity");
            }
            if (this.appHubVersionCode >= 21L) {
                this.appHubService.showDirectDownloadAppDetailsWithExtra(this.currentDownloadState.adToken, this.currentDownloadState.parameters, (IAppHubDirectDownloadServiceCallback)this);
            } else {
                this.appHubService.showDirectDownloadAppDetails(this.currentDownloadState.adToken, (IAppHubDirectDownloadServiceCallback)this);
            }
            if (!y.a()) return;
            this.logger.b(TAG, "Activity started");
            return;
        }
        catch (Throwable throwable) {
            if (y.a()) {
                this.logger.b(TAG, "Failed to execute Direct Install / Download process", throwable);
            }
            this.sdk.ag().a(TAG, "directInstallDownload", throwable);
            this.currentDownloadState = null;
            directDownloadListener.onFailure();
        }
    }

    public static interface DirectDownloadListener {
        public void onAppDetailsDismissed();

        public void onAppDetailsDisplayed();

        public void onFailure();
    }

    private static class DirectDownloadState {
        private final String adToken;
        private final AtomicBoolean errorCallbackInvoked = new AtomicBoolean();
        private final DirectDownloadListener listener;
        private final Bundle parameters;

        public DirectDownloadState(String string, Bundle bundle, DirectDownloadListener directDownloadListener) {
            this.adToken = string;
            this.parameters = bundle;
            this.listener = directDownloadListener;
        }

        protected boolean canEqual(Object object) {
            return object instanceof DirectDownloadState;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof DirectDownloadState)) {
                return false;
            }
            DirectDownloadState directDownloadState = (DirectDownloadState)object;
            if (!directDownloadState.canEqual(this)) {
                return false;
            }
            AtomicBoolean atomicBoolean = this.getErrorCallbackInvoked();
            AtomicBoolean atomicBoolean2 = directDownloadState.getErrorCallbackInvoked();
            if (atomicBoolean == null ? atomicBoolean2 != null : !atomicBoolean.equals((Object)atomicBoolean2)) {
                return false;
            }
            String string = this.getAdToken();
            String string2 = directDownloadState.getAdToken();
            if (string == null ? string2 != null : !string.equals((Object)string2)) {
                return false;
            }
            Bundle bundle = this.getParameters();
            Bundle bundle2 = directDownloadState.getParameters();
            if (bundle == null ? bundle2 != null : !bundle.equals((Object)bundle2)) {
                return false;
            }
            DirectDownloadListener directDownloadListener = this.getListener();
            DirectDownloadListener directDownloadListener2 = directDownloadState.getListener();
            return !(directDownloadListener == null ? directDownloadListener2 != null : !directDownloadListener.equals((Object)directDownloadListener2));
        }

        public String getAdToken() {
            return this.adToken;
        }

        public AtomicBoolean getErrorCallbackInvoked() {
            return this.errorCallbackInvoked;
        }

        public DirectDownloadListener getListener() {
            return this.listener;
        }

        public Bundle getParameters() {
            return this.parameters;
        }

        public int hashCode() {
            AtomicBoolean atomicBoolean = this.getErrorCallbackInvoked();
            int n2 = 43;
            int n3 = atomicBoolean == null ? 43 : atomicBoolean.hashCode();
            int n4 = n3 + 59;
            String string = this.getAdToken();
            int n5 = n4 * 59;
            int n6 = string == null ? 43 : string.hashCode();
            int n7 = n5 + n6;
            Bundle bundle = this.getParameters();
            int n8 = n7 * 59;
            int n9 = bundle == null ? 43 : bundle.hashCode();
            int n10 = n8 + n9;
            DirectDownloadListener directDownloadListener = this.getListener();
            int n11 = n10 * 59;
            if (directDownloadListener != null) {
                n2 = directDownloadListener.hashCode();
            }
            return n11 + n2;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ArrayService.DirectDownloadState(errorCallbackInvoked=");
            stringBuilder.append((Object)this.getErrorCallbackInvoked());
            stringBuilder.append(", adToken=");
            stringBuilder.append(this.getAdToken());
            stringBuilder.append(", parameters=");
            stringBuilder.append((Object)this.getParameters());
            stringBuilder.append(", listener=");
            stringBuilder.append((Object)this.getListener());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

}

