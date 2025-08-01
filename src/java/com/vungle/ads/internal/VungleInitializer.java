/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.Log
 *  androidx.core.content.PermissionChecker
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.Metric
 *  com.vungle.ads.NetworkPermissionsNotGranted
 *  com.vungle.ads.SdkAlreadyInitialized
 *  com.vungle.ads.SdkNotInitialized
 *  com.vungle.ads.ServerRetryError
 *  com.vungle.ads.TimeIntervalMetric
 *  com.vungle.ads.internal.VungleInitializer$configure
 *  com.vungle.ads.internal.VungleInitializer$configure$
 *  com.vungle.ads.internal.VungleInitializer$configure$$inlined
 *  com.vungle.ads.internal.VungleInitializer$configure$$inlined$inject
 *  com.vungle.ads.internal.VungleInitializer$downloadJs
 *  com.vungle.ads.internal.VungleInitializer$downloadJs$
 *  com.vungle.ads.internal.VungleInitializer$downloadJs$$inlined
 *  com.vungle.ads.internal.VungleInitializer$downloadJs$$inlined$inject
 *  com.vungle.ads.internal.VungleInitializer$init$
 *  com.vungle.ads.internal.VungleInitializer$init$$inlined
 *  com.vungle.ads.internal.VungleInitializer$init$$inlined$inject
 *  com.vungle.ads.internal.downloader.Downloader
 *  com.vungle.ads.internal.executor.VungleThreadPoolExecutor
 *  com.vungle.ads.internal.load.MraidJsLoader
 *  com.vungle.ads.internal.model.ConfigPayload
 *  com.vungle.ads.internal.model.ConfigPayload$Endpoints
 *  com.vungle.ads.internal.model.Placement
 *  com.vungle.ads.internal.network.Call
 *  com.vungle.ads.internal.network.Response
 *  com.vungle.ads.internal.network.VungleApiClient
 *  com.vungle.ads.internal.network.VungleApiClient$Companion
 *  com.vungle.ads.internal.privacy.PrivacyManager
 *  com.vungle.ads.internal.task.JobInfo
 *  com.vungle.ads.internal.util.PathProvider
 *  com.vungle.ads.internal.util.ThreadUtil
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.SecurityException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.UnknownHostException
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.vungle.ads.internal;

