/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Application
 *  android.content.Context
 *  android.location.Location
 *  com.splunk.mint.ActionError
 *  com.splunk.mint.ActionEvent
 *  com.splunk.mint.ActionTransactionStart
 *  com.splunk.mint.ActionTransactionStop
 *  com.splunk.mint.ActionView
 *  com.splunk.mint.Mint$3
 *  java.io.PrintWriter
 *  java.io.StringWriter
 *  java.io.Writer
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 *  java.util.HashMap
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.app.Application;
import android.content.Context;
import android.location.Location;
import com.github.anrwatchdog.ANRWatchDog;
import com.splunk.mint.ActionError;
import com.splunk.mint.ActionEvent;
import com.splunk.mint.ActionTransactionStart;
import com.splunk.mint.ActionTransactionStop;
import com.splunk.mint.ActionView;
import com.splunk.mint.ActivityLifecycleCallbacksManager;
import com.splunk.mint.AutoFlushManager;
import com.splunk.mint.BaseDTO;
import com.splunk.mint.BreadcrumbsLimited;
import com.splunk.mint.CrashInfo;
import com.splunk.mint.DataSaver;
import com.splunk.mint.ExceptionHandler;
import com.splunk.mint.ExcludedUrls;
import com.splunk.mint.ExtraData;
import com.splunk.mint.ForegroundHandler;
import com.splunk.mint.InstrumentationEnvironment;
import com.splunk.mint.InstrumentationEnvironmentUtils;
import com.splunk.mint.LastPing;
import com.splunk.mint.Logger;
import com.splunk.mint.MemoryTrimHandler;
import com.splunk.mint.Mint;
import com.splunk.mint.MintCallback;
import com.splunk.mint.MintLogLevel;
import com.splunk.mint.Properties;
import com.splunk.mint.SequentialExecutor;
import com.splunk.mint.TimerManager;
import com.splunk.mint.network.MonitorRegistry;
import com.splunk.mint.network.NetLogManager;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.json.JSONObject;

public final class Mint {
    static boolean DEBUG = false;
    public static final String XSplunkMintSessionIdHeader = "X-Splunk-Mint-Session-id";
    public static final String XSplunkMintUuidHeader = "X-Splunk-Mint-uuid";
    public static final String appEnvironmentDevelopment = "Development";
    public static final String appEnvironmentRelease = "Release";
    public static final String appEnvironmentStaging = "Staging";
    public static final String appEnvironmentTesting = "Testing";
    public static final String appEnvironmentUserAcceptanceTesting = "UserAcceptanceTesting";
    private static Application application;
    private static boolean autoFlushEnable;
    private static boolean crashMonitoringEnabled;
    private static final SequentialExecutor executor;
    private static boolean isSessionActive;
    private static boolean memoryPressureMonitoringEnabled;
    static MintCallback mintCallback;
    static boolean netInitializedSuccessfully;
    private static boolean networkMonitoringEnabled;
    private static MonitorRegistry registry;
    static boolean triedToInitNet;

    static {
        registry = new MonitorRegistry();
        isSessionActive = false;
        networkMonitoringEnabled = true;
        crashMonitoringEnabled = true;
        mintCallback = null;
        autoFlushEnable = true;
        memoryPressureMonitoringEnabled = true;
        executor = new SequentialExecutor();
    }

    public static void addExtraData(String string2, String string3) {
        if (Properties.extraData == null) {
            Properties.extraData = new ExtraData();
        }
        if (string2 != null) {
            if (string3 == null) {
                string3 = "null";
            }
            Properties.extraData.addExtraData(string2, string3);
        }
    }

    public static void addURLToBlackList(String string2) {
        if (string2 != null) {
            Properties.excludedUrls.addValue(string2);
        }
    }

    public static void clearExtraData() {
        if (Properties.extraData == null) {
            Properties.extraData = new ExtraData();
        }
        Properties.extraData.clearData();
    }

    public static void clearTotalCrashesNum() {
        if (Properties.isPluginInitialized()) {
            new CrashInfo().clearCrashCounter();
        }
    }

