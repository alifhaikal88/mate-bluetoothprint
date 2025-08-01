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

public final class AdResponseOuterClass {
    private AdResponseOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class AdResponse
    extends GeneratedMessageLite<AdResponse, Builder>
    implements AdResponseOrBuilder {
        public static final int AD_DATA_FIELD_NUMBER = 6;
        public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 5;
        public static final int AD_DATA_VERSION_FIELD_NUMBER = 7;
        private static final AdResponse DEFAULT_INSTANCE;
        public static final int ERROR_FIELD_NUMBER = 8;
        public static final int IMPRESSION_CONFIGURATION_FIELD_NUMBER = 2;
        public static final int IMPRESSION_CONFIGURATION_VERSION_FIELD_NUMBER = 3;
        private static volatile Parser<AdResponse> PARSER;
        public static final int TRACKING_TOKEN_FIELD_NUMBER = 1;
        public static final int WEBVIEW_CONFIGURATION_FIELD_NUMBER = 4;
        private ByteString adDataRefreshToken_ = ByteString.EMPTY;
        private int adDataVersion_;
        private ByteString adData_ = ByteString.EMPTY;
        private int bitField0_;
        private ErrorOuterClass.Error error_;
        private int impressionConfigurationVersion_;
        private ByteString impressionConfiguration_ = ByteString.EMPTY;
        private ByteString trackingToken_ = ByteString.EMPTY;
        private WebviewConfiguration.WebViewConfiguration webviewConfiguration_;

        static {
            AdResponse adResponse;
            DEFAULT_INSTANCE = adResponse = new AdResponse();
            GeneratedMessageLite.registerDefaultInstance(AdResponse.class, (GeneratedMessageLite)adResponse);
        }

        private AdResponse() {
        }

        private void clearAdData() {
            this.adData_ = AdResponse.getDefaultInstance().getAdData();
        }

        private void clearAdDataRefreshToken() {
            this.adDataRefreshToken_ = AdResponse.getDefaultInstance().getAdDataRefreshToken();
        }

        private void clearAdDataVersion() {
            this.adDataVersion_ = 0;
        }

        private void clearError() {
            this.error_ = null;
            this.bitField0_ = -3 & this.bitField0_;
        }

        private void clearImpressionConfiguration() {
            this.impressionConfiguration_ = AdResponse.getDefaultInstance().getImpressionConfiguration();
        }

        private void clearImpressionConfigurationVersion() {
            this.impressionConfigurationVersion_ = 0;
        }

        private void clearTrackingToken() {
            this.trackingToken_ = AdResponse.getDefaultInstance().getTrackingToken();
        }

        private void clearWebviewConfiguration() {
            this.webviewConfiguration_ = null;
            this.bitField0_ = -2 & this.bitField0_;
        }

        public static AdResponse getDefaultInstance() {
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

        public static Builder newBuilder(AdResponse adResponse) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)adResponse);
        }

        public static AdResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AdResponse)AdResponse.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdResponse)AdResponse.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static AdResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static AdResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdResponse parseFrom(InputStream inputStream) throws IOException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static AdResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdResponse parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static AdResponse parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<AdResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdData(ByteString byteString) {
            byteString.getClass();
            this.adData_ = byteString;
        }

        private void setAdDataRefreshToken(ByteString byteString) {
            byteString.getClass();
            this.adDataRefreshToken_ = byteString;
        }

        private void setAdDataVersion(int n) {
            this.adDataVersion_ = n;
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
                    Parser<AdResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<AdResponse> class_ = AdResponse.class;
                    synchronized (AdResponse.class) {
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
                    Object[] arrobject = new Object[]{"bitField0_", "trackingToken_", "impressionConfiguration_", "impressionConfigurationVersion_", "webviewConfiguration_", "adDataRefreshToken_", "adData_", "adDataVersion_", "error_"};
                    return AdResponse.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001\n\u0002\n\u0003\u0004\u0004\u1009\u0000\u0005\n\u0006\n\u0007\u0004\b\u1009\u0001", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new AdResponse();
        }

        @Override
        public ByteString getAdData() {
            return this.adData_;
        }

        @Override
        public ByteString getAdDataRefreshToken() {
            return this.adDataRefreshToken_;
        }

        @Override
        public int getAdDataVersion() {
            return this.adDataVersion_;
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
        extends GeneratedMessageLite.Builder<AdResponse, Builder>
        implements AdResponseOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearAdData() {
                this.copyOnWrite();
                ((AdResponse)this.instance).clearAdData();
                return this;
            }

            public Builder clearAdDataRefreshToken() {
                this.copyOnWrite();
                ((AdResponse)this.instance).clearAdDataRefreshToken();
                return this;
            }

            public Builder clearAdDataVersion() {
                this.copyOnWrite();
                ((AdResponse)this.instance).clearAdDataVersion();
                return this;
            }

            public Builder clearError() {
                this.copyOnWrite();
                ((AdResponse)this.instance).clearError();
                return this;
            }

            public Builder clearImpressionConfiguration() {
                this.copyOnWrite();
                ((AdResponse)this.instance).clearImpressionConfiguration();
                return this;
            }

            public Builder clearImpressionConfigurationVersion() {
                this.copyOnWrite();
                ((AdResponse)this.instance).clearImpressionConfigurationVersion();
                return this;
            }

            public Builder clearTrackingToken() {
                this.copyOnWrite();
                ((AdResponse)this.instance).clearTrackingToken();
                return this;
            }

            public Builder clearWebviewConfiguration() {
                this.copyOnWrite();
                ((AdResponse)this.instance).clearWebviewConfiguration();
                return this;
            }

            @Override
            public ByteString getAdData() {
                return ((AdResponse)this.instance).getAdData();
            }

            @Override
            public ByteString getAdDataRefreshToken() {
                return ((AdResponse)this.instance).getAdDataRefreshToken();
            }

            @Override
            public int getAdDataVersion() {
                return ((AdResponse)this.instance).getAdDataVersion();
            }

            @Override
            public ErrorOuterClass.Error getError() {
                return ((AdResponse)this.instance).getError();
            }

            @Override
            public ByteString getImpressionConfiguration() {
                return ((AdResponse)this.instance).getImpressionConfiguration();
            }

            @Override
            public int getImpressionConfigurationVersion() {
                return ((AdResponse)this.instance).getImpressionConfigurationVersion();
            }

            @Override
            public ByteString getTrackingToken() {
                return ((AdResponse)this.instance).getTrackingToken();
            }

            @Override
            public WebviewConfiguration.WebViewConfiguration getWebviewConfiguration() {
                return ((AdResponse)this.instance).getWebviewConfiguration();
            }

            @Override
            public boolean hasError() {
                return ((AdResponse)this.instance).hasError();
            }

            @Override
            public boolean hasWebviewConfiguration() {
                return ((AdResponse)this.instance).hasWebviewConfiguration();
            }

            public Builder mergeError(ErrorOuterClass.Error error) {
                this.copyOnWrite();
                ((AdResponse)this.instance).mergeError(error);
                return this;
            }

            public Builder mergeWebviewConfiguration(WebviewConfiguration.WebViewConfiguration webViewConfiguration) {
                this.copyOnWrite();
                ((AdResponse)this.instance).mergeWebviewConfiguration(webViewConfiguration);
                return this;
            }

            public Builder setAdData(ByteString byteString) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setAdData(byteString);
                return this;
            }

            public Builder setAdDataRefreshToken(ByteString byteString) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setAdDataRefreshToken(byteString);
                return this;
            }

            public Builder setAdDataVersion(int n) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setAdDataVersion(n);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error.Builder builder) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setError((ErrorOuterClass.Error)builder.build());
                return this;
            }

            public Builder setError(ErrorOuterClass.Error error) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setError(error);
                return this;
            }

            public Builder setImpressionConfiguration(ByteString byteString) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setImpressionConfiguration(byteString);
                return this;
            }

            public Builder setImpressionConfigurationVersion(int n) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setImpressionConfigurationVersion(n);
                return this;
            }

            public Builder setTrackingToken(ByteString byteString) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setTrackingToken(byteString);
                return this;
            }

            public Builder setWebviewConfiguration(WebviewConfiguration.WebViewConfiguration.Builder builder) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setWebviewConfiguration((WebviewConfiguration.WebViewConfiguration)builder.build());
                return this;
            }

            public Builder setWebviewConfiguration(WebviewConfiguration.WebViewConfiguration webViewConfiguration) {
                this.copyOnWrite();
                ((AdResponse)this.instance).setWebviewConfiguration(webViewConfiguration);
                return this;
            }
        }

    }

    public static interface AdResponseOrBuilder
    extends MessageLiteOrBuilder {
        public ByteString getAdData();

        public ByteString getAdDataRefreshToken();

        public int getAdDataVersion();

        public ErrorOuterClass.Error getError();

        public ByteString getImpressionConfiguration();

        public int getImpressionConfigurationVersion();

        public ByteString getTrackingToken();

        public WebviewConfiguration.WebViewConfiguration getWebviewConfiguration();

        public boolean hasError();

        public boolean hasWebviewConfiguration();
    }

}