import android.content.Context;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.ConfigurationError;
import com.vungle.ads.ConfigurationResponseError;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.InvalidAppId;
import com.vungle.ads.Metric;
import com.vungle.ads.NetworkPermissionsNotGranted;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SdkAlreadyInitialized;
import com.vungle.ads.SdkInitializationInProgress;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.ServerRetryError;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.TimeIntervalMetric;
import com.vungle.ads.UnknownConfigurationError;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.VungleInitializer;
import com.vungle.ads.internal.VungleInitializer$$ExternalSyntheticLambda0;
import com.vungle.ads.internal.VungleInitializer$$ExternalSyntheticLambda1;
import com.vungle.ads.internal.VungleInitializer$$ExternalSyntheticLambda2;
import com.vungle.ads.internal.VungleInitializer$$ExternalSyntheticLambda3;
import com.vungle.ads.internal.VungleInitializer$configure$;
import com.vungle.ads.internal.VungleInitializer$downloadJs$;
import com.vungle.ads.internal.VungleInitializer$init$;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.load.MraidJsLoader;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.model.Placement;
import com.vungle.ads.internal.network.Call;
import com.vungle.ads.internal.network.Response;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.OMInjector;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.platform.Platform;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.task.CleanupJob;
import com.vungle.ads.internal.task.JobInfo;
import com.vungle.ads.internal.task.JobRunner;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.ThreadUtil;
import dalvik.annotation.SourceDebugExtension;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@SourceDebugExtension(value="SMAP\nVungleInitializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VungleInitializer.kt\ncom/vungle/ads/internal/VungleInitializer\n+ 2 ServiceLocator.kt\ncom/vungle/ads/ServiceLocator$Companion\n*L\n1#1,291:1\n179#2:292\n179#2:293\n179#2:294\n179#2:295\n179#2:296\n179#2:297\n179#2:298\n179#2:299\n179#2:300\n179#2:301\n*S KotlinDebug\n*F\n+ 1 VungleInitializer.kt\ncom/vungle/ads/internal/VungleInitializer\n*L\n66#1:292\n110#1:293\n111#1:294\n140#1:295\n172#1:296\n186#1:297\n195#1:298\n207#1:299\n266#1:300\n267#1:301\n*E\n")
@Metadata(d1={"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0006H\u0002J\r\u0010\u0018\u001a\u00020\u0012H\u0000\u00a2\u0006\u0002\b\u0019J3\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00120\u001cH\u0002J\u001e\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0016J\u0010\u0010$\u001a\u00020\u00062\u0006\u0010!\u001a\u00020\"H\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(H\u0002J\u0010\u0010)\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010\u00a8\u0006+\u00b2\u0006\n\u0010,\u001a\u00020-X\u008a\u0084\u0002\u00b2\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002\u00b2\u0006\n\u00100\u001a\u000201X\u008a\u0084\u0002\u00b2\u0006\n\u00100\u001a\u000201X\u008a\u0084\u0002\u00b2\u0006\n\u0010.\u001a\u00020/X\u008a\u0084\u0002\u00b2\u0006\n\u00102\u001a\u000203X\u008a\u0084\u0002\u00b2\u0006\n\u00104\u001a\u000205X\u008a\u0084\u0002\u00b2\u0006\n\u00106\u001a\u000207X\u008a\u0084\u0002\u00b2\u0006\n\u00108\u001a\u000209X\u008a\u0084\u0002\u00b2\u0006\n\u0010:\u001a\u00020;X\u008a\u0084\u0002"}, d2={"Lcom/vungle/ads/internal/VungleInitializer;", "", "()V", "initRequestToResponseMetric", "Lcom/vungle/ads/TimeIntervalMetric;", "isInitialized", "", "isInitialized$vungle_ads_release", "()Z", "setInitialized$vungle_ads_release", "(Z)V", "isInitializing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInitializing$vungle_ads_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "setInitializing$vungle_ads_release", "(Ljava/util/concurrent/atomic/AtomicBoolean;)V", "configure", "", "context", "Landroid/content/Context;", "callback", "Lcom/vungle/ads/InitializationListener;", "isReconfig", "deInit", "deInit$vungle_ads_release", "downloadJs", "downloadListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "downloaded", "init", "appId", "", "initializationCallback", "isAppIdInvalid", "onInitError", "initCallback", "exception", "Lcom/vungle/ads/VungleError;", "onInitSuccess", "Companion", "vungle-ads_release", "platform", "Lcom/vungle/ads/internal/platform/Platform;", "sdkExecutors", "Lcom/vungle/ads/internal/executor/Executors;", "vungleApiClient", "Lcom/vungle/ads/internal/network/VungleApiClient;", "filePreferences", "Lcom/vungle/ads/internal/persistence/FilePreferences;", "omInjector", "Lcom/vungle/ads/internal/omsdk/OMInjector;", "jobRunner", "Lcom/vungle/ads/internal/task/JobRunner;", "pathProvider", "Lcom/vungle/ads/internal/util/PathProvider;", "downloader", "Lcom/vungle/ads/internal/downloader/Downloader;"}, k=1, mv={1, 7, 1}, xi=48)
public final class VungleInitializer {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "VungleInitializer";
    private TimeIntervalMetric initRequestToResponseMetric = new TimeIntervalMetric(Sdk.SDKMetric.SDKMetricType.INIT_REQUEST_TO_RESPONSE_DURATION_MS);
    private boolean isInitialized;
    private AtomicBoolean isInitializing = new AtomicBoolean(false);

    public static /* synthetic */ void $r8$lambda$QMkKuNnP_6TxzvZnMlTeWbeDBSY(InitializationListener initializationListener, VungleError vungleError) {
        VungleInitializer.onInitError$lambda-11(initializationListener, vungleError);
    }

    public static /* synthetic */ void $r8$lambda$SQzNqw9BzmiXv7n7d0xn9-1hOm8(VungleInitializer vungleInitializer, InitializationListener initializationListener) {
        VungleInitializer.init$lambda-4(vungleInitializer, initializationListener);
    }

