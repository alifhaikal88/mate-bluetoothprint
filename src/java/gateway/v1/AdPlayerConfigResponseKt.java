/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.ByteString
 *  com.google.protobuf.GeneratedMessageLite
 *  gateway.v1.AdPlayerConfigResponseKtKt
 *  gateway.v1.AdPlayerConfigResponseOuterClass
 *  gateway.v1.AdPlayerConfigResponseOuterClass$AdPlayerConfigResponse
 *  gateway.v1.AdPlayerConfigResponseOuterClass$AdPlayerConfigResponse$Builder
 *  gateway.v1.AdPlayerConfigResponseOuterClass$AdPlayerConfigResponseOrBuilder
 *  gateway.v1.ErrorOuterClass
 *  gateway.v1.ErrorOuterClass$Error
 *  gateway.v1.WebviewConfiguration
 *  gateway.v1.WebviewConfiguration$WebViewConfiguration
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 */
package gateway.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import gateway.v1.AdPlayerConfigResponseKtKt;
import gateway.v1.AdPlayerConfigResponseOuterClass;
import gateway.v1.ErrorOuterClass;
import gateway.v1.WebviewConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lgateway/v1/AdPlayerConfigResponseKt;", "", "()V", "Dsl", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class AdPlayerConfigResponseKt {
    public static final AdPlayerConfigResponseKt INSTANCE = new AdPlayerConfigResponseKt();

    private AdPlayerConfigResponseKt() {
    }

    @Metadata(d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u0000 62\u00020\u0001:\u00016B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010*\u001a\u00020+H\u0001J\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020-J\u0006\u0010/\u001a\u00020-J\u0006\u00100\u001a\u00020-J\u0006\u00101\u001a\u00020-J\u0006\u00102\u001a\u00020-J\u0006\u00103\u001a\u000204J\u0006\u00105\u001a\u000204R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\f8G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000bR$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\u001c\u0010\t\"\u0004\b\u001d\u0010\u000bR$\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0005\u001a\u00020\u001e8G@GX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0017\u0010$\u001a\u0004\u0018\u00010\f*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\b%\u0010&R\u0017\u0010'\u001a\u0004\u0018\u00010\u001e*\u00020\u00008F\u00a2\u0006\u0006\u001a\u0004\b(\u0010)\u00a8\u00067"}, d2={"Lgateway/v1/AdPlayerConfigResponseKt$Dsl;", "", "_builder", "Lgateway/v1/AdPlayerConfigResponseOuterClass$AdPlayerConfigResponse$Builder;", "(Lgateway/v1/AdPlayerConfigResponseOuterClass$AdPlayerConfigResponse$Builder;)V", "value", "Lcom/google/protobuf/ByteString;", "adDataRefreshToken", "getAdDataRefreshToken", "()Lcom/google/protobuf/ByteString;", "setAdDataRefreshToken", "(Lcom/google/protobuf/ByteString;)V", "Lgateway/v1/ErrorOuterClass$Error;", "error", "getError", "()Lgateway/v1/ErrorOuterClass$Error;", "setError", "(Lgateway/v1/ErrorOuterClass$Error;)V", "impressionConfiguration", "getImpressionConfiguration", "setImpressionConfiguration", "", "impressionConfigurationVersion", "getImpressionConfigurationVersion", "()I", "setImpressionConfigurationVersion", "(I)V", "trackingToken", "getTrackingToken", "setTrackingToken", "Lgateway/v1/WebviewConfiguration$WebViewConfiguration;", "webviewConfiguration", "getWebviewConfiguration", "()Lgateway/v1/WebviewConfiguration$WebViewConfiguration;", "setWebviewConfiguration", "(Lgateway/v1/WebviewConfiguration$WebViewConfiguration;)V", "errorOrNull", "getErrorOrNull", "(Lgateway/v1/AdPlayerConfigResponseKt$Dsl;)Lgateway/v1/ErrorOuterClass$Error;", "webviewConfigurationOrNull", "getWebviewConfigurationOrNull", "(Lgateway/v1/AdPlayerConfigResponseKt$Dsl;)Lgateway/v1/WebviewConfiguration$WebViewConfiguration;", "_build", "Lgateway/v1/AdPlayerConfigResponseOuterClass$AdPlayerConfigResponse;", "clearAdDataRefreshToken", "", "clearError", "clearImpressionConfiguration", "clearImpressionConfigurationVersion", "clearTrackingToken", "clearWebviewConfiguration", "hasError", "", "hasWebviewConfiguration", "Companion", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
    public static final class Dsl {
        public static final Companion Companion = new Companion(null);
        private final AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.Builder _builder;

        private Dsl(AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.Builder builder) {
            this._builder = builder;
        }

        public /* synthetic */ Dsl(AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
            this(builder);
        }

        public final /* synthetic */ AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse _build() {
            GeneratedMessageLite generatedMessageLite = this._builder.build();
            Intrinsics.checkNotNullExpressionValue((Object)generatedMessageLite, (String)"_builder.build()");
            return (AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse)generatedMessageLite;
        }

        public final void clearAdDataRefreshToken() {
            this._builder.clearAdDataRefreshToken();
        }

        public final void clearError() {
            this._builder.clearError();
        }

        public final void clearImpressionConfiguration() {
            this._builder.clearImpressionConfiguration();
        }

        public final void clearImpressionConfigurationVersion() {
            this._builder.clearImpressionConfigurationVersion();
        }

        public final void clearTrackingToken() {
            this._builder.clearTrackingToken();
        }

        public final void clearWebviewConfiguration() {
            this._builder.clearWebviewConfiguration();
        }

        public final ByteString getAdDataRefreshToken() {
            ByteString byteString = this._builder.getAdDataRefreshToken();
            Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"_builder.getAdDataRefreshToken()");
            return byteString;
        }

        public final ErrorOuterClass.Error getError() {
            ErrorOuterClass.Error error = this._builder.getError();
            Intrinsics.checkNotNullExpressionValue((Object)error, (String)"_builder.getError()");
            return error;
        }

        public final ErrorOuterClass.Error getErrorOrNull(Dsl dsl) {
            Intrinsics.checkNotNullParameter((Object)dsl, (String)"<this>");
            return AdPlayerConfigResponseKtKt.getErrorOrNull((AdPlayerConfigResponseOuterClass.AdPlayerConfigResponseOrBuilder)((AdPlayerConfigResponseOuterClass.AdPlayerConfigResponseOrBuilder)dsl._builder));
        }

        public final ByteString getImpressionConfiguration() {
            ByteString byteString = this._builder.getImpressionConfiguration();
            Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"_builder.getImpressionConfiguration()");
            return byteString;
        }

        public final int getImpressionConfigurationVersion() {
            return this._builder.getImpressionConfigurationVersion();
        }

        public final ByteString getTrackingToken() {
            ByteString byteString = this._builder.getTrackingToken();
            Intrinsics.checkNotNullExpressionValue((Object)byteString, (String)"_builder.getTrackingToken()");
            return byteString;
        }

        public final WebviewConfiguration.WebViewConfiguration getWebviewConfiguration() {
            WebviewConfiguration.WebViewConfiguration webViewConfiguration = this._builder.getWebviewConfiguration();
            Intrinsics.checkNotNullExpressionValue((Object)webViewConfiguration, (String)"_builder.getWebviewConfiguration()");
            return webViewConfiguration;
        }

        public final WebviewConfiguration.WebViewConfiguration getWebviewConfigurationOrNull(Dsl dsl) {
            Intrinsics.checkNotNullParameter((Object)dsl, (String)"<this>");
            return AdPlayerConfigResponseKtKt.getWebviewConfigurationOrNull((AdPlayerConfigResponseOuterClass.AdPlayerConfigResponseOrBuilder)((AdPlayerConfigResponseOuterClass.AdPlayerConfigResponseOrBuilder)dsl._builder));
        }

        public final boolean hasError() {
            return this._builder.hasError();
        }

        public final boolean hasWebviewConfiguration() {
            return this._builder.hasWebviewConfiguration();
        }

        public final void setAdDataRefreshToken(ByteString byteString) {
            Intrinsics.checkNotNullParameter((Object)byteString, (String)"value");
            this._builder.setAdDataRefreshToken(byteString);
        }

        public final void setError(ErrorOuterClass.Error error) {
            Intrinsics.checkNotNullParameter((Object)error, (String)"value");
            this._builder.setError(error);
        }

        public final void setImpressionConfiguration(ByteString byteString) {
            Intrinsics.checkNotNullParameter((Object)byteString, (String)"value");
            this._builder.setImpressionConfiguration(byteString);
        }

        public final void setImpressionConfigurationVersion(int n) {
            this._builder.setImpressionConfigurationVersion(n);
        }

        public final void setTrackingToken(ByteString byteString) {
            Intrinsics.checkNotNullParameter((Object)byteString, (String)"value");
            this._builder.setTrackingToken(byteString);
        }

        public final void setWebviewConfiguration(WebviewConfiguration.WebViewConfiguration webViewConfiguration) {
            Intrinsics.checkNotNullParameter((Object)webViewConfiguration, (String)"value");
            this._builder.setWebviewConfiguration(webViewConfiguration);
        }

        @Metadata(d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0001\u00a8\u0006\u0007"}, d2={"Lgateway/v1/AdPlayerConfigResponseKt$Dsl$Companion;", "", "()V", "_create", "Lgateway/v1/AdPlayerConfigResponseKt$Dsl;", "builder", "Lgateway/v1/AdPlayerConfigResponseOuterClass$AdPlayerConfigResponse$Builder;", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final /* synthetic */ Dsl _create(AdPlayerConfigResponseOuterClass.AdPlayerConfigResponse.Builder builder) {
                Intrinsics.checkNotNullParameter((Object)builder, (String)"builder");
                return new Dsl(builder, null);
            }
        }

    }

}

