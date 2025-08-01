/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.AnalyticsClient
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.HashMap
 *  java.util.Map
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads;

import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 $2\u00060\u0001j\u0002`\u0002:\u0001$BO\b\u0004\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b\u00a2\u0006\u0002\u0010\fJ\n\u0010\u001b\u001a\u0004\u0018\u00010\bH\u0016J\r\u0010\u001c\u001a\u00020\u0000H\u0000\u00a2\u0006\u0002\b\u001dJ\r\u0010\u001e\u001a\u00020\u001fH\u0000\u00a2\u0006\u0002\b J\u0017\u0010\u0012\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0000\u00a2\u0006\u0002\b!J\u0017\u0010\u0016\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0000\u00a2\u0006\u0002\b\"J\u0017\u0010\u001a\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0000\u00a2\u0006\u0002\b#R\u0011\u0010\r\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\n\u001a\u0004\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0011\"\u0004\b\u001a\u0010\u0013\u0082\u0001\u0013%&'()*+,-./01234567\u00a8\u00068"}, d2={"Lcom/vungle/ads/VungleError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorCode", "", "loggableReason", "Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;", "errorMessage", "", "placementId", "creativeId", "eventId", "(Ljava/lang/Integer;Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "code", "getCode", "()I", "getCreativeId", "()Ljava/lang/String;", "setCreativeId", "(Ljava/lang/String;)V", "getErrorMessage", "getEventId", "setEventId", "getLoggableReason", "()Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;", "getPlacementId", "setPlacementId", "getLocalizedMessage", "logError", "logError$vungle_ads_release", "logErrorNoReturnValue", "", "logErrorNoReturnValue$vungle_ads_release", "setCreativeId$vungle_ads_release", "setEventId$vungle_ads_release", "setPlacementId$vungle_ads_release", "Companion", "Lcom/vungle/ads/AdExpiredError;", "Lcom/vungle/ads/AdExpiredOnPlayError;", "Lcom/vungle/ads/AdNotLoadedCantPlay;", "Lcom/vungle/ads/ConcurrentPlaybackUnsupported;", "Lcom/vungle/ads/ConfigurationError;", "Lcom/vungle/ads/ConfigurationResponseError;", "Lcom/vungle/ads/InternalError;", "Lcom/vungle/ads/InvalidAdState;", "Lcom/vungle/ads/InvalidAppId;", "Lcom/vungle/ads/MraidJsError;", "Lcom/vungle/ads/NetworkPermissionsNotGranted;", "Lcom/vungle/ads/NetworkUnreachable;", "Lcom/vungle/ads/OutOfMemory;", "Lcom/vungle/ads/SdkAlreadyInitialized;", "Lcom/vungle/ads/SdkInitializationInProgress;", "Lcom/vungle/ads/SdkNotInitialized;", "Lcom/vungle/ads/SdkVersionTooLow;", "Lcom/vungle/ads/ServerRetryError;", "Lcom/vungle/ads/UnknownConfigurationError;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public abstract class VungleError
extends Exception {
    public static final int AD_ALREADY_FAILED = 206;
    public static final int AD_ALREADY_LOADED = 204;
    public static final int AD_CLOSED_MISSING_HEARTBEAT = 318;
    public static final int AD_CLOSED_TEMPLATE_ERROR = 317;
    public static final int AD_CONSUMED = 202;
    public static final int AD_EXPIRED = 304;
    public static final int AD_EXPIRED_ON_PLAY = 307;
    public static final int AD_FAILED_TO_DOWNLOAD = 10011;
    public static final int AD_HTML_FAILED_TO_LOAD = 310;
    public static final int AD_IS_LOADING = 203;
    public static final int AD_IS_PLAYING = 205;
    public static final int AD_LOAD_FAIL_RETRY_AFTER = 221;
    public static final int AD_MARKUP_INVALID = 10040;
    public static final int AD_NOT_LOADED = 210;
    public static final int AD_RENDER_NETWORK_ERROR = 10038;
    public static final int AD_RESPONSE_EMPTY = 215;
    public static final int AD_RESPONSE_INVALID_TEMPLATE_TYPE = 216;
    public static final int AD_RESPONSE_RETRY_AFTER = 220;
    public static final int AD_RESPONSE_TIMED_OUT = 217;
    public static final int AD_UNABLE_TO_PLAY = 10010;
    public static final int AD_WIN_NOTIFICATION_ERROR = 308;
    public static final int ALREADY_INITIALIZED = 4;
    public static final int ALREADY_PLAYING_ANOTHER_AD = 10015;
    public static final int API_FAILED_STATUS_CODE = 104;
    public static final int API_REQUEST_ERROR = 101;
    public static final int API_RESPONSE_DATA_ERROR = 102;
    public static final int API_RESPONSE_DECODE_ERROR = 103;
    public static final int ASSET_DOWNLOAD_ERROR = 10024;
    public static final int ASSET_FAILED_INSUFFICIENT_SPACE = 126;
    public static final int ASSET_FAILED_MAX_SPACE_EXCEEDED = 127;
    public static final int ASSET_FAILED_STATUS_CODE = 117;
    public static final int ASSET_FAILED_TO_DELETE = 309;
    public static final int ASSET_REQUEST_ERROR = 112;
    public static final int ASSET_RESPONSE_DATA_ERROR = 113;
    public static final int ASSET_WRITE_ERROR = 114;
    public static final int BANNER_VIEW_INVALID_SIZE = 500;
    public static final int CONCURRENT_PLAYBACK_UNSUPPORTED = 400;
    public static final int CONFIGURATION_ERROR = 10003;
    public static final int CREATIVE_ERROR = 10041;
    public static final int CURRENTLY_INITIALIZING = 3;
    public static final Companion Companion = new Companion(null);
    public static final int DEEPLINK_OPEN_FAILED = 312;
    public static final int DEFAULT = 10000;
    public static final int EMPTY_TPAT_ERROR = 129;
    public static final int EVALUATE_JAVASCRIPT_FAILED = 313;
    private static final Map<Integer, String> EXCEPTION_CODE_TO_MESSAGE_MAP;
    public static final int GENERATE_JSON_DATA_ERROR = 316;
    public static final int GZIP_ENCODE_ERROR = 116;
    public static final int HEARTBEAT_ERROR = 10043;
    public static final int INVALID_ADS_ENDPOINT = 122;
    public static final int INVALID_ADUNIT_BID_PAYLOAD = 213;
    public static final int INVALID_AD_STATE = 10042;
    public static final int INVALID_APP_ID = 2;
    public static final int INVALID_ASSET_URL = 111;
    public static final int INVALID_BID_PAYLOAD = 208;
    public static final int INVALID_CONFIG_RESPONSE = 135;
    public static final int INVALID_CTA_URL = 110;
    public static final int INVALID_EVENT_ID_ERROR = 200;
    public static final int INVALID_GZIP_BID_PAYLOAD = 214;
    public static final int INVALID_IFA_STATUS = 302;
    public static final int INVALID_INDEX_URL = 115;
    public static final int INVALID_JSON_BID_PAYLOAD = 209;
    public static final int INVALID_LOG_ERROR_ENDPOINT = 124;
    public static final int INVALID_METRICS_ENDPOINT = 125;
    public static final int INVALID_PLACEMENT_ID = 201;
    public static final int INVALID_REQUEST_BUILDER_ERROR = 106;
    public static final int INVALID_RI_ENDPOINT = 123;
    public static final int INVALID_SIZE = 10028;
    public static final int INVALID_TEMPLATE_URL = 105;
    public static final int INVALID_TPAT_KEY = 128;
    public static final int JSON_ENCODE_ERROR = 119;
    public static final int JSON_PARAMS_ENCODE_ERROR = 315;
    public static final int LINK_COMMAND_OPEN_FAILED = 314;
    public static final int MRAID_BRIDGE_ERROR = 305;
    public static final int MRAID_DOWNLOAD_JS_ERROR = 130;
    public static final int MRAID_ERROR = 301;
    public static final int MRAID_JS_CALL_EMPTY = 311;
    public static final int MRAID_JS_COPY_FAILED = 219;
    public static final int MRAID_JS_DOES_NOT_EXIST = 218;
    public static final int MRAID_JS_WRITE_FAILED = 131;
    public static final int NATIVE_ASSET_ERROR = 600;
    public static final int NETWORK_ERROR = 10020;
    public static final int NETWORK_PERMISSIONS_NOT_GRANTED = 10034;
    public static final int NETWORK_TIMEOUT = 10047;
    public static final int NETWORK_UNREACHABLE = 10033;
    public static final int NO_SERVE = 10001;
    public static final int NO_SPACE_TO_DOWNLOAD_ASSETS = 10019;
    public static final int OMSDK_COPY_ERROR = 2003;
    public static final int OMSDK_DOWNLOAD_JS_ERROR = 132;
    public static final int OMSDK_JS_WRITE_FAILED = 133;
    public static final int OPERATION_ONGOING = 10008;
    public static final int OUT_OF_MEMORY = 3001;
    public static final int PLACEMENT_NOT_FOUND = 10013;
    public static final int PLACEMENT_SLEEP = 212;
    public static final int PROTOBUF_SERIALIZATION_ERROR = 118;
    public static final int REACHABILITY_INITIALIZATION_FAILED = 2005;
    public static final int SDK_NOT_INITIALIZED = 6;
    public static final int SDK_VERSION_BELOW_REQUIRED_VERSION = 10035;
    public static final int SERVER_RETRY_ERROR = 10014;
    public static final int STORE_KIT_LOAD_ERROR = 2002;
    public static final int STORE_OVERLAY_LOAD_ERROR = 2004;
    public static final int STORE_REGION_CODE_ERROR = 134;
    public static final int TEMPLATE_UNZIP_ERROR = 109;
    public static final int TPAT_ERROR = 121;
    public static final int TYPE_NOT_MATCH = 10045;
    public static final int UNKNOWN_ERROR = 0;
    public static final int UNKNOWN_RADIO_ACCESS_TECHNOLOGY = 2006;
    public static final int UNRECOGNIZED = -1;
    public static final int USER_AGENT_ERROR = 7;
    public static final int VUNGLE_NOT_INITIALIZED = 10009;
    public static final int WEBVIEW_RENDER_UNRESPONSIVE = 10032;
    public static final int WEB_CRASH = 10031;
    public static final int WEB_VIEW_FAILED_NAVIGATION = 2001;
    public static final int WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE = 2000;
    private final int code;
    private String creativeId;
    private final String errorMessage;
    private String eventId;
    private final Sdk.SDKError.Reason loggableReason;
    private String placementId;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)10000, (Object)"");
        hashMap.put((Object)10003, (Object)"Configuration Error Occurred. Please check your appID and placementIDs, and try again when network connectivity is available.");
        hashMap.put((Object)10001, (Object)"No advertisements are available for your current bid. Please try again later.");
        hashMap.put((Object)0, (Object)"Unknown Error Occurred.");
        hashMap.put((Object)304, (Object)"The advertisement in the cache has expired and can no longer be played. Please load another ad");
        hashMap.put((Object)10008, (Object)"There is already an ongoing operation for the action you requested. Please wait until the operation finished before starting another.");
        hashMap.put((Object)10009, (Object)"Vungle is not initialized/no longer initialized. Please call Vungle.init() to reinitialize.");
        hashMap.put((Object)10010, (Object)"Unable to play advertisement");
        hashMap.put((Object)10011, (Object)"Advertisement failed to download");
        hashMap.put((Object)10013, (Object)"Placement is not valid");
        hashMap.put((Object)10014, (Object)"Remote Server responded with http Retry-After, SDK will retry this request.");
        hashMap.put((Object)10015, (Object)"Vungle is already playing different ad.");
        hashMap.put((Object)10019, (Object)"There is not enough file system size on a device to download assets for an ad.");
        hashMap.put((Object)10020, (Object)"Network error. Try again later");
        hashMap.put((Object)10024, (Object)"Assets download failed.");
        hashMap.put((Object)10028, (Object)"Ad size is invalid");
        hashMap.put((Object)10031, (Object)"Android web view has crashed");
        hashMap.put((Object)10032, (Object)"Android web view render became unresponsive, please clean-up your Webview process if any");
        hashMap.put((Object)10033, (Object)"Network error. Please check if network is available and permission for network access is granted.");
        hashMap.put((Object)10034, (Object)"Network permissions not granted. Please check manifest for android.permission.INTERNET and android.permission.ACCESS_NETWORK_STATE");
        hashMap.put((Object)10035, (Object)"The SDK minimum version should not be overridden. Will not work as expected.");
        hashMap.put((Object)10038, (Object)"Ad rendering failed due to network connectivity issue");
        hashMap.put((Object)3001, (Object)"Out of memory");
        hashMap.put((Object)10040, (Object)"Invalid ad markup");
        hashMap.put((Object)10041, (Object)"Creative error occurred");
        hashMap.put((Object)10042, (Object)"Invalid ad state ");
        hashMap.put((Object)10043, (Object)"Heartbeat not received within a valid time window");
        hashMap.put((Object)2, (Object)"App id is invalid.");
        hashMap.put((Object)10045, (Object)"Ad type does not match with placement type.");
        hashMap.put((Object)400, (Object)"Concurrent playback not supported");
        hashMap.put((Object)10047, (Object)"Request timeout.");
        hashMap.put((Object)130, (Object)"Failed to download mraid js.");
        hashMap.put((Object)113, (Object)"Server returned an unexpected response object or failed to load the downloaded data.");
        EXCEPTION_CODE_TO_MESSAGE_MAP = (Map)hashMap;
    }

    private VungleError(Integer n, Sdk.SDKError.Reason reason, String string, String string2, String string3, String string4) {
        String string5;
        int n2;
        int n3 = 10000;
        if (string == null) {
            Companion companion = Companion;
            int n4 = n != null ? n : 10000;
            string5 = companion.getLocalizedMessage(n4);
        } else {
            string5 = string;
        }
        super(string5);
        this.loggableReason = reason;
        this.placementId = string2;
        this.creativeId = string3;
        this.eventId = string4;
        if (n != null) {
            n2 = n;
        } else {
            Intrinsics.checkNotNull((Object)((Object)reason));
            n2 = reason.getNumber();
        }
        this.code = n2;
        if (string == null) {
            Companion companion = Companion;
            if (n != null) {
                n3 = n;
            }
            string = companion.getLocalizedMessage(n3);
        }
        this.errorMessage = string;
    }

    public /* synthetic */ VungleError(Integer n, Sdk.SDKError.Reason reason, String string, String string2, String string3, String string4, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        Integer n3 = (n2 & 1) != 0 ? null : n;
        Sdk.SDKError.Reason reason2 = (n2 & 2) != 0 ? null : reason;
        String string5 = (n2 & 4) != 0 ? null : string;
        String string6 = (n2 & 8) != 0 ? null : string2;
        String string7 = (n2 & 16) != 0 ? null : string3;
        String string8 = (n2 & 32) != 0 ? null : string4;
        this(n3, reason2, string5, string6, string7, string8, null);
    }

    public /* synthetic */ VungleError(Integer n, Sdk.SDKError.Reason reason, String string, String string2, String string3, String string4, DefaultConstructorMarker defaultConstructorMarker) {
        this(n, reason, string, string2, string3, string4);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getCreativeId() {
        return this.creativeId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getEventId() {
        return this.eventId;
    }

    public String getLocalizedMessage() {
        return this.errorMessage;
    }

    public final Sdk.SDKError.Reason getLoggableReason() {
        return this.loggableReason;
    }

    public final String getPlacementId() {
        return this.placementId;
    }

    public final VungleError logError$vungle_ads_release() {
        this.logErrorNoReturnValue$vungle_ads_release();
        return this;
    }

    public final void logErrorNoReturnValue$vungle_ads_release() {
        if (this.loggableReason != null) {
            AnalyticsClient.INSTANCE.logError$vungle_ads_release(this.loggableReason, this.errorMessage, this.placementId, this.creativeId, this.eventId);
        }
    }

    public final void setCreativeId(String string) {
        this.creativeId = string;
    }

    public final VungleError setCreativeId$vungle_ads_release(String string) {
        this.creativeId = string;
        return this;
    }

    public final void setEventId(String string) {
        this.eventId = string;
    }

    public final VungleError setEventId$vungle_ads_release(String string) {
        this.eventId = string;
        return this;
    }

    public final void setPlacementId(String string) {
        this.placementId = string;
    }

    public final VungleError setPlacementId$vungle_ads_release(String string) {
        this.placementId = string;
        return this;
    }

    @Metadata(d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\bG\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010w\u001a\u0002022\u0006\u0010x\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u001a\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020201X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010M\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010O\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010Q\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010S\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010U\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010V\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010W\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010X\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010Y\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010Z\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010[\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\\\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010]\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010^\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010_\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010`\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010a\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010c\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010d\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010g\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010h\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010i\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010j\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010k\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010l\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010m\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010o\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010p\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010q\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010s\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010u\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010v\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006y"}, d2={"Lcom/vungle/ads/VungleError$Companion;", "", "()V", "AD_ALREADY_FAILED", "", "AD_ALREADY_LOADED", "AD_CLOSED_MISSING_HEARTBEAT", "AD_CLOSED_TEMPLATE_ERROR", "AD_CONSUMED", "AD_EXPIRED", "AD_EXPIRED_ON_PLAY", "AD_FAILED_TO_DOWNLOAD", "AD_HTML_FAILED_TO_LOAD", "AD_IS_LOADING", "AD_IS_PLAYING", "AD_LOAD_FAIL_RETRY_AFTER", "AD_MARKUP_INVALID", "AD_NOT_LOADED", "AD_RENDER_NETWORK_ERROR", "AD_RESPONSE_EMPTY", "AD_RESPONSE_INVALID_TEMPLATE_TYPE", "AD_RESPONSE_RETRY_AFTER", "AD_RESPONSE_TIMED_OUT", "AD_UNABLE_TO_PLAY", "AD_WIN_NOTIFICATION_ERROR", "ALREADY_INITIALIZED", "ALREADY_PLAYING_ANOTHER_AD", "API_FAILED_STATUS_CODE", "API_REQUEST_ERROR", "API_RESPONSE_DATA_ERROR", "API_RESPONSE_DECODE_ERROR", "ASSET_DOWNLOAD_ERROR", "ASSET_FAILED_INSUFFICIENT_SPACE", "ASSET_FAILED_MAX_SPACE_EXCEEDED", "ASSET_FAILED_STATUS_CODE", "ASSET_FAILED_TO_DELETE", "ASSET_REQUEST_ERROR", "ASSET_RESPONSE_DATA_ERROR", "ASSET_WRITE_ERROR", "BANNER_VIEW_INVALID_SIZE", "CONCURRENT_PLAYBACK_UNSUPPORTED", "CONFIGURATION_ERROR", "CREATIVE_ERROR", "CURRENTLY_INITIALIZING", "DEEPLINK_OPEN_FAILED", "DEFAULT", "EMPTY_TPAT_ERROR", "EVALUATE_JAVASCRIPT_FAILED", "EXCEPTION_CODE_TO_MESSAGE_MAP", "", "", "GENERATE_JSON_DATA_ERROR", "GZIP_ENCODE_ERROR", "HEARTBEAT_ERROR", "INVALID_ADS_ENDPOINT", "INVALID_ADUNIT_BID_PAYLOAD", "INVALID_AD_STATE", "INVALID_APP_ID", "INVALID_ASSET_URL", "INVALID_BID_PAYLOAD", "INVALID_CONFIG_RESPONSE", "INVALID_CTA_URL", "INVALID_EVENT_ID_ERROR", "INVALID_GZIP_BID_PAYLOAD", "INVALID_IFA_STATUS", "INVALID_INDEX_URL", "INVALID_JSON_BID_PAYLOAD", "INVALID_LOG_ERROR_ENDPOINT", "INVALID_METRICS_ENDPOINT", "INVALID_PLACEMENT_ID", "INVALID_REQUEST_BUILDER_ERROR", "INVALID_RI_ENDPOINT", "INVALID_SIZE", "INVALID_TEMPLATE_URL", "INVALID_TPAT_KEY", "JSON_ENCODE_ERROR", "JSON_PARAMS_ENCODE_ERROR", "LINK_COMMAND_OPEN_FAILED", "MRAID_BRIDGE_ERROR", "MRAID_DOWNLOAD_JS_ERROR", "MRAID_ERROR", "MRAID_JS_CALL_EMPTY", "MRAID_JS_COPY_FAILED", "MRAID_JS_DOES_NOT_EXIST", "MRAID_JS_WRITE_FAILED", "NATIVE_ASSET_ERROR", "NETWORK_ERROR", "NETWORK_PERMISSIONS_NOT_GRANTED", "NETWORK_TIMEOUT", "NETWORK_UNREACHABLE", "NO_SERVE", "NO_SPACE_TO_DOWNLOAD_ASSETS", "OMSDK_COPY_ERROR", "OMSDK_DOWNLOAD_JS_ERROR", "OMSDK_JS_WRITE_FAILED", "OPERATION_ONGOING", "OUT_OF_MEMORY", "PLACEMENT_NOT_FOUND", "PLACEMENT_SLEEP", "PROTOBUF_SERIALIZATION_ERROR", "REACHABILITY_INITIALIZATION_FAILED", "SDK_NOT_INITIALIZED", "SDK_VERSION_BELOW_REQUIRED_VERSION", "SERVER_RETRY_ERROR", "STORE_KIT_LOAD_ERROR", "STORE_OVERLAY_LOAD_ERROR", "STORE_REGION_CODE_ERROR", "TEMPLATE_UNZIP_ERROR", "TPAT_ERROR", "TYPE_NOT_MATCH", "UNKNOWN_ERROR", "UNKNOWN_RADIO_ACCESS_TECHNOLOGY", "UNRECOGNIZED", "USER_AGENT_ERROR", "VUNGLE_NOT_INITIALIZED", "WEBVIEW_RENDER_UNRESPONSIVE", "WEB_CRASH", "WEB_VIEW_FAILED_NAVIGATION", "WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE", "getLocalizedMessage", "exceptionCode", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getLocalizedMessage(int n) {
            String string = (String)EXCEPTION_CODE_TO_MESSAGE_MAP.get((Object)n);
            if (string == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unknown Exception Code: ");
                stringBuilder.append(n);
                string = stringBuilder.toString();
            }
            return string;
        }
    }

}

