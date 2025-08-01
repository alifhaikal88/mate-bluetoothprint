/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  UniversalRequestStoreOuterClass
 *  UniversalRequestStoreOuterClass$UniversalRequestStore
 *  android.content.Context
 *  androidx.datastore.core.DataMigration
 *  androidx.datastore.core.DataStore
 *  androidx.datastore.core.DataStoreFactory
 *  androidx.datastore.core.Serializer
 *  androidx.datastore.core.handlers.ReplaceFileCorruptionHandler
 *  com.google.android.gms.net.CronetProviderInstaller
 *  com.google.android.gms.tasks.OnCompleteListener
 *  com.google.android.gms.tasks.Task
 *  com.unity3d.ads.adplayer.AndroidWebViewClient
 *  com.unity3d.ads.core.configuration.AlternativeFlowReader
 *  com.unity3d.ads.core.configuration.GameServerIdReader
 *  com.unity3d.ads.core.data.datasource.AnalyticsDataSource
 *  com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource
 *  com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource
 *  com.unity3d.ads.core.data.datasource.AndroidMediationDataSource
 *  com.unity3d.ads.core.data.datasource.AndroidPrivacyDeviceInfoDataSource
 *  com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource
 *  com.unity3d.ads.core.data.datasource.ByteStringDataSource
 *  com.unity3d.ads.core.data.datasource.DefaultByteStringMigration
 *  com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource
 *  com.unity3d.ads.core.data.datasource.FetchGLInfoDataMigration
 *  com.unity3d.ads.core.data.datasource.ForcefulPreservingByteStringPreferenceMigration
 *  com.unity3d.ads.core.data.datasource.GetAuidData
 *  com.unity3d.ads.core.data.datasource.GetByteStringData
 *  com.unity3d.ads.core.data.datasource.GetIdfiData
 *  com.unity3d.ads.core.data.datasource.MediationDataSource
 *  com.unity3d.ads.core.data.datasource.PreservingByteStringPreferenceMigration
 *  com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource
 *  com.unity3d.ads.core.data.manager.StorageManager
 *  com.unity3d.ads.core.data.model.UniversalRequestStoreSerializer
 *  com.unity3d.ads.core.data.repository.AndroidAdRepository
 *  com.unity3d.ads.core.data.repository.AndroidCampaignStateRepository
 *  com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository
 *  com.unity3d.ads.core.data.repository.AndroidMediationRepository
 *  com.unity3d.ads.core.data.repository.CampaignStateRepository
 *  com.unity3d.ads.core.data.repository.DeviceInfoRepository
 *  com.unity3d.ads.core.data.repository.DiagnosticEventRepository
 *  com.unity3d.ads.core.data.repository.LegacyUserConsentRepository
 *  com.unity3d.ads.core.data.repository.MediationRepository
 *  com.unity3d.ads.core.data.repository.OperativeEventRepository
 *  com.unity3d.ads.core.data.repository.SessionRepository
 *  com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest
 *  com.unity3d.ads.core.domain.AndroidRefresh
 *  com.unity3d.ads.core.domain.AndroidShow
 *  com.unity3d.ads.core.domain.ExecuteAdViewerRequest
 *  com.unity3d.ads.core.domain.GetAdDataRefreshRequest
 *  com.unity3d.ads.core.domain.GetAdRequest
 *  com.unity3d.ads.core.domain.GetAdRequestPolicy
 *  com.unity3d.ads.core.domain.GetAndroidAdDataRefreshRequest
 *  com.unity3d.ads.core.domain.GetAndroidAdPlayerContext
 *  com.unity3d.ads.core.domain.GetAndroidAdRequest
 *  com.unity3d.ads.core.domain.GetAndroidClientInfo
 *  com.unity3d.ads.core.domain.GetAndroidOpenGLRendererInfo
 *  com.unity3d.ads.core.domain.GetAndroidUniversalRequestForPayLoad
 *  com.unity3d.ads.core.domain.GetAndroidUniversalRequestSharedData
 *  com.unity3d.ads.core.domain.GetOpenGLRendererInfo
 *  com.unity3d.ads.core.domain.GetOperativeEventRequestPolicy
 *  com.unity3d.ads.core.domain.GetOtherRequestPolicy
 *  com.unity3d.ads.core.domain.GetRequestPolicy
 *  com.unity3d.ads.core.domain.GetSharedDataTimestamps
 *  com.unity3d.ads.core.domain.GetWebViewBridgeUseCase
 *  com.unity3d.ads.core.domain.HandleAndroidGatewayInitializationResponse
 *  com.unity3d.ads.core.domain.HandleGatewayAdResponse
 *  com.unity3d.ads.core.domain.HandleGatewayAndroidAdResponse
 *  com.unity3d.ads.core.domain.HandleGatewayInitializationResponse
 *  com.unity3d.ads.core.domain.HandleGatewayUniversalResponse
 *  com.unity3d.ads.core.domain.HandleOpenUrl
 *  com.unity3d.ads.core.domain.InitializeAndroidBoldSDK
 *  com.unity3d.ads.core.domain.Load
 *  com.unity3d.ads.core.domain.Refresh
 *  com.unity3d.ads.core.domain.SendDiagnosticEvent
 *  com.unity3d.ads.core.domain.TriggerAndroidInitializationCompletedRequest
 *  com.unity3d.ads.core.domain.TriggerInitializationCompletedRequest
 *  com.unity3d.ads.core.domain.TriggerInitializeListener
 *  com.unity3d.ads.core.domain.events.GetDiagnosticEventBatchRequest
 *  com.unity3d.ads.core.domain.events.GetOperativeEventApi
 *  com.unity3d.ads.core.domain.work.BackgroundWorker
 *  com.unity3d.ads.gatewayclient.CommonGatewayClient
 *  com.unity3d.ads.gatewayclient.GatewayClient
 *  com.unity3d.services.core.di.IServicesRegistry
 *  com.unity3d.services.core.di.ServiceProvider$buildNetworkClient
 *  com.unity3d.services.core.di.ServiceProvider$buildNetworkClient$2
 *  com.unity3d.services.core.di.ServiceProvider$initialize
 *  com.unity3d.services.core.di.ServiceProvider$provideAuidDataStore
 *  com.unity3d.services.core.di.ServiceProvider$provideByteStringDataStore
 *  com.unity3d.services.core.di.ServiceProvider$provideGlInfoDataStore
 *  com.unity3d.services.core.di.ServiceProvider$provideHttpClient
 *  com.unity3d.services.core.di.ServiceProvider$provideIdfiDataStore
 *  com.unity3d.services.core.di.ServiceProvider$provideUniversalRequestDataStore
 *  com.unity3d.services.core.lifecycle.LifecycleCache
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.DiagnosticEventsConfigurationKt
 *  gateway.v1.DiagnosticEventsConfigurationKt$Dsl
 *  gateway.v1.DiagnosticEventsConfigurationKt$Dsl$Companion
 *  gateway.v1.NativeConfigurationKt
 *  gateway.v1.NativeConfigurationKt$Dsl
 *  gateway.v1.NativeConfigurationKt$Dsl$Companion
 *  gateway.v1.NativeConfigurationOuterClass
 *  gateway.v1.NativeConfigurationOuterClass$DiagnosticEventsConfiguration
 *  gateway.v1.NativeConfigurationOuterClass$DiagnosticEventsConfiguration$Builder
 *  gateway.v1.NativeConfigurationOuterClass$NativeConfiguration
 *  gateway.v1.NativeConfigurationOuterClass$NativeConfiguration$Builder
 *  gateway.v1.NativeConfigurationOuterClass$RequestPolicy
 *  gateway.v1.NativeConfigurationOuterClass$RequestPolicy$Builder
 *  gateway.v1.NativeConfigurationOuterClass$RequestRetryPolicy
 *  gateway.v1.NativeConfigurationOuterClass$RequestRetryPolicy$Builder
 *  gateway.v1.NativeConfigurationOuterClass$RequestTimeoutPolicy
 *  gateway.v1.NativeConfigurationOuterClass$RequestTimeoutPolicy$Builder
 *  gateway.v1.RequestTimeoutPolicyKt
 *  gateway.v1.RequestTimeoutPolicyKt$Dsl
 *  gateway.v1.RequestTimeoutPolicyKt$Dsl$Companion
 *  java.io.File
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.DebugProbesKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CancellableContinuation
 *  kotlinx.coroutines.CancellableContinuationImpl
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.CoroutineExceptionHandler
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.SupervisorKt
 */
