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

public final class AdRequestOuterClass {
    private AdRequestOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class AdRequest
    extends GeneratedMessageLite<AdRequest, Builder>
    implements AdRequestOrBuilder {
        public static final int CAMPAIGN_STATE_FIELD_NUMBER = 4;
        private static final AdRequest DEFAULT_INSTANCE;
        public static final int DYNAMIC_DEVICE_INFO_FIELD_NUMBER = 3;
        public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 5;
        private static volatile Parser<AdRequest> PARSER;
        public static final int PLACEMENT_ID_FIELD_NUMBER = 6;
        public static final int REQUEST_IMPRESSION_CONFIGURATION_FIELD_NUMBER = 7;
        public static final int SCAR_SIGNAL_FIELD_NUMBER = 8;
        public static final int SESSION_COUNTERS_FIELD_NUMBER = 1;
        public static final int STATIC_DEVICE_INFO_FIELD_NUMBER = 2;
        public static final int TCF_FIELD_NUMBER = 10;
        public static final int WEBVIEW_VERSION_FIELD_NUMBER = 9;
        private int bitField0_;
        private CampaignStateOuterClass.CampaignState campaignState_;
        private DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo_;
        private ByteString impressionOpportunityId_ = ByteString.EMPTY;
        private String placementId_ = "";
        private boolean requestImpressionConfiguration_;
        private ByteString scarSignal_ = ByteString.EMPTY;
        private SessionCountersOuterClass.SessionCounters sessionCounters_;
        private StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo_;
        private ByteString tcf_ = ByteString.EMPTY;
        private int webviewVersion_;

        static {
            AdRequest adRequest;
            DEFAULT_INSTANCE = adRequest = new AdRequest();
            GeneratedMessageLite.registerDefaultInstance(AdRequest.class, (GeneratedMessageLite)adRequest);
        }

        private AdRequest() {
        }

        private void clearCampaignState() {
            this.campaignState_ = null;
        }

        private void clearDynamicDeviceInfo() {
            this.dynamicDeviceInfo_ = null;
        }

        private void clearImpressionOpportunityId() {
            this.impressionOpportunityId_ = AdRequest.getDefaultInstance().getImpressionOpportunityId();
        }

        private void clearPlacementId() {
            this.placementId_ = AdRequest.getDefaultInstance().getPlacementId();
        }

        private void clearRequestImpressionConfiguration() {
            this.requestImpressionConfiguration_ = false;
        }

        private void clearScarSignal() {
            this.scarSignal_ = AdRequest.getDefaultInstance().getScarSignal();
        }

        private void clearSessionCounters() {
            this.sessionCounters_ = null;
        }

        private void clearStaticDeviceInfo() {
            this.staticDeviceInfo_ = null;
        }

        private void clearTcf() {
            this.bitField0_ = -3 & this.bitField0_;
            this.tcf_ = AdRequest.getDefaultInstance().getTcf();
        }

        private void clearWebviewVersion() {
            this.bitField0_ = -2 & this.bitField0_;
            this.webviewVersion_ = 0;
        }

        public static AdRequest getDefaultInstance() {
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

        public static Builder newBuilder(AdRequest adRequest) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)adRequest);
        }

        public static AdRequest parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (AdRequest)AdRequest.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdRequest parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdRequest)AdRequest.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdRequest parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static AdRequest parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdRequest parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static AdRequest parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdRequest parseFrom(InputStream inputStream) throws IOException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static AdRequest parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdRequest parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static AdRequest parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static AdRequest parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static AdRequest parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (AdRequest)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<AdRequest> parser() {
            return DEFAULT_INSTANCE.getParserForType();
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

        private void setPlacementId(String string2) {
            string2.getClass();
            this.placementId_ = string2;
        }

        private void setPlacementIdBytes(ByteString byteString) {
            AdRequest.checkByteStringIsUtf8((ByteString)byteString);
            this.placementId_ = byteString.toStringUtf8();
        }

        private void setRequestImpressionConfiguration(boolean bl) {
            this.requestImpressionConfiguration_ = bl;
        }

        private void setScarSignal(ByteString byteString) {
            byteString.getClass();
            this.scarSignal_ = byteString;
        }

        private void setSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
            sessionCounters.getClass();
            this.sessionCounters_ = sessionCounters;
        }

        private void setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo) {
            staticDeviceInfo.getClass();
            this.staticDeviceInfo_ = staticDeviceInfo;
        }

        private void setTcf(ByteString byteString) {
            byteString.getClass();
            this.bitField0_ = 2 | this.bitField0_;
            this.tcf_ = byteString;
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
                    Parser<AdRequest> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<AdRequest> class_ = AdRequest.class;
                    synchronized (AdRequest.class) {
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
                    Object[] arrobject = new Object[]{"bitField0_", "sessionCounters_", "staticDeviceInfo_", "dynamicDeviceInfo_", "campaignState_", "impressionOpportunityId_", "placementId_", "requestImpressionConfiguration_", "scarSignal_", "webviewVersion_", "tcf_"};
                    return AdRequest.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\n\u0000\u0001\u0001\n\n\u0000\u0000\u0000\u0001\t\u0002\t\u0003\t\u0004\t\u0005\n\u0006\u0208\u0007\u0007\b\n\t\u1004\u0000\n\u100a\u0001", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new AdRequest();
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
        public String getPlacementId() {
            return this.placementId_;
        }

        @Override
        public ByteString getPlacementIdBytes() {
            return ByteString.copyFromUtf8((String)this.placementId_);
        }

        @Override
        public boolean getRequestImpressionConfiguration() {
            return this.requestImpressionConfiguration_;
        }

        @Override
        public ByteString getScarSignal() {
            return this.scarSignal_;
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
        public ByteString getTcf() {
            return this.tcf_;
        }

        @Override
        public int getWebviewVersion() {
            return this.webviewVersion_;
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

        @Override
        public boolean hasTcf() {
            return (2 & this.bitField0_) != 0;
        }

        @Override
        public boolean hasWebviewVersion() {
            return (1 & this.bitField0_) != 0;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<AdRequest, Builder>
        implements AdRequestOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearCampaignState() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearCampaignState();
                return this;
            }

            public Builder clearDynamicDeviceInfo() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearDynamicDeviceInfo();
                return this;
            }

            public Builder clearImpressionOpportunityId() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearImpressionOpportunityId();
                return this;
            }

            public Builder clearPlacementId() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearPlacementId();
                return this;
            }

            public Builder clearRequestImpressionConfiguration() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearRequestImpressionConfiguration();
                return this;
            }

            public Builder clearScarSignal() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearScarSignal();
                return this;
            }

            public Builder clearSessionCounters() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearSessionCounters();
                return this;
            }

            public Builder clearStaticDeviceInfo() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearStaticDeviceInfo();
                return this;
            }

            public Builder clearTcf() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearTcf();
                return this;
            }

            public Builder clearWebviewVersion() {
                this.copyOnWrite();
                ((AdRequest)this.instance).clearWebviewVersion();
                return this;
            }

            @Override
            public CampaignStateOuterClass.CampaignState getCampaignState() {
                return ((AdRequest)this.instance).getCampaignState();
            }

            @Override
            public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo() {
                return ((AdRequest)this.instance).getDynamicDeviceInfo();
            }

            @Override
            public ByteString getImpressionOpportunityId() {
                return ((AdRequest)this.instance).getImpressionOpportunityId();
            }

            @Override
            public String getPlacementId() {
                return ((AdRequest)this.instance).getPlacementId();
            }

            @Override
            public ByteString getPlacementIdBytes() {
                return ((AdRequest)this.instance).getPlacementIdBytes();
            }

            @Override
            public boolean getRequestImpressionConfiguration() {
                return ((AdRequest)this.instance).getRequestImpressionConfiguration();
            }

            @Override
            public ByteString getScarSignal() {
                return ((AdRequest)this.instance).getScarSignal();
            }

            @Override
            public SessionCountersOuterClass.SessionCounters getSessionCounters() {
                return ((AdRequest)this.instance).getSessionCounters();
            }

            @Override
            public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo() {
                return ((AdRequest)this.instance).getStaticDeviceInfo();
            }

            @Override
            public ByteString getTcf() {
                return ((AdRequest)this.instance).getTcf();
            }

            @Override
            public int getWebviewVersion() {
                return ((AdRequest)this.instance).getWebviewVersion();
            }

            @Override
            public boolean hasCampaignState() {
                return ((AdRequest)this.instance).hasCampaignState();
            }

            @Override
            public boolean hasDynamicDeviceInfo() {
                return ((AdRequest)this.instance).hasDynamicDeviceInfo();
            }

            @Override
            public boolean hasSessionCounters() {
                return ((AdRequest)this.instance).hasSessionCounters();
            }

            @Override
            public boolean hasStaticDeviceInfo() {
                return ((AdRequest)this.instance).hasStaticDeviceInfo();
            }

            @Override
            public boolean hasTcf() {
                return ((AdRequest)this.instance).hasTcf();
            }

            @Override
            public boolean hasWebviewVersion() {
                return ((AdRequest)this.instance).hasWebviewVersion();
            }

            public Builder mergeCampaignState(CampaignStateOuterClass.CampaignState campaignState) {
                this.copyOnWrite();
                ((AdRequest)this.instance).mergeCampaignState(campaignState);
                return this;
            }

            public Builder mergeDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo) {
                this.copyOnWrite();
                ((AdRequest)this.instance).mergeDynamicDeviceInfo(dynamicDeviceInfo);
                return this;
            }

            public Builder mergeSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
                this.copyOnWrite();
                ((AdRequest)this.instance).mergeSessionCounters(sessionCounters);
                return this;
            }

            public Builder mergeStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo) {
                this.copyOnWrite();
                ((AdRequest)this.instance).mergeStaticDeviceInfo(staticDeviceInfo);
                return this;
            }

            public Builder setCampaignState(CampaignStateOuterClass.CampaignState$Builder campaignState$Builder) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setCampaignState((CampaignStateOuterClass.CampaignState)campaignState$Builder.build());
                return this;
            }

            public Builder setCampaignState(CampaignStateOuterClass.CampaignState campaignState) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setCampaignState(campaignState);
                return this;
            }

            public Builder setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo.Builder builder) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setDynamicDeviceInfo((DynamicDeviceInfoOuterClass.DynamicDeviceInfo)builder.build());
                return this;
            }

            public Builder setDynamicDeviceInfo(DynamicDeviceInfoOuterClass.DynamicDeviceInfo dynamicDeviceInfo) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setDynamicDeviceInfo(dynamicDeviceInfo);
                return this;
            }

            public Builder setImpressionOpportunityId(ByteString byteString) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setImpressionOpportunityId(byteString);
                return this;
            }

            public Builder setPlacementId(String string2) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setPlacementId(string2);
                return this;
            }

            public Builder setPlacementIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setPlacementIdBytes(byteString);
                return this;
            }

            public Builder setRequestImpressionConfiguration(boolean bl) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setRequestImpressionConfiguration(bl);
                return this;
            }

            public Builder setScarSignal(ByteString byteString) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setScarSignal(byteString);
                return this;
            }

            public Builder setSessionCounters(SessionCountersOuterClass.SessionCounters.Builder builder) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setSessionCounters((SessionCountersOuterClass.SessionCounters)builder.build());
                return this;
            }

            public Builder setSessionCounters(SessionCountersOuterClass.SessionCounters sessionCounters) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setSessionCounters(sessionCounters);
                return this;
            }

            public Builder setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo.Builder builder) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setStaticDeviceInfo((StaticDeviceInfoOuterClass.StaticDeviceInfo)builder.build());
                return this;
            }

            public Builder setStaticDeviceInfo(StaticDeviceInfoOuterClass.StaticDeviceInfo staticDeviceInfo) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setStaticDeviceInfo(staticDeviceInfo);
                return this;
            }

            public Builder setTcf(ByteString byteString) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setTcf(byteString);
                return this;
            }

            public Builder setWebviewVersion(int n) {
                this.copyOnWrite();
                ((AdRequest)this.instance).setWebviewVersion(n);
                return this;
            }
        }

    }

    public static interface AdRequestOrBuilder
    extends MessageLiteOrBuilder {
        public CampaignStateOuterClass.CampaignState getCampaignState();

        public DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfo();

        public ByteString getImpressionOpportunityId();

        public String getPlacementId();

        public ByteString getPlacementIdBytes();

        public boolean getRequestImpressionConfiguration();

        public ByteString getScarSignal();

        public SessionCountersOuterClass.SessionCounters getSessionCounters();

        public StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfo();

        public ByteString getTcf();

        public int getWebviewVersion();

        public boolean hasCampaignState();

        public boolean hasDynamicDeviceInfo();

        public boolean hasSessionCounters();

        public boolean hasStaticDeviceInfo();

        public boolean hasTcf();

        public boolean hasWebviewVersion();
    }

}

