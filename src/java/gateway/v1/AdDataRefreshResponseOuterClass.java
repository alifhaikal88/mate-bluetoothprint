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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AdDataRefreshResponseOuterClass {
    private AdDataRefreshResponseOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class AdDataRefreshResponse
    extends GeneratedMessageLite<AdDataRefreshResponse, Builder>
    implements AdDataRefreshResponseOrBuilder {
        public static final int AD_DATA_FIELD_NUMBER = 1;
        public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 4;
        public static final int AD_DATA_VERSION_FIELD_NUMBER = 2;
        private static final AdDataRefreshResponse DEFAULT_INSTANCE;
        public static final int ERROR_FIELD_NUMBER = 5;
        private static volatile Parser<AdDataRefreshResponse> PARSER;
        public static final int TRACKING_TOKEN_FIELD_NUMBER = 3;
        private ByteString adDataRefreshToken_ = ByteString.EMPTY;
        private int adDataVersion_;
        private ByteString adData_ = ByteString.EMPTY;
        private int bitField0_;
        private ErrorOuterClass.Error error_;
        private ByteString trackingToken_ = ByteString.EMPTY;

        static {
            AdDataRefreshResponse adDataRefreshResponse;
            DEFAULT_INSTANCE = adDataRefreshResponse = new AdDataRefreshResponse();
            GeneratedMessageLite.registerDefaultInstance(AdDataRefreshResponse.class, (GeneratedMessageLite)adDataRefreshResponse);
        }

        private AdDataRefreshResponse() {
        }

        private void clearAdData() {
            this.adData_ = AdDataRefreshResponse.getDefaultInstance().getAdData();
        }

        private void clearAdDataRefreshToken() {
            this.adDataRefreshToken_ = AdDataRefreshResponse.getDefaultInstance().getAdDataRefreshToken();
        }

        private void clearAdDataVersion() {
            this.adDataVersion_ = 0;
        }

        private void clearError() {
            this.error_ = null;
            this.bitField0_ = -2 & this.bitField0_;
        }

        private void clearTrackingToken() {
            this.trackingToken_ = AdDataRefreshResponse.getDefaultInstance().getTrackingToken();
        }

        public static AdDataRefreshResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeError(ErrorOuterClass.Error error) {
            error.getClass();
            ErrorOuterClass.Error error2 = this.error_;
            this.error_ = error2 != null && error2 != ErrorOuterClass.Error.getDefaultInstance() ? (ErrorOuterClass.Error)((ErrorOuterClass.Error.Builder)ErrorOuterClass.Error.newBuilder((ErrorOuterClass.Error)this.error_).mergeFrom((GeneratedMessageLite)error)).buildPartial() : error;
            this.bitField0_ = 1 | this.bitField0_;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(AdDataRefreshResponse adDataRefreshResponse) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)adDataRefreshResponse);
        }

        public static AdDataRefreshResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AdDataRefreshResponse)AdDataRefreshResponse.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdDataRefreshResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdDataRefreshResponse)AdDataRefreshResponse.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static AdDataRefreshResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static AdDataRefreshResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshResponse parseFrom(InputStream inputStream) throws IOException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdDataRefreshResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static AdDataRefreshResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshResponse parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static AdDataRefreshResponse parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdDataRefreshResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<AdDataRefreshResponse> parser() {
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
            this.bitField0_ = 1 | this.bitField0_;
        }

        private void setTrackingToken(ByteString byteString) {
            byteString.getClass();
            this.trackingToken_ = byteString;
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
                    Parser<AdDataRefreshResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<AdDataRefreshResponse> class_ = AdDataRefreshResponse.class;
                    synchronized (AdDataRefreshResponse.class) {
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
                    Object[] arrobject = new Object[]{"bitField0_", "adData_", "adDataVersion_", "trackingToken_", "adDataRefreshToken_", "error_"};
                    return AdDataRefreshResponse.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003\n\u0004\n\u0005\u1009\u0000", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new AdDataRefreshResponse();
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
        public ByteString getTrackingToken() {
            return this.trackingToken_;
        }

        @Override
        public boolean hasError() {
            return (1 & this.bitField0_) != 0;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<AdDataRefreshResponse, Builder>
        implements AdDataRefreshResponseOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearAdData() {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).clearAdData();
                return this;
            }

            public Builder clearAdDataRefreshToken() {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).clearAdDataRefreshToken();
                return this;
            }

            public Builder clearAdDataVersion() {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).clearAdDataVersion();
                return this;
            }

            public Builder clearError() {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).clearError();
                return this;
            }

            public Builder clearTrackingToken() {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).clearTrackingToken();
                return this;
            }

            @Override
            public ByteString getAdData() {
                return ((AdDataRefreshResponse)this.instance).getAdData();
            }

            @Override
            public ByteString getAdDataRefreshToken() {
                return ((AdDataRefreshResponse)this.instance).getAdDataRefreshToken();
            }

            @Override
            public int getAdDataVersion() {
                return ((AdDataRefreshResponse)this.instance).getAdDataVersion();
            }

            @Override
            public ErrorOuterClass.Error getError() {
                return ((AdDataRefreshResponse)this.instance).getError();
            }

            @Override
            public ByteString getTrackingToken() {
                return ((AdDataRefreshResponse)this.instance).getTrackingToken();
            }

            @Override
            public boolean hasError() {
                return ((AdDataRefreshResponse)this.instance).hasError();
            }

            public Builder mergeError(ErrorOuterClass.Error error) {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).mergeError(error);
                return this;
            }

            public Builder setAdData(ByteString byteString) {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).setAdData(byteString);
                return this;
            }

            public Builder setAdDataRefreshToken(ByteString byteString) {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).setAdDataRefreshToken(byteString);
                return this;
            }

            public Builder setAdDataVersion(int n) {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).setAdDataVersion(n);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error.Builder builder) {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).setError((ErrorOuterClass.Error)builder.build());
                return this;
            }

            public Builder setError(ErrorOuterClass.Error error) {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).setError(error);
                return this;
            }

            public Builder setTrackingToken(ByteString byteString) {
                this.copyOnWrite();
                ((AdDataRefreshResponse)this.instance).setTrackingToken(byteString);
                return this;
            }
        }

    }

    public static interface AdDataRefreshResponseOrBuilder
    extends MessageLiteOrBuilder {
        public ByteString getAdData();

        public ByteString getAdDataRefreshToken();

        public int getAdDataVersion();

        public ErrorOuterClass.Error getError();

        public ByteString getTrackingToken();

        public boolean hasError();
    }

}