package com.unity3d.services.core.di;

import android.content.Context;
import androidx.datastore.core.DataMigration;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.google.android.gms.net.CronetProviderInstaller;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import com.unity3d.ads.core.configuration.AlternativeFlowReader;
import com.unity3d.ads.core.configuration.GameServerIdReader;
import com.unity3d.ads.core.data.datasource.AnalyticsDataSource;
import com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidMediationDataSource;
import com.unity3d.ads.core.data.datasource.AndroidPrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.datasource.DefaultByteStringMigration;
import com.unity3d.ads.core.data.datasource.DynamicDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.FetchGLInfoDataMigration;
import com.unity3d.ads.core.data.datasource.ForcefulPreservingByteStringPreferenceMigration;
import com.unity3d.ads.core.data.datasource.GetAuidData;
import com.unity3d.ads.core.data.datasource.GetByteStringData;
import com.unity3d.ads.core.data.datasource.GetIdfiData;
import com.unity3d.ads.core.data.datasource.GetPreferenceString;
import com.unity3d.ads.core.data.datasource.MediationDataSource;
import com.unity3d.ads.core.data.datasource.PreservingByteStringPreferenceMigration;
import com.unity3d.ads.core.data.datasource.PrivacyDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.StaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataSource;
import com.unity3d.ads.core.data.manager.SDKPropertiesManager;
import com.unity3d.ads.core.data.model.ByteStringSerializer;
import com.unity3d.ads.core.data.model.UniversalRequestStoreSerializer;
import com.unity3d.ads.core.data.repository.AdRepository;
import com.unity3d.ads.core.data.repository.AndroidAdRepository;
import com.unity3d.ads.core.data.repository.AndroidCampaignStateRepository;
import com.unity3d.ads.core.data.repository.AndroidDeviceInfoRepository;
import com.unity3d.ads.core.data.repository.AndroidMediationRepository;
import com.unity3d.ads.core.data.repository.AndroidSessionRepository;
import com.unity3d.ads.core.data.repository.CampaignStateRepository;
import com.unity3d.ads.core.data.repository.DeveloperConsentRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.LegacyUserConsentRepository;
import com.unity3d.ads.core.data.repository.MediationRepository;
import com.unity3d.ads.core.data.repository.OperativeEventRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.AndroidGetWebViewContainerUseCase;
import com.unity3d.ads.core.domain.AndroidLoad;
import com.unity3d.ads.core.domain.AndroidRefresh;
import com.unity3d.ads.core.domain.AndroidSendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.AndroidShow;
import com.unity3d.ads.core.domain.ExecuteAdViewerRequest;
import com.unity3d.ads.core.domain.GetAdDataRefreshRequest;
import com.unity3d.ads.core.domain.GetAdRequest;
import com.unity3d.ads.core.domain.GetAdRequestPolicy;
import com.unity3d.ads.core.domain.GetAndroidAdDataRefreshRequest;
import com.unity3d.ads.core.domain.GetAndroidAdPlayerContext;
import com.unity3d.ads.core.domain.GetAndroidAdRequest;
import com.unity3d.ads.core.domain.GetAndroidClientInfo;
import com.unity3d.ads.core.domain.GetAndroidInitializationCompletedRequest;
import com.unity3d.ads.core.domain.GetAndroidInitializationRequest;
import com.unity3d.ads.core.domain.GetAndroidOpenGLRendererInfo;
import com.unity3d.ads.core.domain.GetAndroidSharedDataTimestamps;
import com.unity3d.ads.core.domain.GetAndroidUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.GetAndroidUniversalRequestSharedData;
import com.unity3d.ads.core.domain.GetClientInfo;
import com.unity3d.ads.core.domain.GetCommonWebViewBridgeUseCase;
import com.unity3d.ads.core.domain.GetInitRequestPolicy;
import com.unity3d.ads.core.domain.GetInitializationCompletedRequest;
import com.unity3d.ads.core.domain.GetInitializationRequest;
import com.unity3d.ads.core.domain.GetOpenGLRendererInfo;
import com.unity3d.ads.core.domain.GetOperativeEventRequestPolicy;
import com.unity3d.ads.core.domain.GetOtherRequestPolicy;
import com.unity3d.ads.core.domain.GetRequestPolicy;
import com.unity3d.ads.core.domain.GetSharedDataTimestamps;
import com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad;
import com.unity3d.ads.core.domain.GetUniversalRequestSharedData;
import com.unity3d.ads.core.domain.GetWebViewBridgeUseCase;
import com.unity3d.ads.core.domain.HandleAndroidGatewayInitializationResponse;
import com.unity3d.ads.core.domain.HandleAndroidGatewayUniversalResponse;
import com.unity3d.ads.core.domain.HandleAndroidInvocationsUseCase;
import com.unity3d.ads.core.domain.HandleGatewayAdResponse;
import com.unity3d.ads.core.domain.HandleGatewayAndroidAdResponse;
import com.unity3d.ads.core.domain.HandleGatewayInitializationResponse;
import com.unity3d.ads.core.domain.HandleGatewayUniversalResponse;
import com.unity3d.ads.core.domain.HandleOpenUrl;
import com.unity3d.ads.core.domain.InitializeAndroidBoldSDK;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.LegacyLoadUseCase;
import com.unity3d.ads.core.domain.LegacyShowUseCase;
import com.unity3d.ads.core.domain.Load;
import com.unity3d.ads.core.domain.Refresh;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.unity3d.ads.core.domain.SendWebViewClientErrorDiagnostics;
import com.unity3d.ads.core.domain.Show;
import com.unity3d.ads.core.domain.TriggerAndroidInitializationCompletedRequest;
import com.unity3d.ads.core.domain.TriggerInitializationCompletedRequest;
import com.unity3d.ads.core.domain.TriggerInitializeListener;
import com.unity3d.ads.core.domain.events.DiagnosticEventObserver;
import com.unity3d.ads.core.domain.events.EventObservers;
import com.unity3d.ads.core.domain.events.GetDiagnosticEventBatchRequest;
import com.unity3d.ads.core.domain.events.GetOperativeEventApi;
import com.unity3d.ads.core.domain.events.OperativeEventObserver;
import com.unity3d.ads.core.domain.work.BackgroundWorker;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.unity3d.services.SDKErrorHandler;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.di.IServiceProvider;
import com.unity3d.services.core.di.IServicesRegistry;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.di.ServicesRegistryKt;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.SDKDispatchers;
import com.unity3d.services.core.domain.task.ConfigFileFromLocalStorage;
import com.unity3d.services.core.lifecycle.CachedLifecycle;
import com.unity3d.services.core.lifecycle.LifecycleCache;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.network.core.HttpClient;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.request.metrics.SDKMetrics;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.DiagnosticEventsConfigurationKt;
import gateway.v1.NativeConfigurationKt;
import gateway.v1.NativeConfigurationOuterClass;
import gateway.v1.RequestPolicyKt;
import gateway.v1.RequestRetryPolicyKt;
import gateway.v1.RequestTimeoutPolicyKt;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.SupervisorKt;

/*
 * Exception performing whole class analysis.
 */
