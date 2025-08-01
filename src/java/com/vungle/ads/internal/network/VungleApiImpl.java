/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.AnalyticsClient
 *  com.vungle.ads.internal.model.AdPayload
 *  com.vungle.ads.internal.model.CommonRequestBody
 *  com.vungle.ads.internal.model.ConfigPayload
 *  com.vungle.ads.internal.network.Call
 *  com.vungle.ads.internal.network.OkHttpCall
 *  com.vungle.ads.internal.network.VungleApiImpl$Companion$json
 *  com.vungle.ads.internal.network.converters.EmptyResponseConverter
 *  com.vungle.ads.internal.network.converters.JsonConverter
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.reflect.KType
 *  kotlinx.serialization.KSerializer
 *  kotlinx.serialization.SerializationStrategy
 *  kotlinx.serialization.SerializersKt
 *  kotlinx.serialization.StringFormat
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonKt
 *  kotlinx.serialization.modules.SerializersModule
 *  okhttp3.Call
 *  okhttp3.Call$Factory
 *  okhttp3.HttpUrl
 *  okhttp3.HttpUrl$Builder
 *  okhttp3.HttpUrl$Companion
 *  okhttp3.MediaType
 *  okhttp3.Request
 *  okhttp3.Request$Builder
 *  okhttp3.RequestBody
 *  okhttp3.RequestBody$Companion
 */
package com.vungle.ads.internal.network;

import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.internal.model.AdPayload;
import com.vungle.ads.internal.model.CommonRequestBody;
import com.vungle.ads.internal.model.ConfigPayload;
import com.vungle.ads.internal.network.Call;
import com.vungle.ads.internal.network.OkHttpCall;
import com.vungle.ads.internal.network.VungleApi;
import com.vungle.ads.internal.network.VungleApiImpl;
import com.vungle.ads.internal.network.converters.Converter;
import com.vungle.ads.internal.network.converters.EmptyResponseConverter;
import com.vungle.ads.internal.network.converters.JsonConverter;
import dalvik.annotation.SourceDebugExtension;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.SerializersKt;
import kotlinx.serialization.StringFormat;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonKt;
import kotlinx.serialization.modules.SerializersModule;
import okhttp3.Call;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;