    public static /* synthetic */ void $r8$lambda$qsCj0L0vgCLDApaYAiwNsB1buMI(InitializationListener initializationListener, VungleInitializer vungleInitializer) {
        VungleInitializer.onInitSuccess$lambda-12(initializationListener, vungleInitializer);
    }

    public static /* synthetic */ void $r8$lambda$s9b01TaS6LHLtnK61pkg0lyDxks(Context context, String string2, VungleInitializer vungleInitializer, InitializationListener initializationListener, Lazy lazy) {
        VungleInitializer.init$lambda-3(context, string2, vungleInitializer, initializationListener, lazy);
    }

    public static final /* synthetic */ void access$onInitError(VungleInitializer vungleInitializer, InitializationListener initializationListener, VungleError vungleError) {
        vungleInitializer.onInitError(initializationListener, vungleError);
    }

    public static final /* synthetic */ void access$onInitSuccess(VungleInitializer vungleInitializer, InitializationListener initializationListener) {
        vungleInitializer.onInitSuccess(initializationListener);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void configure(Context context, InitializationListener initializationListener, boolean bl) {
        Lazy lazy = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<VungleApiClient>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final VungleApiClient invoke() {
                return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(VungleApiClient.class);
            }
        }));
        int n = 1;
        try {
            int n2;
            this.initRequestToResponseMetric.markStart();
            Call call = VungleInitializer.configure$lambda-5((Lazy<VungleApiClient>)lazy).config();
            Response response = call != null ? call.execute() : null;
            if (response == null) {
                this.onInitError(initializationListener, new SdkNotInitialized().logError$vungle_ads_release());
                return;
            }
            if (!response.isSuccessful()) {
                if (VungleInitializer.configure$lambda-5((Lazy<VungleApiClient>)lazy).getRetryAfterHeaderValue(response) > 0L) {
                    this.onInitError(initializationListener, (VungleError)new ServerRetryError());
                    this.isInitializing.set(false);
                    return;
                }
                this.onInitError(initializationListener, new ConfigurationError().logError$vungle_ads_release());
                this.isInitializing.set(false);
                return;
            }
            this.initRequestToResponseMetric.markEnd();
            ConfigPayload configPayload = (ConfigPayload)response.body();
            ConfigPayload.Endpoints endpoints = configPayload != null ? configPayload.getEndpoints() : null;
            if (endpoints == null) {
                this.onInitError(initializationListener, new ConfigurationResponseError().logError$vungle_ads_release());
                this.isInitializing.set(false);
                return;
            }
            ConfigManager.INSTANCE.initWithConfig(configPayload);
            Lazy lazy2 = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<Executors>(context){
                final /* synthetic */ Context $context;
                {
                    this.$context = context;
                    super(0);
                }

                public final Executors invoke() {
                    return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(Executors.class);
                }
            }));
            AnalyticsClient.INSTANCE.init$vungle_ads_release(VungleInitializer.configure$lambda-5((Lazy<VungleApiClient>)lazy), VungleInitializer.configure$lambda-6((Lazy<? extends Executors>)lazy2).getLoggerExecutor(), ConfigManager.INSTANCE.getLogLevel(), ConfigManager.INSTANCE.getMetricsEnabled());
            if (!ConfigManager.INSTANCE.validateEndpoints$vungle_ads_release()) {
                this.onInitError(initializationListener, new ConfigurationError());
                this.isInitializing.set(false);
                return;
            }
            Lazy lazy3 = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<FilePreferences>(context){
                final /* synthetic */ Context $context;
                {
                    this.$context = context;
                    super(0);
                }

                public final FilePreferences invoke() {
                    return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(FilePreferences.class);
                }
            }));
            String string2 = configPayload.getConfigExtension();
            CharSequence charSequence = string2;
            boolean bl2 = charSequence == null || (n2 = charSequence.length()) == 0;
            if (bl2) {
                VungleInitializer.configure$lambda-7((Lazy<FilePreferences>)lazy3).remove("config_extension").apply();
            } else {
                VungleInitializer.configure$lambda-7((Lazy<FilePreferences>)lazy3).put("config_extension", string2).apply();
            }
            if (ConfigManager.INSTANCE.omEnabled()) {
                VungleInitializer.configure$lambda-9((Lazy<OMInjector>)LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<OMInjector>(context){
                    final /* synthetic */ Context $context;
                    {
                        this.$context = context;
                        super(0);
                    }

                    public final OMInjector invoke() {
                        return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(OMInjector.class);
                    }
                }))).init();
            }
            if (ConfigManager.INSTANCE.placements() == null) {
                this.onInitError(initializationListener, new ConfigurationError());
                this.isInitializing.set(false);
                return;
            }
            PrivacyManager.INSTANCE.updateDisableAdId(ConfigManager.INSTANCE.shouldDisableAdId());
            VungleInitializer.configure$lambda-10((Lazy<? extends JobRunner>)LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<JobRunner>(context){
                final /* synthetic */ Context $context;
                {
                    this.$context = context;
                    super(0);
                }

                public final JobRunner invoke() {
                    return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(JobRunner.class);
                }
            }))).execute(CleanupJob.Companion.makeJobInfo$default(CleanupJob.Companion, null, n, null));
            this.downloadJs(context, (Function1<? super Boolean, Unit>)((Function1)new Function1<Boolean, Unit>(this, initializationListener){
                final /* synthetic */ InitializationListener $callback;
                final /* synthetic */ VungleInitializer this$0;
                {
                    this.this$0 = vungleInitializer;
                    this.$callback = initializationListener;
                    super(1);
                }

                public final void invoke(boolean bl) {
                    if (bl) {
                        this.this$0.setInitialized$vungle_ads_release(true);
                        VungleInitializer.access$onInitSuccess(this.this$0, this.$callback);
                        Log.d((String)"VungleInitializer", (String)"onSuccess");
                        this.this$0.isInitializing$vungle_ads_release().set(false);
                        return;
                    }
                    this.this$0.setInitialized$vungle_ads_release(false);
                    this.this$0.isInitializing$vungle_ads_release().set(false);
                    VungleInitializer.access$onInitError(this.this$0, this.$callback, new ConfigurationError());
                }
            }));
            return;
        }
        catch (Throwable throwable) {
            this.isInitialized = false;
            this.isInitializing.set(false);
            Log.e((String)TAG, (String)Log.getStackTraceString((Throwable)throwable));
            if (!(throwable instanceof UnknownHostException)) {
                n = throwable instanceof SecurityException;
            }
            if (n != 0) {
                this.onInitError(initializationListener, new NetworkUnreachable().logError$vungle_ads_release());
                return;
            }
            if (throwable instanceof VungleError) {
                this.onInitError(initializationListener, (VungleError)throwable);
                return;
            }
            this.onInitError(initializationListener, new UnknownConfigurationError().logError$vungle_ads_release());
            return;
        }
    }

    private static final JobRunner configure$lambda-10(Lazy<? extends JobRunner> lazy) {
        return (JobRunner)lazy.getValue();
    }

    private static final VungleApiClient configure$lambda-5(Lazy<VungleApiClient> lazy) {
        return (VungleApiClient)lazy.getValue();
    }

    private static final Executors configure$lambda-6(Lazy<? extends Executors> lazy) {
        return (Executors)lazy.getValue();
    }

    private static final FilePreferences configure$lambda-7(Lazy<FilePreferences> lazy) {
        return (FilePreferences)lazy.getValue();
    }

    private static final OMInjector configure$lambda-9(Lazy<OMInjector> lazy) {
        return (OMInjector)lazy.getValue();
    }

    private final void downloadJs(Context context, Function1<? super Boolean, Unit> function1) {
        Lazy lazy = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<PathProvider>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final PathProvider invoke() {
                return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(PathProvider.class);
            }
        }));
        Lazy lazy2 = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<Downloader>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final Downloader invoke() {
                return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(Downloader.class);
            }
        }));
        MraidJsLoader.INSTANCE.downloadJs(VungleInitializer.downloadJs$lambda-13((Lazy<PathProvider>)lazy), VungleInitializer.downloadJs$lambda-14((Lazy<? extends Downloader>)lazy2), (Function1)new Function1<Integer, Unit>(function1){
            final /* synthetic */ Function1<Boolean, Unit> $downloadListener;
            {
                this.$downloadListener = function1;
                super(1);
            }

            public final void invoke(int n) {
                if (n == 11) {
                    this.$downloadListener.invoke((Object)false);
                    return;
                }
                this.$downloadListener.invoke((Object)true);
            }
        });
    }

    private static final PathProvider downloadJs$lambda-13(Lazy<PathProvider> lazy) {
        return (PathProvider)lazy.getValue();
    }

    private static final Downloader downloadJs$lambda-14(Lazy<? extends Downloader> lazy) {
        return (Downloader)lazy.getValue();
    }

    private static final Platform init$lambda-0(Lazy<? extends Platform> lazy) {
        return (Platform)lazy.getValue();
    }

    private static final Executors init$lambda-1(Lazy<? extends Executors> lazy) {
        return (Executors)lazy.getValue();
    }

    private static final VungleApiClient init$lambda-2(Lazy<VungleApiClient> lazy) {
        return (VungleApiClient)lazy.getValue();
    }

    private static final void init$lambda-3(Context context, String string2, VungleInitializer vungleInitializer, InitializationListener initializationListener, Lazy lazy) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"$context");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"$appId");
        Intrinsics.checkNotNullParameter((Object)vungleInitializer, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)initializationListener, (String)"$initializationCallback");
        Intrinsics.checkNotNullParameter((Object)lazy, (String)"$vungleApiClient$delegate");
        PrivacyManager.INSTANCE.init(context);
        VungleInitializer.init$lambda-2((Lazy<VungleApiClient>)lazy).initialize(string2);
        vungleInitializer.configure(context, initializationListener, false);
    }

    private static final void init$lambda-4(VungleInitializer vungleInitializer, InitializationListener initializationListener) {
        Intrinsics.checkNotNullParameter((Object)vungleInitializer, (String)"this$0");
        Intrinsics.checkNotNullParameter((Object)initializationListener, (String)"$initializationCallback");
        vungleInitializer.onInitError(initializationListener, new OutOfMemory().logError$vungle_ads_release());
    }

    private final boolean isAppIdInvalid(String string2) {
        return StringsKt.isBlank((CharSequence)string2);
    }

    private final void onInitError(InitializationListener initializationListener, VungleError vungleError) {
        ThreadUtil.INSTANCE.runOnUiThread((Runnable)new VungleInitializer$$ExternalSyntheticLambda1(initializationListener, vungleError));
        String string2 = vungleError.getLocalizedMessage();
        if (string2 == null) {
            int n = vungleError.getCode();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Exception code is ");
            stringBuilder.append(n);
            string2 = stringBuilder.toString();
        }
        Log.e((String)TAG, (String)string2);
    }

    private static final void onInitError$lambda-11(InitializationListener initializationListener, VungleError vungleError) {
        Intrinsics.checkNotNullParameter((Object)initializationListener, (String)"$initCallback");
        Intrinsics.checkNotNullParameter((Object)((Object)vungleError), (String)"$exception");
        initializationListener.onError(vungleError);
    }

    private final void onInitSuccess(InitializationListener initializationListener) {
        ThreadUtil.INSTANCE.runOnUiThread((Runnable)new VungleInitializer$$ExternalSyntheticLambda2(initializationListener, this));
    }

    private static final void onInitSuccess$lambda-12(InitializationListener initializationListener, VungleInitializer vungleInitializer) {
        Intrinsics.checkNotNullParameter((Object)initializationListener, (String)"$initCallback");
        Intrinsics.checkNotNullParameter((Object)vungleInitializer, (String)"this$0");
        initializationListener.onSuccess();
        AnalyticsClient.logMetric$vungle_ads_release$default((AnalyticsClient)AnalyticsClient.INSTANCE, (Metric)((Metric)vungleInitializer.initRequestToResponseMetric), null, null, null, (String)VungleApiClient.Companion.getBASE_URL$vungle_ads_release(), (int)14, null);
    }

    public final void deInit$vungle_ads_release() {
        ServiceLocator.Companion.deInit();
        VungleApiClient.Companion.reset$vungle_ads_release();
        this.isInitialized = false;
        this.isInitializing.set(false);
    }

    public final void init(String string2, Context context, InitializationListener initializationListener) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"appId");
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)initializationListener, (String)"initializationCallback");
        if (this.isAppIdInvalid(string2)) {
            this.onInitError(initializationListener, new InvalidAppId().logError$vungle_ads_release());
            return;
        }
        if (!VungleInitializer.init$lambda-0((Lazy<? extends Platform>)LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<Platform>(context){
            final /* synthetic */ Context $context;
            {
                this.$context = context;
                super(0);
            }

            public final Platform invoke() {
                return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(Platform.class);
            }
        }))).isAtLeastMinimumSDK()) {
            Log.e((String)TAG, (String)"SDK is supported only for API versions 21 and above");
            this.onInitError(initializationListener, new SdkVersionTooLow().logError$vungle_ads_release());
            return;
        }
        if (this.isInitialized()) {
            Log.d((String)TAG, (String)"init already complete");
            new SdkAlreadyInitialized().logError$vungle_ads_release();
            this.onInitSuccess(initializationListener);
            return;
        }
        if (this.isInitializing.getAndSet(true)) {
            Log.d((String)TAG, (String)"init ongoing");
            this.onInitError(initializationListener, new SdkInitializationInProgress().logError$vungle_ads_release());
            return;
        }
        if (PermissionChecker.checkCallingOrSelfPermission((Context)context, (String)"android.permission.ACCESS_NETWORK_STATE") == 0 && PermissionChecker.checkCallingOrSelfPermission((Context)context, (String)"android.permission.INTERNET") == 0) {
            Lazy lazy = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<Executors>(context){
                final /* synthetic */ Context $context;
                {
                    this.$context = context;
                    super(0);
                }

                public final Executors invoke() {
                    return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(Executors.class);
                }
            }));
            Lazy lazy2 = LazyKt.lazy((LazyThreadSafetyMode)LazyThreadSafetyMode.SYNCHRONIZED, (Function0)((Function0)new Function0<VungleApiClient>(context){
                final /* synthetic */ Context $context;
                {
                    this.$context = context;
                    super(0);
                }

                public final VungleApiClient invoke() {
                    return ServiceLocator.Companion.getInstance(this.$context).getOrBuild$vungle_ads_release(VungleApiClient.class);
                }
            }));
            VungleThreadPoolExecutor vungleThreadPoolExecutor = VungleInitializer.init$lambda-1((Lazy<? extends Executors>)lazy).getBackgroundExecutor();
            VungleInitializer$$ExternalSyntheticLambda0 vungleInitializer$$ExternalSyntheticLambda0 = new VungleInitializer$$ExternalSyntheticLambda0(context, string2, this, initializationListener, lazy2);
            vungleThreadPoolExecutor.execute((Runnable)vungleInitializer$$ExternalSyntheticLambda0, (Runnable)new VungleInitializer$$ExternalSyntheticLambda3(this, initializationListener));
            return;
        }
        Log.e((String)TAG, (String)"Network permissions not granted");
        this.onInitError(initializationListener, (VungleError)new NetworkPermissionsNotGranted());
        this.isInitializing.set(false);
    }

    public final boolean isInitialized() {
        return this.isInitialized;
    }

    public final boolean isInitialized$vungle_ads_release() {
        return this.isInitialized;
    }

    public final AtomicBoolean isInitializing$vungle_ads_release() {
        return this.isInitializing;
    }

    public final void setInitialized$vungle_ads_release(boolean bl) {
        this.isInitialized = bl;
    }

    public final void setInitializing$vungle_ads_release(AtomicBoolean atomicBoolean) {
        Intrinsics.checkNotNullParameter((Object)atomicBoolean, (String)"<set-?>");
        this.isInitializing = atomicBoolean;
    }

    @Metadata(d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/vungle/ads/internal/VungleInitializer$Companion;", "", "()V", "TAG", "", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