@SourceDebugExtension(value="SMAP\nServiceProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServiceProvider.kt\ncom/unity3d/services/core/di/ServiceProvider\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 RequestPolicyKt.kt\ngateway/v1/RequestPolicyKtKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 RequestRetryPolicyKt.kt\ngateway/v1/RequestRetryPolicyKtKt\n+ 6 RequestTimeoutPolicyKt.kt\ngateway/v1/RequestTimeoutPolicyKtKt\n+ 7 NativeConfigurationKt.kt\ngateway/v1/NativeConfigurationKtKt\n+ 8 DiagnosticEventsConfigurationKt.kt\ngateway/v1/DiagnosticEventsConfigurationKtKt\n*L\n1#1,1093:1\n314#2,11:1094\n8#3:1105\n1#4:1106\n1#4:1108\n1#4:1110\n1#4:1112\n1#4:1114\n8#5:1107\n8#6:1109\n8#7:1111\n8#8:1113\n*S KotlinDebug\n*F\n+ 1 ServiceProvider.kt\ncom/unity3d/services/core/di/ServiceProvider\n*L\n557#1:1094,11\n1026#1:1105\n1026#1:1106\n1033#1:1108\n1042#1:1110\n1050#1:1112\n1055#1:1114\n1033#1:1107\n1042#1:1109\n1050#1:1111\n1055#1:1113\n*E\n")
@Metadata(d1={"\u0000\u00a2\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J!\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010$J\b\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020\u001dH\u0016J\b\u0010,\u001a\u00020\u001dH\u0016J\b\u0010-\u001a\u00020.H\u0002J\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u000204H\u0002J\u0016\u00105\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010 \u001a\u00020!H\u0002J,\u00108\u001a\b\u0012\u0004\u0012\u000207092\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020706H\u0002J\u0016\u0010;\u001a\u00020<2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020709H\u0002J&\u0010>\u001a\b\u0012\u0004\u0012\u000207092\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010?\u001a\u00020\u0004H\u0002J\u0010\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0002J\u000e\u0010D\u001a\b\u0012\u0004\u0012\u00020706H\u0002J\b\u0010E\u001a\u00020FH\u0002J \u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020NH\u0002J8\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020T2\u0006\u0010\"\u001a\u00020#2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020ZH\u0002J\u0018\u0010[\u001a\u00020L2\u0006\u0010 \u001a\u00020!2\u0006\u0010\\\u001a\u00020]H\u0002J\u0018\u0010^\u001a\u00020_2\u0006\u0010\"\u001a\u00020#2\u0006\u0010`\u001a\u00020\u001fH\u0002J\u0016\u0010a\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010b\u001a\u00020cH\u0002J\u001e\u0010d\u001a\b\u0012\u0004\u0012\u000207092\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J \u0010e\u001a\u00020f2\u0006\u0010`\u001a\u00020\u001f2\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0002J(\u0010k\u001a\u00020l2\u0006\u0010Q\u001a\u00020R2\u0006\u00101\u001a\u0002022\u0006\u0010m\u001a\u00020H2\u0006\u0010n\u001a\u00020AH\u0002J(\u0010o\u001a\u00020p2\u0006\u0010Q\u001a\u00020R2\u0006\u00101\u001a\u0002022\u0006\u0010m\u001a\u00020H2\u0006\u0010n\u001a\u00020AH\u0002JP\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020v2\u0006\u0010w\u001a\u00020x2\u0006\u0010y\u001a\u00020z2\u0006\u00101\u001a\u0002022\u0006\u0010m\u001a\u00020H2\u0006\u0010n\u001a\u00020A2\u0006\u0010{\u001a\u00020|2\u0006\u0010i\u001a\u00020jH\u0002J\u0019\u0010}\u001a\u00020~2\u0006\u00101\u001a\u0002022\u0007\u0010\u001a\u00030\u0001H\u0002J\u001a\u0010\u0081\u0001\u001a\u00030\u0082\u00012\u0006\u0010Q\u001a\u00020R2\u0006\u0010m\u001a\u00020HH\u0002J5\u0010\u0083\u0001\u001a\u00030\u0084\u00012\u0006\u0010Q\u001a\u00020R2\u0007\u0010\u0085\u0001\u001a\u00020~2\u0006\u00101\u001a\u0002022\u0006\u0010m\u001a\u00020H2\b\u0010\u0086\u0001\u001a\u00030\u0087\u0001H\u0002J\u0011\u0010\u0088\u0001\u001a\u00020c2\u0006\u00101\u001a\u000202H\u0002J\t\u0010\u0089\u0001\u001a\u00020CH\u0002J\u0013\u0010\u008a\u0001\u001a\u00020R2\b\u0010\u008b\u0001\u001a\u00030\u008c\u0001H\u0002J,\u0010\u008d\u0001\u001a\u00030\u008c\u00012\u0006\u0010B\u001a\u00020C2\u0006\u00101\u001a\u0002022\u0006\u0010m\u001a\u00020H2\b\u0010\u008e\u0001\u001a\u00030\u008f\u0001H\u0002J\u0012\u0010\u0090\u0001\u001a\u00030\u0091\u00012\u0006\u0010\"\u001a\u00020#H\u0002J%\u0010\u0092\u0001\u001a\u00030\u0093\u00012\u0006\u0010 \u001a\u00020!2\u0007\u0010\u0094\u0001\u001a\u0002042\b\u0010\u0095\u0001\u001a\u00030\u0096\u0001H\u0002J.\u0010\u0097\u0001\u001a\b\u0012\u0004\u0012\u000207092\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\r\u0010\u0098\u0001\u001a\b\u0012\u0004\u0012\u00020706H\u0002Jj\u0010\u0099\u0001\u001a\u00030\u009a\u00012\u0007\u0010\u009b\u0001\u001a\u00020.2\b\u0010\u009c\u0001\u001a\u00030\u0093\u00012\b\u0010\u009d\u0001\u001a\u00030\u0091\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010m\u001a\u00020H2\u0007\u0010\u009e\u0001\u001a\u00020r2\u0006\u00101\u001a\u0002022\u0006\u0010n\u001a\u00020A2\u0007\u0010\u009f\u0001\u001a\u00020_2\u0006\u0010i\u001a\u00020j2\u0007\u0010\u00a0\u0001\u001a\u00020vH\u0002J&\u0010\u00a1\u0001\u001a\u00030\u00a2\u00012\b\u0010\u00a3\u0001\u001a\u00030\u00a4\u00012\u0006\u00101\u001a\u0002022\b\u0010\u00a5\u0001\u001a\u00030\u00a6\u0001H\u0002J\u0019\u0010\u00a7\u0001\u001a\u00020h2\u0006\u00101\u001a\u0002022\u0006\u0010m\u001a\u00020HH\u0002J5\u0010\u00a8\u0001\u001a\u00020\u001f2\b\u0010\u00a9\u0001\u001a\u00030\u00aa\u00012\b\u0010\u00ab\u0001\u001a\u00030\u00ac\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010i\u001a\u00020j2\u0006\u0010 \u001a\u00020!H\u0002J\u0017\u0010\u00ad\u0001\u001a\b\u0012\u0004\u0012\u000207062\u0006\u0010 \u001a\u00020!H\u0002J=\u0010\u00ae\u0001\u001a\b\u0012\u0004\u0012\u000207092\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\r\u0010\u00af\u0001\u001a\b\u0012\u0004\u0012\u000207062\r\u0010\u00b0\u0001\u001a\b\u0012\u0004\u0012\u00020706H\u0002J\u0011\u0010\u00b1\u0001\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0001\u0010\u00b2\u0001\u001a\u00030\u00b3\u00012\u0006\u0010\"\u001a\u00020#2\b\u0010\u00b4\u0001\u001a\u00030\u0084\u00012\u0007\u0010\u00b5\u0001\u001a\u0002002\b\u0010\u00b6\u0001\u001a\u00030\u00a2\u00012\u0007\u0010\u00b7\u0001\u001a\u00020f2\u0006\u00101\u001a\u0002022\b\u0010\u00b8\u0001\u001a\u00030\u00b9\u00012\b\u0010\u00ba\u0001\u001a\u00030\u00bb\u00012\u0006\u0010i\u001a\u00020j2\u0006\u0010U\u001a\u00020V2\u0006\u0010m\u001a\u00020H2\b\u0010\u00bc\u0001\u001a\u00030\u00bd\u00012\b\u0010\u00be\u0001\u001a\u00030\u00bf\u0001H\u0002J\u0014\u0010\u00c0\u0001\u001a\u00030\u00c1\u00012\b\u0010\u00c2\u0001\u001a\u00030\u00c3\u0001H\u0002J6\u0010\u00c4\u0001\u001a\u00030\u00c5\u00012\u0007\u0010\u00c6\u0001\u001a\u00020#2\b\u0010\u00c7\u0001\u001a\u00030\u00c8\u00012\u0007\u0010\u009b\u0001\u001a\u00020.2\u0006\u0010i\u001a\u00020j2\u0006\u00101\u001a\u000202H\u0002J?\u0010\u00c9\u0001\u001a\u00030\u00ca\u00012\u0007\u0010\u00c6\u0001\u001a\u00020#2\b\u0010\u00cb\u0001\u001a\u00030\u00cc\u00012\u0007\u0010\u009b\u0001\u001a\u00020.2\u0006\u0010i\u001a\u00020j2\u0007\u0010\u00a0\u0001\u001a\u00020v2\u0006\u00101\u001a\u000202H\u0002J\t\u0010\u00cd\u0001\u001a\u00020]H\u0002JH\u0010\u00ce\u0001\u001a\u00030\u00c8\u00012\u0006\u0010\"\u001a\u00020#2\u0007\u0010\u00cf\u0001\u001a\u00020p2\u0007\u0010\u00d0\u0001\u001a\u0002002\b\u0010\u00d1\u0001\u001a\u00030\u009a\u00012\u0006\u00101\u001a\u0002022\u0007\u0010\u00b7\u0001\u001a\u00020f2\u0007\u0010\u009b\u0001\u001a\u00020.H\u0002J\u0014\u0010\u00d2\u0001\u001a\u00030\u00d3\u00012\b\u0010\u00d4\u0001\u001a\u00030\u00c1\u0001H\u0002J\u0014\u0010\u00d5\u0001\u001a\u00030\u00012\b\u0010\u00d6\u0001\u001a\u00030\u00d3\u0001H\u0002J4\u0010\u00d7\u0001\u001a\u00030\u00d8\u00012\u0006\u0010Q\u001a\u00020R2\u0006\u0010\"\u001a\u00020#2\b\u0010\u00d9\u0001\u001a\u00030\u00da\u00012\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020ZH\u0002J\u0011\u0010\u00db\u0001\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0011\u0010\u00dc\u0001\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0011\u0010\u00dd\u0001\u001a\u00020N2\u0006\u0010 \u001a\u00020!H\u0002J\u001f\u0010\u00de\u0001\u001a\b\u0012\u0004\u0012\u000207092\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J,\u0010\u00df\u0001\u001a\u00020x2\u0006\u0010\"\u001a\u00020#2\u0007\u0010\u00e0\u0001\u001a\u00020l2\u0007\u0010\u00e1\u0001\u001a\u0002002\u0007\u0010\u00b7\u0001\u001a\u00020fH\u0002J\t\u0010\u00e2\u0001\u001a\u00020#H\u0002J.\u0010\u00e3\u0001\u001a\u00030\u00e4\u00012\u0006\u0010\"\u001a\u00020#2\b\u0010\u00ab\u0001\u001a\u00030\u00ac\u00012\u0006\u0010i\u001a\u00020j2\b\u0010\u00e5\u0001\u001a\u00030\u00e6\u0001H\u0002J\n\u0010\u00e7\u0001\u001a\u00030\u00e6\u0001H\u0002J\u001c\u0010\u00e8\u0001\u001a\u00030\u00a6\u00012\u0006\u0010\"\u001a\u00020#2\b\u0010\u00e9\u0001\u001a\u00030\u00e4\u0001H\u0002J\u001a\u0010\u00ea\u0001\u001a\u00030\u0096\u00012\u0006\u0010\"\u001a\u00020#2\u0006\u0010i\u001a\u00020jH\u0002J-\u0010\u00eb\u0001\u001a\u0002022\u0007\u0010\u00ec\u0001\u001a\u00020<2\u0007\u0010\u00ed\u0001\u001a\u00020<2\u0007\u0010\u00ee\u0001\u001a\u00020<2\u0007\u0010\u00ef\u0001\u001a\u00020FH\u0002J\u001d\u0010\u00f0\u0001\u001a\u00030\u00cc\u00012\u0007\u0010\u009b\u0001\u001a\u00020.2\b\u0010\u00f1\u0001\u001a\u00030\u00f2\u0001H\u0002J6\u0010\u00f3\u0001\u001a\u00020J2\u0006\u0010 \u001a\u00020!2\u0007\u0010\u00f4\u0001\u001a\u00020<2\u0007\u0010\u00f5\u0001\u001a\u00020<2\u0007\u0010\u00f6\u0001\u001a\u00020<2\b\u0010\u00f7\u0001\u001a\u00030\u00f8\u0001H\u0002J&\u0010\u00f9\u0001\u001a\u00030\u00a4\u00012\b\u0010\u00fa\u0001\u001a\u00030\u0082\u00012\u0007\u0010\u00b5\u0001\u001a\u0002002\u0007\u0010\u00b7\u0001\u001a\u00020fH\u0002J\u0012\u0010\u00fb\u0001\u001a\u00030\u00bb\u00012\u0006\u0010\"\u001a\u00020#H\u0002J\u0018\u0010\u00fc\u0001\u001a\u00020X2\r\u0010=\u001a\t\u0012\u0005\u0012\u00030\u00fd\u000109H\u0002J \u0010\u00fe\u0001\u001a\t\u0012\u0005\u0012\u00030\u00fd\u0001092\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J\u001f\u0010\u00ff\u0001\u001a\b\u0012\u0004\u0012\u000207092\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0002"}, d2={"Lcom/unity3d/services/core/di/ServiceProvider;", "Lcom/unity3d/services/core/di/IServiceProvider;", "()V", "DATA_STORE_AUID", "", "DATA_STORE_GATEWAY_CACHE", "DATA_STORE_GL_INFO", "DATA_STORE_IDFI", "DATA_STORE_PRIVACY", "DATA_STORE_PRIVACY_FSM", "DATA_STORE_UNIVERSAL_REQUEST", "DEV_CONSENT_PRIVACY_RULES", "GATEWAY_HOST", "GATEWAY_PORT", "", "HTTP_CACHE_DISK_SIZE", "", "HTTP_CLIENT_FETCH_TIMEOUT", "LEGACY_PRIVACY_RULES", "NAMED_AD_REQ", "NAMED_INIT_REQ", "NAMED_OPERATIVE_REQ", "NAMED_OTHER_REQ", "NAMED_SDK", "PREF_AUID", "PREF_DEFAULT", "PREF_GL_INFO", "PREF_IDFI", "serviceRegistry", "Lcom/unity3d/services/core/di/IServicesRegistry;", "buildNetworkClient", "Lcom/unity3d/services/core/network/core/HttpClient;", "context", "Landroid/content/Context;", "dispatchers", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "(Landroid/content/Context;Lcom/unity3d/services/core/domain/ISDKDispatchers;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDefaultRequestPolicy", "Lgateway/v1/NativeConfigurationOuterClass$RequestPolicy;", "getDefaultRequestRetryPolicy", "Lgateway/v1/NativeConfigurationOuterClass$RequestRetryPolicy;", "getDefaultRequestTimeoutPolicy", "Lgateway/v1/NativeConfigurationOuterClass$RequestTimeoutPolicy;", "getRegistry", "initialize", "provideAdRepository", "Lcom/unity3d/ads/core/data/repository/AdRepository;", "provideAdRequestPolicy", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "provideAndroidWebViewClient", "Lcom/unity3d/ads/adplayer/AndroidWebViewClient;", "provideAuidDataMigration", "Landroidx/datastore/core/DataMigration;", "LByteStringStoreOuterClass$ByteStringStore;", "provideAuidDataStore", "Landroidx/datastore/core/DataStore;", "auidMigration", "provideByteStringDataSource", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "dataStore", "provideByteStringDataStore", "dataStoreFile", "provideCampaignStateRepository", "Lcom/unity3d/ads/core/data/repository/CampaignStateRepository;", "getSharedDataTimestamps", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "provideDefaultDataMigration", "provideDefaultNativeConfiguration", "Lgateway/v1/NativeConfigurationOuterClass$NativeConfiguration;", "provideDeviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "staticDeviceInfoDataSource", "Lcom/unity3d/ads/core/data/datasource/StaticDeviceInfoDataSource;", "dynamicDeviceInfoDataSource", "Lcom/unity3d/ads/core/data/datasource/DynamicDeviceInfoDataSource;", "privacyDeviceInfoDataSource", "Lcom/unity3d/ads/core/data/datasource/PrivacyDeviceInfoDataSource;", "provideDiagnosticEventObserver", "Lcom/unity3d/ads/core/domain/events/DiagnosticEventObserver;", "getUniversalRequestForPayLoad", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "getDiagnosticEventBatchRequest", "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventBatchRequest;", "diagnosticEventRepository", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "universalRequestDataSource", "Lcom/unity3d/ads/core/data/datasource/UniversalRequestDataSource;", "backgroundWorker", "Lcom/unity3d/ads/core/domain/work/BackgroundWorker;", "provideDynamicDeviceInfoDataSource", "lifecycleCache", "Lcom/unity3d/services/core/lifecycle/LifecycleCache;", "provideExecuteAdViewerRequest", "Lcom/unity3d/ads/core/domain/ExecuteAdViewerRequest;", "httpClient", "provideFetchGLInfoDataMigration", "getOpenGLRendererInfo", "Lcom/unity3d/ads/core/domain/GetOpenGLRendererInfo;", "provideGatewayCacheDataStore", "provideGatewayClient", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "handleGatewayUniversalResponse", "Lcom/unity3d/ads/core/domain/HandleGatewayUniversalResponse;", "sendDiagnosticEvent", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "provideGetAdDataRefreshRequest", "Lcom/unity3d/ads/core/domain/GetAdDataRefreshRequest;", "deviceInfoRepository", "campaignStateRepository", "provideGetAdRequest", "Lcom/unity3d/ads/core/domain/GetAdRequest;", "provideGetAndroidExposureUseCase", "Lcom/unity3d/ads/core/domain/HandleAndroidInvocationsUseCase;", "getAndroidAdPlayerContext", "Lcom/unity3d/ads/core/domain/GetAndroidAdPlayerContext;", "getOperativeEventApi", "Lcom/unity3d/ads/core/domain/events/GetOperativeEventApi;", "refresh", "Lcom/unity3d/ads/core/domain/Refresh;", "handleOpenUrl", "Lcom/unity3d/ads/core/domain/HandleOpenUrl;", "sendPrivacyUpdateRequest", "Lcom/unity3d/ads/core/domain/SendPrivacyUpdateRequest;", "provideGetClientInfo", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "mediationRepository", "Lcom/unity3d/ads/core/data/repository/MediationRepository;", "provideGetInitializationCompletedRequest", "Lcom/unity3d/ads/core/domain/GetInitializationCompletedRequest;", "provideGetInitializationRequest", "Lcom/unity3d/ads/core/domain/GetInitializationRequest;", "getClientInfo", "legacyUserConsentRepository", "Lcom/unity3d/ads/core/data/repository/LegacyUserConsentRepository;", "provideGetOpenGLRendererInfo", "provideGetSharedDataTimestamps", "provideGetUniversalRequestForPayLoad", "getUniversalRequestSharedData", "Lcom/unity3d/ads/core/domain/GetUniversalRequestSharedData;", "provideGetUniversalRequestSharedData", "developerConsentRepository", "Lcom/unity3d/ads/core/data/repository/DeveloperConsentRepository;", "provideGetWebViewBridgeUseCase", "Lcom/unity3d/ads/core/domain/GetWebViewBridgeUseCase;", "provideGetWebViewContainerUseCase", "Lcom/unity3d/ads/core/domain/AndroidGetWebViewContainerUseCase;", "androidWebViewClient", "sendWebViewClientErrorDiagnostics", "Lcom/unity3d/ads/core/domain/SendWebViewClientErrorDiagnostics;", "provideGlInfoDataStore", "fetchGLInfo", "provideHandleGatewayAdResponse", "Lcom/unity3d/ads/core/domain/HandleGatewayAdResponse;", "adRepository", "getWebViewContainerUseCase", "getWebViewBridge", "getHandleAndroidInvocationsUseCase", "executeAdViewerRequest", "operativeEventApi", "provideHandleGatewayInitializationResponse", "Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;", "triggerInitializationCompletedRequest", "Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;", "sdkScope", "Lkotlinx/coroutines/CoroutineScope;", "provideHandleGatewayUniversalResponse", "provideHttpClient", "configFileFromLocalStorage", "Lcom/unity3d/services/core/domain/task/ConfigFileFromLocalStorage;", "alternativeFlowReader", "Lcom/unity3d/ads/core/configuration/AlternativeFlowReader;", "provideIdfiDataMigration", "provideIdfiDataStore", "idfiMigration", "defaultIdfi", "provideInitRequestPolicy", "provideInitializeBoldSDK", "Lcom/unity3d/ads/core/domain/InitializeBoldSDK;", "getInitializeRequest", "getInitRequestPolicy", "handleGatewayInitializationResponse", "gatewayClient", "eventObservers", "Lcom/unity3d/ads/core/domain/events/EventObservers;", "triggerInitializeListener", "Lcom/unity3d/ads/core/domain/TriggerInitializeListener;", "storageManager", "Lcom/unity3d/ads/core/data/manager/StorageManager;", "sdkPropertiesManager", "Lcom/unity3d/ads/core/data/manager/SDKPropertiesManager;", "provideJsonStorage", "Lcom/unity3d/services/core/misc/JsonStorage;", "storageType", "Lcom/unity3d/services/core/device/StorageManager$StorageType;", "provideLegacyLoadUseCase", "Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;", "dispatcher", "load", "Lcom/unity3d/ads/core/domain/Load;", "provideLegacyShowUseCase", "Lcom/unity3d/ads/core/domain/LegacyShowUseCase;", "show", "Lcom/unity3d/ads/core/domain/Show;", "provideLifeCycleCache", "provideLoad", "getAdRequest", "getOtherRequestPolicy", "handleGatewayAdResponse", "provideMediationDataSource", "Lcom/unity3d/ads/core/data/datasource/MediationDataSource;", "publicStorage", "provideMediationRepository", "mediationDataSource", "provideOperativeEventObserver", "Lcom/unity3d/ads/core/domain/events/OperativeEventObserver;", "operativeEventRepository", "Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;", "provideOperativeEventRequestPolicy", "provideOtherRequestPolicy", "providePrivacyDeviceInfoDataSource", "providePrivacyFsmDataStore", "provideRefresh", "getAdDataRefreshRequest", "getRequestPolicy", "provideSDKDispatchers", "provideSDKErrorHandler", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "sdkMetricsSender", "Lcom/unity3d/services/core/request/metrics/SDKMetricsSender;", "provideSDKMetricSender", "provideSDKScope", "errorHandler", "provideSendWebViewClientErrorDiagnostics", "provideSessionRepository", "gatewayCacheDataSource", "privacyDataSource", "privacyFsmDataSource", "nativeConfiguration", "provideShow", "gameServerIdReader", "Lcom/unity3d/ads/core/configuration/GameServerIdReader;", "provideStaticDeviceInfoDataSource", "idfiStore", "auidStore", "glInfoStore", "analyticsDataSource", "Lcom/unity3d/ads/core/data/datasource/AnalyticsDataSource;", "provideTriggerInitializationCompletedRequest", "getInitializationCompletedRequest", "provideTriggerInitializeListener", "provideUniversalRequestDataSource", "LUniversalRequestStoreOuterClass$UniversalRequestStore;", "provideUniversalRequestDataStore", "provideUserConsentDataStore", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class ServiceProvider
implements IServiceProvider {
    public static final String DATA_STORE_AUID = "auid.pb";
    public static final String DATA_STORE_GATEWAY_CACHE = "gateway_cache.pb";
    public static final String DATA_STORE_GL_INFO = "glinfo.pb";
    public static final String DATA_STORE_IDFI = "idfi.pb";
    public static final String DATA_STORE_PRIVACY = "privacy.pb";
    public static final String DATA_STORE_PRIVACY_FSM = "privacy_fsm.pb";
    public static final String DATA_STORE_UNIVERSAL_REQUEST = "universal_request.pb";
    public static final String DEV_CONSENT_PRIVACY_RULES = "dev_consent_privacy_rules";
    public static final String GATEWAY_HOST = "gateway.unityads.unity3d.com";
    public static final int GATEWAY_PORT = 443;
    public static final long HTTP_CACHE_DISK_SIZE = 0x500000L;
    public static final long HTTP_CLIENT_FETCH_TIMEOUT = 500L;
    public static final ServiceProvider INSTANCE;
    public static final String LEGACY_PRIVACY_RULES = "legacy_privacy_rules";
    public static final String NAMED_AD_REQ = "ad_req";
    public static final String NAMED_INIT_REQ = "init_req";
    public static final String NAMED_OPERATIVE_REQ = "op_event_req";
    public static final String NAMED_OTHER_REQ = "other_req";
    public static final String NAMED_SDK = "sdk";
    public static final String PREF_AUID = "supersonic_shared_preferen";
    public static final String PREF_DEFAULT = "default-migration";
    public static final String PREF_GL_INFO = "glinfo";
    public static final String PREF_IDFI = "unityads-installinfo";
    private static final IServicesRegistry serviceRegistry;

    static {
        ServiceProvider serviceProvider;
        INSTANCE = serviceProvider = new ServiceProvider();
        serviceRegistry = serviceProvider.initialize();
    }

    private ServiceProvider() {
    }

    public static final /* synthetic */ Object access$buildNetworkClient(ServiceProvider serviceProvider, Context context, ISDKDispatchers iSDKDispatchers, Continuation continuation) {
        return serviceProvider.buildNetworkClient(context, iSDKDispatchers, (Continuation<? super HttpClient>)continuation);
    }

    public static final /* synthetic */ AdRepository access$provideAdRepository(ServiceProvider serviceProvider) {
        return serviceProvider.provideAdRepository();
    }

    public static final /* synthetic */ GetRequestPolicy access$provideAdRequestPolicy(ServiceProvider serviceProvider, SessionRepository sessionRepository) {
        return serviceProvider.provideAdRequestPolicy(sessionRepository);
    }

    public static final /* synthetic */ AndroidWebViewClient access$provideAndroidWebViewClient(ServiceProvider serviceProvider) {
        return serviceProvider.provideAndroidWebViewClient();
    }

    public static final /* synthetic */ DataMigration access$provideAuidDataMigration(ServiceProvider serviceProvider, Context context) {
        return serviceProvider.provideAuidDataMigration(context);
    }

    public static final /* synthetic */ DataStore access$provideAuidDataStore(ServiceProvider serviceProvider, Context context, ISDKDispatchers iSDKDispatchers, DataMigration dataMigration) {
        return serviceProvider.provideAuidDataStore(context, iSDKDispatchers, (DataMigration<ByteStringStoreOuterClass.ByteStringStore>)dataMigration);
    }

    public static final /* synthetic */ ByteStringDataSource access$provideByteStringDataSource(ServiceProvider serviceProvider, DataStore dataStore) {
        return serviceProvider.provideByteStringDataSource((DataStore<ByteStringStoreOuterClass.ByteStringStore>)dataStore);
    }

    public static final /* synthetic */ CampaignStateRepository access$provideCampaignStateRepository(ServiceProvider serviceProvider, GetSharedDataTimestamps getSharedDataTimestamps) {
        return serviceProvider.provideCampaignStateRepository(getSharedDataTimestamps);
    }

    public static final /* synthetic */ DataMigration access$provideDefaultDataMigration(ServiceProvider serviceProvider) {
        return serviceProvider.provideDefaultDataMigration();
    }

    public static final /* synthetic */ NativeConfigurationOuterClass.NativeConfiguration access$provideDefaultNativeConfiguration(ServiceProvider serviceProvider) {
        return serviceProvider.provideDefaultNativeConfiguration();
    }

    public static final /* synthetic */ DeviceInfoRepository access$provideDeviceInfoRepository(ServiceProvider serviceProvider, StaticDeviceInfoDataSource staticDeviceInfoDataSource, DynamicDeviceInfoDataSource dynamicDeviceInfoDataSource, PrivacyDeviceInfoDataSource privacyDeviceInfoDataSource) {
        return serviceProvider.provideDeviceInfoRepository(staticDeviceInfoDataSource, dynamicDeviceInfoDataSource, privacyDeviceInfoDataSource);
    }

    public static final /* synthetic */ DiagnosticEventObserver access$provideDiagnosticEventObserver(ServiceProvider serviceProvider, GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, GetDiagnosticEventBatchRequest getDiagnosticEventBatchRequest, ISDKDispatchers iSDKDispatchers, DiagnosticEventRepository diagnosticEventRepository, UniversalRequestDataSource universalRequestDataSource, BackgroundWorker backgroundWorker) {
        return serviceProvider.provideDiagnosticEventObserver(getUniversalRequestForPayLoad, getDiagnosticEventBatchRequest, iSDKDispatchers, diagnosticEventRepository, universalRequestDataSource, backgroundWorker);
    }

    public static final /* synthetic */ DynamicDeviceInfoDataSource access$provideDynamicDeviceInfoDataSource(ServiceProvider serviceProvider, Context context, LifecycleCache lifecycleCache) {
        return serviceProvider.provideDynamicDeviceInfoDataSource(context, lifecycleCache);
    }

    public static final /* synthetic */ ExecuteAdViewerRequest access$provideExecuteAdViewerRequest(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, HttpClient httpClient) {
        return serviceProvider.provideExecuteAdViewerRequest(iSDKDispatchers, httpClient);
    }

    public static final /* synthetic */ DataMigration access$provideFetchGLInfoDataMigration(ServiceProvider serviceProvider, GetOpenGLRendererInfo getOpenGLRendererInfo) {
        return serviceProvider.provideFetchGLInfoDataMigration(getOpenGLRendererInfo);
    }

    public static final /* synthetic */ DataStore access$provideGatewayCacheDataStore(ServiceProvider serviceProvider, Context context, ISDKDispatchers iSDKDispatchers) {
        return serviceProvider.provideGatewayCacheDataStore(context, iSDKDispatchers);
    }

    public static final /* synthetic */ GatewayClient access$provideGatewayClient(ServiceProvider serviceProvider, HttpClient httpClient, HandleGatewayUniversalResponse handleGatewayUniversalResponse, SendDiagnosticEvent sendDiagnosticEvent) {
        return serviceProvider.provideGatewayClient(httpClient, handleGatewayUniversalResponse, sendDiagnosticEvent);
    }

    public static final /* synthetic */ GetAdDataRefreshRequest access$provideGetAdDataRefreshRequest(ServiceProvider serviceProvider, GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, CampaignStateRepository campaignStateRepository) {
        return serviceProvider.provideGetAdDataRefreshRequest(getUniversalRequestForPayLoad, sessionRepository, deviceInfoRepository, campaignStateRepository);
    }

    public static final /* synthetic */ GetAdRequest access$provideGetAdRequest(ServiceProvider serviceProvider, GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, CampaignStateRepository campaignStateRepository) {
        return serviceProvider.provideGetAdRequest(getUniversalRequestForPayLoad, sessionRepository, deviceInfoRepository, campaignStateRepository);
    }

    public static final /* synthetic */ HandleAndroidInvocationsUseCase access$provideGetAndroidExposureUseCase(ServiceProvider serviceProvider, GetAndroidAdPlayerContext getAndroidAdPlayerContext, GetOperativeEventApi getOperativeEventApi, Refresh refresh, HandleOpenUrl handleOpenUrl, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, CampaignStateRepository campaignStateRepository, SendPrivacyUpdateRequest sendPrivacyUpdateRequest, SendDiagnosticEvent sendDiagnosticEvent) {
        return serviceProvider.provideGetAndroidExposureUseCase(getAndroidAdPlayerContext, getOperativeEventApi, refresh, handleOpenUrl, sessionRepository, deviceInfoRepository, campaignStateRepository, sendPrivacyUpdateRequest, sendDiagnosticEvent);
    }

    public static final /* synthetic */ GetClientInfo access$provideGetClientInfo(ServiceProvider serviceProvider, SessionRepository sessionRepository, MediationRepository mediationRepository) {
        return serviceProvider.provideGetClientInfo(sessionRepository, mediationRepository);
    }

    public static final /* synthetic */ GetInitializationCompletedRequest access$provideGetInitializationCompletedRequest(ServiceProvider serviceProvider, GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, DeviceInfoRepository deviceInfoRepository) {
        return serviceProvider.provideGetInitializationCompletedRequest(getUniversalRequestForPayLoad, deviceInfoRepository);
    }

    public static final /* synthetic */ GetInitializationRequest access$provideGetInitializationRequest(ServiceProvider serviceProvider, GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, GetClientInfo getClientInfo, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, LegacyUserConsentRepository legacyUserConsentRepository) {
        return serviceProvider.provideGetInitializationRequest(getUniversalRequestForPayLoad, getClientInfo, sessionRepository, deviceInfoRepository, legacyUserConsentRepository);
    }

    public static final /* synthetic */ GetOpenGLRendererInfo access$provideGetOpenGLRendererInfo(ServiceProvider serviceProvider, SessionRepository sessionRepository) {
        return serviceProvider.provideGetOpenGLRendererInfo(sessionRepository);
    }

    public static final /* synthetic */ GetSharedDataTimestamps access$provideGetSharedDataTimestamps(ServiceProvider serviceProvider) {
        return serviceProvider.provideGetSharedDataTimestamps();
    }

    public static final /* synthetic */ GetUniversalRequestForPayLoad access$provideGetUniversalRequestForPayLoad(ServiceProvider serviceProvider, GetUniversalRequestSharedData getUniversalRequestSharedData) {
        return serviceProvider.provideGetUniversalRequestForPayLoad(getUniversalRequestSharedData);
    }

    public static final /* synthetic */ GetUniversalRequestSharedData access$provideGetUniversalRequestSharedData(ServiceProvider serviceProvider, GetSharedDataTimestamps getSharedDataTimestamps, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository, DeveloperConsentRepository developerConsentRepository) {
        return serviceProvider.provideGetUniversalRequestSharedData(getSharedDataTimestamps, sessionRepository, deviceInfoRepository, developerConsentRepository);
    }

    public static final /* synthetic */ GetWebViewBridgeUseCase access$provideGetWebViewBridgeUseCase(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers) {
        return serviceProvider.provideGetWebViewBridgeUseCase(iSDKDispatchers);
    }

    public static final /* synthetic */ AndroidGetWebViewContainerUseCase access$provideGetWebViewContainerUseCase(ServiceProvider serviceProvider, Context context, AndroidWebViewClient androidWebViewClient, SendWebViewClientErrorDiagnostics sendWebViewClientErrorDiagnostics) {
        return serviceProvider.provideGetWebViewContainerUseCase(context, androidWebViewClient, sendWebViewClientErrorDiagnostics);
    }

    public static final /* synthetic */ DataStore access$provideGlInfoDataStore(ServiceProvider serviceProvider, Context context, ISDKDispatchers iSDKDispatchers, DataMigration dataMigration) {
        return serviceProvider.provideGlInfoDataStore(context, iSDKDispatchers, (DataMigration<ByteStringStoreOuterClass.ByteStringStore>)dataMigration);
    }

    public static final /* synthetic */ HandleGatewayAdResponse access$provideHandleGatewayAdResponse(ServiceProvider serviceProvider, AdRepository adRepository, AndroidGetWebViewContainerUseCase androidGetWebViewContainerUseCase, GetWebViewBridgeUseCase getWebViewBridgeUseCase, ISDKDispatchers iSDKDispatchers, DeviceInfoRepository deviceInfoRepository, HandleAndroidInvocationsUseCase handleAndroidInvocationsUseCase, SessionRepository sessionRepository, CampaignStateRepository campaignStateRepository, ExecuteAdViewerRequest executeAdViewerRequest, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi) {
        return serviceProvider.provideHandleGatewayAdResponse(adRepository, androidGetWebViewContainerUseCase, getWebViewBridgeUseCase, iSDKDispatchers, deviceInfoRepository, handleAndroidInvocationsUseCase, sessionRepository, campaignStateRepository, executeAdViewerRequest, sendDiagnosticEvent, getOperativeEventApi);
    }

    public static final /* synthetic */ HandleGatewayInitializationResponse access$provideHandleGatewayInitializationResponse(ServiceProvider serviceProvider, TriggerInitializationCompletedRequest triggerInitializationCompletedRequest, SessionRepository sessionRepository, CoroutineScope coroutineScope) {
        return serviceProvider.provideHandleGatewayInitializationResponse(triggerInitializationCompletedRequest, sessionRepository, coroutineScope);
    }

    public static final /* synthetic */ HandleGatewayUniversalResponse access$provideHandleGatewayUniversalResponse(ServiceProvider serviceProvider, SessionRepository sessionRepository, DeviceInfoRepository deviceInfoRepository) {
        return serviceProvider.provideHandleGatewayUniversalResponse(sessionRepository, deviceInfoRepository);
    }

    public static final /* synthetic */ HttpClient access$provideHttpClient(ServiceProvider serviceProvider, ConfigFileFromLocalStorage configFileFromLocalStorage, AlternativeFlowReader alternativeFlowReader, ISDKDispatchers iSDKDispatchers, SendDiagnosticEvent sendDiagnosticEvent, Context context) {
        return serviceProvider.provideHttpClient(configFileFromLocalStorage, alternativeFlowReader, iSDKDispatchers, sendDiagnosticEvent, context);
    }

    public static final /* synthetic */ DataMigration access$provideIdfiDataMigration(ServiceProvider serviceProvider, Context context) {
        return serviceProvider.provideIdfiDataMigration(context);
    }

    public static final /* synthetic */ DataStore access$provideIdfiDataStore(ServiceProvider serviceProvider, Context context, ISDKDispatchers iSDKDispatchers, DataMigration dataMigration, DataMigration dataMigration2) {
        return serviceProvider.provideIdfiDataStore(context, iSDKDispatchers, (DataMigration<ByteStringStoreOuterClass.ByteStringStore>)dataMigration, (DataMigration<ByteStringStoreOuterClass.ByteStringStore>)dataMigration2);
    }

    public static final /* synthetic */ GetRequestPolicy access$provideInitRequestPolicy(ServiceProvider serviceProvider, SessionRepository sessionRepository) {
        return serviceProvider.provideInitRequestPolicy(sessionRepository);
    }

    public static final /* synthetic */ InitializeBoldSDK access$provideInitializeBoldSDK(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, GetInitializationRequest getInitializationRequest, GetRequestPolicy getRequestPolicy, HandleGatewayInitializationResponse handleGatewayInitializationResponse, GatewayClient gatewayClient, SessionRepository sessionRepository, EventObservers eventObservers, TriggerInitializeListener triggerInitializeListener, SendDiagnosticEvent sendDiagnosticEvent, DiagnosticEventRepository diagnosticEventRepository, DeviceInfoRepository deviceInfoRepository, com.unity3d.ads.core.data.manager.StorageManager storageManager, SDKPropertiesManager sDKPropertiesManager) {
        return serviceProvider.provideInitializeBoldSDK(iSDKDispatchers, getInitializationRequest, getRequestPolicy, handleGatewayInitializationResponse, gatewayClient, sessionRepository, eventObservers, triggerInitializeListener, sendDiagnosticEvent, diagnosticEventRepository, deviceInfoRepository, storageManager, sDKPropertiesManager);
    }

    public static final /* synthetic */ JsonStorage access$provideJsonStorage(ServiceProvider serviceProvider, StorageManager.StorageType storageType) {
        return serviceProvider.provideJsonStorage(storageType);
    }

    public static final /* synthetic */ LegacyLoadUseCase access$provideLegacyLoadUseCase(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, Load load2, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, SessionRepository sessionRepository) {
        return serviceProvider.provideLegacyLoadUseCase(iSDKDispatchers, load2, adRepository, sendDiagnosticEvent, sessionRepository);
    }

    public static final /* synthetic */ LegacyShowUseCase access$provideLegacyShowUseCase(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, Show show2, AdRepository adRepository, SendDiagnosticEvent sendDiagnosticEvent, GetOperativeEventApi getOperativeEventApi, SessionRepository sessionRepository) {
        return serviceProvider.provideLegacyShowUseCase(iSDKDispatchers, show2, adRepository, sendDiagnosticEvent, getOperativeEventApi, sessionRepository);
    }

    public static final /* synthetic */ LifecycleCache access$provideLifeCycleCache(ServiceProvider serviceProvider) {
        return serviceProvider.provideLifeCycleCache();
    }

    public static final /* synthetic */ Load access$provideLoad(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, GetAdRequest getAdRequest, GetRequestPolicy getRequestPolicy, HandleGatewayAdResponse handleGatewayAdResponse, SessionRepository sessionRepository, GatewayClient gatewayClient, AdRepository adRepository) {
        return serviceProvider.provideLoad(iSDKDispatchers, getAdRequest, getRequestPolicy, handleGatewayAdResponse, sessionRepository, gatewayClient, adRepository);
    }

    public static final /* synthetic */ MediationDataSource access$provideMediationDataSource(ServiceProvider serviceProvider, JsonStorage jsonStorage) {
        return serviceProvider.provideMediationDataSource(jsonStorage);
    }

    public static final /* synthetic */ MediationRepository access$provideMediationRepository(ServiceProvider serviceProvider, MediationDataSource mediationDataSource) {
        return serviceProvider.provideMediationRepository(mediationDataSource);
    }

    public static final /* synthetic */ OperativeEventObserver access$provideOperativeEventObserver(ServiceProvider serviceProvider, GetUniversalRequestForPayLoad getUniversalRequestForPayLoad, ISDKDispatchers iSDKDispatchers, OperativeEventRepository operativeEventRepository, UniversalRequestDataSource universalRequestDataSource, BackgroundWorker backgroundWorker) {
        return serviceProvider.provideOperativeEventObserver(getUniversalRequestForPayLoad, iSDKDispatchers, operativeEventRepository, universalRequestDataSource, backgroundWorker);
    }

    public static final /* synthetic */ GetRequestPolicy access$provideOperativeEventRequestPolicy(ServiceProvider serviceProvider, SessionRepository sessionRepository) {
        return serviceProvider.provideOperativeEventRequestPolicy(sessionRepository);
    }

    public static final /* synthetic */ GetRequestPolicy access$provideOtherRequestPolicy(ServiceProvider serviceProvider, SessionRepository sessionRepository) {
        return serviceProvider.provideOtherRequestPolicy(sessionRepository);
    }

    public static final /* synthetic */ PrivacyDeviceInfoDataSource access$providePrivacyDeviceInfoDataSource(ServiceProvider serviceProvider, Context context) {
        return serviceProvider.providePrivacyDeviceInfoDataSource(context);
    }

    public static final /* synthetic */ DataStore access$providePrivacyFsmDataStore(ServiceProvider serviceProvider, Context context, ISDKDispatchers iSDKDispatchers) {
        return serviceProvider.providePrivacyFsmDataStore(context, iSDKDispatchers);
    }

    public static final /* synthetic */ Refresh access$provideRefresh(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, GetAdDataRefreshRequest getAdDataRefreshRequest, GetRequestPolicy getRequestPolicy, GatewayClient gatewayClient) {
        return serviceProvider.provideRefresh(iSDKDispatchers, getAdDataRefreshRequest, getRequestPolicy, gatewayClient);
    }

    public static final /* synthetic */ ISDKDispatchers access$provideSDKDispatchers(ServiceProvider serviceProvider) {
        return serviceProvider.provideSDKDispatchers();
    }

    public static final /* synthetic */ CoroutineExceptionHandler access$provideSDKErrorHandler(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, AlternativeFlowReader alternativeFlowReader, SendDiagnosticEvent sendDiagnosticEvent, SDKMetricsSender sDKMetricsSender) {
        return serviceProvider.provideSDKErrorHandler(iSDKDispatchers, alternativeFlowReader, sendDiagnosticEvent, sDKMetricsSender);
    }

    public static final /* synthetic */ SDKMetricsSender access$provideSDKMetricSender(ServiceProvider serviceProvider) {
        return serviceProvider.provideSDKMetricSender();
    }

    public static final /* synthetic */ CoroutineScope access$provideSDKScope(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, CoroutineExceptionHandler coroutineExceptionHandler) {
        return serviceProvider.provideSDKScope(iSDKDispatchers, coroutineExceptionHandler);
    }

    public static final /* synthetic */ SendWebViewClientErrorDiagnostics access$provideSendWebViewClientErrorDiagnostics(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers, SendDiagnosticEvent sendDiagnosticEvent) {
        return serviceProvider.provideSendWebViewClientErrorDiagnostics(iSDKDispatchers, sendDiagnosticEvent);
    }

    public static final /* synthetic */ SessionRepository access$provideSessionRepository(ServiceProvider serviceProvider, ByteStringDataSource byteStringDataSource, ByteStringDataSource byteStringDataSource2, ByteStringDataSource byteStringDataSource3, NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration) {
        return serviceProvider.provideSessionRepository(byteStringDataSource, byteStringDataSource2, byteStringDataSource3, nativeConfiguration);
    }

    public static final /* synthetic */ Show access$provideShow(ServiceProvider serviceProvider, AdRepository adRepository, GameServerIdReader gameServerIdReader) {
        return serviceProvider.provideShow(adRepository, gameServerIdReader);
    }

    public static final /* synthetic */ StaticDeviceInfoDataSource access$provideStaticDeviceInfoDataSource(ServiceProvider serviceProvider, Context context, ByteStringDataSource byteStringDataSource, ByteStringDataSource byteStringDataSource2, ByteStringDataSource byteStringDataSource3, AnalyticsDataSource analyticsDataSource) {
        return serviceProvider.provideStaticDeviceInfoDataSource(context, byteStringDataSource, byteStringDataSource2, byteStringDataSource3, analyticsDataSource);
    }

    public static final /* synthetic */ TriggerInitializationCompletedRequest access$provideTriggerInitializationCompletedRequest(ServiceProvider serviceProvider, GetInitializationCompletedRequest getInitializationCompletedRequest, GetRequestPolicy getRequestPolicy, GatewayClient gatewayClient) {
        return serviceProvider.provideTriggerInitializationCompletedRequest(getInitializationCompletedRequest, getRequestPolicy, gatewayClient);
    }

    public static final /* synthetic */ TriggerInitializeListener access$provideTriggerInitializeListener(ServiceProvider serviceProvider, ISDKDispatchers iSDKDispatchers) {
        return serviceProvider.provideTriggerInitializeListener(iSDKDispatchers);
    }

    public static final /* synthetic */ UniversalRequestDataSource access$provideUniversalRequestDataSource(ServiceProvider serviceProvider, DataStore dataStore) {
        return serviceProvider.provideUniversalRequestDataSource((DataStore<UniversalRequestStoreOuterClass.UniversalRequestStore>)dataStore);
    }

    public static final /* synthetic */ DataStore access$provideUniversalRequestDataStore(ServiceProvider serviceProvider, Context context, ISDKDispatchers iSDKDispatchers) {
        return serviceProvider.provideUniversalRequestDataStore(context, iSDKDispatchers);
    }

    public static final /* synthetic */ DataStore access$provideUserConsentDataStore(ServiceProvider serviceProvider, Context context, ISDKDispatchers iSDKDispatchers) {
        return serviceProvider.provideUserConsentDataStore(context, iSDKDispatchers);
    }

    private final Object buildNetworkClient(Context context, ISDKDispatchers iSDKDispatchers, Continuation<? super HttpClient> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CancellableContinuation cancellableContinuation = (CancellableContinuation)cancellableContinuationImpl;
        CronetProviderInstaller.installProvider((Context)context).addOnCompleteListener(}
    java.lang.IllegalStateException: Inner class got unexpected class file - revert this change
    
    