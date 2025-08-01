/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.ByteString
 *  com.google.protobuf.CodedInputStream
 *  com.google.protobuf.ExtensionRegistryLite
 *  com.google.protobuf.GeneratedMessageLite
 *  com.google.protobuf.GeneratedMessageLite$Builder
 *  com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser
 *  com.google.protobuf.GeneratedMessageLite$MethodToInvoke
 *  com.google.protobuf.InvalidProtocolBufferException
 *  com.google.protobuf.MessageLite
 *  com.google.protobuf.MessageLiteOrBuilder
 *  com.google.protobuf.Parser
 *  gateway.v1.ErrorOuterClass
 *  gateway.v1.ErrorOuterClass$Error
 *  gateway.v1.ErrorOuterClass$Error$Builder
 *  gateway.v1.WebviewConfiguration
 *  gateway.v1.WebviewConfiguration$WebViewConfiguration
 *  gateway.v1.WebviewConfiguration$WebViewConfiguration$Builder
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.nio.ByteBuffer
 */
package gateway.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import gateway.v1.ErrorOuterClass;
import gateway.v1.WebviewConfiguration;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AdPlayerConfigResponseOuterClass {
    private AdPlayerConfigResponseOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class AdPlayerConfigResponse
    extends GeneratedMessageLite<AdPlayerConfigResponse, Builder>
    implements AdPlayerConfigResponseOrBuilder {
        public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 5;
        private static final AdPlayerConfigResponse DEFAULT_INSTANCE;
        public static final int ERROR_FIELD_NUMBER = 6;
        public static final int IMPRESSION_CONFIGURATION_FIELD_NUMBER = 2;
        public static final int IMPRESSION_CONFIGURATION_VERSION_FIELD_NUMBER = 3;
        private static volatile Parser<AdPlayerConfigResponse> PARSER;
        public static final int TRACKING_TOKEN_FIELD_NUMBER = 1;
        public static final int WEBVIEW_CONFIGURATION_FIELD_NUMBER = 4;
        private ByteString adDataRefreshToken_ = ByteString.EMPTY;
        private int bitField0_;
        private ErrorOuterClass.Error error_;
        private int impressionConfigurationVersion_;
        private ByteString impressionConfiguration_ = ByteString.EMPTY;
        private ByteString trackingToken_ = ByteString.EMPTY;
        private WebviewConfiguration.WebViewConfiguration webviewConfiguration_;

        static {
            AdPlayerConfigResponse adPlayerConfigResponse;
            DEFAULT_INSTANCE = adPlayerConfigResponse = new AdPlayerConfigResponse();
            GeneratedMessageLite.registerDefaultInstance(AdPlayerConfigResponse.class, (GeneratedMessageLite)adPlayerConfigResponse);
        }

        private AdPlayerConfigResponse() {
        }

        private void clearAdDataRefreshToken() {
            this.adDataRefreshToken_ = AdPlayerConfigResponse.getDefaultInstance().getAdDataRefreshToken();
        }

        private void clearError() {
            this.error_ = null;
            this.bitField0_ = -3 & this.bitField0_;
        }

        private void clearImpressionConfiguration() {
            this.impressionConfiguration_ = AdPlayerConfigResponse.getDefaultInstance().getImpressionConfiguration();
        }

        private void clearImpressionConfigurationVersion() {
            this.impressionConfigurationVersion_ = 0;
        }

        private void clearTrackingToken() {
            this.trackingToken_ = AdPlayerConfigResponse.getDefaultInstance().getTrackingToken();
        }

        private void clearWebviewConfiguration() {
            this.webviewConfiguration_ = null;
            this.bitField0_ = -2 & this.bitField0_;
        }

        public static AdPlayerConfigResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeError(ErrorOuterClass.Error error) {
            error.getClass();
            ErrorOuterClass.Error error2 = this.error_;
            this.error_ = error2 != null && error2 != ErrorOuterClass.Error.getDefaultInstance() ? (ErrorOuterClass.Error)((ErrorOuterClass.Error.Builder)ErrorOuterClass.Error.newBuilder((ErrorOuterClass.Error)this.error_).mergeFrom((GeneratedMessageLite)error)).buildPartial() : error;
            this.bitField0_ = 2 | this.bitField0_;
        }

        private void mergeWebviewConfiguration(WebviewConfiguration.WebViewConfiguration webViewConfiguration) {
            webViewConfiguration.getClass();
            WebviewConfiguration.WebViewConfiguration webViewConfiguration2 = this.webviewConfiguration_;
            this.webviewConfiguration_ = webViewConfiguration2 != null && webViewConfiguration2 != WebviewConfiguration.WebViewConfiguration.getDefaultInstance() ? (WebviewConfiguration.WebViewConfiguration)((WebviewConfiguration.WebViewConfiguration.Builder)WebviewConfiguration.WebViewConfiguration.newBuilder((WebviewConfiguration.WebViewConfiguration)this.webviewConfiguration_).mergeFrom((GeneratedMessageLite)webViewConfiguration)).buildPartial() : webViewConfiguration;
            this.bitField0_ = 1 | this.bitField0_;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(AdPlayerConfigResponse adPlayerConfigResponse) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)adPlayerConfigResponse);
        }

        public static AdPlayerConfigResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AdPlayerConfigResponse)AdPlayerConfigResponse.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdPlayerConfigResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdPlayerConfigResponse)AdPlayerConfigResponse.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static AdPlayerConfigResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static AdPlayerConfigResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigResponse parseFrom(InputStream inputStream) throws IOException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdPlayerConfigResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static AdPlayerConfigResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigResponse parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static AdPlayerConfigResponse parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdPlayerConfigResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<AdPlayerConfigResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdDataRefreshToken(ByteString byteString) {
            byteString.getClass();
            this.adDataRefreshToken_ = byteString;
        }

        private void setError(ErrorOuterClass.Error error) {
            error.getClass();
            this.error_ = error;
            this.bitField0_ = 2 | this.bitField0_;
        }

        private void setImpressionConfiguration(ByteString byteString) {
            byteString.getClass();
            this.impressionConfiguration_ = byteString;
        }

        private void setImpressionConfigurationVersion(int n) {
            this.impressionConfigurationVersion_ = n;
        }

        private void setTrackingToken(ByteString byteString) {
            byteString.getClass();
            this.trackingToken_ = byteString;
        }

        private void setWebviewConfiguration(WebviewConfiguration.WebViewConfiguration webViewConfiguration) {
            webViewConfiguration.getClass();
            this.webviewConfiguration_ = webViewConfiguration;
            this.bitField0_ = 1 | this.bitField0_;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object object, Object object2) {
            switch (1.$SwitchMap$com$google$protobuf$GeneratedMessageLite$MethodToInvoke[methodToInvoke.ordinal()]) {
                default: {
                    throw new UnsupportedOperationException();
                }
                case 7: {
                    return null;
                }
                case 6: {
                    return (byte)1;
                }
                case 5: {
                    Parser<AdPlayerConfigResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<AdPlayerConfigResponse> class_ = AdPlayerConfigResponse.class;
                    synchronized (AdPlayerConfigResponse.class) {
                        GeneratedMessageLite.DefaultInstanceBasedParser defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            PARSER = defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser((GeneratedMessageLite)DEFAULT_INSTANCE);
                        }
                        // ** MonitorExit[var8_5] (shouldn't be in output)
                        return defaultInstanceBasedParser;
                    }
                }
                case 4: {
                    return DEFAULT_INSTANCE;
                }
                case 3: {
                    Object[] arrobject = new Object[]{"bitField0_", "trackingToken_", "impressionConfiguration_", "impressionConfigurationVersion_", "webviewConfiguration_", "adDataRefreshToken_", "error_"};
                    return AdPlayerConfigResponse.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\n\u0002\n\u0003\u0004\u0004\u1009\u0000\u0005\n\u0006\u1009\u0001", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new AdPlayerConfigResponse();
        }

        @Override
        public ByteString getAdDataRefreshToken() {
            return this.adDataRefreshToken_;
        }

        @Override
        public ErrorOuterClass.Error getError() {
            ErrorOuterClass.Error error = this.error_;
            if (error == null) {
                error = ErrorOuterClass.Error.getDefaultInstance();
            }
            return error;
        }

        @Override
        public ByteString getImpressionConfiguration() {
            return this.impressionConfiguration_;
        }

        @Override
        public int getImpressionConfigurationVersion() {
            return this.impressionConfigurationVersion_;
        }

        @Override
        public ByteString getTrackingToken() {
            return this.trackingToken_;
        }

        @Override
        public WebviewConfiguration.WebViewConfiguration getWebviewConfiguration() {
            WebviewConfiguration.WebViewConfiguration webViewConfiguration = this.webviewConfiguration_;
            if (webViewConfiguration == null) {
                webViewConfiguration = WebviewConfiguration.WebViewConfiguration.getDefaultInstance();
            }
            return webViewConfiguration;
        }

        @Override
        public boolean hasError() {
            return (2 & this.bitField0_) != 0;
        }

        @Override
        public boolean hasWebviewConfiguration() {
            return (1 & this.bitField0_) != 0;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<AdPlayerConfigResponse, Builder>
        implements AdPlayerConfigResponseOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearAdDataRefreshToken() {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).clearAdDataRefreshToken();
                return this;
            }

            public Builder clearError() {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).clearError();
                return this;
            }

            public Builder clearImpressionConfiguration() {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).clearImpressionConfiguration();
                return this;
            }

            public Builder clearImpressionConfigurationVersion() {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).clearImpressionConfigurationVersion();
                return this;
            }

            public Builder clearTrackingToken() {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).clearTrackingToken();
                return this;
            }

            public Builder clearWebviewConfiguration() {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).clearWebviewConfiguration();
                return this;
            }

            @Override
            public ByteString getAdDataRefreshToken() {
                return ((AdPlayerConfigResponse)this.instance).getAdDataRefreshToken();
            }

            @Override
            public ErrorOuterClass.Error getError() {
                return ((AdPlayerConfigResponse)this.instance).getError();
            }

            @Override
            public ByteString getImpressionConfiguration() {
                return ((AdPlayerConfigResponse)this.instance).getImpressionConfiguration();
            }

            @Override
            public int getImpressionConfigurationVersion() {
                return ((AdPlayerConfigResponse)this.instance).getImpressionConfigurationVersion();
            }

            @Override
            public ByteString getTrackingToken() {
                return ((AdPlayerConfigResponse)this.instance).getTrackingToken();
            }

            @Override
            public WebviewConfiguration.WebViewConfiguration getWebviewConfiguration() {
                return ((AdPlayerConfigResponse)this.instance).getWebviewConfiguration();
            }

            @Override
            public boolean hasError() {
                return ((AdPlayerConfigResponse)this.instance).hasError();
            }

            @Override
            public boolean hasWebviewConfiguration() {
                return ((AdPlayerConfigResponse)this.instance).hasWebviewConfiguration();
            }

            public Builder mergeError(ErrorOuterClass.Error error) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).mergeError(error);
                return this;
            }

            public Builder mergeWebviewConfiguration(WebviewConfiguration.WebViewConfiguration webViewConfiguration) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).mergeWebviewConfiguration(webViewConfiguration);
                return this;
            }

            public Builder setAdDataRefreshToken(ByteString byteString) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).setAdDataRefreshToken(byteString);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error.Builder builder) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).setError((ErrorOuterClass.Error)builder.build());
                return this;
            }

            public Builder setError(ErrorOuterClass.Error error) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).setError(error);
                return this;
            }

            public Builder setImpressionConfiguration(ByteString byteString) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).setImpressionConfiguration(byteString);
                return this;
            }

            public Builder setImpressionConfigurationVersion(int n) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).setImpressionConfigurationVersion(n);
                return this;
            }

            public Builder setTrackingToken(ByteString byteString) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).setTrackingToken(byteString);
                return this;
            }

            public Builder setWebviewConfiguration(WebviewConfiguration.WebViewConfiguration.Builder builder) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).setWebviewConfiguration((WebviewConfiguration.WebViewConfiguration)builder.build());
                return this;
            }

            public Builder setWebviewConfiguration(WebviewConfiguration.WebViewConfiguration webViewConfiguration) {
                this.copyOnWrite();
                ((AdPlayerConfigResponse)this.instance).setWebviewConfiguration(webViewConfiguration);
                return this;
            }
        }

    }

    public static interface AdPlayerConfigResponseOrBuilder
    extends MessageLiteOrBuilder {
        public ByteString getAdDataRefreshToken();

        public ErrorOuterClass.Error getError();

        public ByteString getImpressionConfiguration();

        public int getImpressionConfigurationVersion();

        public ByteString getTrackingToken();

        public WebviewConfiguration.WebViewConfiguration getWebviewConfiguration();

        public boolean hasError();

        public boolean hasWebviewConfiguration();
    }

}

