/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.graphics.Point
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.text.TextUtils
 *  android.view.Display
 *  android.view.WindowManager
 *  com.unity3d.ads.IUnityAdsShowListener
 *  com.unity3d.ads.UnityAds
 *  com.unity3d.ads.UnityAds$UnityAdsShowCompletionState
 *  com.unity3d.ads.UnityAds$UnityAdsShowError
 *  com.unity3d.ads.UnityAdsShowOptions
 *  com.unity3d.services.ads.operation.AdModule
 *  com.unity3d.services.ads.operation.show.IShowModule
 *  com.unity3d.services.ads.operation.show.IShowOperation
 *  com.unity3d.services.ads.operation.show.ShowModuleDecoratorTimeout
 *  com.unity3d.services.ads.operation.show.ShowOperation
 *  com.unity3d.services.ads.operation.show.ShowOperationState
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.configuration.ExperimentsReader
 *  com.unity3d.services.core.device.Device
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.properties.ClientProperties
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker
 *  com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation
 *  com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocationCallback
 *  com.unity3d.services.core.webview.bridge.invocation.WebViewBridgeInvocation
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.ref.WeakReference
 *  java.util.concurrent.ExecutorService
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.ads.operation.show;

import android.app.Activity;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.view.Display;
import android.view.WindowManager;
import com.unity3d.ads.IUnityAdsShowListener;
import com.unity3d.ads.UnityAds;
import com.unity3d.ads.UnityAdsShowOptions;
import com.unity3d.services.ads.operation.AdModule;
import com.unity3d.services.ads.operation.show.IShowModule;
import com.unity3d.services.ads.operation.show.IShowOperation;
import com.unity3d.services.ads.operation.show.ShowModuleDecoratorTimeout;
import com.unity3d.services.ads.operation.show.ShowOperation;
import com.unity3d.services.ads.operation.show.ShowOperationState;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ExperimentsReader;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.device.reader.HdrInfoReader;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.metrics.AdOperationError;
import com.unity3d.services.core.request.metrics.AdOperationMetric;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import com.unity3d.services.core.webview.bridge.CallbackStatus;
import com.unity3d.services.core.webview.bridge.IWebViewBridgeInvoker;
import com.unity3d.services.core.webview.bridge.IWebViewSharedObject;
import com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocation;
import com.unity3d.services.core.webview.bridge.invocation.IWebViewBridgeInvocationCallback;
import com.unity3d.services.core.webview.bridge.invocation.WebViewBridgeInvocation;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

