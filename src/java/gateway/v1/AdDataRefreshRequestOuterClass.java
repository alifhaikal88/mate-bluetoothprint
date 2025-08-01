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
 *  gateway.v1.DynamicDeviceInfoOuterClass
 *  gateway.v1.DynamicDeviceInfoOuterClass$DynamicDeviceInfo
 *  gateway.v1.DynamicDeviceInfoOuterClass$DynamicDeviceInfo$Builder
 *  gateway.v1.StaticDeviceInfoOuterClass
 *  gateway.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo
 *  gateway.v1.StaticDeviceInfoOuterClass$StaticDeviceInfo$Builder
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
import gateway.v1.CampaignStateOuterClass;
import gateway.v1.DynamicDeviceInfoOuterClass;
import gateway.v1.SessionCountersOuterClass;
import gateway.v1.StaticDeviceInfoOuterClass;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class AdDataRefreshRequestOuterClass {
    private AdDataRefreshRequestOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class AdDataRefreshRequest
    extends GeneratedMessageLite<AdDataRefreshRequest, Builder>
    implements AdDataRefreshRequestOrBuilder {
        public static final int AD_DATA_REFRESH_TOKEN_FIELD_NUMBER = 6;
        public static final int CAMPAIGN_STATE_FIELD_NUMBER = 4;
        private static final AdDataRefreshRequest DEFAULT_INSTANCE;
        public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 3;
        public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 5;
        private static volatile Parser<AdDataRefreshRequest> PARSER;
        public static final int SESSION_COUNTERS_FIELD_NUMBER = 1;
        public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 2;
        private ByteString adDataRefreshToken_ = ByteString.EMPTY;
        private CampaignStateOuterClass.CampaignState campaignState_;
        private DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo_;
        private ByteString impressionOpportunityId_ = ByteString.EMPTY;
        private SessionCountersOuterClass.SessionCounters sessionCounters_;
        private StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo_;

        static {
            AdDataRefreshRequest adDataRefreshRequest;
            DEFAULT_INSTANCE = adDataRefreshRequest = new AdDataRefreshRequest();
            GeneratedMessageLite.registerDefaultInstance(AdDataRefreshRequest.class, (GeneratedMessageLite)adDataRefreshRequest);
        }

        private AdDataRefreshRequest() {
        }

        private void clearAdDataRefreshToken() {
            this.adDataRefreshToken_ = AdDataRefreshRequest.getDefaultInstance().getAdDataRefreshToken();
        }

        private void clearCampaignState() {
            this.campaignState_ = null;
        }

        private void clearDynamicDeviceInfo() {
            this.dynamicDeviceInfo_ = null;
        }

        private void clearImpressionOpportunityId() {
            this.impressionOpportunityId_ = AdDataRefreshRequest.getDefaultInstance().getImpressionOpportunityId();
        }

        private void clearSessionCounters() {
            this.sessionCounters_ = null;
        }

        private void clearStaticDeviceInfo() {
            this.staticDeviceInfo_ = null;
        }

        public static AdDataRefreshRequest getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeCampaignState(CampaignStateOuterClass.CampaignState campaignState) {
            campaignState.getClass();
            CampaignStateOuterClass.CampaignState campaignState2 = this.campaignState_;
            if (campaignState2 != null && campaignState2 != CampaignStateOuterClass.CampaignState.getDefaultInstance()) {
                this.campaignState_ = (CampaignStateOuterClass.CampaignState)((CampaignStateOuterClass.CampaignState$Builder)CampaignStateOuterClass.CampaignState.newBuilder(this.campaignState_).mergeFrom((GeneratedMessageLite)campaignState)).buildPartial();
                return;
            }
            this.campaignState_ = campaignState;
        }

        private void mergeDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo) {
            dynamicDeviceInfo.getClass();
            DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo2 = this.dynamicDeviceInfo_;
            if (dynamicDeviceInfo2 != null && dynamicDeviceInfo2 != DynamicDeviceInfoOuterClass.DynamicDeviceInfo.getDefaultInstance()) {
                this.dynamicDeviceInfo_ = (DynamicDeviceInfoOuterClass.DynamicDeviceInfo)((DynamicDeviceInfoOuterClass.DynamicDeviceInfo.Builder)DynamicDeviceInfoOuterClass.DynamicDeviceInfo.newBuilder((DynamicDeviceInfoOuterClass.DynamicDeviceInfo)this.dynamicDeviceInfo_).mergeFrom((GeneratedMessageLite)dynamicDeviceInfo)).buildPartial();
                return;
            }
            this.dynamicDeviceInfo_ = dynamicDeviceInfo;
        }

        private void mergeSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
            sessionCounters.getClass();
            SessionCountersOuterClass.SessionCounters sessionCounters2 = this.sessionCounters_;
            if (sessionCounters2 != null && sessionCounters2 != SessionCountersOuterClass.SessionCounters.getDefaultInstance()) {
                this.sessionCounters_ = (SessionCountersOuterClass.SessionCounters)((SessionCountersOuterClass.SessionCounters.Builder)SessionCountersOuterClass.SessionCounters.newBuilder(this.sessionCounters_).mergeFrom((GeneratedMessageLite)sessionCounters)).buildPartial();
                return;
            }
            this.sessionCounters_ = sessionCounters;
        }

        private void mergeStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo) {
            staticDeviceInfo.getClass();
            StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo2 = this.staticDeviceInfo_;
            if (staticDeviceInfo2 != null && staticDeviceInfo2 != StaticDeviceInfoOuterClass.StaticDeviceInfo.getDefaultInstance()) {
                this.staticDeviceInfo_ = (StaticDeviceInfoOuterClass.StaticDeviceInfo)((StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder)StaticDeviceInfoOuterClass.StaticDeviceInfo.newBuilder((StaticDeviceInfoOuterClass.StaticDeviceInfo)this.staticDeviceInfo_).mergeFrom((GeneratedMessageLite)staticDeviceInfo)).buildPartial();
                return;
            }
            this.staticDeviceInfo_ = staticDeviceInfo;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(AdDataRefreshRequest adDataRefreshRequest) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)adDataRefreshRequest);
        }

        public static AdDataRefreshRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AdDataRefreshRequest)AdDataRefreshRequest.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdDataRefreshRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdDataRefreshRequest)AdDataRefreshRequest.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static AdDataRefreshRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static AdDataRefreshRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshRequest parseFrom(InputStream inputStream) throws IOException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdDataRefreshRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static AdDataRefreshRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdDataRefreshRequest parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static AdDataRefreshRequest parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdDataRefreshRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<AdDataRefreshRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdDataRefreshToken(ByteString byteString) {
            byteString.getClass();
            this.adDataRefreshToken_ = byteString;
        }

        private void setCampaignState(CampaignStateOuterClass.CampaignState campaignState) {
            campaignState.getClass();
            this.campaignState_ = campaignState;
        }

        private void setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo) {
            dynamicDeviceInfo.getClass();
            this.dynamicDeviceInfo_ = dynamicDeviceInfo;
        }

        private void setImpressionOpportunityId(ByteString byteString) {
            byteString.getClass();
            this.impressionOpportunityId_ = byteString;
        }

        private void setSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
            sessionCounters.getClass();
            this.sessionCounters_ = sessionCounters;
        }

        private void setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo) {
            staticDeviceInfo.getClass();
            this.staticDeviceInfo_ = staticDeviceInfo;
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
                    Parser<AdDataRefreshRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<AdDataRefreshRequest> class_ = AdDataRefreshRequest.class;
                    synchronized (AdDataRefreshRequest.class) {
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
                    Object[] arrobject = new Object[]{"sessionCounters_", "staticDeviceInfo_", "dynamicDeviceInfo_", "campaignState_", "impressionOpportunityId_", "adDataRefreshToken_"};
                    return AdDataRefreshRequest.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t\u0005\n\u0006\n", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new AdDataRefreshRequest();
        }

        @Override
        public ByteString getAdDataRefreshToken() {
            return this.adDataRefreshToken_;
        }

        @Override
        public CampaignStateOuterClass.CampaignState getCampaignState() {
            CampaignStateOuterClass.CampaignState campaignState = this.campaignState_;
            if (campaignState == null) {
                campaignState = CampaignStateOuterClass.CampaignState.getDefaultInstance();
            }
            return campaignState;
        }

        @Override
        public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo() {
            DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo = this.dynamicDeviceInfo_;
            if (dynamicDeviceInfo == null) {
                dynamicDeviceInfo = DynamicDeviceInfoOuterClass.DynamicDeviceInfo.getDefaultInstance();
            }
            return dynamicDeviceInfo;
        }

        @Override
        public ByteString getImpressionOpportunityId() {
            return this.impressionOpportunityId_;
        }

        @Override
        public SessionCountersOuterClass.SessionCounters getSessionCounters() {
            SessionCountersOuterClass.SessionCounters sessionCounters = this.sessionCounters_;
            if (sessionCounters == null) {
                sessionCounters = SessionCountersOuterClass.SessionCounters.getDefaultInstance();
            }
            return sessionCounters;
        }

        @Override
        public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo() {
            StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo = this.staticDeviceInfo_;
            if (staticDeviceInfo == null) {
                staticDeviceInfo = StaticDeviceInfoOuterClass.StaticDeviceInfo.getDefaultInstance();
            }
            return staticDeviceInfo;
        }

        @Override
        public boolean hasCampaignState() {
            return this.campaignState_ != null;
        }

        @Override
        public boolean hasDynamicDeviceInfo() {
            return this.dynamicDeviceInfo_ != null;
        }

        @Override
        public boolean hasSessionCounters() {
            return this.sessionCounters_ != null;
        }

        @Override
        public boolean hasStaticDeviceInfo() {
            return this.staticDeviceInfo_ != null;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<AdDataRefreshRequest, Builder>
        implements AdDataRefreshRequestOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearAdDataRefreshToken() {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).clearAdDataRefreshToken();
                return this;
            }

            public Builder clearCampaignState() {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).clearCampaignState();
                return this;
            }

            public Builder clearDynamicDeviceInfo() {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).clearDynamicDeviceInfo();
                return this;
            }

            public Builder clearImpressionOpportunityId() {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).clearImpressionOpportunityId();
                return this;
            }

            public Builder clearSessionCounters() {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).clearSessionCounters();
                return this;
            }

            public Builder clearStaticDeviceInfo() {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).clearStaticDeviceInfo();
                return this;
            }

            @Override
            public ByteString getAdDataRefreshToken() {
                return ((AdDataRefreshRequest)this.instance).getAdDataRefreshToken();
            }

            @Override
            public CampaignStateOuterClass.CampaignState getCampaignState() {
                return ((AdDataRefreshRequest)this.instance).getCampaignState();
            }

            @Override
            public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo() {
                return ((AdDataRefreshRequest)this.instance).getDynamicDeviceInfo();
            }

            @Override
            public ByteString getImpressionOpportunityId() {
                return ((AdDataRefreshRequest)this.instance).getImpressionOpportunityId();
            }

            @Override
            public SessionCountersOuterClass.SessionCounters getSessionCounters() {
                return ((AdDataRefreshRequest)this.instance).getSessionCounters();
            }

            @Override
            public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo() {
                return ((AdDataRefreshRequest)this.instance).getStaticDeviceInfo();
            }

            @Override
            public boolean hasCampaignState() {
                return ((AdDataRefreshRequest)this.instance).hasCampaignState();
            }

            @Override
            public boolean hasDynamicDeviceInfo() {
                return ((AdDataRefreshRequest)this.instance).hasDynamicDeviceInfo();
            }

            @Override
            public boolean hasSessionCounters() {
                return ((AdDataRefreshRequest)this.instance).hasSessionCounters();
            }

            @Override
            public boolean hasStaticDeviceInfo() {
                return ((AdDataRefreshRequest)this.instance).hasStaticDeviceInfo();
            }

            public Builder mergeCampaignState(CampaignStateOuterClass.CampaignState campaignState) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).mergeCampaignState(campaignState);
                return this;
            }

            public Builder mergeDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).mergeDynamicDeviceInfo(dynamicDeviceInfo);
                return this;
            }

            public Builder mergeSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).mergeSessionCounters(sessionCounters);
                return this;
            }

            public Builder mergeStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).mergeStaticDeviceInfo(staticDeviceInfo);
                return this;
            }

            public Builder setAdDataRefreshToken(ByteString byteString) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setAdDataRefreshToken(byteString);
                return this;
            }

            public Builder setCampaignState(CampaignStateOuterClass.CampaignState$Builder campaignState$Builder) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setCampaignState((CampaignStateOuterClass.CampaignState)campaignState$Builder.build());
                return this;
            }

            public Builder setCampaignState(CampaignStateOuterClass.CampaignState campaignState) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setCampaignState(campaignState);
                return this;
            }

            public Builder setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo.Builder builder) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setDynamicDeviceInfo((DynamicDeviceInfoOuterClass.DynamicDeviceInfo)builder.build());
                return this;
            }

            public Builder setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setDynamicDeviceInfo(dynamicDeviceInfo);
                return this;
            }

            public Builder setImpressionOpportunityId(ByteString byteString) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setImpressionOpportunityId(byteString);
                return this;
            }

            public Builder setSessionCounters(SessionCountersOuterClass.SessionCounters.Builder builder) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setSessionCounters((SessionCountersOuterClass.SessionCounters)builder.build());
                return this;
            }

            public Builder setSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setSessionCounters(sessionCounters);
                return this;
            }

            public Builder setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder builder) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo)builder.build());
                return this;
            }

            public Builder setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo) {
                this.copyOnWrite();
                ((AdDataRefreshRequest)this.instance).setStaticDeviceInfo(staticDeviceInfo);
                return this;
            }
        }

    }

    public static interface AdDataRefreshRequestOrBuilder
    extends MessageLiteOrBuilder {
        public ByteString getAdDataRefreshToken();

        public CampaignStateOuterClass.CampaignState getCampaignState();

        public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo();

        public ByteString getImpressionOpportunityId();

        public SessionCountersOuterClass.SessionCounters getSessionCounters();

        public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo();

        public boolean hasCampaignState();

        public boolean hasDynamicDeviceInfo();

        public boolean hasSessionCounters();

        public boolean hasStaticDeviceInfo();
    }

}

