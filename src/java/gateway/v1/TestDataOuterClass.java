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

public final class TestDataOuterClass {
    private TestDataOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class TestData
    extends GeneratedMessageLite<TestData, Builder>
    implements TestDataOrBuilder {
        private static final TestData DEFAULT_INSTANCE;
        public static final int FORCE_CAMPAIGN_ID_FIELD_NUMBER = 1;
        public static final int FORCE_COUNTRY_FIELD_NUMBER = 2;
        public static final int FORCE_COUNTRY_SUBDIVISION_FIELD_NUMBER = 3;
        private static volatile Parser<TestData> PARSER;
        private int bitField0_;
        private String forceCampaignId_ = "";
        private String forceCountrySubdivision_ = "";
        private String forceCountry_ = "";

        static {
            TestData testData;
            DEFAULT_INSTANCE = testData = new TestData();
            GeneratedMessageLite.registerDefaultInstance(TestData.class, (GeneratedMessageLite)testData);
        }

        private TestData() {
        }

        private void clearForceCampaignId() {
            this.bitField0_ = -2 & this.bitField0_;
            this.forceCampaignId_ = TestData.getDefaultInstance().getForceCampaignId();
        }

        private void clearForceCountry() {
            this.bitField0_ = -3 & this.bitField0_;
            this.forceCountry_ = TestData.getDefaultInstance().getForceCountry();
        }

        private void clearForceCountrySubdivision() {
            this.bitField0_ = -5 & this.bitField0_;
            this.forceCountrySubdivision_ = TestData.getDefaultInstance().getForceCountrySubdivision();
        }

        public static TestData getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(TestData testData) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)testData);
        }

        public static TestData parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (TestData)TestData.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static TestData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TestData)TestData.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static TestData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static TestData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static TestData parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static TestData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static TestData parseFrom(InputStream inputStream) throws IOException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static TestData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static TestData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static TestData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static TestData parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static TestData parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (TestData)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<TestData> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setForceCampaignId(String string2) {
            string2.getClass();
            this.bitField0_ = 1 | this.bitField0_;
            this.forceCampaignId_ = string2;
        }

        private void setForceCampaignIdBytes(ByteString byteString) {
            TestData.checkByteStringIsUtf8((ByteString)byteString);
            this.forceCampaignId_ = byteString.toStringUtf8();
            this.bitField0_ = 1 | this.bitField0_;
        }

        private void setForceCountry(String string2) {
            string2.getClass();
            this.bitField0_ = 2 | this.bitField0_;
            this.forceCountry_ = string2;
        }

        private void setForceCountryBytes(ByteString byteString) {
            TestData.checkByteStringIsUtf8((ByteString)byteString);
            this.forceCountry_ = byteString.toStringUtf8();
            this.bitField0_ = 2 | this.bitField0_;
        }

        private void setForceCountrySubdivision(String string2) {
            string2.getClass();
            this.bitField0_ = 4 | this.bitField0_;
            this.forceCountrySubdivision_ = string2;
        }

        private void setForceCountrySubdivisionBytes(ByteString byteString) {
            TestData.checkByteStringIsUtf8((ByteString)byteString);
            this.forceCountrySubdivision_ = byteString.toStringUtf8();
            this.bitField0_ = 4 | this.bitField0_;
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
                    Parser<TestData> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<TestData> class_ = TestData.class;
                    synchronized (TestData.class) {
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
                    Object[] arrobject = new Object[]{"bitField0_", "forceCampaignId_", "forceCountry_", "forceCountrySubdivision_"};
                    return TestData.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1208\u0000\u0002\u1208\u0001\u0003\u1208\u0002", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new TestData();
        }

        @Override
        public String getForceCampaignId() {
            return this.forceCampaignId_;
        }

        @Override
        public ByteString getForceCampaignIdBytes() {
            return ByteString.copyFromUtf8((String)this.forceCampaignId_);
        }

        @Override
        public String getForceCountry() {
            return this.forceCountry_;
        }

        @Override
        public ByteString getForceCountryBytes() {
            return ByteString.copyFromUtf8((String)this.forceCountry_);
        }

        @Override
        public String getForceCountrySubdivision() {
            return this.forceCountrySubdivision_;
        }

        @Override
        public ByteString getForceCountrySubdivisionBytes() {
            return ByteString.copyFromUtf8((String)this.forceCountrySubdivision_);
        }

        @Override
        public boolean hasForceCampaignId() {
            return (1 & this.bitField0_) != 0;
        }

        @Override
        public boolean hasForceCountry() {
            return (2 & this.bitField0_) != 0;
        }

        @Override
        public boolean hasForceCountrySubdivision() {
            return (4 & this.bitField0_) != 0;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<TestData, Builder>
        implements TestDataOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearForceCampaignId() {
                this.copyOnWrite();
                ((TestData)this.instance).clearForceCampaignId();
                return this;
            }

            public Builder clearForceCountry() {
                this.copyOnWrite();
                ((TestData)this.instance).clearForceCountry();
                return this;
            }

            public Builder clearForceCountrySubdivision() {
                this.copyOnWrite();
                ((TestData)this.instance).clearForceCountrySubdivision();
                return this;
            }

            @Override
            public String getForceCampaignId() {
                return ((TestData)this.instance).getForceCampaignId();
            }

            @Override
            public ByteString getForceCampaignIdBytes() {
                return ((TestData)this.instance).getForceCampaignIdBytes();
            }

            @Override
            public String getForceCountry() {
                return ((TestData)this.instance).getForceCountry();
            }

            @Override
            public ByteString getForceCountryBytes() {
                return ((TestData)this.instance).getForceCountryBytes();
            }

            @Override
            public String getForceCountrySubdivision() {
                return ((TestData)this.instance).getForceCountrySubdivision();
            }

            @Override
            public ByteString getForceCountrySubdivisionBytes() {
                return ((TestData)this.instance).getForceCountrySubdivisionBytes();
            }

            @Override
            public boolean hasForceCampaignId() {
                return ((TestData)this.instance).hasForceCampaignId();
            }

            @Override
            public boolean hasForceCountry() {
                return ((TestData)this.instance).hasForceCountry();
            }

            @Override
            public boolean hasForceCountrySubdivision() {
                return ((TestData)this.instance).hasForceCountrySubdivision();
            }

            public Builder setForceCampaignId(String string2) {
                this.copyOnWrite();
                ((TestData)this.instance).setForceCampaignId(string2);
                return this;
            }

            public Builder setForceCampaignIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((TestData)this.instance).setForceCampaignIdBytes(byteString);
                return this;
            }

            public Builder setForceCountry(String string2) {
                this.copyOnWrite();
                ((TestData)this.instance).setForceCountry(string2);
                return this;
            }

            public Builder setForceCountryBytes(ByteString byteString) {
                this.copyOnWrite();
                ((TestData)this.instance).setForceCountryBytes(byteString);
                return this;
            }

            public Builder setForceCountrySubdivision(String string2) {
                this.copyOnWrite();
                ((TestData)this.instance).setForceCountrySubdivision(string2);
                return this;
            }

            public Builder setForceCountrySubdivisionBytes(ByteString byteString) {
                this.copyOnWrite();
                ((TestData)this.instance).setForceCountrySubdivisionBytes(byteString);
                return this;
            }
        }

    }

    public static interface TestDataOrBuilder
    extends MessageLiteOrBuilder {
        public String getForceCampaignId();

        public ByteString getForceCampaignIdBytes();

        public String getForceCountry();

        public ByteString getForceCountryBytes();

        public String getForceCountrySubdivision();

        public ByteString getForceCountrySubdivisionBytes();

        public boolean hasForceCampaignId();

        public boolean hasForceCountry();

        public boolean hasForceCountrySubdivision();
    }

}