public class ShowModule
extends AdModule<IShowOperation, ShowOperationState>
implements IShowModule {
    public static String errorMsgPlacementIdNull = "[UnityAds] Placement ID cannot be null";
    private static IShowModule instance;

    public ShowModule(SDKMetricsSender sDKMetricsSender) {
        super(sDKMetricsSender);
    }

    public static IShowModule getInstance() {
        if (instance == null) {
            instance = new ShowModuleDecoratorTimeout((IShowModule)new ShowModule((SDKMetricsSender)Utilities.getService(SDKMetricsSender.class)), new ExperimentsReader());
        }
        return instance;
    }

    private void sendOnUnityAdsFailedToShow(final ShowOperationState showOperationState, final String string, final UnityAds.UnityAdsShowError unityAdsShowError, boolean bl) {
        if (showOperationState != null) {
            if (showOperationState.listener == null) {
                return;
            }
            if (bl) {
                this.getMetricSender().sendMetricWithInitState(AdOperationMetric.newAdShowFailure(unityAdsShowError, (Long)showOperationState.duration()));
            }
            Utilities.runOnUiThread((Runnable)new Runnable(){

                public void run() {
                    showOperationState.onUnityAdsShowFailure(unityAdsShowError, string);
                }
            });
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void executeAdOperation(IWebViewBridgeInvoker iWebViewBridgeInvoker, final ShowOperationState showOperationState) {
        if (TextUtils.isEmpty((CharSequence)showOperationState.placementId)) {
            this.sendOnUnityAdsFailedToShow(showOperationState, errorMsgPlacementIdNull, UnityAds.UnityAdsShowError.INVALID_ARGUMENT, true);
            return;
        }
        ShowOperation showOperation = new ShowOperation(showOperationState, (IWebViewBridgeInvocation)new WebViewBridgeInvocation(this._executorService, iWebViewBridgeInvoker, new IWebViewBridgeInvocationCallback(){

            public void onFailure(String string, CallbackStatus callbackStatus) {
                ShowModule.this.getMetricSender().sendMetricWithInitState(AdOperationMetric.newAdShowFailure(AdOperationError.callback_error, (Long)showOperationState.duration()));
                ShowModule.this.sendOnUnityAdsFailedToShow(showOperationState, string, UnityAds.UnityAdsShowError.INTERNAL_ERROR, false);
                ShowModule.this.remove(showOperationState.id);
            }

            public void onSuccess() {
            }

            public void onTimeout() {
                ShowModule.this.getMetricSender().sendMetricWithInitState(AdOperationMetric.newAdShowFailure(AdOperationError.callback_timeout, (Long)showOperationState.duration()));
                ShowModule.this.sendOnUnityAdsFailedToShow(showOperationState, "[UnityAds] Show Invocation Timeout", UnityAds.UnityAdsShowError.INTERNAL_ERROR, false);
                ShowModule.this.remove(showOperationState.id);
            }
        }));
        Activity activity = (Activity)showOperationState.activity.get();
        ClientProperties.setActivity((Activity)activity);
        Display display = ((WindowManager)activity.getSystemService("window")).getDefaultDisplay();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("requestedOrientation", activity.getRequestedOrientation());
            jSONObject3.put("rotation", display.getRotation());
            int n = Build.VERSION.SDK_INT;
            if (n >= 13) {
                Point point = new Point();
                display.getSize(point);
                jSONObject3.put("width", point.x);
                jSONObject3.put("height", point.y);
            } else {
                jSONObject3.put("width", display.getWidth());
                jSONObject3.put("height", display.getHeight());
            }
            jSONObject2.put("display", (Object)jSONObject3);
            jSONObject2.put("headerBiddingOptions", (Object)showOperationState.showOptions.getData());
            jSONObject.put("options", (Object)jSONObject2);
            jSONObject.put("listenerId", (Object)showOperation.getId());
            jSONObject.put("placementId", (Object)showOperationState.placementId);
            jSONObject.put("time", Device.getElapsedRealtime());
        }
        catch (NullPointerException nullPointerException) {
            this.sendOnUnityAdsFailedToShow(showOperationState, "[UnityAds] Error creating show options", UnityAds.UnityAdsShowError.INTERNAL_ERROR, true);
            return;
        }
        catch (JSONException jSONException) {
            this.sendOnUnityAdsFailedToShow(showOperationState, "[UnityAds] Error creating show options", UnityAds.UnityAdsShowError.INTERNAL_ERROR, true);
            return;
        }
        this.set((IWebViewSharedObject)showOperation);
        showOperation.invoke(showOperationState.configuration.getWebViewBridgeTimeout(), new Object[]{jSONObject});
        HdrInfoReader.getInstance().captureHDRCapabilityMetrics(activity, new ExperimentsReader());
        return;
    }

    public void onUnityAdsShowClick(String string) {
        IShowOperation iShowOperation = (IShowOperation)this.get(string);
        if (iShowOperation != null) {
            if (iShowOperation.getShowOperationState() == null) {
                return;
            }
            iShowOperation.onUnityAdsShowClick(iShowOperation.getShowOperationState().placementId);
        }
    }

    public void onUnityAdsShowComplete(String string, UnityAds.UnityAdsShowCompletionState unityAdsShowCompletionState) {
        IShowOperation iShowOperation = (IShowOperation)this.get(string);
        if (iShowOperation != null) {
            if (iShowOperation.getShowOperationState() == null) {
                return;
            }
            ShowOperationState showOperationState = iShowOperation.getShowOperationState();
            this.getMetricSender().sendMetricWithInitState(AdOperationMetric.newAdShowSuccess(showOperationState.duration()));
            iShowOperation.onUnityAdsShowComplete(showOperationState.placementId, unityAdsShowCompletionState);
            this.remove(string);
        }
    }

    public void onUnityAdsShowConsent(String string) {
        IShowOperation iShowOperation = (IShowOperation)this.get(string);
        if (iShowOperation != null) {
            iShowOperation.getShowOperationState();
        }
    }

    public void onUnityAdsShowFailure(String string, UnityAds.UnityAdsShowError unityAdsShowError, String string2) {
        IShowOperation iShowOperation = (IShowOperation)this.get(string);
        if (iShowOperation != null) {
            if (iShowOperation.getShowOperationState() == null) {
                return;
            }
            ShowOperationState showOperationState = iShowOperation.getShowOperationState();
            this.getMetricSender().sendMetricWithInitState(AdOperationMetric.newAdShowFailure(unityAdsShowError, (Long)showOperationState.duration()));
            iShowOperation.onUnityAdsShowFailure(showOperationState.placementId, unityAdsShowError, string2);
            this.remove(string);
        }
    }

    public void onUnityAdsShowStart(String string) {
        IShowOperation iShowOperation = (IShowOperation)this.get(string);
        if (iShowOperation != null) {
            if (iShowOperation.getShowOperationState() == null) {
                return;
            }
            iShowOperation.onUnityAdsShowStart(iShowOperation.getShowOperationState().placementId);
        }
    }

}

