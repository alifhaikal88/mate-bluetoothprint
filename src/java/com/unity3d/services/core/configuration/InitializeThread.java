/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.ConditionVariable
 *  com.unity3d.services.core.api.DownloadLatestWebViewStatus
 *  com.unity3d.services.core.configuration.Configuration
 *  com.unity3d.services.core.configuration.InitializeEventsMetricSender
 *  com.unity3d.services.core.configuration.InitializeThread$1
 *  com.unity3d.services.core.configuration.InitializeThread$InitializeState
 *  com.unity3d.services.core.configuration.InitializeThread$InitializeStateCheckForCachedWebViewUpdate
 *  com.unity3d.services.core.configuration.InitializeThread$InitializeStateCheckForUpdatedWebView
 *  com.unity3d.services.core.configuration.InitializeThread$InitializeStateCleanCache
 *  com.unity3d.services.core.configuration.InitializeThread$InitializeStateCleanCacheIgnoreError
 *  com.unity3d.services.core.configuration.InitializeThread$InitializeStateCreate
 *  com.unity3d.services.core.configuration.InitializeThread$InitializeStateError
 *  com.unity3d.services.core.configuration.InitializeThread$InitializeStateForceReset
 *  com.unity3d.services.core.connectivity.ConnectivityMonitor
 *  com.unity3d.services.core.network.model.HttpRequest
 *  com.unity3d.services.core.properties.SdkProperties
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.unity3d.services.core.configuration;

import android.os.ConditionVariable;
import com.unity3d.services.core.api.DownloadLatestWebViewStatus;
import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import com.unity3d.services.core.configuration.InitializeEventsMetricSender;
import com.unity3d.services.core.configuration.InitializeThread;
import com.unity3d.services.core.connectivity.ConnectivityMonitor;
import com.unity3d.services.core.connectivity.IConnectivityListener;
import com.unity3d.services.core.lifecycle.CachedLifecycle;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.network.model.HttpRequest;
import com.unity3d.services.core.network.model.HttpResponse;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/*
 * Exception performing whole class analysis.
 */
