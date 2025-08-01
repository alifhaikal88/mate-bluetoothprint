/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.vungle.ads.ServiceLocator$Companion$inject
 *  com.vungle.ads.ServiceLocator$buildCreators
 *  com.vungle.ads.internal.bidding.BidTokenEncoder
 *  com.vungle.ads.internal.downloader.Downloader
 *  com.vungle.ads.internal.executor.Executors
 *  com.vungle.ads.internal.locale.LocaleInfo
 *  com.vungle.ads.internal.network.VungleApiClient
 *  com.vungle.ads.internal.task.JobCreator
 *  com.vungle.ads.internal.task.JobRunner
 *  com.vungle.ads.internal.util.ConcurrencyTimeoutProvider
 *  com.vungle.ads.internal.util.PathProvider
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Set
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.LazyThreadSafetyMode
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import android.content.Context;
import com.vungle.ads.ServiceLocator;
import com.vungle.ads.internal.bidding.BidTokenEncoder;
import com.vungle.ads.internal.downloader.Downloader;
import com.vungle.ads.internal.executor.Executors;
import com.vungle.ads.internal.locale.LocaleInfo;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.OMInjector;
import com.vungle.ads.internal.omsdk.OMTracker;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.platform.Platform;
import com.vungle.ads.internal.task.JobCreator;
import com.vungle.ads.internal.task.JobRunner;
import com.vungle.ads.internal.util.ConcurrencyTimeoutProvider;
import com.vungle.ads.internal.util.PathProvider;
import dalvik.annotation.SourceDebugExtension;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J)\u0010\u000b\u001a\u00020\f\"\u0004\b\u0000\u0010\r2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u00072\u0006\u0010\u000f\u001a\u0002H\rH\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0012\u001a\u00020\fH\u0002J#\u0010\u0013\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0007H\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u0002H\r\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0007\u00a2\u0006\u0002\u0010\u0015J\u0018\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00072\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\u0007H\u0002J\u001a\u0010\u0018\u001a\u00020\u0019\"\u0004\b\u0000\u0010\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\r0\u0007R \u0010\u0005\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\b\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0007\u0012\f\u0012\n\u0012\u0002\b\u00030\tR\u00020\u00000\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2={"Lcom/vungle/ads/ServiceLocator;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "cache", "", "Ljava/lang/Class;", "creators", "Lcom/vungle/ads/ServiceLocator$Creator;", "ctx", "bindService", "", "T", "serviceClass", "service", "bindService$vungle_ads_release", "(Ljava/lang/Class;Ljava/lang/Object;)V", "buildCreators", "getOrBuild", "getOrBuild$vungle_ads_release", "(Ljava/lang/Class;)Ljava/lang/Object;", "getService", "getServiceClass", "isCreated", "", "Companion", "Creator", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class ServiceLocator {
    public static final Companion Companion = new Companion(null);
    private static volatile ServiceLocator INSTANCE;
    private final Map<Class<?>, Object> cache;
    private final Map<Class<?>, Creator<?>> creators;
    private final Context ctx;

    private ServiceLocator(Context context) {
        Context context2 = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue((Object)context2, (String)"context.applicationContext");
        this.ctx = context2;
        this.creators = (Map)new HashMap();
        this.cache = (Map)new HashMap();
        this.buildCreators();
    }

    public /* synthetic */ ServiceLocator(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    public static final /* synthetic */ Context access$getCtx$p(ServiceLocator serviceLocator) {
        return serviceLocator.ctx;
    }

    public static final /* synthetic */ void access$setINSTANCE$cp(ServiceLocator serviceLocator) {
        INSTANCE = serviceLocator;
    }

    private final void buildCreators() {
        this.creators.put(JobCreator.class, (Object)new Creator<JobCreator>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false, 1, null);
            }

            public JobCreator create() {
                return (JobCreator)new com.vungle.ads.internal.task.VungleJobCreator(ServiceLocator.access$getCtx$p(this.this$0), this.this$0.getOrBuild$vungle_ads_release(PathProvider.class));
            }
        });
        this.creators.put(JobRunner.class, (Object)new Creator<JobRunner>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false, 1, null);
            }

            public JobRunner create() {
                return new com.vungle.ads.internal.task.VungleJobRunner(this.this$0.getOrBuild$vungle_ads_release(JobCreator.class), (java.util.concurrent.Executor)this.this$0.getOrBuild$vungle_ads_release(Executors.class).getJobExecutor(), new com.vungle.ads.internal.task.JobRunnerThreadPriorityHelper());
            }
        });
        this.creators.put(VungleApiClient.class, (Object)new Creator<VungleApiClient>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false, 1, null);
            }

            public VungleApiClient create() {
                return new VungleApiClient(ServiceLocator.access$getCtx$p(this.this$0), this.this$0.getOrBuild$vungle_ads_release(Platform.class), this.this$0.getOrBuild$vungle_ads_release(FilePreferences.class), this.this$0.getOrBuild$vungle_ads_release(PathProvider.class));
            }
        });
        this.creators.put(Platform.class, (Object)new Creator<Platform>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false, 1, null);
            }

            public Platform create() {
                Executors executors = this.this$0.getOrBuild$vungle_ads_release(Executors.class);
                return (Platform)new com.vungle.ads.internal.platform.AndroidPlatform(ServiceLocator.access$getCtx$p(this.this$0), executors.getUaExecutor());
            }
        });
        this.creators.put(Executors.class, (Object)new Creator<Executors>(this){

            public Executors create() {
                return (Executors)new com.vungle.ads.internal.executor.SDKExecutors();
            }
        });
        this.creators.put(OMInjector.class, (Object)new Creator<OMInjector>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false, 1, null);
            }

            public OMInjector create() {
                return new OMInjector(ServiceLocator.access$getCtx$p(this.this$0));
            }
        });
        this.creators.put(OMTracker.Factory.class, (Object)new Creator<OMTracker.Factory>(this){

            public OMTracker.Factory create() {
                return new OMTracker.Factory();
            }
        });
        this.creators.put(FilePreferences.class, (Object)new Creator<FilePreferences>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false, 1, null);
            }

            public FilePreferences create() {
                return new FilePreferences((java.util.concurrent.Executor)this.this$0.getOrBuild$vungle_ads_release(Executors.class).getIoExecutor(), this.this$0.getOrBuild$vungle_ads_release(PathProvider.class));
            }
        });
        this.creators.put(LocaleInfo.class, (Object)new Creator<LocaleInfo>(this){

            public LocaleInfo create() {
                return (LocaleInfo)new com.vungle.ads.internal.locale.SystemLocaleInfo();
            }
        });
        this.creators.put(BidTokenEncoder.class, (Object)new Creator<BidTokenEncoder>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false, 1, null);
            }

            public BidTokenEncoder create() {
                return new BidTokenEncoder(this.this$0.getOrBuild$vungle_ads_release(LocaleInfo.class), this.this$0.getOrBuild$vungle_ads_release(Platform.class), this.this$0.getOrBuild$vungle_ads_release(FilePreferences.class));
            }
        });
        this.creators.put(PathProvider.class, (Object)new Creator<PathProvider>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false, 1, null);
            }

            public PathProvider create() {
                return new PathProvider(ServiceLocator.access$getCtx$p(this.this$0));
            }
        });
        this.creators.put(Downloader.class, (Object)new Creator<Downloader>(this){
            final /* synthetic */ ServiceLocator this$0;
            {
                this.this$0 = serviceLocator;
                super(serviceLocator, false);
            }

            public Downloader create() {
                return (Downloader)new com.vungle.ads.internal.downloader.AssetDownloader(this.this$0.getOrBuild$vungle_ads_release(Executors.class).getDownloaderExecutor(), this.this$0.getOrBuild$vungle_ads_release(PathProvider.class));
            }
        });
        this.creators.put(ConcurrencyTimeoutProvider.class, (Object)new Creator<ConcurrencyTimeoutProvider>(this){

            public ConcurrencyTimeoutProvider create() {
                return new ConcurrencyTimeoutProvider();
            }
        });
    }

    private final Class<?> getServiceClass(Class<?> class_) {
        IllegalArgumentException illegalArgumentException;
        for (Class class_2 : this.creators.keySet()) {
            if (!class_2.isAssignableFrom(class_)) continue;
            return class_2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unknown dependency for ");
        stringBuilder.append(class_);
        illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
        throw illegalArgumentException;
    }

    public final <T> void bindService$vungle_ads_release(Class<?> class_, T t) {
        Intrinsics.checkNotNullParameter(class_, (String)"serviceClass");
        this.cache.put(class_, t);
    }

    public final <T> T getOrBuild$vungle_ads_release(Class<T> class_) {
        Intrinsics.checkNotNullParameter(class_, (String)"serviceClass");
        Class<?> class_2 = this.getServiceClass(class_);
        Object object = this.cache.get(class_2);
        if (object == null) {
            Creator creator = (Creator)this.creators.get(class_2);
            if (creator != null) {
                Object t = creator.create();
                if (creator.isSingleton()) {
                    this.cache.put(class_2, t);
                }
                return t;
            }
            throw new IllegalArgumentException("Unknown class");
        }
        return (T)object;
    }

    public final <T> T getService(Class<T> class_) {
        ServiceLocator serviceLocator = this;
        synchronized (serviceLocator) {
            Intrinsics.checkNotNullParameter(class_, (String)"serviceClass");
            T t = this.getOrBuild$vungle_ads_release(class_);
            return t;
        }
    }

    public final <T> boolean isCreated(Class<T> class_) {
        ServiceLocator serviceLocator = this;
        synchronized (serviceLocator) {
            Intrinsics.checkNotNullParameter(class_, (String)"serviceClass");
            boolean bl = this.cache.containsKey(this.getServiceClass(class_));
            return bl;
        }
    }

    @SourceDebugExtension(value="SMAP\nServiceLocator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceLocator.kt\ncom/vungle/ads/ServiceLocator$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n1#2:192\n*E\n")
    @Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ#\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00110\u0010\"\n\b\u0000\u0010\u0011\u0018\u0001*\u00020\u00012\u0006\u0010\r\u001a\u00020\u000eH\u0086\bR&\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0081\u000e\u00a2\u0006\u0014\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u00a8\u0006\u0012"}, d2={"Lcom/vungle/ads/ServiceLocator$Companion;", "", "()V", "INSTANCE", "Lcom/vungle/ads/ServiceLocator;", "getINSTANCE$vungle_ads_release$annotations", "getINSTANCE$vungle_ads_release", "()Lcom/vungle/ads/ServiceLocator;", "setINSTANCE$vungle_ads_release", "(Lcom/vungle/ads/ServiceLocator;)V", "deInit", "", "getInstance", "context", "Landroid/content/Context;", "inject", "Lkotlin/Lazy;", "T", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getINSTANCE$vungle_ads_release$annotations() {
        }

        public final void deInit() {
            Companion companion = this;
            synchronized (companion) {
                this.setINSTANCE$vungle_ads_release(null);
                return;
            }
        }

        public final ServiceLocator getINSTANCE$vungle_ads_release() {
            return INSTANCE;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public final ServiceLocator getInstance(Context context) {
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            ServiceLocator serviceLocator = this.getINSTANCE$vungle_ads_release();
            if (serviceLocator != null) {
                return serviceLocator;
            }
            Companion companion = this;
            synchronized (companion) {
                ServiceLocator serviceLocator2 = ServiceLocator.Companion.getINSTANCE$vungle_ads_release();
                if (serviceLocator2 == null) {
                    serviceLocator2 = new ServiceLocator(context, null);
                    ServiceLocator.Companion.setINSTANCE$vungle_ads_release(serviceLocator2);
                }
                return serviceLocator2;
            }
        }

        public final /* synthetic */ <T> Lazy<T> inject(Context context) {
            Intrinsics.checkNotNullParameter((Object)context, (String)"context");
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            Intrinsics.needClassReification();
            return LazyKt.lazy((LazyThreadSafetyMode)lazyThreadSafetyMode, (Function0)new Function0<T>(context){
                final /* synthetic */ Context $context;
                {
                    this.$context = context;
                    super(0);
                }

                public final T invoke() {
                    ServiceLocator serviceLocator = ServiceLocator.Companion.getInstance(this.$context);
                    Intrinsics.reifiedOperationMarker((int)4, (String)"T");
                    return (T)serviceLocator.getOrBuild$vungle_ads_release(Object.class);
                }
            });
        }

        public final void setINSTANCE$vungle_ads_release(ServiceLocator serviceLocator) {
            ServiceLocator.access$setINSTANCE$cp(serviceLocator);
        }
    }

    @Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u00a2\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\r\u0010\u0007\u001a\u00028\u0000H&\u00a2\u0006\u0002\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0006\u00a8\u0006\t"}, d2={"Lcom/vungle/ads/ServiceLocator$Creator;", "T", "", "isSingleton", "", "(Lcom/vungle/ads/ServiceLocator;Z)V", "()Z", "create", "()Ljava/lang/Object;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    private abstract class Creator<T> {
        private final boolean isSingleton;
        final /* synthetic */ ServiceLocator this$0;

        public Creator(ServiceLocator serviceLocator, boolean bl) {
            this.this$0 = serviceLocator;
            this.isSingleton = bl;
        }

        public /* synthetic */ Creator(ServiceLocator serviceLocator, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                bl = true;
            }
            this(serviceLocator, bl);
        }

        public abstract T create();

        public final boolean isSingleton() {
            return this.isSingleton;
        }
    }

}

