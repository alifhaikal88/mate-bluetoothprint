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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AdPlayerConfigRequestOuterClass {
    private AdPlayerConfigRequestOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class AdPlayerConfigRequest
    extends GeneratedMessageLite<AdPlayerConfigRequest, Builder>
    implements AdPlayerConfigRequestOrBuilder {
        public static final int CONFIGURATION_TOKEN_FIELD_NUMBER = 1;
        private static final AdPlayerConfigRequest DEFAULT_INSTANCE;
        private static volatile Parser<AdPlayerConfigRequest> PARSER;
        public static final int PLACEMENT_ID_FIELD_NUMBER = 2;
        public static final int WEBVIEW_VERSION_FIELD_NUMBER = 9;
        private int bitField0_;
        private ByteString configurationToken_ = ByteString.EMPTY;
        private String placementId_ = "";
        private int webviewVersion_;

        static {
            AdPlayerConfigRequest adPlayerConfigRequest;
            DEFAULT_INSTANCE = adPlayerConfigRequest = new AdPlayerConfigRequest();
            GeneratedMessageLite.registerDefaultInstance(AdPlayerConfigRequest.class, (GeneratedMessageLite)adPlayerConfigRequest);
        }

        private AdPlayerConfigRequest() {
        }

        private void clearConfigurationToken() {
            this.configurationToken_ = AdPlayerConfigRequest.getDefaultInstance().getConfigurationToken();
        }

        private void clearPlacementId() {
            this.placementId_ = AdPlayerConfigRequest.getDefaultInstance().getPlacementId();
        }

        private void clearWebviewVersion() {
            this.bitField0_ = -2 & this.bitField0_;
            this.webviewVersion_ = 0;
        }

        public static AdPlayerConfigRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(AdPlayerConfigRequest adPlayerConfigRequest) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)adPlayerConfigRequest);
        }

        public static AdPlayerConfigRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AdPlayerConfigRequest)AdPlayerConfigRequest.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdPlayerConfigRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdPlayerConfigRequest)AdPlayerConfigRequest.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static AdPlayerConfigRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static AdPlayerConfigRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigRequest parseFrom(InputStream inputStream) throws IOException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdPlayerConfigRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static AdPlayerConfigRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdPlayerConfigRequest parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static AdPlayerConfigRequest parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdPlayerConfigRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<AdPlayerConfigRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setConfigurationToken(ByteString byteString) {
            byteString.getClass();
            this.configurationToken_ = byteString;
        }

        private void setPlacementId(String string2) {
            string2.getClass();
            this.placementId_ = string2;
        }

        private void setPlacementIdBytes(ByteString byteString) {
            AdPlayerConfigRequest.checkByteStringIsUtf8((ByteString)byteString);
            this.placementId_ = byteString.toStringUtf8();
        }

        private void setWebviewVersion(int n) {
            this.bitField0_ = 1 | this.bitField0_;
            this.webviewVersion_ = n;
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
                    Parser<AdPlayerConfigRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<AdPlayerConfigRequest> class_ = AdPlayerConfigRequest.class;
                    synchronized (AdPlayerConfigRequest.class) {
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
                    Object[] arrobject = new Object[]{"bitField0_", "configurationToken_", "placementId_", "webviewVersion_"};
                    return AdPlayerConfigRequest.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0003\u0000\u0001\u0001\t\u0003\u0000\u0000\u0000\u0001\n\u0002\u0208\t\u1004\u0000", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new AdPlayerConfigRequest();
        }

        @Override
        public ByteString getConfigurationToken() {
            return this.configurationToken_;
        }

        @Override
        public String getPlacementId() {
            return this.placementId_;
        }

        @Override
        public ByteString getPlacementIdBytes() {
            return ByteString.copyFromUtf8((String)this.placementId_);
        }

        @Override
        public int getWebviewVersion() {
            return this.webviewVersion_;
        }

        @Override
        public boolean hasWebviewVersion() {
            return (1 & this.bitField0_) != 0;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<AdPlayerConfigRequest, Builder>
        implements AdPlayerConfigRequestOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearConfigurationToken() {
                this.copyOnWrite();
                ((AdPlayerConfigRequest)this.instance).clearConfigurationToken();
                return this;
            }

            public Builder clearPlacementId() {
                this.copyOnWrite();
                ((AdPlayerConfigRequest)this.instance).clearPlacementId();
                return this;
            }

            public Builder clearWebviewVersion() {
                this.copyOnWrite();
                ((AdPlayerConfigRequest)this.instance).clearWebviewVersion();
                return this;
            }

            @Override
            public ByteString getConfigurationToken() {
                return ((AdPlayerConfigRequest)this.instance).getConfigurationToken();
            }

            @Override
            public String getPlacementId() {
                return ((AdPlayerConfigRequest)this.instance).getPlacementId();
            }

            @Override
            public ByteString getPlacementIdBytes() {
                return ((AdPlayerConfigRequest)this.instance).getPlacementIdBytes();
            }

            @Override
            public int getWebviewVersion() {
                return ((AdPlayerConfigRequest)this.instance).getWebviewVersion();
            }

            @Override
            public boolean hasWebviewVersion() {
                return ((AdPlayerConfigRequest)this.instance).hasWebviewVersion();
            }

            public Builder setConfigurationToken(ByteString byteString) {
                this.copyOnWrite();
                ((AdPlayerConfigRequest)this.instance).setConfigurationToken(byteString);
                return this;
            }

            public Builder setPlacementId(String string2) {
                this.copyOnWrite();
                ((AdPlayerConfigRequest)this.instance).setPlacementId(string2);
                return this;
            }

            public Builder setPlacementIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((AdPlayerConfigRequest)this.instance).setPlacementIdBytes(byteString);
                return this;
            }

            public Builder setWebviewVersion(int n) {
                this.copyOnWrite();
                ((AdPlayerConfigRequest)this.instance).setWebviewVersion(n);
                return this;
            }
        }

    }

    public static interface AdPlayerConfigRequestOrBuilder
    extends MessageLiteOrBuilder {
        public ByteString getConfigurationToken();

        public String getPlacementId();

        public ByteString getPlacementIdBytes();

        public int getWebviewVersion();

        public boolean hasWebviewVersion();
    }

}