public class InitializeThread
extends Thread {
    private static InitializeThread _thread;
    private boolean _didRetry;
    private final SDKMetricsSender _sdkMetricsSender;
    private InitializeState _state;
    private String _stateName;
    private long _stateStartTimestamp;
    private boolean _stopThread;

    private InitializeThread(InitializeState initializeState) {
        this._stopThread = false;
        this._didRetry = false;
        this._sdkMetricsSender = (SDKMetricsSender)Utilities.getService(SDKMetricsSender.class);
        this._state = initializeState;
    }

    public static DownloadLatestWebViewStatus downloadLatestWebView() {
        Class<InitializeThread> class_ = InitializeThread.class;
        synchronized (InitializeThread.class) {
            InitializeThread initializeThread;
            block6 : {
                block5 : {
                    if (_thread == null) break block5;
                    DownloadLatestWebViewStatus downloadLatestWebViewStatus = DownloadLatestWebViewStatus.INIT_QUEUE_NOT_EMPTY;
                    // ** MonitorExit[var5] (shouldn't be in output)
                    return downloadLatestWebViewStatus;
                }
                if (SdkProperties.getLatestConfiguration() != null) break block6;
                DownloadLatestWebViewStatus downloadLatestWebViewStatus = DownloadLatestWebViewStatus.MISSING_LATEST_CONFIG;
                // ** MonitorExit[var5] (shouldn't be in output)
                return downloadLatestWebViewStatus;
            }
            _thread = initializeThread = new InitializeThread(new /* Unavailable Anonymous Inner Class!! */);
            initializeThread.setName("UnityAdsDownloadThread");
            _thread.start();
            DownloadLatestWebViewStatus downloadLatestWebViewStatus = DownloadLatestWebViewStatus.BACKGROUND_DOWNLOAD_STARTED;
            // ** MonitorExit[var5] (shouldn't be in output)
            return downloadLatestWebViewStatus;
        }
    }

    private String getMetricNameForState(InitializeState initializeState) {
        if (initializeState == null) {
            return null;
        }
        String string2 = initializeState.getClass().getSimpleName();
        if (string2.length() == 0) {
            return null;
        }
        String string3 = string2.substring(this.getStatePrefixLength()).toLowerCase();
        StringBuilder stringBuilder = new StringBuilder(6 + (7 + string3.length()));
        stringBuilder.append("native_");
        stringBuilder.append(string3);
        stringBuilder.append("_state");
        return stringBuilder.toString();
    }

    private Map<String, String> getMetricTagsForState() {
        return InitializeEventsMetricSender.getInstance().getRetryTags();
    }

    private int getStatePrefixLength() {
        return 15;
    }

    private void handleStateEndMetrics(InitializeState initializeState) {
        if (this._stateName != null && !this.isRetryState(initializeState)) {
            if (this._stateName.equals((Object)"native_retry_state")) {
                return;
            }
            long l = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - this._stateStartTimestamp);
            this._sdkMetricsSender.sendMetric(new Metric(this._stateName, l, this.getMetricTagsForState()));
        }
    }

    private void handleStateStartMetrics(InitializeState initializeState) {
        if (this.isRetryState(initializeState)) {
            this._didRetry = true;
        } else {
            if (!this._didRetry) {
                this._stateStartTimestamp = System.nanoTime();
            }
            this._didRetry = false;
        }
        this._stateName = this.getMetricNameForState(initializeState);
    }

    public static void initialize(Configuration configuration) {
        Class<InitializeThread> class_ = InitializeThread.class;
        synchronized (InitializeThread.class) {
            if (_thread == null) {
                InitializeThread initializeThread;
                InitializeEventsMetricSender.getInstance().didInitStart();
                CachedLifecycle.register();
                _thread = initializeThread = new InitializeThread(new InitializeStateLoadConfigFile(configuration));
                initializeThread.setName("UnityAdsInitializeThread");
                _thread.start();
            }
            // ** MonitorExit[var3_1] (shouldn't be in output)
            return;
        }
    }

    private boolean isRetryState(InitializeState initializeState) {
        return initializeState instanceof InitializeStateRetry;
    }

    private static byte[] loadCachedFileToByteArray(File file) throws IOException {
        if (file != null && file.exists()) {
            try {
                byte[] arrby = Utilities.readFileBytes(file);
                return arrby;
            }
            catch (IOException iOException) {
                throw new IOException("could not read from file");
            }
        }
        throw new IOException("file not found");
    }

    public static void reset() {
        Class<InitializeThread> class_ = InitializeThread.class;
        synchronized (InitializeThread.class) {
            if (_thread == null) {
                InitializeThread initializeThread;
                _thread = initializeThread = new InitializeThread(new /* Unavailable Anonymous Inner Class!! */);
                initializeThread.setName("UnityAdsResetThread");
                _thread.start();
            }
            // ** MonitorExit[var2] (shouldn't be in output)
            return;
        }
    }

    public void quit() {
        this._stopThread = true;
    }

    /*
     * Exception decompiling
     */
    public void run() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl58.1 : ACONST_NULL : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

    /*
     * Exception performing whole class analysis.
     */
    public static class InitializeStateLoadCache
    extends InitializeState {
        private Configuration _configuration;

        public InitializeStateLoadCache(Configuration configuration) {
            super(null);
            this._configuration = configuration;
        }

        public InitializeState execute() {
            byte[] arrby;
            DeviceLog.debug("Unity Ads init: check if webapp can be loaded from local cache");
            try {
                arrby = Utilities.readFileBytes(new File(SdkProperties.getLocalWebViewFile()));
            }
            catch (Exception exception) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unity Ads init: webapp not found in local cache: ");
                stringBuilder.append(exception.getMessage());
                DeviceLog.debug(stringBuilder.toString());
                return new InitializeStateLoadWeb(this._configuration);
            }
            String string2 = Utilities.Sha256(arrby);
            if (string2 != null && string2.equals((Object)this._configuration.getWebViewHash())) {
                String string3;
                try {
                    string3 = new String(arrby, "UTF-8");
                }
                catch (Exception exception) {
                    return new /* Unavailable Anonymous Inner Class!! */;
                }
                DeviceLog.info("Unity Ads init: webapp loaded from local cache");
                return new /* Unavailable Anonymous Inner Class!! */;
            }
            return new InitializeStateLoadWeb(this._configuration);
        }

        public Configuration getConfiguration() {
            return this._configuration;
        }
    }

    /*
     * Exception performing whole class analysis.
     */
    public static class InitializeStateLoadCacheConfigAndWebView
    extends InitializeState {
        private Configuration _configuration;
        private Configuration _localConfig;

        public InitializeStateLoadCacheConfigAndWebView(Configuration configuration, Configuration configuration2) {
            super(null);
            this._configuration = configuration;
            this._localConfig = configuration2;
        }

        public InitializeState execute() {
            try {
                byte[] arrby = InitializeThread.loadCachedFileToByteArray(new File(SdkProperties.getLocalWebViewFile()));
                InitializeStateCheckForUpdatedWebView initializeStateCheckForUpdatedWebView = new /* Unavailable Anonymous Inner Class!! */;
                return initializeStateCheckForUpdatedWebView;
            }
            catch (Exception exception) {
                InitializeStateLoadWeb initializeStateLoadWeb = new InitializeStateLoadWeb(this._configuration);
                return new /* Unavailable Anonymous Inner Class!! */;
            }
        }

        public Configuration getConfiguration() {
            return this._configuration;
        }
    }

    public static class InitializeStateLoadConfigFile
    extends InitializeState {
        private Configuration _configuration;

        public InitializeStateLoadConfigFile(Configuration configuration) {
            super(null);
            this._configuration = configuration;
        }

        /*
         * Exception decompiling
         */
        public InitializeState execute() {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl33 : NEW : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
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
    }

    /*
     * Exception performing whole class analysis.
     */
    public static class InitializeStateLoadWeb
    extends InitializeState {
        private Configuration _configuration;
        private HttpClient _httpClient;
        private int _maxRetries;
        private int _retries;
        private long _retryDelay;
        private double _scalingFactor;

        public InitializeStateLoadWeb(Configuration configuration) {
            super(null);
            this._httpClient = (HttpClient)Utilities.getService(HttpClient.class);
            this._configuration = configuration;
            this._retries = 0;
            this._retryDelay = configuration.getRetryDelay();
            this._maxRetries = configuration.getMaxRetries();
            this._scalingFactor = configuration.getRetryScalingFactor();
        }

        public InitializeState execute() {
            String string2;
            HttpRequest httpRequest;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unity Ads init: loading webapp from ");
            stringBuilder.append(this._configuration.getWebViewUrl());
            DeviceLog.info(stringBuilder.toString());
            try {
                httpRequest = new HttpRequest(this._configuration.getWebViewUrl());
            }
            catch (Exception exception) {
                DeviceLog.exception("Malformed URL", exception);
                return new /* Unavailable Anonymous Inner Class!! */;
            }
            try {
                string2 = this._httpClient.executeBlocking(httpRequest).getBody().toString();
            }
            catch (Exception exception) {
                int n = this._retries;
                if (n < this._maxRetries) {
                    double d = this._retryDelay;
                    double d2 = this._scalingFactor;
                    Double.isNaN((double)d);
                    this._retryDelay = (long)(d * d2);
                    this._retries = n + 1;
                    InitializeEventsMetricSender.getInstance().onRetryWebview();
                    return new InitializeStateRetry(this, this._retryDelay);
                }
                return new InitializeStateNetworkError(ErrorState.NetworkWebviewRequest, exception, this, this._configuration);
            }
            String string3 = this._configuration.getWebViewHash();
            if (string3 != null && !Utilities.Sha256(string2).equals((Object)string3)) {
                return new /* Unavailable Anonymous Inner Class!! */;
            }
            if (string3 != null) {
                Utilities.writeFile(new File(SdkProperties.getLocalWebViewFile()), string2);
            }
            return new /* Unavailable Anonymous Inner Class!! */;
        }

        public Configuration getConfiguration() {
            return this._configuration;
        }
    }

    /*
     * Exception performing whole class analysis.
     */
    public static class InitializeStateNetworkError
    extends InitializeStateError
    implements IConnectivityListener {
        private static long _lastConnectedEventTimeMs;
        private static int _receivedConnectedEvents;
        private ConditionVariable _conditionVariable;
        private int _connectedEventThreshold;
        private InitializeState _erroredState;
        private int _maximumConnectedEvents;
        private long _networkErrorTimeout;
        private ErrorState _state;

        public InitializeStateNetworkError(ErrorState errorState, Exception exception, InitializeState initializeState, Configuration configuration) {
            super(errorState, exception, configuration);
            this._state = errorState;
            _receivedConnectedEvents = 0;
            _lastConnectedEventTimeMs = 0L;
            this._erroredState = initializeState;
            this._networkErrorTimeout = configuration.getNetworkErrorTimeout();
            this._maximumConnectedEvents = configuration.getMaximumConnectedEvents();
            this._connectedEventThreshold = configuration.getConnectedEventThreshold();
        }

        private boolean shouldHandleConnectedEvent() {
            return System.currentTimeMillis() - _lastConnectedEventTimeMs >= (long)this._connectedEventThreshold && _receivedConnectedEvents <= this._maximumConnectedEvents;
        }

        public InitializeState execute() {
            DeviceLog.error("Unity Ads init: network error, waiting for connection events");
            this._conditionVariable = new ConditionVariable();
            ConnectivityMonitor.addListener((IConnectivityListener)this);
            if (this._conditionVariable.block(this._networkErrorTimeout)) {
                ConnectivityMonitor.removeListener((IConnectivityListener)this);
                return this._erroredState;
            }
            ConnectivityMonitor.removeListener((IConnectivityListener)this);
            return new /* Unavailable Anonymous Inner Class!! */;
        }

        @Override
        public void onConnected() {
            _receivedConnectedEvents = 1 + _receivedConnectedEvents;
            DeviceLog.debug("Unity Ads init got connected event");
            if (this.shouldHandleConnectedEvent()) {
                this._conditionVariable.open();
            }
            if (_receivedConnectedEvents > this._maximumConnectedEvents) {
                ConnectivityMonitor.removeListener((IConnectivityListener)this);
            }
            _lastConnectedEventTimeMs = System.currentTimeMillis();
        }

        @Override
        public void onDisconnected() {
            DeviceLog.debug("Unity Ads init got disconnected event");
        }
    }

    public static class InitializeStateRetry
    extends InitializeState {
        long _delay;
        InitializeState _state;

        public InitializeStateRetry(InitializeState initializeState, long l) {
            super(null);
            this._state = initializeState;
            this._delay = l;
        }

        public InitializeState execute() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unity Ads init: retrying in ");
            stringBuilder.append(this._delay);
            stringBuilder.append(" milliseconds");
            DeviceLog.debug(stringBuilder.toString());
            try {
                Thread.sleep((long)this._delay);
            }
            catch (Exception exception) {
                DeviceLog.exception("Init retry interrupted", exception);
                Thread.currentThread().interrupt();
            }
            return this._state;
        }
    }

    /*
     * Exception performing whole class analysis.
     */
    public static class InitializeStateUpdateCache
    extends InitializeState {
        private Configuration _configuration;
        private String _webViewData;

        public InitializeStateUpdateCache(Configuration configuration, String string2) {
            super(null);
            this._configuration = configuration;
            this._webViewData = string2;
        }

        public InitializeState execute() {
            if (this._configuration != null && this._webViewData != null) {
                try {
                    Utilities.writeFile(new File(SdkProperties.getLocalWebViewFile()), this._webViewData);
                    Utilities.writeFile(new File(SdkProperties.getLocalConfigurationFilepath()), this._configuration.getFilteredJsonString());
                    return null;
                }
                catch (Exception exception) {
                    return new /* Unavailable Anonymous Inner Class!! */;
                }
            }
            return null;
        }

        public Configuration getConfiguration() {
            return this._configuration;
        }
    }

}

