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
package headerbidding.v1;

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

public final class HeaderBiddingAdMarkupOuterClass {
    private HeaderBiddingAdMarkupOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class HeaderBiddingAdMarkup
    extends GeneratedMessageLite<HeaderBiddingAdMarkup, Builder>
    implements HeaderBiddingAdMarkupOrBuilder {
        public static final int AD_DATA_FIELD_NUMBER = 1;
        public static final int AD_DATA_VERSION_FIELD_NUMBER = 2;
        public static final int CONFIGURATION_TOKEN_FIELD_NUMBER = 3;
        private static final HeaderBiddingAdMarkup DEFAULT_INSTANCE;
        private static volatile Parser<HeaderBiddingAdMarkup> PARSER;
        private int adDataVersion_;
        private ByteString adData_ = ByteString.EMPTY;
        private ByteString configurationToken_ = ByteString.EMPTY;

        static {
            HeaderBiddingAdMarkup headerBiddingAdMarkup;
            DEFAULT_INSTANCE = headerBiddingAdMarkup = new HeaderBiddingAdMarkup();
            GeneratedMessageLite.registerDefaultInstance(HeaderBiddingAdMarkup.class, (GeneratedMessageLite)headerBiddingAdMarkup);
        }

        private HeaderBiddingAdMarkup() {
        }

        private void clearAdData() {
            this.adData_ = HeaderBiddingAdMarkup.getDefaultInstance().getAdData();
        }

        private void clearAdDataVersion() {
            this.adDataVersion_ = 0;
        }

        private void clearConfigurationToken() {
            this.configurationToken_ = HeaderBiddingAdMarkup.getDefaultInstance().getConfigurationToken();
        }

        public static HeaderBiddingAdMarkup getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(HeaderBiddingAdMarkup headerBiddingAdMarkup) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)headerBiddingAdMarkup);
        }

        public static HeaderBiddingAdMarkup parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (HeaderBiddingAdMarkup)HeaderBiddingAdMarkup.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static HeaderBiddingAdMarkup parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HeaderBiddingAdMarkup)HeaderBiddingAdMarkup.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static HeaderBiddingAdMarkup parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static HeaderBiddingAdMarkup parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static HeaderBiddingAdMarkup parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static HeaderBiddingAdMarkup parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static HeaderBiddingAdMarkup parseFrom(InputStream inputStream) throws IOException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static HeaderBiddingAdMarkup parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static HeaderBiddingAdMarkup parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static HeaderBiddingAdMarkup parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static HeaderBiddingAdMarkup parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static HeaderBiddingAdMarkup parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (HeaderBiddingAdMarkup)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<HeaderBiddingAdMarkup> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdData(ByteString byteString) {
            byteString.getClass();
            this.adData_ = byteString;
        }

        private void setAdDataVersion(int n) {
            this.adDataVersion_ = n;
        }

        private void setConfigurationToken(ByteString byteString) {
            byteString.getClass();
            this.configurationToken_ = byteString;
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
                    Parser<HeaderBiddingAdMarkup> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<HeaderBiddingAdMarkup> class_ = HeaderBiddingAdMarkup.class;
                    synchronized (HeaderBiddingAdMarkup.class) {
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
                    Object[] arrobject = new Object[]{"adData_", "adDataVersion_", "configurationToken_"};
                    return HeaderBiddingAdMarkup.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\n\u0002\u0004\u0003\n", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new HeaderBiddingAdMarkup();
        }

        @Override
        public ByteString getAdData() {
            return this.adData_;
        }

        @Override
        public int getAdDataVersion() {
            return this.adDataVersion_;
        }

        @Override
        public ByteString getConfigurationToken() {
            return this.configurationToken_;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<HeaderBiddingAdMarkup, Builder>
        implements HeaderBiddingAdMarkupOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearAdData() {
                this.copyOnWrite();
                ((HeaderBiddingAdMarkup)this.instance).clearAdData();
                return this;
            }

            public Builder clearAdDataVersion() {
                this.copyOnWrite();
                ((HeaderBiddingAdMarkup)this.instance).clearAdDataVersion();
                return this;
            }

            public Builder clearConfigurationToken() {
                this.copyOnWrite();
                ((HeaderBiddingAdMarkup)this.instance).clearConfigurationToken();
                return this;
            }

            @Override
            public ByteString getAdData() {
                return ((HeaderBiddingAdMarkup)this.instance).getAdData();
            }

            @Override
            public int getAdDataVersion() {
                return ((HeaderBiddingAdMarkup)this.instance).getAdDataVersion();
            }

            @Override
            public ByteString getConfigurationToken() {
                return ((HeaderBiddingAdMarkup)this.instance).getConfigurationToken();
            }

            public Builder setAdData(ByteString byteString) {
                this.copyOnWrite();
                ((HeaderBiddingAdMarkup)this.instance).setAdData(byteString);
                return this;
            }

            public Builder setAdDataVersion(int n) {
                this.copyOnWrite();
                ((HeaderBiddingAdMarkup)this.instance).setAdDataVersion(n);
                return this;
            }

            public Builder setConfigurationToken(ByteString byteString) {
                this.copyOnWrite();
                ((HeaderBiddingAdMarkup)this.instance).setConfigurationToken(byteString);
                return this;
            }
        }

    }

    public static interface HeaderBiddingAdMarkupOrBuilder
    extends MessageLiteOrBuilder {
        public ByteString getAdData();

        public int getAdDataVersion();

        public ByteString getConfigurationToken();
    }

}

