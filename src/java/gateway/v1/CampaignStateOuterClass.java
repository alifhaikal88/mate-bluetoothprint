/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.AbstractMessageLite
 *  com.google.protobuf.ByteString
 *  com.google.protobuf.CodedInputStream
 *  com.google.protobuf.ExtensionRegistryLite
 *  com.google.protobuf.GeneratedMessageLite
 *  com.google.protobuf.GeneratedMessageLite$Builder
 *  com.google.protobuf.GeneratedMessageLite$DefaultInstanceBasedParser
 *  com.google.protobuf.GeneratedMessageLite$MethodToInvoke
 *  com.google.protobuf.Internal
 *  com.google.protobuf.Internal$ProtobufList
 *  com.google.protobuf.InvalidProtocolBufferException
 *  com.google.protobuf.MessageLite
 *  com.google.protobuf.MessageLiteOrBuilder
 *  com.google.protobuf.Parser
 *  gateway.v1.TimestampsOuterClass
 *  gateway.v1.TimestampsOuterClass$Timestamps
 *  gateway.v1.TimestampsOuterClass$Timestamps$Builder
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.Iterable
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.nio.ByteBuffer
 *  java.util.Collections
 *  java.util.List
 */
package gateway.v1;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import gateway.v1.TimestampsOuterClass;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class CampaignStateOuterClass {
    private CampaignStateOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class Campaign
    extends GeneratedMessageLite<Campaign, Builder>
    implements CampaignOrBuilder {
        public static final int DATA_FIELD_NUMBER = 2;
        public static final int DATA_VERSION_FIELD_NUMBER = 1;
        private static final Campaign DEFAULT_INSTANCE;
        public static final int IMPRESSION_OPPORTUNITY_ID_FIELD_NUMBER = 4;
        public static final int LOAD_TIMESTAMP_FIELD_NUMBER = 5;
        private static volatile Parser<Campaign> PARSER;
        public static final int PLACEMENT_ID_FIELD_NUMBER = 3;
        public static final int SHOW_TIMESTAMP_FIELD_NUMBER = 6;
        private int bitField0_;
        private int dataVersion_;
        private ByteString data_ = ByteString.EMPTY;
        private ByteString impressionOpportunityId_ = ByteString.EMPTY;
        private TimestampsOuterClass.Timestamps loadTimestamp_;
        private String placementId_ = "";
        private TimestampsOuterClass.Timestamps showTimestamp_;

        static {
            Campaign campaign;
            DEFAULT_INSTANCE = campaign = new Campaign();
            GeneratedMessageLite.registerDefaultInstance(Campaign.class, (GeneratedMessageLite)campaign);
        }

        private Campaign() {
        }

        private void clearData() {
            this.data_ = Campaign.getDefaultInstance().getData();
        }

        private void clearDataVersion() {
            this.dataVersion_ = 0;
        }

        private void clearImpressionOpportunityId() {
            this.impressionOpportunityId_ = Campaign.getDefaultInstance().getImpressionOpportunityId();
        }

        private void clearLoadTimestamp() {
            this.loadTimestamp_ = null;
        }

        private void clearPlacementId() {
            this.placementId_ = Campaign.getDefaultInstance().getPlacementId();
        }

        private void clearShowTimestamp() {
            this.showTimestamp_ = null;
            this.bitField0_ = -2 & this.bitField0_;
        }

        public static Campaign getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private void mergeLoadTimestamp(TimestampsOuterClass.Timestamps timestamps) {
            timestamps.getClass();
            TimestampsOuterClass.Timestamps timestamps2 = this.loadTimestamp_;
            if (timestamps2 != null && timestamps2 != TimestampsOuterClass.Timestamps.getDefaultInstance()) {
                this.loadTimestamp_ = (TimestampsOuterClass.Timestamps)((TimestampsOuterClass.Timestamps.Builder)TimestampsOuterClass.Timestamps.newBuilder((TimestampsOuterClass.Timestamps)this.loadTimestamp_).mergeFrom((GeneratedMessageLite)timestamps)).buildPartial();
                return;
            }
            this.loadTimestamp_ = timestamps;
        }

        private void mergeShowTimestamp(TimestampsOuterClass.Timestamps timestamps) {
            timestamps.getClass();
            TimestampsOuterClass.Timestamps timestamps2 = this.showTimestamp_;
            this.showTimestamp_ = timestamps2 != null && timestamps2 != TimestampsOuterClass.Timestamps.getDefaultInstance() ? (TimestampsOuterClass.Timestamps)((TimestampsOuterClass.Timestamps.Builder)TimestampsOuterClass.Timestamps.newBuilder((TimestampsOuterClass.Timestamps)this.showTimestamp_).mergeFrom((GeneratedMessageLite)timestamps)).buildPartial() : timestamps;
            this.bitField0_ = 1 | this.bitField0_;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Campaign campaign) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)campaign);
        }

        public static Campaign parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Campaign)Campaign.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static Campaign parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Campaign)Campaign.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Campaign parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static Campaign parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Campaign parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static Campaign parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Campaign parseFrom(InputStream inputStream) throws IOException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static Campaign parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Campaign parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static Campaign parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Campaign parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static Campaign parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Campaign)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<Campaign> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setData(ByteString byteString) {
            byteString.getClass();
            this.data_ = byteString;
        }

        private void setDataVersion(int n) {
            this.dataVersion_ = n;
        }

        private void setImpressionOpportunityId(ByteString byteString) {
            byteString.getClass();
            this.impressionOpportunityId_ = byteString;
        }

        private void setLoadTimestamp(TimestampsOuterClass.Timestamps timestamps) {
            timestamps.getClass();
            this.loadTimestamp_ = timestamps;
        }

        private void setPlacementId(String string2) {
            string2.getClass();
            this.placementId_ = string2;
        }

        private void setPlacementIdBytes(ByteString byteString) {
            Campaign.checkByteStringIsUtf8((ByteString)byteString);
            this.placementId_ = byteString.toStringUtf8();
        }

        private void setShowTimestamp(TimestampsOuterClass.Timestamps timestamps) {
            timestamps.getClass();
            this.showTimestamp_ = timestamps;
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
                    Parser<Campaign> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<Campaign> class_ = Campaign.class;
                    synchronized (Campaign.class) {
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
                    Object[] arrobject = new Object[]{"bitField0_", "dataVersion_", "data_", "placementId_", "impressionOpportunityId_", "loadTimestamp_", "showTimestamp_"};
                    return Campaign.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u0004\u0002\n\u0003\u0208\u0004\n\u0005\t\u0006\u1009\u0000", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new Campaign();
        }

        @Override
        public ByteString getData() {
            return this.data_;
        }

        @Override
        public int getDataVersion() {
            return this.dataVersion_;
        }

        @Override
        public ByteString getImpressionOpportunityId() {
            return this.impressionOpportunityId_;
        }

        @Override
        public TimestampsOuterClass.Timestamps getLoadTimestamp() {
            TimestampsOuterClass.Timestamps timestamps = this.loadTimestamp_;
            if (timestamps == null) {
                timestamps = TimestampsOuterClass.Timestamps.getDefaultInstance();
            }
            return timestamps;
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
        public TimestampsOuterClass.Timestamps getShowTimestamp() {
            TimestampsOuterClass.Timestamps timestamps = this.showTimestamp_;
            if (timestamps == null) {
                timestamps = TimestampsOuterClass.Timestamps.getDefaultInstance();
            }
            return timestamps;
        }

        @Override
        public boolean hasLoadTimestamp() {
            return this.loadTimestamp_ != null;
        }

        @Override
        public boolean hasShowTimestamp() {
            return (1 & this.bitField0_) != 0;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<Campaign, Builder>
        implements CampaignOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearData() {
                this.copyOnWrite();
                ((Campaign)this.instance).clearData();
                return this;
            }

            public Builder clearDataVersion() {
                this.copyOnWrite();
                ((Campaign)this.instance).clearDataVersion();
                return this;
            }

            public Builder clearImpressionOpportunityId() {
                this.copyOnWrite();
                ((Campaign)this.instance).clearImpressionOpportunityId();
                return this;
            }

            public Builder clearLoadTimestamp() {
                this.copyOnWrite();
                ((Campaign)this.instance).clearLoadTimestamp();
                return this;
            }

            public Builder clearPlacementId() {
                this.copyOnWrite();
                ((Campaign)this.instance).clearPlacementId();
                return this;
            }

            public Builder clearShowTimestamp() {
                this.copyOnWrite();
                ((Campaign)this.instance).clearShowTimestamp();
                return this;
            }

            @Override
            public ByteString getData() {
                return ((Campaign)this.instance).getData();
            }

            @Override
            public int getDataVersion() {
                return ((Campaign)this.instance).getDataVersion();
            }

            @Override
            public ByteString getImpressionOpportunityId() {
                return ((Campaign)this.instance).getImpressionOpportunityId();
            }

            @Override
            public TimestampsOuterClass.Timestamps getLoadTimestamp() {
                return ((Campaign)this.instance).getLoadTimestamp();
            }

            @Override
            public String getPlacementId() {
                return ((Campaign)this.instance).getPlacementId();
            }

            @Override
            public ByteString getPlacementIdBytes() {
                return ((Campaign)this.instance).getPlacementIdBytes();
            }

            @Override
            public TimestampsOuterClass.Timestamps getShowTimestamp() {
                return ((Campaign)this.instance).getShowTimestamp();
            }

            @Override
            public boolean hasLoadTimestamp() {
                return ((Campaign)this.instance).hasLoadTimestamp();
            }

            @Override
            public boolean hasShowTimestamp() {
                return ((Campaign)this.instance).hasShowTimestamp();
            }

            public Builder mergeLoadTimestamp(TimestampsOuterClass.Timestamps timestamps) {
                this.copyOnWrite();
                ((Campaign)this.instance).mergeLoadTimestamp(timestamps);
                return this;
            }

            public Builder mergeShowTimestamp(TimestampsOuterClass.Timestamps timestamps) {
                this.copyOnWrite();
                ((Campaign)this.instance).mergeShowTimestamp(timestamps);
                return this;
            }

            public Builder setData(ByteString byteString) {
                this.copyOnWrite();
                ((Campaign)this.instance).setData(byteString);
                return this;
            }

            public Builder setDataVersion(int n) {
                this.copyOnWrite();
                ((Campaign)this.instance).setDataVersion(n);
                return this;
            }

            public Builder setImpressionOpportunityId(ByteString byteString) {
                this.copyOnWrite();
                ((Campaign)this.instance).setImpressionOpportunityId(byteString);
                return this;
            }

            public Builder setLoadTimestamp(TimestampsOuterClass.Timestamps.Builder builder) {
                this.copyOnWrite();
                ((Campaign)this.instance).setLoadTimestamp((TimestampsOuterClass.Timestamps)builder.build());
                return this;
            }

            public Builder setLoadTimestamp(TimestampsOuterClass.Timestamps timestamps) {
                this.copyOnWrite();
                ((Campaign)this.instance).setLoadTimestamp(timestamps);
                return this;
            }

            public Builder setPlacementId(String string2) {
                this.copyOnWrite();
                ((Campaign)this.instance).setPlacementId(string2);
                return this;
            }

            public Builder setPlacementIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((Campaign)this.instance).setPlacementIdBytes(byteString);
                return this;
            }

            public Builder setShowTimestamp(TimestampsOuterClass.Timestamps.Builder builder) {
                this.copyOnWrite();
                ((Campaign)this.instance).setShowTimestamp((TimestampsOuterClass.Timestamps)builder.build());
                return this;
            }

            public Builder setShowTimestamp(TimestampsOuterClass.Timestamps timestamps) {
                this.copyOnWrite();
                ((Campaign)this.instance).setShowTimestamp(timestamps);
                return this;
            }
        }

    }

    public static interface CampaignOrBuilder
    extends MessageLiteOrBuilder {
        public ByteString getData();

        public int getDataVersion();

        public ByteString getImpressionOpportunityId();

        public TimestampsOuterClass.Timestamps getLoadTimestamp();

        public String getPlacementId();

        public ByteString getPlacementIdBytes();

        public TimestampsOuterClass.Timestamps getShowTimestamp();

        public boolean hasLoadTimestamp();

        public boolean hasShowTimestamp();
    }

    public static final class CampaignState
    extends GeneratedMessageLite<CampaignState, Builder>
    implements CampaignStateOrBuilder {
        private static final CampaignState DEFAULT_INSTANCE;
        public static final int LOADED_CAMPAIGNS_FIELD_NUMBER = 1;
        private static volatile Parser<CampaignState> PARSER;
        public static final int SHOWN_CAMPAIGNS_FIELD_NUMBER = 2;
        private Internal.ProtobufList<Campaign> loadedCampaigns_ = CampaignState.emptyProtobufList();
        private Internal.ProtobufList<Campaign> shownCampaigns_ = CampaignState.emptyProtobufList();

        static {
            CampaignState campaignState;
            DEFAULT_INSTANCE = campaignState = new CampaignState();
            GeneratedMessageLite.registerDefaultInstance(CampaignState.class, (GeneratedMessageLite)campaignState);
        }

        private CampaignState() {
        }

        private void addAllLoadedCampaigns(Iterable<? extends Campaign> iterable) {
            this.ensureLoadedCampaignsIsMutable();
            AbstractMessageLite.addAll(iterable, this.loadedCampaigns_);
        }

        private void addAllShownCampaigns(Iterable<? extends Campaign> iterable) {
            this.ensureShownCampaignsIsMutable();
            AbstractMessageLite.addAll(iterable, this.shownCampaigns_);
        }

        private void addLoadedCampaigns(int n, Campaign campaign) {
            campaign.getClass();
            this.ensureLoadedCampaignsIsMutable();
            this.loadedCampaigns_.add(n, (Object)campaign);
        }

        private void addLoadedCampaigns(Campaign campaign) {
            campaign.getClass();
            this.ensureLoadedCampaignsIsMutable();
            this.loadedCampaigns_.add((Object)campaign);
        }

        private void addShownCampaigns(int n, Campaign campaign) {
            campaign.getClass();
            this.ensureShownCampaignsIsMutable();
            this.shownCampaigns_.add(n, (Object)campaign);
        }

        private void addShownCampaigns(Campaign campaign) {
            campaign.getClass();
            this.ensureShownCampaignsIsMutable();
            this.shownCampaigns_.add((Object)campaign);
        }

        private void clearLoadedCampaigns() {
            this.loadedCampaigns_ = CampaignState.emptyProtobufList();
        }

        private void clearShownCampaigns() {
            this.shownCampaigns_ = CampaignState.emptyProtobufList();
        }

        private void ensureLoadedCampaignsIsMutable() {
            Internal.ProtobufList<Campaign> protobufList = this.loadedCampaigns_;
            if (!protobufList.isModifiable()) {
                this.loadedCampaigns_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        private void ensureShownCampaignsIsMutable() {
            Internal.ProtobufList<Campaign> protobufList = this.shownCampaigns_;
            if (!protobufList.isModifiable()) {
                this.shownCampaigns_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static CampaignState getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(CampaignState campaignState) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)campaignState);
        }

        public static CampaignState parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (CampaignState)CampaignState.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static CampaignState parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignState)CampaignState.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static CampaignState parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static CampaignState parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static CampaignState parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static CampaignState parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static CampaignState parseFrom(InputStream inputStream) throws IOException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static CampaignState parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static CampaignState parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static CampaignState parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static CampaignState parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static CampaignState parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (CampaignState)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<CampaignState> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeLoadedCampaigns(int n) {
            this.ensureLoadedCampaignsIsMutable();
            this.loadedCampaigns_.remove(n);
        }

        private void removeShownCampaigns(int n) {
            this.ensureShownCampaignsIsMutable();
            this.shownCampaigns_.remove(n);
        }

        private void setLoadedCampaigns(int n, Campaign campaign) {
            campaign.getClass();
            this.ensureLoadedCampaignsIsMutable();
            this.loadedCampaigns_.set(n, (Object)campaign);
        }

        private void setShownCampaigns(int n, Campaign campaign) {
            campaign.getClass();
            this.ensureShownCampaignsIsMutable();
            this.shownCampaigns_.set(n, (Object)campaign);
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
                    Parser<CampaignState> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<CampaignState> class_ = CampaignState.class;
                    synchronized (CampaignState.class) {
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
                    Object[] arrobject = new Object[]{"loadedCampaigns_", Campaign.class, "shownCampaigns_", Campaign.class};
                    return CampaignState.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new CampaignState();
        }

        @Override
        public Campaign getLoadedCampaigns(int n) {
            return (Campaign)this.loadedCampaigns_.get(n);
        }

        @Override
        public int getLoadedCampaignsCount() {
            return this.loadedCampaigns_.size();
        }

        @Override
        public List<Campaign> getLoadedCampaignsList() {
            return this.loadedCampaigns_;
        }

        public CampaignOrBuilder getLoadedCampaignsOrBuilder(int n) {
            return (CampaignOrBuilder)this.loadedCampaigns_.get(n);
        }

        public List<? extends CampaignOrBuilder> getLoadedCampaignsOrBuilderList() {
            return this.loadedCampaigns_;
        }

        @Override
        public Campaign getShownCampaigns(int n) {
            return (Campaign)this.shownCampaigns_.get(n);
        }

        @Override
        public int getShownCampaignsCount() {
            return this.shownCampaigns_.size();
        }

        @Override
        public List<Campaign> getShownCampaignsList() {
            return this.shownCampaigns_;
        }

        public CampaignOrBuilder getShownCampaignsOrBuilder(int n) {
            return (CampaignOrBuilder)this.shownCampaigns_.get(n);
        }

        public List<? extends CampaignOrBuilder> getShownCampaignsOrBuilderList() {
            return this.shownCampaigns_;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<CampaignState, Builder>
        implements CampaignStateOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder addAllLoadedCampaigns(Iterable<? extends Campaign> iterable) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addAllLoadedCampaigns((Iterable<? extends Campaign>)iterable);
                return this;
            }

            public Builder addAllShownCampaigns(Iterable<? extends Campaign> iterable) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addAllShownCampaigns((Iterable<? extends Campaign>)iterable);
                return this;
            }

            public Builder addLoadedCampaigns(int n, Campaign.Builder builder) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addLoadedCampaigns(n, (Campaign)builder.build());
                return this;
            }

            public Builder addLoadedCampaigns(int n, Campaign campaign) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addLoadedCampaigns(n, campaign);
                return this;
            }

            public Builder addLoadedCampaigns(Campaign.Builder builder) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addLoadedCampaigns((Campaign)builder.build());
                return this;
            }

            public Builder addLoadedCampaigns(Campaign campaign) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addLoadedCampaigns(campaign);
                return this;
            }

            public Builder addShownCampaigns(int n, Campaign.Builder builder) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addShownCampaigns(n, (Campaign)builder.build());
                return this;
            }

            public Builder addShownCampaigns(int n, Campaign campaign) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addShownCampaigns(n, campaign);
                return this;
            }

            public Builder addShownCampaigns(Campaign.Builder builder) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addShownCampaigns((Campaign)builder.build());
                return this;
            }

            public Builder addShownCampaigns(Campaign campaign) {
                this.copyOnWrite();
                ((CampaignState)this.instance).addShownCampaigns(campaign);
                return this;
            }

            public Builder clearLoadedCampaigns() {
                this.copyOnWrite();
                ((CampaignState)this.instance).clearLoadedCampaigns();
                return this;
            }

            public Builder clearShownCampaigns() {
                this.copyOnWrite();
                ((CampaignState)this.instance).clearShownCampaigns();
                return this;
            }

            @Override
            public Campaign getLoadedCampaigns(int n) {
                return ((CampaignState)this.instance).getLoadedCampaigns(n);
            }

            @Override
            public int getLoadedCampaignsCount() {
                return ((CampaignState)this.instance).getLoadedCampaignsCount();
            }

            @Override
            public List<Campaign> getLoadedCampaignsList() {
                return Collections.unmodifiableList(((CampaignState)this.instance).getLoadedCampaignsList());
            }

            @Override
            public Campaign getShownCampaigns(int n) {
                return ((CampaignState)this.instance).getShownCampaigns(n);
            }

            @Override
            public int getShownCampaignsCount() {
                return ((CampaignState)this.instance).getShownCampaignsCount();
            }

            @Override
            public List<Campaign> getShownCampaignsList() {
                return Collections.unmodifiableList(((CampaignState)this.instance).getShownCampaignsList());
            }

            public Builder removeLoadedCampaigns(int n) {
                this.copyOnWrite();
                ((CampaignState)this.instance).removeLoadedCampaigns(n);
                return this;
            }

            public Builder removeShownCampaigns(int n) {
                this.copyOnWrite();
                ((CampaignState)this.instance).removeShownCampaigns(n);
                return this;
            }

            public Builder setLoadedCampaigns(int n, Campaign.Builder builder) {
                this.copyOnWrite();
                ((CampaignState)this.instance).setLoadedCampaigns(n, (Campaign)builder.build());
                return this;
            }

            public Builder setLoadedCampaigns(int n, Campaign campaign) {
                this.copyOnWrite();
                ((CampaignState)this.instance).setLoadedCampaigns(n, campaign);
                return this;
            }

            public Builder setShownCampaigns(int n, Campaign.Builder builder) {
                this.copyOnWrite();
                ((CampaignState)this.instance).setShownCampaigns(n, (Campaign)builder.build());
                return this;
            }

            public Builder setShownCampaigns(int n, Campaign campaign) {
                this.copyOnWrite();
                ((CampaignState)this.instance).setShownCampaigns(n, campaign);
                return this;
            }
        }

    }

    public static interface CampaignStateOrBuilder
    extends MessageLiteOrBuilder {
        public Campaign getLoadedCampaigns(int var1);

        public int getLoadedCampaignsCount();

        public List<Campaign> getLoadedCampaignsList();

        public Campaign getShownCampaigns(int var1);

        public int getShownCampaignsCount();

        public List<Campaign> getShownCampaignsList();
    }

}

