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
 *  com.google.protobuf.Internal
 *  com.google.protobuf.Internal$EnumLite
 *  com.google.protobuf.Internal$EnumLiteMap
 *  com.google.protobuf.Internal$EnumVerifier
 *  com.google.protobuf.InvalidProtocolBufferException
 *  com.google.protobuf.MapEntryLite
 *  com.google.protobuf.MapFieldLite
 *  com.google.protobuf.MessageLite
 *  com.google.protobuf.MessageLiteOrBuilder
 *  com.google.protobuf.Parser
 *  com.google.protobuf.WireFormat
 *  com.google.protobuf.WireFormat$FieldType
 *  gateway.v1.ErrorOuterClass
 *  gateway.v1.ErrorOuterClass$Error
 *  gateway.v1.ErrorOuterClass$Error$Builder
 *  gateway.v1.NativeConfigurationOuterClass
 *  gateway.v1.NativeConfigurationOuterClass$NativeConfiguration
 *  gateway.v1.NativeConfigurationOuterClass$NativeConfiguration$Builder
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.nio.ByteBuffer
 *  java.util.Collections
 *  java.util.Map
 */
package gateway.v1;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapEntryLite;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageLiteOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.WireFormat;
import gateway.v1.ErrorOuterClass;
import gateway.v1.NativeConfigurationOuterClass;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;

public final class InitializationResponseOuterClass {
    private InitializationResponseOuterClass() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class AdFormat
    extends Enum<AdFormat>
    implements Internal.EnumLite {
        private static final /* synthetic */ AdFormat[] $VALUES;
        public static final /* enum */ AdFormat AD_FORMAT_BANNER;
        public static final int AD_FORMAT_BANNER_VALUE = 3;
        public static final /* enum */ AdFormat AD_FORMAT_INTERSTITIAL;
        public static final int AD_FORMAT_INTERSTITIAL_VALUE = 1;
        public static final /* enum */ AdFormat AD_FORMAT_REWARDED;
        public static final int AD_FORMAT_REWARDED_VALUE = 2;
        public static final /* enum */ AdFormat AD_FORMAT_UNSPECIFIED;
        public static final int AD_FORMAT_UNSPECIFIED_VALUE;
        public static final /* enum */ AdFormat UNRECOGNIZED;
        private static final Internal.EnumLiteMap<AdFormat> internalValueMap;
        private final int value;

        static {
            AdFormat adFormat;
            AdFormat adFormat2;
            AdFormat adFormat3;
            AdFormat adFormat4;
            AdFormat adFormat5;
            AD_FORMAT_UNSPECIFIED = adFormat2 = new AdFormat(0);
            AD_FORMAT_INTERSTITIAL = adFormat = new AdFormat(1);
            AD_FORMAT_REWARDED = adFormat5 = new AdFormat(2);
            AD_FORMAT_BANNER = adFormat4 = new AdFormat(3);
            UNRECOGNIZED = adFormat3 = new AdFormat(-1);
            $VALUES = new AdFormat[]{adFormat2, adFormat, adFormat5, adFormat4, adFormat3};
            internalValueMap = new Internal.EnumLiteMap<AdFormat>(){

                public AdFormat findValueByNumber(int n) {
                    return AdFormat.forNumber(n);
                }
            };
        }

        private AdFormat(int n2) {
            this.value = n2;
        }

        public static AdFormat forNumber(int n) {
            if (n != 0) {
                if (n != 1) {
                    if (n != 2) {
                        if (n != 3) {
                            return null;
                        }
                        return AD_FORMAT_BANNER;
                    }
                    return AD_FORMAT_REWARDED;
                }
                return AD_FORMAT_INTERSTITIAL;
            }
            return AD_FORMAT_UNSPECIFIED;
        }

        public static Internal.EnumLiteMap<AdFormat> internalGetValueMap() {
            return internalValueMap;
        }

        public static Internal.EnumVerifier internalGetVerifier() {
            return AdFormatVerifier.INSTANCE;
        }

        @Deprecated
        public static AdFormat valueOf(int n) {
            return AdFormat.forNumber(n);
        }

        public static AdFormat valueOf(String string2) {
            return (AdFormat)Enum.valueOf(AdFormat.class, (String)string2);
        }

        public static AdFormat[] values() {
            return (AdFormat[])$VALUES.clone();
        }

        public final int getNumber() {
            if (this != UNRECOGNIZED) {
                return this.value;
            }
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
        }

        private static final class AdFormatVerifier
        implements Internal.EnumVerifier {
            static final Internal.EnumVerifier INSTANCE = new AdFormatVerifier();

            private AdFormatVerifier() {
            }

            public boolean isInRange(int n) {
                return AdFormat.forNumber(n) != null;
            }
        }

    }