@SourceDebugExtension(value="SMAP\nVungleApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VungleApiImpl.kt\ncom/vungle/ads/internal/network/VungleApiImpl\n+ 2 SerialFormat.kt\nkotlinx/serialization/SerialFormatKt\n+ 3 Serializers.kt\nkotlinx/serialization/SerializersKt__SerializersKt\n+ 4 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n*L\n1#1,138:1\n113#2:139\n113#2:142\n113#2:145\n32#3:140\n32#3:143\n32#3:146\n80#4:141\n80#4:144\n80#4:147\n*S KotlinDebug\n*F\n+ 1 VungleApiImpl.kt\ncom/vungle/ads/internal/network/VungleApiImpl\n*L\n65#1:139\n79#1:142\n97#1:145\n65#1:140\n79#1:143\n97#1:146\n65#1:141\n79#1:144\n97#1:147\n*E\n")
@Metadata(d1={"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 !2\u00020\u0001:\u0001!B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J(\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J(\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u0018\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003H\u0002J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u001b\u001a\u00020\u0003H\u0016J(\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J&\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J&\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001a0\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u00020\u00058\u0001X\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\""}, d2={"Lcom/vungle/ads/internal/network/VungleApiImpl;", "Lcom/vungle/ads/internal/network/VungleApi;", "appId", "", "okHttpClient", "Lokhttp3/Call$Factory;", "(Ljava/lang/String;Lokhttp3/Call$Factory;)V", "getAppId", "()Ljava/lang/String;", "emptyResponseConverter", "Lcom/vungle/ads/internal/network/converters/EmptyResponseConverter;", "getOkHttpClient$vungle_ads_release", "()Lokhttp3/Call$Factory;", "ads", "Lcom/vungle/ads/internal/network/Call;", "Lcom/vungle/ads/internal/model/AdPayload;", "ua", "path", "body", "Lcom/vungle/ads/internal/model/CommonRequestBody;", "config", "Lcom/vungle/ads/internal/model/ConfigPayload;", "defaultBuilder", "Lokhttp3/Request$Builder;", "defaultProtoBufBuilder", "pingTPAT", "Ljava/lang/Void;", "url", "ri", "sendErrors", "requestBody", "Lokhttp3/RequestBody;", "sendMetrics", "Companion", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class VungleApiImpl
implements VungleApi {
    public static final Companion Companion = new Companion(null);
    private static final String VUNGLE_VERSION = "7.0.0";
    private static final Json json = JsonKt.Json$default(null, (Function1)Companion.json.1.INSTANCE, (int)1, null);
    private final String appId;
    private final EmptyResponseConverter emptyResponseConverter;
    private final Call.Factory okHttpClient;

    public VungleApiImpl(String string2, Call.Factory factory) {
        Intrinsics.checkNotNullParameter((Object)factory, (String)"okHttpClient");
        this.appId = string2;
        this.okHttpClient = factory;
        this.emptyResponseConverter = new EmptyResponseConverter();
    }

    private final Request.Builder defaultBuilder(String string2, String string3) {
        Request.Builder builder = new Request.Builder().url(string3).addHeader("User-Agent", string2).addHeader("Vungle-Version", VUNGLE_VERSION).addHeader("Content-Type", "application/json");
        CharSequence charSequence = this.appId;
        boolean bl = charSequence == null || charSequence.length() == 0;
        if (!bl) {
            builder.addHeader("X-Vungle-App-Id", this.appId);
        }
        return builder;
    }

    private final Request.Builder defaultProtoBufBuilder(String string2, String string3) {
        Request.Builder builder = new Request.Builder().url(string3).addHeader("User-Agent", string2).addHeader("Vungle-Version", VUNGLE_VERSION).addHeader("Content-Type", "application/x-protobuf");
        CharSequence charSequence = this.appId;
        boolean bl = charSequence == null || charSequence.length() == 0;
        if (!bl) {
            builder.addHeader("X-Vungle-App-Id", this.appId);
        }
        return builder;
    }

    @Override
    public Call<AdPayload> ads(String string2, String string3, CommonRequestBody commonRequestBody) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"ua");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"path");
        Intrinsics.checkNotNullParameter((Object)commonRequestBody, (String)"body");
        try {
            StringFormat stringFormat = (StringFormat)json;
            KSerializer kSerializer = SerializersKt.serializer((SerializersModule)stringFormat.getSerializersModule(), (KType)Reflection.typeOf(CommonRequestBody.class));
            Intrinsics.checkNotNull((Object)kSerializer, (String)"null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String string4 = stringFormat.encodeToString((SerializationStrategy)kSerializer, (Object)commonRequestBody);
            Request request = this.defaultBuilder(string2, string3).post(RequestBody.Companion.create(string4, null)).build();
            Call call = (Call)new OkHttpCall(this.okHttpClient.newCall(request), (Converter)new JsonConverter(Reflection.typeOf(AdPayload.class)));
            return call;
        }
        catch (Exception exception) {
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error with url: ");
            stringBuilder.append(string3);
            AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)analyticsClient, (int)101, (String)stringBuilder.toString(), null, null, null, (int)28, null);
            return null;
        }
    }

    @Override
    public Call<ConfigPayload> config(String string2, String string3, CommonRequestBody commonRequestBody) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"ua");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"path");
        Intrinsics.checkNotNullParameter((Object)commonRequestBody, (String)"body");
        try {
            StringFormat stringFormat = (StringFormat)json;
            KSerializer kSerializer = SerializersKt.serializer((SerializersModule)stringFormat.getSerializersModule(), (KType)Reflection.typeOf(CommonRequestBody.class));
            Intrinsics.checkNotNull((Object)kSerializer, (String)"null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String string4 = stringFormat.encodeToString((SerializationStrategy)kSerializer, (Object)commonRequestBody);
            Request request = this.defaultBuilder(string2, string3).post(RequestBody.Companion.create(string4, null)).build();
            Call call = (Call)new OkHttpCall(this.okHttpClient.newCall(request), (Converter)new JsonConverter(Reflection.typeOf(ConfigPayload.class)));
            return call;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public final String getAppId() {
        return this.appId;
    }

    public final Call.Factory getOkHttpClient$vungle_ads_release() {
        return this.okHttpClient;
    }

    @Override
    public Call<Void> pingTPAT(String string2, String string3) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"ua");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"url");
        Request request = this.defaultBuilder(string2, HttpUrl.Companion.get(string3).newBuilder().build().toString()).get().build();
        return (Call)new OkHttpCall(this.okHttpClient.newCall(request), (Converter)this.emptyResponseConverter);
    }

    @Override
    public Call<Void> ri(String string2, String string3, CommonRequestBody commonRequestBody) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"ua");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"path");
        Intrinsics.checkNotNullParameter((Object)commonRequestBody, (String)"body");
        try {
            StringFormat stringFormat = (StringFormat)json;
            KSerializer kSerializer = SerializersKt.serializer((SerializersModule)stringFormat.getSerializersModule(), (KType)Reflection.typeOf(CommonRequestBody.class));
            Intrinsics.checkNotNull((Object)kSerializer, (String)"null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            String string4 = stringFormat.encodeToString((SerializationStrategy)kSerializer, (Object)commonRequestBody);
            Request request = this.defaultBuilder(string2, string3).post(RequestBody.Companion.create(string4, null)).build();
            Call call = (Call)new OkHttpCall(this.okHttpClient.newCall(request), (Converter)this.emptyResponseConverter);
            return call;
        }
        catch (Exception exception) {
            AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Error with url: ");
            stringBuilder.append(string3);
            AnalyticsClient.logError$vungle_ads_release$default((AnalyticsClient)analyticsClient, (int)101, (String)stringBuilder.toString(), null, null, null, (int)28, null);
            return null;
        }
    }

    @Override
    public Call<Void> sendErrors(String string2, String string3, RequestBody requestBody) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"ua");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"path");
        Intrinsics.checkNotNullParameter((Object)requestBody, (String)"requestBody");
        Request request = this.defaultProtoBufBuilder(string2, HttpUrl.Companion.get(string3).newBuilder().build().toString()).post(requestBody).build();
        return (Call)new OkHttpCall(this.okHttpClient.newCall(request), (Converter)this.emptyResponseConverter);
    }

    @Override
    public Call<Void> sendMetrics(String string2, String string3, RequestBody requestBody) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"ua");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"path");
        Intrinsics.checkNotNullParameter((Object)requestBody, (String)"requestBody");
        Request request = this.defaultProtoBufBuilder(string2, HttpUrl.Companion.get(string3).newBuilder().build().toString()).post(requestBody).build();
        return (Call)new OkHttpCall(this.okHttpClient.newCall(request), (Converter)this.emptyResponseConverter);
    }

    @Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/vungle/ads/internal/network/VungleApiImpl$Companion;", "", "()V", "VUNGLE_VERSION", "", "json", "Lkotlinx/serialization/json/Json;", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

}