    public static void closeSession(Application application) {
        Class<Mint> class_ = Mint.class;
        synchronized (Mint.class) {
            if (Properties.isPluginInitialized() && isSessionActive) {
                isSessionActive = false;
                ActionEvent.createGnip((Context)application).save();
                LastPing.clearLastPingSentTime((Context)application);
            }
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    public static void disableAutoFlash() {
        autoFlushEnable = false;
    }

    public static void disableCrashMonitoring() {
        crashMonitoringEnabled = false;
    }

    static void disableInstrumentationNetworkMonitoring() {
        InstrumentationEnvironment instrumentationEnvironment = InstrumentationEnvironmentUtils.getInstance();
        if (instrumentationEnvironment == null) {
            return;
        }
        instrumentationEnvironment.disableNetworkMonitoring();
    }

    public static void disableMemoryPressureMonitoring() {
        memoryPressureMonitoringEnabled = false;
    }

    public static void disableNetworkMonitoring() {
        networkMonitoringEnabled = false;
        Mint.disableInstrumentationNetworkMonitoring();
    }

    private static void doUrlChecksForCDS(String string2) {
        if (string2 != null && string2.length() >= 8 && string2.length() <= 14) {
            Properties.API_KEY = string2;
            return;
        }
        throw new IllegalArgumentException("Your Mint API Key is invalid!");
    }

    private static void doUrlChecksForHEC(String string2, String string3) {
        if (string2 != null) {
            if (string3 != null) {
                if (string2.length() >= 10) {
                    if (string3.length() >= 10) {
                        if (string2.toLowerCase().startsWith("http")) {
                            return;
                        }
                        throw new IllegalArgumentException("Your Mint HEC URL is invalid!");
                    }
                    throw new IllegalArgumentException("Your Mint HEC Token is invalid!");
                }
                throw new IllegalArgumentException("Your Mint HEC URL is invalid!");
            }
            throw new IllegalArgumentException("Your Mint HEC Token is null!");
        }
        throw new IllegalArgumentException("Your Mint HEC URL is null!");
    }

    public static void enableDebugLog() {
        DEBUG = true;
    }

    public static void enableLogging(boolean bl) {
        Properties.SEND_LOG = bl;
    }

    public static void flush() {
        if (Properties.isPluginInitialized()) {
            DataSaver.flush();
        }
    }

    static Application getApplication() {
        return application;
    }

    public static JSONObject getDevSettings() {
        return Properties.RemoteSettingsProps.devSettings;
    }

    public static HashMap<String, Object> getExtraData() {
        if (Properties.extraData == null) {
            Properties.extraData = new ExtraData();
            return new HashMap(0);
        }
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : Properties.extraData.getExtraData().entrySet()) {
            hashMap.put(entry.getKey(), entry.getValue());
        }
        return hashMap;
    }

    public static String getLastCrashID() {
        return new CrashInfo().getLastCrashID();
    }

    public static final String getMintUUID() {
        if (Properties.UID == null && Properties.UID.length() <= 0) {
            return "NA";
        }
        return Properties.UID;
    }

    private static MonitorRegistry getRegistry() {
        if (registry == null) {
            registry = new MonitorRegistry();
        }
        return registry;
    }

    public static final String getSessionId() {
        String string2 = BaseDTO.getGlobalSessionID();
        if (string2 != null && string2.length() > 0) {
            return string2;
        }
        return "NA";
    }

    public static int getTotalCrashesNum() {
        return new CrashInfo().getTotalCrashesNum();
    }

    public static void initAndStartSession(Application application, String string2) {
        Properties.hecEnabled = false;
        Mint.initAndStartSession(application, string2, null, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void initAndStartSession(final Application application, final String string2, final String string3, final String string4) {
        Class<Mint> class_ = Mint.class;
        synchronized (Mint.class) {
            if (application == null) {
                Logger.logWarning("Application is null!");
                // ** MonitorExit[var8_4] (shouldn't be in output)
                return;
            }
            Mint.application = application;
            if (Properties.hecEnabled) {
                Mint.doUrlChecksForHEC(string3, string4);
                Properties.hecToken = string4;
            } else {
                Mint.doUrlChecksForCDS(string2);
            }
            Properties.TIMESTAMP = System.currentTimeMillis();
            Mint.logFeatureStates();
            ForegroundHandler.initialize(application);
            Mint.installExceptionHandler();
            Mint.installMemoryPressureHandler(application);
            Mint.installActivityLifecycleHandler(application);
            if (!netInitializedSuccessfully) {
                Mint.initializeNetworkMonitoring();
            }
            final ActionEvent actionEvent = ActionEvent.createPing();
            ExecutorService executorService = executor.getExecutor();
            Runnable runnable = new Runnable(){

                public void run() {
                    Properties.initialize((Context)application, string3, string4, string2);
                    if (autoFlushEnable) {
                        AutoFlushManager.initialize();
                    }
                    Mint.startSession(actionEvent, application);
                    Mint.flush();
                }
            };
            executorService.execute(runnable);
            // ** MonitorExit[var8_4] (shouldn't be in output)
            return;
        }
    }

    public static void initAndStartSessionHEC(Application application, String string2, String string3) {
        Properties.hecEnabled = true;
        Mint.initAndStartSession(application, "NA", string2, string3);
    }

    /*
     * Exception decompiling
     */
    private static void initializeNetworkMonitoring() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl42 : GETSTATIC : trying to set 1 previously set to 0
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

    private static void installActivityLifecycleHandler(Application application) {
        ActivityLifecycleCallbacksManager.initialize(application);
    }

    private static void installExceptionHandler() {
        if (!crashMonitoringEnabled) {
            return;
        }
        Logger.logInfo("Registering the exception handler");
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        if (!(uncaughtExceptionHandler instanceof ExceptionHandler)) {
            Thread.setDefaultUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)new ExceptionHandler(uncaughtExceptionHandler));
        }
    }

    private static void installMemoryPressureHandler(Application application) {
        if (memoryPressureMonitoringEnabled) {
            MemoryTrimHandler.initialize(application);
        }
    }

    public static void leaveBreadcrumb(String string2) {
        if (Properties.isPluginInitialized() && string2 != null) {
            Properties.breadcrumbs.addToList(string2);
        }
    }

    public static void logEvent(String string2) {
        if (Properties.isPluginInitialized() && string2 != null) {
            ActionEvent.createEvent((String)string2).save();
        }
    }

    public static void logEvent(String string2, MintLogLevel mintLogLevel) {
        if (Properties.isPluginInitialized() && string2 != null) {
            ActionEvent.createEvent((String)string2, (MintLogLevel)mintLogLevel, null).save();
        }
    }

    public static void logEvent(String string2, MintLogLevel mintLogLevel, String string3, String string4) {
        if (Properties.isPluginInitialized()) {
            HashMap hashMap = new HashMap(1);
            hashMap.put((Object)string3, (Object)string4);
            Mint.logEvent(string2, mintLogLevel, (HashMap<String, Object>)hashMap);
        }
    }

    public static void logEvent(String string2, MintLogLevel mintLogLevel, HashMap<String, Object> hashMap) {
        if (Properties.isPluginInitialized() && string2 != null) {
            ActionEvent.createEvent((String)string2, (MintLogLevel)mintLogLevel, hashMap).save();
        }
    }

    public static void logException(Exception exception) {
        Mint.logException((HashMap<String, Object>)new HashMap(0), exception);
    }

    public static void logException(String string2, String string3, Exception exception) {
        HashMap hashMap = new HashMap(1);
        if (string2 != null && string3 != null) {
            hashMap.put((Object)string2, (Object)string3);
        }
        Mint.logException((HashMap<String, Object>)hashMap, exception);
    }

    public static void logException(HashMap<String, Object> hashMap, Exception exception) {
        if (Properties.isPluginInitialized()) {
            StringWriter stringWriter = new StringWriter();
            exception.printStackTrace(new PrintWriter((Writer)stringWriter));
            new ActionError(0, stringWriter.toString(), 0, hashMap).save();
        }
    }

    private static void logFeatureState(String string2, boolean bl) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" enabled = ");
        stringBuilder.append(bl);
        Logger.logInfo(stringBuilder.toString());
    }

    private static void logFeatureStates() {
        Mint.logFeatureState("Crash Monitoring", crashMonitoringEnabled);
        Mint.logFeatureState("Network Monitoring", networkMonitoringEnabled);
    }

    public static void logNetworkEvent(String string2, String string3, long l, long l2, int n, long l3, long l4, String string4, HashMap<String, Object> hashMap) {
        if (Properties.isPluginInitialized()) {
            NetLogManager.getInstance().logNetworkRequest(string2, string3, l, l2, n, l3, l4, string4, hashMap);
        }
    }

    public static void logView(String string2) {
        if (Properties.isPluginInitialized() && string2 != null) {
            ActionView.logView((String)string2, null);
        }
    }

    public static void logView(String string2, String string3, String string4) {
        if (Properties.isPluginInitialized() && string2 != null) {
            HashMap hashMap = new HashMap(1);
            hashMap.put((Object)string3, (Object)string4);
            ActionView.logView((String)string2, (HashMap)hashMap);
        }
    }

    public static void logView(String string2, HashMap<String, Object> hashMap) {
        if (Properties.isPluginInitialized() && string2 != null) {
            ActionView.logView((String)string2, hashMap);
        }
    }

    static boolean networkMonitoredByBuildtimeInstrumentation() {
        InstrumentationEnvironment instrumentationEnvironment = InstrumentationEnvironmentUtils.getInstance();
        if (instrumentationEnvironment == null) {
            return false;
        }
        boolean bl = instrumentationEnvironment.isAppliedAtBuildtime();
        if (bl) {
            Logger.logInfo("Network monitoring is applied at build time");
        }
        return bl;
    }

    public static void removeExtraData(String string2) {
        if (Properties.extraData == null) {
            Properties.extraData = new ExtraData();
        }
        if (string2 != null) {
            Properties.extraData.removeKey(string2);
        }
    }

    public static void setApplicationEnvironment(String string2) {
        if (string2 != null && string2.length() > 0) {
            Properties.applicationEnvironment = string2;
        }
    }

    public static void setAutoFlushMinimumInterval(int n) {
        Properties.autoFlushInterval = n;
    }

    public static void setFlushOnlyOverWiFi(boolean bl) {
        Properties.flushOnlyOverWiFi = bl;
    }

    public static void setLocation(Location location) {
        Properties.location = location;
    }

    public static void setLogging(int n) {
        if (n > 0) {
            Properties.SEND_LOG = true;
            Properties.LOG_LINES = n;
        }
    }

    public static void setLogging(int n, String string2) {
        if (string2 != null && n > 0) {
            Properties.SEND_LOG = true;
            Properties.LOG_LINES = n;
            Properties.LOG_FILTER = string2;
        }
    }

    public static void setLogging(String string2) {
        if (string2 != null) {
            Properties.SEND_LOG = true;
            Properties.LOG_FILTER = string2;
        }
    }

    public static final void setMintCallback(MintCallback mintCallback) {
        Mint.mintCallback = mintCallback;
    }

    public static void setSessionInterval(int n) {
        if (n >= 30 && n <= 86400) {
            Properties.RemoteSettingsProps.sessionTime = n;
            return;
        }
        Properties.RemoteSettingsProps.sessionTime = 60;
        Logger.logError("time for session interval should be more than 30 seconds and less than a day, setting default to 60 seconds");
    }

    public static void setUserIdentifier(String string2) {
        Properties.userIdentifier = string2;
    }

    public static void setUserOptOut(boolean bl) {
        Properties.USER_OPTEDOUT = bl;
    }

    public static final void startANRMonitoring(int n, boolean bl) {
        if (n > 5000) {
            Logger.logWarning("Timeout should be less or equal to 5000");
        }
        Mint.logFeatureState("ANR Monitoring", true);
        new ANRWatchDog(n).setANRListener((ANRWatchDog.ANRListener)new 3()).setIgnoreDebugger(bl).start();
    }

    public static void startSession(Application application) {
        Class<Mint> class_ = Mint.class;
        synchronized (Mint.class) {
            if (Properties.isPluginInitialized()) {
                Mint.startSession(ActionEvent.createPing(), application);
            }
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void startSession(final ActionEvent actionEvent, final Application application) {
        Class<Mint> class_ = Mint.class;
        synchronized (Mint.class) {
            if (application == null) {
                Logger.logWarning("Application is null!");
                // ** MonitorExit[var4_2] (shouldn't be in output)
                return;
            }
            if (!isSessionActive) {
                isSessionActive = true;
                Properties.initialize((Context)application, null, null, null);
            }
            executor.getExecutor().submit(new Runnable(){

                public void run() {
                    if (LastPing.shouldSendPing((Context)application)) {
                        actionEvent.resetSessionID();
                        actionEvent.send((Context)application, true);
                    }
                }
            });
            // ** MonitorExit[var4_2] (shouldn't be in output)
            return;
        }
    }

    public static String timerStart(String string2) {
        if (Properties.isPluginInitialized()) {
            return TimerManager.getInstance().timerStart(string2);
        }
        return null;
    }

    public static void timerStop(String string2) {
        if (Properties.isPluginInitialized() && string2 != null && string2.length() > 0) {
            TimerManager.getInstance().timerStop(string2);
        }
    }

    public static void transactionCancel(String string2, String string3) {
        if (Properties.isPluginInitialized() && string2 != null && string2.length() > 0) {
            ActionTransactionStop actionTransactionStop = ActionTransactionStop.createTransactionCancel((String)string2, (String)string3, null);
            if (actionTransactionStop == null) {
                return;
            }
            actionTransactionStop.save();
        }
    }

    public static void transactionCancel(String string2, String string3, String string4, String string5) {
        if (Properties.isPluginInitialized() && string2 != null && string2.length() > 0) {
            HashMap hashMap = new HashMap(1);
            hashMap.put((Object)string4, (Object)string5);
            Mint.transactionCancel(string2, string3, (HashMap<String, Object>)hashMap);
        }
    }

    public static void transactionCancel(String string2, String string3, HashMap<String, Object> hashMap) {
        if (Properties.isPluginInitialized() && string2 != null && string2.length() > 0) {
            ActionTransactionStop actionTransactionStop = ActionTransactionStop.createTransactionCancel((String)string2, (String)string3, hashMap);
            if (actionTransactionStop == null) {
                return;
            }
            actionTransactionStop.save();
        }
    }

    public static String transactionStart(String string2) {
        boolean bl = Properties.isPluginInitialized();
        String string3 = null;
        if (bl) {
            string3 = null;
            if (string2 != null) {
                int n = string2.length();
                string3 = null;
                if (n > 0) {
                    ActionTransactionStart actionTransactionStart = ActionTransactionStart.createTransactionStart((String)string2, null);
                    actionTransactionStart.save();
                    string3 = actionTransactionStart.transaction_id;
                }
            }
        }
        return string3;
    }

    public static String transactionStart(String string2, String string3, String string4) {
        if (Properties.isPluginInitialized()) {
            HashMap hashMap = new HashMap(1);
            hashMap.put((Object)string3, (Object)string4);
            return Mint.transactionStart(string2, (HashMap<String, Object>)hashMap);
        }
        return null;
    }

    public static String transactionStart(String string2, HashMap<String, Object> hashMap) {
        if (Properties.isPluginInitialized() && string2 != null && string2.length() > 0) {
            ActionTransactionStart actionTransactionStart = ActionTransactionStart.createTransactionStart((String)string2, hashMap);
            actionTransactionStart.save();
            return actionTransactionStart.transaction_id;
        }
        return null;
    }

    public static void transactionStop(String string2) {
        if (Properties.isPluginInitialized() && string2 != null && string2.length() > 0) {
            ActionTransactionStop actionTransactionStop = ActionTransactionStop.createTransactionStop((String)string2, null);
            if (actionTransactionStop == null) {
                return;
            }
            actionTransactionStop.save();
        }
    }

    public static void transactionStop(String string2, String string3, String string4) {
        if (Properties.isPluginInitialized() && string2 != null && string2.length() > 0) {
            HashMap hashMap = new HashMap(1);
            hashMap.put((Object)string3, (Object)string4);
            Mint.transactionStop(string2, (HashMap<String, Object>)hashMap);
        }
    }

    public static void transactionStop(String string2, HashMap<String, Object> hashMap) {
        if (Properties.isPluginInitialized() && string2 != null && string2.length() > 0) {
            ActionTransactionStop actionTransactionStop = ActionTransactionStop.createTransactionStop((String)string2, hashMap);
            if (actionTransactionStop == null) {
                return;
            }
            actionTransactionStop.save();
        }
    }

    public static void xamarinException(Exception exception, boolean bl, HashMap<String, Object> hashMap) {
        StringWriter stringWriter = new StringWriter();
        exception.printStackTrace(new PrintWriter((Writer)stringWriter));
        boolean bl2 = bl ^ true;
        new ActionError(0, stringWriter.toString().replaceFirst("\n", "\n\t"), (byte)(bl2 ? 1 : 0), hashMap).save();
    }

}