    public static final class InitializationResponse
    extends GeneratedMessageLite<InitializationResponse, Builder>
    implements InitializationResponseOrBuilder {
        public static final int COUNT_OF_LAST_SHOWN_CAMPAIGNS_FIELD_NUMBER = 5;
        private static final InitializationResponse DEFAULT_INSTANCE;
        public static final int ERROR_FIELD_NUMBER = 3;
        public static final int NATIVE_CONFIGURATION_FIELD_NUMBER = 1;
        private static volatile Parser<InitializationResponse> PARSER;
        public static final int SCAR_PLACEMENTS_FIELD_NUMBER = 6;
        public static final int TRIGGER_INITIALIZATION_COMPLETED_REQUEST_FIELD_NUMBER = 4;
        public static final int UNIVERSAL_REQUEST_URL_FIELD_NUMBER = 2;
        private int bitField0_;
        private int countOfLastShownCampaigns_;
        private ErrorOuterClass.Error error_;
        private NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration_;
        private MapFieldLite<String, Placement> scarPlacements_ = MapFieldLite.emptyMapField();
        private boolean triggerInitializationCompletedRequest_;
        private String universalRequestUrl_ = "";

        static {
            InitializationResponse initializationResponse;
            DEFAULT_INSTANCE = initializationResponse = new InitializationResponse();
            GeneratedMessageLite.registerDefaultInstance(InitializationResponse.class, (GeneratedMessageLite)initializationResponse);
        }

        private InitializationResponse() {
        }

        private void clearCountOfLastShownCampaigns() {
            this.countOfLastShownCampaigns_ = 0;
        }

        private void clearError() {
            this.error_ = null;
            this.bitField0_ = -3 & this.bitField0_;
        }

        private void clearNativeConfiguration() {
            this.nativeConfiguration_ = null;
        }

        private void clearTriggerInitializationCompletedRequest() {
            this.triggerInitializationCompletedRequest_ = false;
        }

        private void clearUniversalRequestUrl() {
            this.bitField0_ = -2 & this.bitField0_;
            this.universalRequestUrl_ = InitializationResponse.getDefaultInstance().getUniversalRequestUrl();
        }

        public static InitializationResponse getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        private Map<String, Placement> getMutableScarPlacementsMap() {
            return this.internalGetMutableScarPlacements();
        }

        private MapFieldLite<String, Placement> internalGetMutableScarPlacements() {
            if (!this.scarPlacements_.isMutable()) {
                this.scarPlacements_ = this.scarPlacements_.mutableCopy();
            }
            return this.scarPlacements_;
        }

        private MapFieldLite<String, Placement> internalGetScarPlacements() {
            return this.scarPlacements_;
        }

        private void mergeError(ErrorOuterClass.Error error) {
            error.getClass();
            ErrorOuterClass.Error error2 = this.error_;
            this.error_ = error2 != null && error2 != ErrorOuterClass.Error.getDefaultInstance() ? (ErrorOuterClass.Error)((ErrorOuterClass.Error.Builder)ErrorOuterClass.Error.newBuilder((ErrorOuterClass.Error)this.error_).mergeFrom((GeneratedMessageLite)error)).buildPartial() : error;
            this.bitField0_ = 2 | this.bitField0_;
        }

        private void mergeNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration) {
            nativeConfiguration.getClass();
            NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration2 = this.nativeConfiguration_;
            if (nativeConfiguration2 != null && nativeConfiguration2 != NativeConfigurationOuterClass.NativeConfiguration.getDefaultInstance()) {
                this.nativeConfiguration_ = (NativeConfigurationOuterClass.NativeConfiguration)((NativeConfigurationOuterClass.NativeConfiguration.Builder)NativeConfigurationOuterClass.NativeConfiguration.newBuilder((NativeConfigurationOuterClass.NativeConfiguration)this.nativeConfiguration_).mergeFrom((GeneratedMessageLite)nativeConfiguration)).buildPartial();
                return;
            }
            this.nativeConfiguration_ = nativeConfiguration;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(InitializationResponse initializationResponse) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)initializationResponse);
        }

        public static InitializationResponse parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (InitializationResponse)InitializationResponse.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static InitializationResponse parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InitializationResponse)InitializationResponse.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static InitializationResponse parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static InitializationResponse parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static InitializationResponse parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static InitializationResponse parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static InitializationResponse parseFrom(InputStream inputStream) throws IOException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static InitializationResponse parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static InitializationResponse parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static InitializationResponse parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static InitializationResponse parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static InitializationResponse parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (InitializationResponse)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<InitializationResponse> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setCountOfLastShownCampaigns(int n) {
            this.countOfLastShownCampaigns_ = n;
        }

        private void setError(ErrorOuterClass.Error error) {
            error.getClass();
            this.error_ = error;
            this.bitField0_ = 2 | this.bitField0_;
        }

        private void setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration) {
            nativeConfiguration.getClass();
            this.nativeConfiguration_ = nativeConfiguration;
        }

        private void setTriggerInitializationCompletedRequest(boolean bl) {
            this.triggerInitializationCompletedRequest_ = bl;
        }

        private void setUniversalRequestUrl(String string2) {
            string2.getClass();
            this.bitField0_ = 1 | this.bitField0_;
            this.universalRequestUrl_ = string2;
        }

        private void setUniversalRequestUrlBytes(ByteString byteString) {
            InitializationResponse.checkByteStringIsUtf8((ByteString)byteString);
            this.universalRequestUrl_ = byteString.toStringUtf8();
            this.bitField0_ = 1 | this.bitField0_;
        }

        @Override
        public boolean containsScarPlacements(String string2) {
            string2.getClass();
            return this.internalGetScarPlacements().containsKey((Object)string2);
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
                    Parser<InitializationResponse> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<InitializationResponse> class_ = InitializationResponse.class;
                    synchronized (InitializationResponse.class) {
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
                    Object[] arrobject = new Object[]{"bitField0_", "nativeConfiguration_", "universalRequestUrl_", "error_", "triggerInitializationCompletedRequest_", "countOfLastShownCampaigns_", "scarPlacements_", ScarPlacementsDefaultEntryHolder.defaultEntry};
                    return InitializationResponse.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0001\u0000\u0000\u0001\t\u0002\u1208\u0000\u0003\u1009\u0001\u0004\u0007\u0005\u0004\u00062", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new InitializationResponse();
        }

        @Override
        public int getCountOfLastShownCampaigns() {
            return this.countOfLastShownCampaigns_;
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
        public NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration() {
            NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration = this.nativeConfiguration_;
            if (nativeConfiguration == null) {
                nativeConfiguration = NativeConfigurationOuterClass.NativeConfiguration.getDefaultInstance();
            }
            return nativeConfiguration;
        }

        @Deprecated
        @Override
        public Map<String, Placement> getScarPlacements() {
            return this.getScarPlacementsMap();
        }

        @Override
        public int getScarPlacementsCount() {
            return this.internalGetScarPlacements().size();
        }

        @Override
        public Map<String, Placement> getScarPlacementsMap() {
            return Collections.unmodifiableMap(this.internalGetScarPlacements());
        }

        @Override
        public Placement getScarPlacementsOrDefault(String string2, Placement placement) {
            string2.getClass();
            MapFieldLite<String, Placement> mapFieldLite = this.internalGetScarPlacements();
            if (mapFieldLite.containsKey((Object)string2)) {
                placement = (Placement)mapFieldLite.get((Object)string2);
            }
            return placement;
        }

        @Override
        public Placement getScarPlacementsOrThrow(String string2) {
            string2.getClass();
            MapFieldLite<String, Placement> mapFieldLite = this.internalGetScarPlacements();
            if (mapFieldLite.containsKey((Object)string2)) {
                return (Placement)mapFieldLite.get((Object)string2);
            }
            throw new IllegalArgumentException();
        }

        @Override
        public boolean getTriggerInitializationCompletedRequest() {
            return this.triggerInitializationCompletedRequest_;
        }

        @Override
        public String getUniversalRequestUrl() {
            return this.universalRequestUrl_;
        }

        @Override
        public ByteString getUniversalRequestUrlBytes() {
            return ByteString.copyFromUtf8((String)this.universalRequestUrl_);
        }

        @Override
        public boolean hasError() {
            return (2 & this.bitField0_) != 0;
        }

        @Override
        public boolean hasNativeConfiguration() {
            return this.nativeConfiguration_ != null;
        }

        @Override
        public boolean hasUniversalRequestUrl() {
            return (1 & this.bitField0_) != 0;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<InitializationResponse, Builder>
        implements InitializationResponseOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearCountOfLastShownCampaigns() {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).clearCountOfLastShownCampaigns();
                return this;
            }

            public Builder clearError() {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).clearError();
                return this;
            }

            public Builder clearNativeConfiguration() {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).clearNativeConfiguration();
                return this;
            }

            public Builder clearScarPlacements() {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).getMutableScarPlacementsMap().clear();
                return this;
            }

            public Builder clearTriggerInitializationCompletedRequest() {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).clearTriggerInitializationCompletedRequest();
                return this;
            }

            public Builder clearUniversalRequestUrl() {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).clearUniversalRequestUrl();
                return this;
            }

            @Override
            public boolean containsScarPlacements(String string2) {
                string2.getClass();
                return ((InitializationResponse)this.instance).getScarPlacementsMap().containsKey((Object)string2);
            }

            @Override
            public int getCountOfLastShownCampaigns() {
                return ((InitializationResponse)this.instance).getCountOfLastShownCampaigns();
            }

            @Override
            public ErrorOuterClass.Error getError() {
                return ((InitializationResponse)this.instance).getError();
            }

            @Override
            public NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration() {
                return ((InitializationResponse)this.instance).getNativeConfiguration();
            }

            @Deprecated
            @Override
            public Map<String, Placement> getScarPlacements() {
                return this.getScarPlacementsMap();
            }

            @Override
            public int getScarPlacementsCount() {
                return ((InitializationResponse)this.instance).getScarPlacementsMap().size();
            }

            @Override
            public Map<String, Placement> getScarPlacementsMap() {
                return Collections.unmodifiableMap(((InitializationResponse)this.instance).getScarPlacementsMap());
            }

            @Override
            public Placement getScarPlacementsOrDefault(String string2, Placement placement) {
                string2.getClass();
                Map<String, Placement> map = ((InitializationResponse)this.instance).getScarPlacementsMap();
                if (map.containsKey((Object)string2)) {
                    placement = (Placement)map.get((Object)string2);
                }
                return placement;
            }

            @Override
            public Placement getScarPlacementsOrThrow(String string2) {
                string2.getClass();
                Map<String, Placement> map = ((InitializationResponse)this.instance).getScarPlacementsMap();
                if (map.containsKey((Object)string2)) {
                    return (Placement)map.get((Object)string2);
                }
                throw new IllegalArgumentException();
            }

            @Override
            public boolean getTriggerInitializationCompletedRequest() {
                return ((InitializationResponse)this.instance).getTriggerInitializationCompletedRequest();
            }

            @Override
            public String getUniversalRequestUrl() {
                return ((InitializationResponse)this.instance).getUniversalRequestUrl();
            }

            @Override
            public ByteString getUniversalRequestUrlBytes() {
                return ((InitializationResponse)this.instance).getUniversalRequestUrlBytes();
            }

            @Override
            public boolean hasError() {
                return ((InitializationResponse)this.instance).hasError();
            }

            @Override
            public boolean hasNativeConfiguration() {
                return ((InitializationResponse)this.instance).hasNativeConfiguration();
            }

            @Override
            public boolean hasUniversalRequestUrl() {
                return ((InitializationResponse)this.instance).hasUniversalRequestUrl();
            }

            public Builder mergeError(ErrorOuterClass.Error error) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).mergeError(error);
                return this;
            }

            public Builder mergeNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).mergeNativeConfiguration(nativeConfiguration);
                return this;
            }

            public Builder putAllScarPlacements(Map<String, Placement> map) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).getMutableScarPlacementsMap().putAll(map);
                return this;
            }

            public Builder putScarPlacements(String string2, Placement placement) {
                string2.getClass();
                placement.getClass();
                this.copyOnWrite();
                ((InitializationResponse)this.instance).getMutableScarPlacementsMap().put((Object)string2, (Object)placement);
                return this;
            }

            public Builder removeScarPlacements(String string2) {
                string2.getClass();
                this.copyOnWrite();
                ((InitializationResponse)this.instance).getMutableScarPlacementsMap().remove((Object)string2);
                return this;
            }

            public Builder setCountOfLastShownCampaigns(int n) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).setCountOfLastShownCampaigns(n);
                return this;
            }

            public Builder setError(ErrorOuterClass.Error.Builder builder) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).setError((ErrorOuterClass.Error)builder.build());
                return this;
            }

            public Builder setError(ErrorOuterClass.Error error) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).setError(error);
                return this;
            }

            public Builder setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration.Builder builder) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).setNativeConfiguration((NativeConfigurationOuterClass.NativeConfiguration)builder.build());
                return this;
            }

            public Builder setNativeConfiguration(NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).setNativeConfiguration(nativeConfiguration);
                return this;
            }

            public Builder setTriggerInitializationCompletedRequest(boolean bl) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).setTriggerInitializationCompletedRequest(bl);
                return this;
            }

            public Builder setUniversalRequestUrl(String string2) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).setUniversalRequestUrl(string2);
                return this;
            }

            public Builder setUniversalRequestUrlBytes(ByteString byteString) {
                this.copyOnWrite();
                ((InitializationResponse)this.instance).setUniversalRequestUrlBytes(byteString);
                return this;
            }
        }

        private static final class ScarPlacementsDefaultEntryHolder {
            static final MapEntryLite<String, Placement> defaultEntry = MapEntryLite.newDefaultInstance((WireFormat.FieldType)WireFormat.FieldType.STRING, (Object)"", (WireFormat.FieldType)WireFormat.FieldType.MESSAGE, (Object)Placement.getDefaultInstance());

            private ScarPlacementsDefaultEntryHolder() {
            }
        }

    }

    public static interface InitializationResponseOrBuilder
    extends MessageLiteOrBuilder {
        public boolean containsScarPlacements(String var1);

        public int getCountOfLastShownCampaigns();

        public ErrorOuterClass.Error getError();

        public NativeConfigurationOuterClass.NativeConfiguration getNativeConfiguration();

        @Deprecated
        public Map<String, Placement> getScarPlacements();

        public int getScarPlacementsCount();

        public Map<String, Placement> getScarPlacementsMap();

        public Placement getScarPlacementsOrDefault(String var1, Placement var2);

        public Placement getScarPlacementsOrThrow(String var1);

        public boolean getTriggerInitializationCompletedRequest();

        public String getUniversalRequestUrl();

        public ByteString getUniversalRequestUrlBytes();

        public boolean hasError();

        public boolean hasNativeConfiguration();

        public boolean hasUniversalRequestUrl();
    }

    public static final class Placement
    extends GeneratedMessageLite<Placement, Builder>
    implements PlacementOrBuilder {
        public static final int AD_FORMAT_FIELD_NUMBER = 1;
        private static final Placement DEFAULT_INSTANCE;
        private static volatile Parser<Placement> PARSER;
        private int adFormat_;

        static {
            Placement placement;
            DEFAULT_INSTANCE = placement = new Placement();
            GeneratedMessageLite.registerDefaultInstance(Placement.class, (GeneratedMessageLite)placement);
        }

        private Placement() {
        }

        private void clearAdFormat() {
            this.adFormat_ = 0;
        }

        public static Placement getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(Placement placement) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)placement);
        }

        public static Placement parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (Placement)Placement.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static Placement parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Placement)Placement.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Placement parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static Placement parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Placement parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static Placement parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Placement parseFrom(InputStream inputStream) throws IOException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static Placement parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Placement parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static Placement parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Placement parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static Placement parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (Placement)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<Placement> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAdFormat(AdFormat adFormat) {
            this.adFormat_ = adFormat.getNumber();
        }

        private void setAdFormatValue(int n) {
            this.adFormat_ = n;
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
                    Parser<Placement> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<Placement> class_ = Placement.class;
                    synchronized (Placement.class) {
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
                    Object[] arrobject = new Object[]{"adFormat_"};
                    return Placement.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new Placement();
        }

        @Override
        public AdFormat getAdFormat() {
            AdFormat adFormat = AdFormat.forNumber(this.adFormat_);
            if (adFormat == null) {
                adFormat = AdFormat.UNRECOGNIZED;
            }
            return adFormat;
        }

        @Override
        public int getAdFormatValue() {
            return this.adFormat_;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<Placement, Builder>
        implements PlacementOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearAdFormat() {
                this.copyOnWrite();
                ((Placement)this.instance).clearAdFormat();
                return this;
            }

            @Override
            public AdFormat getAdFormat() {
                return ((Placement)this.instance).getAdFormat();
            }

            @Override
            public int getAdFormatValue() {
                return ((Placement)this.instance).getAdFormatValue();
            }

            public Builder setAdFormat(AdFormat adFormat) {
                this.copyOnWrite();
                ((Placement)this.instance).setAdFormat(adFormat);
                return this;
            }

            public Builder setAdFormatValue(int n) {
                this.copyOnWrite();
                ((Placement)this.instance).setAdFormatValue(n);
                return this;
            }
        }

    }

    public static interface PlacementOrBuilder
    extends MessageLiteOrBuilder {
        public AdFormat getAdFormat();

        public int getAdFormatValue();
    }

}

