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
 *  com.google.protobuf.Internal$EnumLite
 *  com.google.protobuf.Internal$EnumLiteMap
 *  com.google.protobuf.Internal$EnumVerifier
 *  com.google.protobuf.Internal$ProtobufList
 *  com.google.protobuf.InvalidProtocolBufferException
 *  com.google.protobuf.MessageLite
 *  com.google.protobuf.MessageLiteOrBuilder
 *  com.google.protobuf.Parser
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.Deprecated
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Iterable
 *  java.lang.NoSuchFieldError
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.nio.ByteBuffer
 *  java.util.Collections
 *  java.util.List
 */
package com.vungle.ads.internal.protos;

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
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.List;

public final class Sdk {
    private Sdk() {
    }

    public static void registerAllExtensions(ExtensionRegistryLite extensionRegistryLite) {
    }

    public static final class MetricBatch
    extends GeneratedMessageLite<MetricBatch, Builder>
    implements MetricBatchOrBuilder {
        private static final MetricBatch DEFAULT_INSTANCE;
        public static final int METRICS_FIELD_NUMBER = 1;
        private static volatile Parser<MetricBatch> PARSER;
        private Internal.ProtobufList<SDKMetric> metrics_ = MetricBatch.emptyProtobufList();

        static {
            MetricBatch metricBatch;
            DEFAULT_INSTANCE = metricBatch = new MetricBatch();
            GeneratedMessageLite.registerDefaultInstance(MetricBatch.class, (GeneratedMessageLite)metricBatch);
        }

        private MetricBatch() {
        }

        private void addAllMetrics(Iterable<? extends SDKMetric> iterable) {
            this.ensureMetricsIsMutable();
            AbstractMessageLite.addAll(iterable, this.metrics_);
        }

        private void addMetrics(int n, SDKMetric sDKMetric) {
            sDKMetric.getClass();
            this.ensureMetricsIsMutable();
            this.metrics_.add(n, (Object)sDKMetric);
        }

        private void addMetrics(SDKMetric sDKMetric) {
            sDKMetric.getClass();
            this.ensureMetricsIsMutable();
            this.metrics_.add((Object)sDKMetric);
        }

        private void clearMetrics() {
            this.metrics_ = MetricBatch.emptyProtobufList();
        }

        private void ensureMetricsIsMutable() {
            Internal.ProtobufList<SDKMetric> protobufList = this.metrics_;
            if (!protobufList.isModifiable()) {
                this.metrics_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static MetricBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(MetricBatch metricBatch) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)metricBatch);
        }

        public static MetricBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (MetricBatch)MetricBatch.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static MetricBatch parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MetricBatch)MetricBatch.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static MetricBatch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static MetricBatch parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static MetricBatch parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static MetricBatch parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static MetricBatch parseFrom(InputStream inputStream) throws IOException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static MetricBatch parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static MetricBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static MetricBatch parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static MetricBatch parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static MetricBatch parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (MetricBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<MetricBatch> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeMetrics(int n) {
            this.ensureMetricsIsMutable();
            this.metrics_.remove(n);
        }

        private void setMetrics(int n, SDKMetric sDKMetric) {
            sDKMetric.getClass();
            this.ensureMetricsIsMutable();
            this.metrics_.set(n, (Object)sDKMetric);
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
                    Parser<MetricBatch> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<MetricBatch> class_ = MetricBatch.class;
                    synchronized (MetricBatch.class) {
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
                    Object[] arrobject = new Object[]{"metrics_", SDKMetric.class};
                    return MetricBatch.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new MetricBatch();
        }

        @Override
        public SDKMetric getMetrics(int n) {
            return (SDKMetric)this.metrics_.get(n);
        }

        @Override
        public int getMetricsCount() {
            return this.metrics_.size();
        }

        @Override
        public List<SDKMetric> getMetricsList() {
            return this.metrics_;
        }

        public SDKMetricOrBuilder getMetricsOrBuilder(int n) {
            return (SDKMetricOrBuilder)this.metrics_.get(n);
        }

        public List<? extends SDKMetricOrBuilder> getMetricsOrBuilderList() {
            return this.metrics_;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<MetricBatch, Builder>
        implements MetricBatchOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder addAllMetrics(Iterable<? extends SDKMetric> iterable) {
                this.copyOnWrite();
                ((MetricBatch)this.instance).addAllMetrics((Iterable<? extends SDKMetric>)iterable);
                return this;
            }

            public Builder addMetrics(int n, SDKMetric.Builder builder) {
                this.copyOnWrite();
                ((MetricBatch)this.instance).addMetrics(n, (SDKMetric)builder.build());
                return this;
            }

            public Builder addMetrics(int n, SDKMetric sDKMetric) {
                this.copyOnWrite();
                ((MetricBatch)this.instance).addMetrics(n, sDKMetric);
                return this;
            }

            public Builder addMetrics(SDKMetric.Builder builder) {
                this.copyOnWrite();
                ((MetricBatch)this.instance).addMetrics((SDKMetric)builder.build());
                return this;
            }

            public Builder addMetrics(SDKMetric sDKMetric) {
                this.copyOnWrite();
                ((MetricBatch)this.instance).addMetrics(sDKMetric);
                return this;
            }

            public Builder clearMetrics() {
                this.copyOnWrite();
                ((MetricBatch)this.instance).clearMetrics();
                return this;
            }

            @Override
            public SDKMetric getMetrics(int n) {
                return ((MetricBatch)this.instance).getMetrics(n);
            }

            @Override
            public int getMetricsCount() {
                return ((MetricBatch)this.instance).getMetricsCount();
            }

            @Override
            public List<SDKMetric> getMetricsList() {
                return Collections.unmodifiableList(((MetricBatch)this.instance).getMetricsList());
            }

            public Builder removeMetrics(int n) {
                this.copyOnWrite();
                ((MetricBatch)this.instance).removeMetrics(n);
                return this;
            }

            public Builder setMetrics(int n, SDKMetric.Builder builder) {
                this.copyOnWrite();
                ((MetricBatch)this.instance).setMetrics(n, (SDKMetric)builder.build());
                return this;
            }

            public Builder setMetrics(int n, SDKMetric sDKMetric) {
                this.copyOnWrite();
                ((MetricBatch)this.instance).setMetrics(n, sDKMetric);
                return this;
            }
        }

    }

    public static interface MetricBatchOrBuilder
    extends MessageLiteOrBuilder {
        public SDKMetric getMetrics(int var1);

        public int getMetricsCount();

        public List<SDKMetric> getMetricsList();
    }

    public static final class SDKError
    extends GeneratedMessageLite<SDKError, Builder>
    implements SDKErrorOrBuilder {
        public static final int AT_FIELD_NUMBER = 1;
        public static final int CONNECTIONTYPEDETAILANDROID_FIELD_NUMBER = 101;
        public static final int CONNECTIONTYPEDETAIL_FIELD_NUMBER = 10;
        public static final int CONNECTIONTYPE_FIELD_NUMBER = 9;
        public static final int CREATIVEID_FIELD_NUMBER = 12;
        private static final SDKError DEFAULT_INSTANCE;
        public static final int EVENTID_FIELD_NUMBER = 4;
        public static final int MAKE_FIELD_NUMBER = 5;
        public static final int MESSAGE_FIELD_NUMBER = 3;
        public static final int MODEL_FIELD_NUMBER = 6;
        public static final int OSVERSION_FIELD_NUMBER = 8;
        public static final int OS_FIELD_NUMBER = 7;
        private static volatile Parser<SDKError> PARSER;
        public static final int PLACEMENTREFERENCEID_FIELD_NUMBER = 11;
        public static final int REASON_FIELD_NUMBER = 2;
        private long at_;
        private String connectionTypeDetailAndroid_ = "";
        private String connectionTypeDetail_ = "";
        private String connectionType_ = "";
        private String creativeId_ = "";
        private String eventId_ = "";
        private String make_ = "";
        private String message_ = "";
        private String model_ = "";
        private String osVersion_ = "";
        private String os_ = "";
        private String placementReferenceId_ = "";
        private int reason_;

        static {
            SDKError sDKError;
            DEFAULT_INSTANCE = sDKError = new SDKError();
            GeneratedMessageLite.registerDefaultInstance(SDKError.class, (GeneratedMessageLite)sDKError);
        }

        private SDKError() {
        }

        private void clearAt() {
            this.at_ = 0L;
        }

        private void clearConnectionType() {
            this.connectionType_ = SDKError.getDefaultInstance().getConnectionType();
        }

        private void clearConnectionTypeDetail() {
            this.connectionTypeDetail_ = SDKError.getDefaultInstance().getConnectionTypeDetail();
        }

        private void clearConnectionTypeDetailAndroid() {
            this.connectionTypeDetailAndroid_ = SDKError.getDefaultInstance().getConnectionTypeDetailAndroid();
        }

        private void clearCreativeId() {
            this.creativeId_ = SDKError.getDefaultInstance().getCreativeId();
        }

        private void clearEventId() {
            this.eventId_ = SDKError.getDefaultInstance().getEventId();
        }

        private void clearMake() {
            this.make_ = SDKError.getDefaultInstance().getMake();
        }

        private void clearMessage() {
            this.message_ = SDKError.getDefaultInstance().getMessage();
        }

        private void clearModel() {
            this.model_ = SDKError.getDefaultInstance().getModel();
        }

        private void clearOs() {
            this.os_ = SDKError.getDefaultInstance().getOs();
        }

        private void clearOsVersion() {
            this.osVersion_ = SDKError.getDefaultInstance().getOsVersion();
        }

        private void clearPlacementReferenceId() {
            this.placementReferenceId_ = SDKError.getDefaultInstance().getPlacementReferenceId();
        }

        private void clearReason() {
            this.reason_ = 0;
        }

        public static SDKError getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SDKError sDKError) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)sDKError);
        }

        public static SDKError parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKError)SDKError.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static SDKError parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKError)SDKError.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKError parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static SDKError parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKError parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static SDKError parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKError parseFrom(InputStream inputStream) throws IOException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static SDKError parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKError parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static SDKError parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKError parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static SDKError parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKError)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<SDKError> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setAt(long l) {
            this.at_ = l;
        }

        private void setConnectionType(String string2) {
            string2.getClass();
            this.connectionType_ = string2;
        }

        private void setConnectionTypeBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.connectionType_ = byteString.toStringUtf8();
        }

        private void setConnectionTypeDetail(String string2) {
            string2.getClass();
            this.connectionTypeDetail_ = string2;
        }

        private void setConnectionTypeDetailAndroid(String string2) {
            string2.getClass();
            this.connectionTypeDetailAndroid_ = string2;
        }

        private void setConnectionTypeDetailAndroidBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.connectionTypeDetailAndroid_ = byteString.toStringUtf8();
        }

        private void setConnectionTypeDetailBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.connectionTypeDetail_ = byteString.toStringUtf8();
        }

        private void setCreativeId(String string2) {
            string2.getClass();
            this.creativeId_ = string2;
        }

        private void setCreativeIdBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.creativeId_ = byteString.toStringUtf8();
        }

        private void setEventId(String string2) {
            string2.getClass();
            this.eventId_ = string2;
        }

        private void setEventIdBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.eventId_ = byteString.toStringUtf8();
        }

        private void setMake(String string2) {
            string2.getClass();
            this.make_ = string2;
        }

        private void setMakeBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.make_ = byteString.toStringUtf8();
        }

        private void setMessage(String string2) {
            string2.getClass();
            this.message_ = string2;
        }

        private void setMessageBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.message_ = byteString.toStringUtf8();
        }

        private void setModel(String string2) {
            string2.getClass();
            this.model_ = string2;
        }

        private void setModelBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.model_ = byteString.toStringUtf8();
        }

        private void setOs(String string2) {
            string2.getClass();
            this.os_ = string2;
        }

        private void setOsBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.os_ = byteString.toStringUtf8();
        }

        private void setOsVersion(String string2) {
            string2.getClass();
            this.osVersion_ = string2;
        }

        private void setOsVersionBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.osVersion_ = byteString.toStringUtf8();
        }

        private void setPlacementReferenceId(String string2) {
            string2.getClass();
            this.placementReferenceId_ = string2;
        }

        private void setPlacementReferenceIdBytes(ByteString byteString) {
            SDKError.checkByteStringIsUtf8((ByteString)byteString);
            this.placementReferenceId_ = byteString.toStringUtf8();
        }

        private void setReason(Reason reason) {
            this.reason_ = reason.getNumber();
        }

        private void setReasonValue(int n) {
            this.reason_ = n;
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
                    Parser<SDKError> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<SDKError> class_ = SDKError.class;
                    synchronized (SDKError.class) {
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
                    Object[] arrobject = new Object[]{"at_", "reason_", "message_", "eventId_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "connectionTypeDetailAndroid_"};
                    return SDKError.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\r\u0000\u0000\u0001e\r\u0000\u0000\u0000\u0001\u0002\u0002\f\u0003\u0208\u0004\u0208\u0005\u0208\u0006\u0208\u0007\u0208\b\u0208\t\u0208\n\u0208\u000b\u0208\f\u0208e\u0208", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new SDKError();
        }

        @Override
        public long getAt() {
            return this.at_;
        }

        @Override
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override
        public ByteString getConnectionTypeBytes() {
            return ByteString.copyFromUtf8((String)this.connectionType_);
        }

        @Override
        public String getConnectionTypeDetail() {
            return this.connectionTypeDetail_;
        }

        @Override
        public String getConnectionTypeDetailAndroid() {
            return this.connectionTypeDetailAndroid_;
        }

        @Override
        public ByteString getConnectionTypeDetailAndroidBytes() {
            return ByteString.copyFromUtf8((String)this.connectionTypeDetailAndroid_);
        }

        @Override
        public ByteString getConnectionTypeDetailBytes() {
            return ByteString.copyFromUtf8((String)this.connectionTypeDetail_);
        }

        @Override
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override
        public ByteString getCreativeIdBytes() {
            return ByteString.copyFromUtf8((String)this.creativeId_);
        }

        @Override
        public String getEventId() {
            return this.eventId_;
        }

        @Override
        public ByteString getEventIdBytes() {
            return ByteString.copyFromUtf8((String)this.eventId_);
        }

        @Override
        public String getMake() {
            return this.make_;
        }

        @Override
        public ByteString getMakeBytes() {
            return ByteString.copyFromUtf8((String)this.make_);
        }

        @Override
        public String getMessage() {
            return this.message_;
        }

        @Override
        public ByteString getMessageBytes() {
            return ByteString.copyFromUtf8((String)this.message_);
        }

        @Override
        public String getModel() {
            return this.model_;
        }

        @Override
        public ByteString getModelBytes() {
            return ByteString.copyFromUtf8((String)this.model_);
        }

        @Override
        public String getOs() {
            return this.os_;
        }

        @Override
        public ByteString getOsBytes() {
            return ByteString.copyFromUtf8((String)this.os_);
        }

        @Override
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override
        public ByteString getOsVersionBytes() {
            return ByteString.copyFromUtf8((String)this.osVersion_);
        }

        @Override
        public String getPlacementReferenceId() {
            return this.placementReferenceId_;
        }

        @Override
        public ByteString getPlacementReferenceIdBytes() {
            return ByteString.copyFromUtf8((String)this.placementReferenceId_);
        }

        @Override
        public Reason getReason() {
            Reason reason = Reason.forNumber(this.reason_);
            if (reason == null) {
                reason = Reason.UNRECOGNIZED;
            }
            return reason;
        }

        @Override
        public int getReasonValue() {
            return this.reason_;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<SDKError, Builder>
        implements SDKErrorOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearAt() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearAt();
                return this;
            }

            public Builder clearConnectionType() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearConnectionType();
                return this;
            }

            public Builder clearConnectionTypeDetail() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearConnectionTypeDetail();
                return this;
            }

            public Builder clearConnectionTypeDetailAndroid() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearConnectionTypeDetailAndroid();
                return this;
            }

            public Builder clearCreativeId() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearCreativeId();
                return this;
            }

            public Builder clearEventId() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearEventId();
                return this;
            }

            public Builder clearMake() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearMake();
                return this;
            }

            public Builder clearMessage() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearMessage();
                return this;
            }

            public Builder clearModel() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearModel();
                return this;
            }

            public Builder clearOs() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearOs();
                return this;
            }

            public Builder clearOsVersion() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearOsVersion();
                return this;
            }

            public Builder clearPlacementReferenceId() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearPlacementReferenceId();
                return this;
            }

            public Builder clearReason() {
                this.copyOnWrite();
                ((SDKError)this.instance).clearReason();
                return this;
            }

            @Override
            public long getAt() {
                return ((SDKError)this.instance).getAt();
            }

            @Override
            public String getConnectionType() {
                return ((SDKError)this.instance).getConnectionType();
            }

            @Override
            public ByteString getConnectionTypeBytes() {
                return ((SDKError)this.instance).getConnectionTypeBytes();
            }

            @Override
            public String getConnectionTypeDetail() {
                return ((SDKError)this.instance).getConnectionTypeDetail();
            }

            @Override
            public String getConnectionTypeDetailAndroid() {
                return ((SDKError)this.instance).getConnectionTypeDetailAndroid();
            }

            @Override
            public ByteString getConnectionTypeDetailAndroidBytes() {
                return ((SDKError)this.instance).getConnectionTypeDetailAndroidBytes();
            }

            @Override
            public ByteString getConnectionTypeDetailBytes() {
                return ((SDKError)this.instance).getConnectionTypeDetailBytes();
            }

            @Override
            public String getCreativeId() {
                return ((SDKError)this.instance).getCreativeId();
            }

            @Override
            public ByteString getCreativeIdBytes() {
                return ((SDKError)this.instance).getCreativeIdBytes();
            }

            @Override
            public String getEventId() {
                return ((SDKError)this.instance).getEventId();
            }

            @Override
            public ByteString getEventIdBytes() {
                return ((SDKError)this.instance).getEventIdBytes();
            }

            @Override
            public String getMake() {
                return ((SDKError)this.instance).getMake();
            }

            @Override
            public ByteString getMakeBytes() {
                return ((SDKError)this.instance).getMakeBytes();
            }

            @Override
            public String getMessage() {
                return ((SDKError)this.instance).getMessage();
            }

            @Override
            public ByteString getMessageBytes() {
                return ((SDKError)this.instance).getMessageBytes();
            }

            @Override
            public String getModel() {
                return ((SDKError)this.instance).getModel();
            }

            @Override
            public ByteString getModelBytes() {
                return ((SDKError)this.instance).getModelBytes();
            }

            @Override
            public String getOs() {
                return ((SDKError)this.instance).getOs();
            }

            @Override
            public ByteString getOsBytes() {
                return ((SDKError)this.instance).getOsBytes();
            }

            @Override
            public String getOsVersion() {
                return ((SDKError)this.instance).getOsVersion();
            }

            @Override
            public ByteString getOsVersionBytes() {
                return ((SDKError)this.instance).getOsVersionBytes();
            }

            @Override
            public String getPlacementReferenceId() {
                return ((SDKError)this.instance).getPlacementReferenceId();
            }

            @Override
            public ByteString getPlacementReferenceIdBytes() {
                return ((SDKError)this.instance).getPlacementReferenceIdBytes();
            }

            @Override
            public Reason getReason() {
                return ((SDKError)this.instance).getReason();
            }

            @Override
            public int getReasonValue() {
                return ((SDKError)this.instance).getReasonValue();
            }

            public Builder setAt(long l) {
                this.copyOnWrite();
                ((SDKError)this.instance).setAt(l);
                return this;
            }

            public Builder setConnectionType(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setConnectionType(string2);
                return this;
            }

            public Builder setConnectionTypeBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setConnectionTypeBytes(byteString);
                return this;
            }

            public Builder setConnectionTypeDetail(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setConnectionTypeDetail(string2);
                return this;
            }

            public Builder setConnectionTypeDetailAndroid(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setConnectionTypeDetailAndroid(string2);
                return this;
            }

            public Builder setConnectionTypeDetailAndroidBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setConnectionTypeDetailAndroidBytes(byteString);
                return this;
            }

            public Builder setConnectionTypeDetailBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setConnectionTypeDetailBytes(byteString);
                return this;
            }

            public Builder setCreativeId(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setCreativeId(string2);
                return this;
            }

            public Builder setCreativeIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setCreativeIdBytes(byteString);
                return this;
            }

            public Builder setEventId(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setEventId(string2);
                return this;
            }

            public Builder setEventIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setEventIdBytes(byteString);
                return this;
            }

            public Builder setMake(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setMake(string2);
                return this;
            }

            public Builder setMakeBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setMakeBytes(byteString);
                return this;
            }

            public Builder setMessage(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setMessage(string2);
                return this;
            }

            public Builder setMessageBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setMessageBytes(byteString);
                return this;
            }

            public Builder setModel(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setModel(string2);
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setModelBytes(byteString);
                return this;
            }

            public Builder setOs(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setOs(string2);
                return this;
            }

            public Builder setOsBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setOsBytes(byteString);
                return this;
            }

            public Builder setOsVersion(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setOsVersion(string2);
                return this;
            }

            public Builder setOsVersionBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setOsVersionBytes(byteString);
                return this;
            }

            public Builder setPlacementReferenceId(String string2) {
                this.copyOnWrite();
                ((SDKError)this.instance).setPlacementReferenceId(string2);
                return this;
            }

            public Builder setPlacementReferenceIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKError)this.instance).setPlacementReferenceIdBytes(byteString);
                return this;
            }

            public Builder setReason(Reason reason) {
                this.copyOnWrite();
                ((SDKError)this.instance).setReason(reason);
                return this;
            }

            public Builder setReasonValue(int n) {
                this.copyOnWrite();
                ((SDKError)this.instance).setReasonValue(n);
                return this;
            }
        }

        public static final class Reason
        extends Enum<Reason>
        implements Internal.EnumLite {
            private static final /* synthetic */ Reason[] $VALUES;
            public static final /* enum */ Reason AD_ALREADY_FAILED;
            public static final int AD_ALREADY_FAILED_VALUE = 206;
            public static final /* enum */ Reason AD_ALREADY_LOADED;
            public static final int AD_ALREADY_LOADED_VALUE = 204;
            public static final /* enum */ Reason AD_CLOSED_MISSING_HEARTBEAT;
            public static final int AD_CLOSED_MISSING_HEARTBEAT_VALUE = 318;
            public static final /* enum */ Reason AD_CLOSED_TEMPLATE_ERROR;
            public static final int AD_CLOSED_TEMPLATE_ERROR_VALUE = 317;
            public static final /* enum */ Reason AD_CONSUMED;
            public static final int AD_CONSUMED_VALUE = 202;
            public static final /* enum */ Reason AD_EXPIRED;
            public static final /* enum */ Reason AD_EXPIRED_ON_PLAY;
            public static final int AD_EXPIRED_ON_PLAY_VALUE = 307;
            public static final int AD_EXPIRED_VALUE = 304;
            public static final /* enum */ Reason AD_HTML_FAILED_TO_LOAD;
            public static final int AD_HTML_FAILED_TO_LOAD_VALUE = 310;
            public static final /* enum */ Reason AD_IS_LOADING;
            public static final int AD_IS_LOADING_VALUE = 203;
            public static final /* enum */ Reason AD_IS_PLAYING;
            public static final int AD_IS_PLAYING_VALUE = 205;
            public static final /* enum */ Reason AD_LOAD_FAIL_RETRY_AFTER;
            public static final int AD_LOAD_FAIL_RETRY_AFTER_VALUE = 221;
            public static final /* enum */ Reason AD_NOT_LOADED;
            public static final int AD_NOT_LOADED_VALUE = 210;
            public static final /* enum */ Reason AD_RESPONSE_EMPTY;
            public static final int AD_RESPONSE_EMPTY_VALUE = 215;
            public static final /* enum */ Reason AD_RESPONSE_INVALID_TEMPLATE_TYPE;
            public static final int AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE = 216;
            public static final /* enum */ Reason AD_RESPONSE_RETRY_AFTER;
            public static final int AD_RESPONSE_RETRY_AFTER_VALUE = 220;
            public static final /* enum */ Reason AD_RESPONSE_TIMED_OUT;
            public static final int AD_RESPONSE_TIMED_OUT_VALUE = 217;
            public static final /* enum */ Reason AD_WIN_NOTIFICATION_ERROR;
            public static final int AD_WIN_NOTIFICATION_ERROR_VALUE = 308;
            public static final /* enum */ Reason ALREADY_INITIALIZED;
            public static final int ALREADY_INITIALIZED_VALUE = 4;
            public static final /* enum */ Reason API_FAILED_STATUS_CODE;
            public static final int API_FAILED_STATUS_CODE_VALUE = 104;
            public static final /* enum */ Reason API_REQUEST_ERROR;
            public static final int API_REQUEST_ERROR_VALUE = 101;
            public static final /* enum */ Reason API_RESPONSE_DATA_ERROR;
            public static final int API_RESPONSE_DATA_ERROR_VALUE = 102;
            public static final /* enum */ Reason API_RESPONSE_DECODE_ERROR;
            public static final int API_RESPONSE_DECODE_ERROR_VALUE = 103;
            public static final /* enum */ Reason ASSET_FAILED_INSUFFICIENT_SPACE;
            public static final int ASSET_FAILED_INSUFFICIENT_SPACE_VALUE = 126;
            public static final /* enum */ Reason ASSET_FAILED_MAX_SPACE_EXCEEDED;
            public static final int ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE = 127;
            public static final /* enum */ Reason ASSET_FAILED_STATUS_CODE;
            public static final int ASSET_FAILED_STATUS_CODE_VALUE = 117;
            public static final /* enum */ Reason ASSET_FAILED_TO_DELETE;
            public static final int ASSET_FAILED_TO_DELETE_VALUE = 309;
            public static final /* enum */ Reason ASSET_REQUEST_ERROR;
            public static final int ASSET_REQUEST_ERROR_VALUE = 112;
            public static final /* enum */ Reason ASSET_RESPONSE_DATA_ERROR;
            public static final int ASSET_RESPONSE_DATA_ERROR_VALUE = 113;
            public static final /* enum */ Reason ASSET_WRITE_ERROR;
            public static final int ASSET_WRITE_ERROR_VALUE = 114;
            public static final /* enum */ Reason BANNER_VIEW_INVALID_SIZE;
            public static final int BANNER_VIEW_INVALID_SIZE_VALUE = 500;
            public static final /* enum */ Reason CONCURRENT_PLAYBACK_UNSUPPORTED;
            public static final int CONCURRENT_PLAYBACK_UNSUPPORTED_VALUE = 400;
            public static final /* enum */ Reason CURRENTLY_INITIALIZING;
            public static final int CURRENTLY_INITIALIZING_VALUE = 3;
            public static final /* enum */ Reason DEEPLINK_OPEN_FAILED;
            public static final int DEEPLINK_OPEN_FAILED_VALUE = 312;
            public static final /* enum */ Reason EMPTY_TPAT_ERROR;
            public static final int EMPTY_TPAT_ERROR_VALUE = 129;
            public static final /* enum */ Reason EVALUATE_JAVASCRIPT_FAILED;
            public static final int EVALUATE_JAVASCRIPT_FAILED_VALUE = 313;
            public static final /* enum */ Reason GENERATE_JSON_DATA_ERROR;
            public static final int GENERATE_JSON_DATA_ERROR_VALUE = 316;
            public static final /* enum */ Reason GZIP_ENCODE_ERROR;
            public static final int GZIP_ENCODE_ERROR_VALUE = 116;
            public static final /* enum */ Reason INVALID_ADS_ENDPOINT;
            public static final int INVALID_ADS_ENDPOINT_VALUE = 122;
            public static final /* enum */ Reason INVALID_ADUNIT_BID_PAYLOAD;
            public static final int INVALID_ADUNIT_BID_PAYLOAD_VALUE = 213;
            public static final /* enum */ Reason INVALID_APP_ID;
            public static final int INVALID_APP_ID_VALUE = 2;
            public static final /* enum */ Reason INVALID_ASSET_URL;
            public static final int INVALID_ASSET_URL_VALUE = 111;
            public static final /* enum */ Reason INVALID_BID_PAYLOAD;
            public static final int INVALID_BID_PAYLOAD_VALUE = 208;
            public static final /* enum */ Reason INVALID_CONFIG_RESPONSE;
            public static final int INVALID_CONFIG_RESPONSE_VALUE = 135;
            public static final /* enum */ Reason INVALID_CTA_URL;
            public static final int INVALID_CTA_URL_VALUE = 110;
            public static final /* enum */ Reason INVALID_EVENT_ID_ERROR;
            public static final int INVALID_EVENT_ID_ERROR_VALUE = 200;
            public static final /* enum */ Reason INVALID_GZIP_BID_PAYLOAD;
            public static final int INVALID_GZIP_BID_PAYLOAD_VALUE = 214;
            public static final /* enum */ Reason INVALID_IFA_STATUS;
            public static final int INVALID_IFA_STATUS_VALUE = 302;
            public static final /* enum */ Reason INVALID_INDEX_URL;
            public static final int INVALID_INDEX_URL_VALUE = 115;
            public static final /* enum */ Reason INVALID_JSON_BID_PAYLOAD;
            public static final int INVALID_JSON_BID_PAYLOAD_VALUE = 209;
            public static final /* enum */ Reason INVALID_LOG_ERROR_ENDPOINT;
            public static final int INVALID_LOG_ERROR_ENDPOINT_VALUE = 124;
            public static final /* enum */ Reason INVALID_METRICS_ENDPOINT;
            public static final int INVALID_METRICS_ENDPOINT_VALUE = 125;
            public static final /* enum */ Reason INVALID_PLACEMENT_ID;
            public static final int INVALID_PLACEMENT_ID_VALUE = 201;
            public static final /* enum */ Reason INVALID_REQUEST_BUILDER_ERROR;
            public static final int INVALID_REQUEST_BUILDER_ERROR_VALUE = 106;
            public static final /* enum */ Reason INVALID_RI_ENDPOINT;
            public static final int INVALID_RI_ENDPOINT_VALUE = 123;
            public static final /* enum */ Reason INVALID_TEMPLATE_URL;
            public static final int INVALID_TEMPLATE_URL_VALUE = 105;
            public static final /* enum */ Reason INVALID_TPAT_KEY;
            public static final int INVALID_TPAT_KEY_VALUE = 128;
            public static final /* enum */ Reason INVALID_WATERFALL_PLACEMENT_ID;
            public static final int INVALID_WATERFALL_PLACEMENT_ID_VALUE = 222;
            public static final /* enum */ Reason JSON_ENCODE_ERROR;
            public static final int JSON_ENCODE_ERROR_VALUE = 119;
            public static final /* enum */ Reason JSON_PARAMS_ENCODE_ERROR;
            public static final int JSON_PARAMS_ENCODE_ERROR_VALUE = 315;
            public static final /* enum */ Reason LINK_COMMAND_OPEN_FAILED;
            public static final int LINK_COMMAND_OPEN_FAILED_VALUE = 314;
            public static final /* enum */ Reason MRAID_BRIDGE_ERROR;
            public static final int MRAID_BRIDGE_ERROR_VALUE = 305;
            public static final /* enum */ Reason MRAID_DOWNLOAD_JS_ERROR;
            public static final int MRAID_DOWNLOAD_JS_ERROR_VALUE = 130;
            public static final /* enum */ Reason MRAID_ERROR;
            public static final int MRAID_ERROR_VALUE = 301;
            public static final /* enum */ Reason MRAID_JS_CALL_EMPTY;
            public static final int MRAID_JS_CALL_EMPTY_VALUE = 311;
            public static final /* enum */ Reason MRAID_JS_COPY_FAILED;
            public static final int MRAID_JS_COPY_FAILED_VALUE = 219;
            public static final /* enum */ Reason MRAID_JS_DOES_NOT_EXIST;
            public static final int MRAID_JS_DOES_NOT_EXIST_VALUE = 218;
            public static final /* enum */ Reason MRAID_JS_WRITE_FAILED;
            public static final int MRAID_JS_WRITE_FAILED_VALUE = 131;
            public static final /* enum */ Reason NATIVE_ASSET_ERROR;
            public static final int NATIVE_ASSET_ERROR_VALUE = 600;
            public static final /* enum */ Reason OMSDK_COPY_ERROR;
            public static final int OMSDK_COPY_ERROR_VALUE = 2003;
            public static final /* enum */ Reason OMSDK_DOWNLOAD_JS_ERROR;
            public static final int OMSDK_DOWNLOAD_JS_ERROR_VALUE = 132;
            public static final /* enum */ Reason OMSDK_JS_WRITE_FAILED;
            public static final int OMSDK_JS_WRITE_FAILED_VALUE = 133;
            public static final /* enum */ Reason OUT_OF_MEMORY;
            public static final int OUT_OF_MEMORY_VALUE = 3001;
            public static final /* enum */ Reason PLACEMENT_AD_TYPE_MISMATCH;
            public static final int PLACEMENT_AD_TYPE_MISMATCH_VALUE = 207;
            public static final /* enum */ Reason PLACEMENT_SLEEP;
            public static final int PLACEMENT_SLEEP_VALUE = 212;
            public static final /* enum */ Reason PRIVACY_URL_ERROR;
            public static final int PRIVACY_URL_ERROR_VALUE = 136;
            public static final /* enum */ Reason PROTOBUF_SERIALIZATION_ERROR;
            public static final int PROTOBUF_SERIALIZATION_ERROR_VALUE = 118;
            public static final /* enum */ Reason REACHABILITY_INITIALIZATION_FAILED;
            public static final int REACHABILITY_INITIALIZATION_FAILED_VALUE = 2005;
            public static final /* enum */ Reason SDK_NOT_INITIALIZED;
            public static final int SDK_NOT_INITIALIZED_VALUE = 6;
            public static final /* enum */ Reason STORE_KIT_LOAD_ERROR;
            public static final int STORE_KIT_LOAD_ERROR_VALUE = 2002;
            public static final /* enum */ Reason STORE_KIT_PRESENTATION_ERROR;
            public static final int STORE_KIT_PRESENTATION_ERROR_VALUE = 2007;
            public static final /* enum */ Reason STORE_OVERLAY_LOAD_ERROR;
            public static final int STORE_OVERLAY_LOAD_ERROR_VALUE = 2004;
            public static final /* enum */ Reason STORE_REGION_CODE_ERROR;
            public static final int STORE_REGION_CODE_ERROR_VALUE = 134;
            public static final /* enum */ Reason TEMPLATE_UNZIP_ERROR;
            public static final int TEMPLATE_UNZIP_ERROR_VALUE = 109;
            public static final /* enum */ Reason TPAT_ERROR;
            public static final int TPAT_ERROR_VALUE = 121;
            public static final /* enum */ Reason TPAT_RETRY_FAILED;
            public static final int TPAT_RETRY_FAILED_VALUE = 137;
            public static final /* enum */ Reason UNKNOWN_ERROR;
            public static final int UNKNOWN_ERROR_VALUE = 0;
            public static final /* enum */ Reason UNKNOWN_RADIO_ACCESS_TECHNOLOGY;
            public static final int UNKNOWN_RADIO_ACCESS_TECHNOLOGY_VALUE = 2006;
            public static final /* enum */ Reason UNRECOGNIZED;
            public static final /* enum */ Reason USER_AGENT_ERROR;
            public static final int USER_AGENT_ERROR_VALUE = 7;
            public static final /* enum */ Reason WEB_VIEW_FAILED_NAVIGATION;
            public static final int WEB_VIEW_FAILED_NAVIGATION_VALUE = 2001;
            public static final /* enum */ Reason WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE;
            public static final int WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE_VALUE = 2000;
            private static final Internal.EnumLiteMap<Reason> internalValueMap;
            private final int value;

            static {
                UNKNOWN_ERROR = new Reason(0);
                INVALID_APP_ID = new Reason(2);
                CURRENTLY_INITIALIZING = new Reason(3);
                ALREADY_INITIALIZED = new Reason(4);
                SDK_NOT_INITIALIZED = new Reason(6);
                USER_AGENT_ERROR = new Reason(7);
                API_REQUEST_ERROR = new Reason(101);
                API_RESPONSE_DATA_ERROR = new Reason(102);
                API_RESPONSE_DECODE_ERROR = new Reason(103);
                API_FAILED_STATUS_CODE = new Reason(104);
                INVALID_TEMPLATE_URL = new Reason(105);
                INVALID_REQUEST_BUILDER_ERROR = new Reason(106);
                TEMPLATE_UNZIP_ERROR = new Reason(109);
                INVALID_CTA_URL = new Reason(110);
                INVALID_ASSET_URL = new Reason(111);
                ASSET_REQUEST_ERROR = new Reason(112);
                ASSET_RESPONSE_DATA_ERROR = new Reason(113);
                ASSET_WRITE_ERROR = new Reason(114);
                INVALID_INDEX_URL = new Reason(115);
                GZIP_ENCODE_ERROR = new Reason(116);
                ASSET_FAILED_STATUS_CODE = new Reason(117);
                PROTOBUF_SERIALIZATION_ERROR = new Reason(118);
                JSON_ENCODE_ERROR = new Reason(119);
                TPAT_ERROR = new Reason(121);
                INVALID_ADS_ENDPOINT = new Reason(122);
                INVALID_RI_ENDPOINT = new Reason(123);
                INVALID_LOG_ERROR_ENDPOINT = new Reason(124);
                INVALID_METRICS_ENDPOINT = new Reason(125);
                ASSET_FAILED_INSUFFICIENT_SPACE = new Reason(126);
                ASSET_FAILED_MAX_SPACE_EXCEEDED = new Reason(127);
                INVALID_TPAT_KEY = new Reason(128);
                EMPTY_TPAT_ERROR = new Reason(129);
                MRAID_DOWNLOAD_JS_ERROR = new Reason(130);
                MRAID_JS_WRITE_FAILED = new Reason(131);
                OMSDK_DOWNLOAD_JS_ERROR = new Reason(132);
                OMSDK_JS_WRITE_FAILED = new Reason(133);
                STORE_REGION_CODE_ERROR = new Reason(134);
                INVALID_CONFIG_RESPONSE = new Reason(135);
                PRIVACY_URL_ERROR = new Reason(136);
                TPAT_RETRY_FAILED = new Reason(137);
                INVALID_EVENT_ID_ERROR = new Reason(200);
                INVALID_PLACEMENT_ID = new Reason(201);
                AD_CONSUMED = new Reason(202);
                AD_IS_LOADING = new Reason(203);
                AD_ALREADY_LOADED = new Reason(204);
                AD_IS_PLAYING = new Reason(205);
                AD_ALREADY_FAILED = new Reason(206);
                PLACEMENT_AD_TYPE_MISMATCH = new Reason(207);
                INVALID_BID_PAYLOAD = new Reason(208);
                INVALID_JSON_BID_PAYLOAD = new Reason(209);
                AD_NOT_LOADED = new Reason(210);
                PLACEMENT_SLEEP = new Reason(212);
                INVALID_ADUNIT_BID_PAYLOAD = new Reason(213);
                INVALID_GZIP_BID_PAYLOAD = new Reason(214);
                AD_RESPONSE_EMPTY = new Reason(215);
                AD_RESPONSE_INVALID_TEMPLATE_TYPE = new Reason(216);
                AD_RESPONSE_TIMED_OUT = new Reason(217);
                MRAID_JS_DOES_NOT_EXIST = new Reason(218);
                MRAID_JS_COPY_FAILED = new Reason(219);
                AD_RESPONSE_RETRY_AFTER = new Reason(220);
                AD_LOAD_FAIL_RETRY_AFTER = new Reason(221);
                INVALID_WATERFALL_PLACEMENT_ID = new Reason(222);
                MRAID_ERROR = new Reason(301);
                INVALID_IFA_STATUS = new Reason(302);
                AD_EXPIRED = new Reason(304);
                MRAID_BRIDGE_ERROR = new Reason(305);
                AD_EXPIRED_ON_PLAY = new Reason(307);
                AD_WIN_NOTIFICATION_ERROR = new Reason(308);
                ASSET_FAILED_TO_DELETE = new Reason(309);
                AD_HTML_FAILED_TO_LOAD = new Reason(310);
                MRAID_JS_CALL_EMPTY = new Reason(311);
                DEEPLINK_OPEN_FAILED = new Reason(312);
                EVALUATE_JAVASCRIPT_FAILED = new Reason(313);
                LINK_COMMAND_OPEN_FAILED = new Reason(314);
                JSON_PARAMS_ENCODE_ERROR = new Reason(315);
                GENERATE_JSON_DATA_ERROR = new Reason(316);
                AD_CLOSED_TEMPLATE_ERROR = new Reason(317);
                AD_CLOSED_MISSING_HEARTBEAT = new Reason(318);
                CONCURRENT_PLAYBACK_UNSUPPORTED = new Reason(400);
                BANNER_VIEW_INVALID_SIZE = new Reason(500);
                NATIVE_ASSET_ERROR = new Reason(600);
                WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE = new Reason(2000);
                WEB_VIEW_FAILED_NAVIGATION = new Reason(2001);
                STORE_KIT_LOAD_ERROR = new Reason(2002);
                OMSDK_COPY_ERROR = new Reason(2003);
                STORE_OVERLAY_LOAD_ERROR = new Reason(2004);
                REACHABILITY_INITIALIZATION_FAILED = new Reason(2005);
                UNKNOWN_RADIO_ACCESS_TECHNOLOGY = new Reason(2006);
                STORE_KIT_PRESENTATION_ERROR = new Reason(2007);
                OUT_OF_MEMORY = new Reason(3001);
                UNRECOGNIZED = new Reason(-1);
                $VALUES = arrreason = new Reason[]{Reason.UNKNOWN_ERROR, Reason.INVALID_APP_ID, Reason.CURRENTLY_INITIALIZING, Reason.ALREADY_INITIALIZED, Reason.SDK_NOT_INITIALIZED, Reason.USER_AGENT_ERROR, Reason.API_REQUEST_ERROR, Reason.API_RESPONSE_DATA_ERROR, Reason.API_RESPONSE_DECODE_ERROR, Reason.API_FAILED_STATUS_CODE, Reason.INVALID_TEMPLATE_URL, Reason.INVALID_REQUEST_BUILDER_ERROR, Reason.TEMPLATE_UNZIP_ERROR, Reason.INVALID_CTA_URL, Reason.INVALID_ASSET_URL, Reason.ASSET_REQUEST_ERROR, Reason.ASSET_RESPONSE_DATA_ERROR, Reason.ASSET_WRITE_ERROR, Reason.INVALID_INDEX_URL, Reason.GZIP_ENCODE_ERROR, Reason.ASSET_FAILED_STATUS_CODE, Reason.PROTOBUF_SERIALIZATION_ERROR, Reason.JSON_ENCODE_ERROR, Reason.TPAT_ERROR, Reason.INVALID_ADS_ENDPOINT, Reason.INVALID_RI_ENDPOINT, Reason.INVALID_LOG_ERROR_ENDPOINT, Reason.INVALID_METRICS_ENDPOINT, Reason.ASSET_FAILED_INSUFFICIENT_SPACE, Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED, Reason.INVALID_TPAT_KEY, Reason.EMPTY_TPAT_ERROR, Reason.MRAID_DOWNLOAD_JS_ERROR, Reason.MRAID_JS_WRITE_FAILED, Reason.OMSDK_DOWNLOAD_JS_ERROR, Reason.OMSDK_JS_WRITE_FAILED, Reason.STORE_REGION_CODE_ERROR, Reason.INVALID_CONFIG_RESPONSE, Reason.PRIVACY_URL_ERROR, Reason.TPAT_RETRY_FAILED, Reason.INVALID_EVENT_ID_ERROR, Reason.INVALID_PLACEMENT_ID, Reason.AD_CONSUMED, Reason.AD_IS_LOADING, Reason.AD_ALREADY_LOADED, Reason.AD_IS_PLAYING, Reason.AD_ALREADY_FAILED, Reason.PLACEMENT_AD_TYPE_MISMATCH, Reason.INVALID_BID_PAYLOAD, Reason.INVALID_JSON_BID_PAYLOAD, Reason.AD_NOT_LOADED, Reason.PLACEMENT_SLEEP, Reason.INVALID_ADUNIT_BID_PAYLOAD, Reason.INVALID_GZIP_BID_PAYLOAD, Reason.AD_RESPONSE_EMPTY, Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE, Reason.AD_RESPONSE_TIMED_OUT, Reason.MRAID_JS_DOES_NOT_EXIST, Reason.MRAID_JS_COPY_FAILED, Reason.AD_RESPONSE_RETRY_AFTER, Reason.AD_LOAD_FAIL_RETRY_AFTER, Reason.INVALID_WATERFALL_PLACEMENT_ID, Reason.MRAID_ERROR, Reason.INVALID_IFA_STATUS, Reason.AD_EXPIRED, Reason.MRAID_BRIDGE_ERROR, Reason.AD_EXPIRED_ON_PLAY, Reason.AD_WIN_NOTIFICATION_ERROR, Reason.ASSET_FAILED_TO_DELETE, Reason.AD_HTML_FAILED_TO_LOAD, Reason.MRAID_JS_CALL_EMPTY, Reason.DEEPLINK_OPEN_FAILED, Reason.EVALUATE_JAVASCRIPT_FAILED, Reason.LINK_COMMAND_OPEN_FAILED, Reason.JSON_PARAMS_ENCODE_ERROR, Reason.GENERATE_JSON_DATA_ERROR, Reason.AD_CLOSED_TEMPLATE_ERROR, Reason.AD_CLOSED_MISSING_HEARTBEAT, Reason.CONCURRENT_PLAYBACK_UNSUPPORTED, Reason.BANNER_VIEW_INVALID_SIZE, Reason.NATIVE_ASSET_ERROR, Reason.WEB_VIEW_WEB_CONTENT_PROCESS_DID_TERMINATE, Reason.WEB_VIEW_FAILED_NAVIGATION, Reason.STORE_KIT_LOAD_ERROR, Reason.OMSDK_COPY_ERROR, Reason.STORE_OVERLAY_LOAD_ERROR, Reason.REACHABILITY_INITIALIZATION_FAILED, Reason.UNKNOWN_RADIO_ACCESS_TECHNOLOGY, Reason.STORE_KIT_PRESENTATION_ERROR, Reason.OUT_OF_MEMORY, Reason.UNRECOGNIZED};
                internalValueMap = new Internal.EnumLiteMap<Reason>(){

                    public Reason findValueByNumber(int n) {
                        return Reason.forNumber(n);
                    }
                };
            }

            private Reason(int n2) {
                this.value = n2;
            }

            /*
             * Exception decompiling
             */
            public static Reason forNumber(int var0) {
                // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                // org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous
                // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:478)
                // org.benf.cfr.reader.b.a.a.b.as.a(SwitchReplacer.java:61)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:372)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
                // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
                // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
                // org.benf.cfr.reader.entities.g.p(Method.java:396)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
                // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
                // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
                // org.benf.cfr.reader.b.a(Driver.java:128)
                // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
                // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
                // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
                // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
                // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
                // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
                // java.lang.Thread.run(Thread.java:929)
                throw new IllegalStateException("Decompilation failed");
            }

            public static Internal.EnumLiteMap<Reason> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return ReasonVerifier.INSTANCE;
            }

            @Deprecated
            public static Reason valueOf(int n) {
                return Reason.forNumber(n);
            }

            public static Reason valueOf(String string2) {
                return (Reason)Enum.valueOf(Reason.class, (String)string2);
            }

            public static Reason[] values() {
                return (Reason[])$VALUES.clone();
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            private static final class ReasonVerifier
            implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new ReasonVerifier();

                private ReasonVerifier() {
                }

                public boolean isInRange(int n) {
                    return Reason.forNumber(n) != null;
                }
            }

        }

    }

    public static final class SDKErrorBatch
    extends GeneratedMessageLite<SDKErrorBatch, Builder>
    implements SDKErrorBatchOrBuilder {
        private static final SDKErrorBatch DEFAULT_INSTANCE;
        public static final int ERRORS_FIELD_NUMBER = 1;
        private static volatile Parser<SDKErrorBatch> PARSER;
        private Internal.ProtobufList<SDKError> errors_ = SDKErrorBatch.emptyProtobufList();

        static {
            SDKErrorBatch sDKErrorBatch;
            DEFAULT_INSTANCE = sDKErrorBatch = new SDKErrorBatch();
            GeneratedMessageLite.registerDefaultInstance(SDKErrorBatch.class, (GeneratedMessageLite)sDKErrorBatch);
        }

        private SDKErrorBatch() {
        }

        private void addAllErrors(Iterable<? extends SDKError> iterable) {
            this.ensureErrorsIsMutable();
            AbstractMessageLite.addAll(iterable, this.errors_);
        }

        private void addErrors(int n, SDKError sDKError) {
            sDKError.getClass();
            this.ensureErrorsIsMutable();
            this.errors_.add(n, (Object)sDKError);
        }

        private void addErrors(SDKError sDKError) {
            sDKError.getClass();
            this.ensureErrorsIsMutable();
            this.errors_.add((Object)sDKError);
        }

        private void clearErrors() {
            this.errors_ = SDKErrorBatch.emptyProtobufList();
        }

        private void ensureErrorsIsMutable() {
            Internal.ProtobufList<SDKError> protobufList = this.errors_;
            if (!protobufList.isModifiable()) {
                this.errors_ = GeneratedMessageLite.mutableCopy(protobufList);
            }
        }

        public static SDKErrorBatch getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SDKErrorBatch sDKErrorBatch) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)sDKErrorBatch);
        }

        public static SDKErrorBatch parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKErrorBatch)SDKErrorBatch.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static SDKErrorBatch parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKErrorBatch)SDKErrorBatch.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static SDKErrorBatch parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static SDKErrorBatch parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(InputStream inputStream) throws IOException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static SDKErrorBatch parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static SDKErrorBatch parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKErrorBatch parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static SDKErrorBatch parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKErrorBatch)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<SDKErrorBatch> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void removeErrors(int n) {
            this.ensureErrorsIsMutable();
            this.errors_.remove(n);
        }

        private void setErrors(int n, SDKError sDKError) {
            sDKError.getClass();
            this.ensureErrorsIsMutable();
            this.errors_.set(n, (Object)sDKError);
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
                    Parser<SDKErrorBatch> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<SDKErrorBatch> class_ = SDKErrorBatch.class;
                    synchronized (SDKErrorBatch.class) {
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
                    Object[] arrobject = new Object[]{"errors_", SDKError.class};
                    return SDKErrorBatch.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new SDKErrorBatch();
        }

        @Override
        public SDKError getErrors(int n) {
            return (SDKError)this.errors_.get(n);
        }

        @Override
        public int getErrorsCount() {
            return this.errors_.size();
        }

        @Override
        public List<SDKError> getErrorsList() {
            return this.errors_;
        }

        public SDKErrorOrBuilder getErrorsOrBuilder(int n) {
            return (SDKErrorOrBuilder)this.errors_.get(n);
        }

        public List<? extends SDKErrorOrBuilder> getErrorsOrBuilderList() {
            return this.errors_;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<SDKErrorBatch, Builder>
        implements SDKErrorBatchOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder addAllErrors(Iterable<? extends SDKError> iterable) {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).addAllErrors((Iterable<? extends SDKError>)iterable);
                return this;
            }

            public Builder addErrors(int n, SDKError.Builder builder) {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).addErrors(n, (SDKError)builder.build());
                return this;
            }

            public Builder addErrors(int n, SDKError sDKError) {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).addErrors(n, sDKError);
                return this;
            }

            public Builder addErrors(SDKError.Builder builder) {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).addErrors((SDKError)builder.build());
                return this;
            }

            public Builder addErrors(SDKError sDKError) {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).addErrors(sDKError);
                return this;
            }

            public Builder clearErrors() {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).clearErrors();
                return this;
            }

            @Override
            public SDKError getErrors(int n) {
                return ((SDKErrorBatch)this.instance).getErrors(n);
            }

            @Override
            public int getErrorsCount() {
                return ((SDKErrorBatch)this.instance).getErrorsCount();
            }

            @Override
            public List<SDKError> getErrorsList() {
                return Collections.unmodifiableList(((SDKErrorBatch)this.instance).getErrorsList());
            }

            public Builder removeErrors(int n) {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).removeErrors(n);
                return this;
            }

            public Builder setErrors(int n, SDKError.Builder builder) {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).setErrors(n, (SDKError)builder.build());
                return this;
            }

            public Builder setErrors(int n, SDKError sDKError) {
                this.copyOnWrite();
                ((SDKErrorBatch)this.instance).setErrors(n, sDKError);
                return this;
            }
        }

    }

    public static interface SDKErrorBatchOrBuilder
    extends MessageLiteOrBuilder {
        public SDKError getErrors(int var1);

        public int getErrorsCount();

        public List<SDKError> getErrorsList();
    }

    public static interface SDKErrorOrBuilder
    extends MessageLiteOrBuilder {
        public long getAt();

        public String getConnectionType();

        public ByteString getConnectionTypeBytes();

        public String getConnectionTypeDetail();

        public String getConnectionTypeDetailAndroid();

        public ByteString getConnectionTypeDetailAndroidBytes();

        public ByteString getConnectionTypeDetailBytes();

        public String getCreativeId();

        public ByteString getCreativeIdBytes();

        public String getEventId();

        public ByteString getEventIdBytes();

        public String getMake();

        public ByteString getMakeBytes();

        public String getMessage();

        public ByteString getMessageBytes();

        public String getModel();

        public ByteString getModelBytes();

        public String getOs();

        public ByteString getOsBytes();

        public String getOsVersion();

        public ByteString getOsVersionBytes();

        public String getPlacementReferenceId();

        public ByteString getPlacementReferenceIdBytes();

        public SDKError.Reason getReason();

        public int getReasonValue();
    }

    public static final class SDKMetric
    extends GeneratedMessageLite<SDKMetric, Builder>
    implements SDKMetricOrBuilder {
        public static final int CONNECTIONTYPEDETAIL_FIELD_NUMBER = 9;
        public static final int CONNECTIONTYPE_FIELD_NUMBER = 8;
        public static final int CREATIVEID_FIELD_NUMBER = 11;
        private static final SDKMetric DEFAULT_INSTANCE;
        public static final int EVENTID_FIELD_NUMBER = 12;
        public static final int MAKE_FIELD_NUMBER = 4;
        public static final int META_FIELD_NUMBER = 3;
        public static final int MODEL_FIELD_NUMBER = 5;
        public static final int OSVERSION_FIELD_NUMBER = 7;
        public static final int OS_FIELD_NUMBER = 6;
        private static volatile Parser<SDKMetric> PARSER;
        public static final int PLACEMENTREFERENCEID_FIELD_NUMBER = 10;
        public static final int TYPE_FIELD_NUMBER = 1;
        public static final int VALUE_FIELD_NUMBER = 2;
        private String connectionTypeDetail_ = "";
        private String connectionType_ = "";
        private String creativeId_ = "";
        private String eventId_ = "";
        private String make_ = "";
        private String meta_ = "";
        private String model_ = "";
        private String osVersion_ = "";
        private String os_ = "";
        private String placementReferenceId_ = "";
        private int type_;
        private long value_;

        static {
            SDKMetric sDKMetric;
            DEFAULT_INSTANCE = sDKMetric = new SDKMetric();
            GeneratedMessageLite.registerDefaultInstance(SDKMetric.class, (GeneratedMessageLite)sDKMetric);
        }

        private SDKMetric() {
        }

        private void clearConnectionType() {
            this.connectionType_ = SDKMetric.getDefaultInstance().getConnectionType();
        }

        private void clearConnectionTypeDetail() {
            this.connectionTypeDetail_ = SDKMetric.getDefaultInstance().getConnectionTypeDetail();
        }

        private void clearCreativeId() {
            this.creativeId_ = SDKMetric.getDefaultInstance().getCreativeId();
        }

        private void clearEventId() {
            this.eventId_ = SDKMetric.getDefaultInstance().getEventId();
        }

        private void clearMake() {
            this.make_ = SDKMetric.getDefaultInstance().getMake();
        }

        private void clearMeta() {
            this.meta_ = SDKMetric.getDefaultInstance().getMeta();
        }

        private void clearModel() {
            this.model_ = SDKMetric.getDefaultInstance().getModel();
        }

        private void clearOs() {
            this.os_ = SDKMetric.getDefaultInstance().getOs();
        }

        private void clearOsVersion() {
            this.osVersion_ = SDKMetric.getDefaultInstance().getOsVersion();
        }

        private void clearPlacementReferenceId() {
            this.placementReferenceId_ = SDKMetric.getDefaultInstance().getPlacementReferenceId();
        }

        private void clearType() {
            this.type_ = 0;
        }

        private void clearValue() {
            this.value_ = 0L;
        }

        public static SDKMetric getDefaultInstance() {
            return DEFAULT_INSTANCE;
        }

        public static Builder newBuilder() {
            return (Builder)DEFAULT_INSTANCE.createBuilder();
        }

        public static Builder newBuilder(SDKMetric sDKMetric) {
            return (Builder)DEFAULT_INSTANCE.createBuilder((GeneratedMessageLite)sDKMetric);
        }

        public static SDKMetric parseDelimitedFrom(InputStream inputStream) throws IOException {
            return (SDKMetric)SDKMetric.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static SDKMetric parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKMetric)SDKMetric.parseDelimitedFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKMetric parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString);
        }

        public static SDKMetric parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteString)byteString, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKMetric parseFrom(CodedInputStream codedInputStream) throws IOException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream);
        }

        public static SDKMetric parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (CodedInputStream)codedInputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKMetric parseFrom(InputStream inputStream) throws IOException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream);
        }

        public static SDKMetric parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (InputStream)inputStream, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKMetric parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer);
        }

        public static SDKMetric parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (ByteBuffer)byteBuffer, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static SDKMetric parseFrom(byte[] arrby) throws InvalidProtocolBufferException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby);
        }

        public static SDKMetric parseFrom(byte[] arrby, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
            return (SDKMetric)GeneratedMessageLite.parseFrom((GeneratedMessageLite)DEFAULT_INSTANCE, (byte[])arrby, (ExtensionRegistryLite)extensionRegistryLite);
        }

        public static Parser<SDKMetric> parser() {
            return DEFAULT_INSTANCE.getParserForType();
        }

        private void setConnectionType(String string2) {
            string2.getClass();
            this.connectionType_ = string2;
        }

        private void setConnectionTypeBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.connectionType_ = byteString.toStringUtf8();
        }

        private void setConnectionTypeDetail(String string2) {
            string2.getClass();
            this.connectionTypeDetail_ = string2;
        }

        private void setConnectionTypeDetailBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.connectionTypeDetail_ = byteString.toStringUtf8();
        }

        private void setCreativeId(String string2) {
            string2.getClass();
            this.creativeId_ = string2;
        }

        private void setCreativeIdBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.creativeId_ = byteString.toStringUtf8();
        }

        private void setEventId(String string2) {
            string2.getClass();
            this.eventId_ = string2;
        }

        private void setEventIdBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.eventId_ = byteString.toStringUtf8();
        }

        private void setMake(String string2) {
            string2.getClass();
            this.make_ = string2;
        }

        private void setMakeBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.make_ = byteString.toStringUtf8();
        }

        private void setMeta(String string2) {
            string2.getClass();
            this.meta_ = string2;
        }

        private void setMetaBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.meta_ = byteString.toStringUtf8();
        }

        private void setModel(String string2) {
            string2.getClass();
            this.model_ = string2;
        }

        private void setModelBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.model_ = byteString.toStringUtf8();
        }

        private void setOs(String string2) {
            string2.getClass();
            this.os_ = string2;
        }

        private void setOsBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.os_ = byteString.toStringUtf8();
        }

        private void setOsVersion(String string2) {
            string2.getClass();
            this.osVersion_ = string2;
        }

        private void setOsVersionBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.osVersion_ = byteString.toStringUtf8();
        }

        private void setPlacementReferenceId(String string2) {
            string2.getClass();
            this.placementReferenceId_ = string2;
        }

        private void setPlacementReferenceIdBytes(ByteString byteString) {
            SDKMetric.checkByteStringIsUtf8((ByteString)byteString);
            this.placementReferenceId_ = byteString.toStringUtf8();
        }

        private void setType(SDKMetricType sDKMetricType) {
            this.type_ = sDKMetricType.getNumber();
        }

        private void setTypeValue(int n) {
            this.type_ = n;
        }

        private void setValue(long l) {
            this.value_ = l;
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
                    Parser<SDKMetric> parser = PARSER;
                    if (parser != null) {
                        return parser;
                    }
                    Class<SDKMetric> class_ = SDKMetric.class;
                    synchronized (SDKMetric.class) {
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
                    Object[] arrobject = new Object[]{"type_", "value_", "meta_", "make_", "model_", "os_", "osVersion_", "connectionType_", "connectionTypeDetail_", "placementReferenceId_", "creativeId_", "eventId_"};
                    return SDKMetric.newMessageInfo((MessageLite)DEFAULT_INSTANCE, (String)"\u0000\f\u0000\u0000\u0001\f\f\u0000\u0000\u0000\u0001\f\u0002\u0002\u0003\u0208\u0004\u0208\u0005\u0208\u0006\u0208\u0007\u0208\b\u0208\t\u0208\n\u0208\u000b\u0208\f\u0208", (Object[])arrobject);
                }
                case 2: {
                    return new Builder();
                }
                case 1: 
            }
            return new SDKMetric();
        }

        @Override
        public String getConnectionType() {
            return this.connectionType_;
        }

        @Override
        public ByteString getConnectionTypeBytes() {
            return ByteString.copyFromUtf8((String)this.connectionType_);
        }

        @Override
        public String getConnectionTypeDetail() {
            return this.connectionTypeDetail_;
        }

        @Override
        public ByteString getConnectionTypeDetailBytes() {
            return ByteString.copyFromUtf8((String)this.connectionTypeDetail_);
        }

        @Override
        public String getCreativeId() {
            return this.creativeId_;
        }

        @Override
        public ByteString getCreativeIdBytes() {
            return ByteString.copyFromUtf8((String)this.creativeId_);
        }

        @Override
        public String getEventId() {
            return this.eventId_;
        }

        @Override
        public ByteString getEventIdBytes() {
            return ByteString.copyFromUtf8((String)this.eventId_);
        }

        @Override
        public String getMake() {
            return this.make_;
        }

        @Override
        public ByteString getMakeBytes() {
            return ByteString.copyFromUtf8((String)this.make_);
        }

        @Override
        public String getMeta() {
            return this.meta_;
        }

        @Override
        public ByteString getMetaBytes() {
            return ByteString.copyFromUtf8((String)this.meta_);
        }

        @Override
        public String getModel() {
            return this.model_;
        }

        @Override
        public ByteString getModelBytes() {
            return ByteString.copyFromUtf8((String)this.model_);
        }

        @Override
        public String getOs() {
            return this.os_;
        }

        @Override
        public ByteString getOsBytes() {
            return ByteString.copyFromUtf8((String)this.os_);
        }

        @Override
        public String getOsVersion() {
            return this.osVersion_;
        }

        @Override
        public ByteString getOsVersionBytes() {
            return ByteString.copyFromUtf8((String)this.osVersion_);
        }

        @Override
        public String getPlacementReferenceId() {
            return this.placementReferenceId_;
        }

        @Override
        public ByteString getPlacementReferenceIdBytes() {
            return ByteString.copyFromUtf8((String)this.placementReferenceId_);
        }

        @Override
        public SDKMetricType getType() {
            SDKMetricType sDKMetricType = SDKMetricType.forNumber(this.type_);
            if (sDKMetricType == null) {
                sDKMetricType = SDKMetricType.UNRECOGNIZED;
            }
            return sDKMetricType;
        }

        @Override
        public int getTypeValue() {
            return this.type_;
        }

        @Override
        public long getValue() {
            return this.value_;
        }

        public static final class Builder
        extends GeneratedMessageLite.Builder<SDKMetric, Builder>
        implements SDKMetricOrBuilder {
            private Builder() {
                super((GeneratedMessageLite)DEFAULT_INSTANCE);
            }

            public Builder clearConnectionType() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearConnectionType();
                return this;
            }

            public Builder clearConnectionTypeDetail() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearConnectionTypeDetail();
                return this;
            }

            public Builder clearCreativeId() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearCreativeId();
                return this;
            }

            public Builder clearEventId() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearEventId();
                return this;
            }

            public Builder clearMake() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearMake();
                return this;
            }

            public Builder clearMeta() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearMeta();
                return this;
            }

            public Builder clearModel() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearModel();
                return this;
            }

            public Builder clearOs() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearOs();
                return this;
            }

            public Builder clearOsVersion() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearOsVersion();
                return this;
            }

            public Builder clearPlacementReferenceId() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearPlacementReferenceId();
                return this;
            }

            public Builder clearType() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearType();
                return this;
            }

            public Builder clearValue() {
                this.copyOnWrite();
                ((SDKMetric)this.instance).clearValue();
                return this;
            }

            @Override
            public String getConnectionType() {
                return ((SDKMetric)this.instance).getConnectionType();
            }

            @Override
            public ByteString getConnectionTypeBytes() {
                return ((SDKMetric)this.instance).getConnectionTypeBytes();
            }

            @Override
            public String getConnectionTypeDetail() {
                return ((SDKMetric)this.instance).getConnectionTypeDetail();
            }

            @Override
            public ByteString getConnectionTypeDetailBytes() {
                return ((SDKMetric)this.instance).getConnectionTypeDetailBytes();
            }

            @Override
            public String getCreativeId() {
                return ((SDKMetric)this.instance).getCreativeId();
            }

            @Override
            public ByteString getCreativeIdBytes() {
                return ((SDKMetric)this.instance).getCreativeIdBytes();
            }

            @Override
            public String getEventId() {
                return ((SDKMetric)this.instance).getEventId();
            }

            @Override
            public ByteString getEventIdBytes() {
                return ((SDKMetric)this.instance).getEventIdBytes();
            }

            @Override
            public String getMake() {
                return ((SDKMetric)this.instance).getMake();
            }

            @Override
            public ByteString getMakeBytes() {
                return ((SDKMetric)this.instance).getMakeBytes();
            }

            @Override
            public String getMeta() {
                return ((SDKMetric)this.instance).getMeta();
            }

            @Override
            public ByteString getMetaBytes() {
                return ((SDKMetric)this.instance).getMetaBytes();
            }

            @Override
            public String getModel() {
                return ((SDKMetric)this.instance).getModel();
            }

            @Override
            public ByteString getModelBytes() {
                return ((SDKMetric)this.instance).getModelBytes();
            }

            @Override
            public String getOs() {
                return ((SDKMetric)this.instance).getOs();
            }

            @Override
            public ByteString getOsBytes() {
                return ((SDKMetric)this.instance).getOsBytes();
            }

            @Override
            public String getOsVersion() {
                return ((SDKMetric)this.instance).getOsVersion();
            }

            @Override
            public ByteString getOsVersionBytes() {
                return ((SDKMetric)this.instance).getOsVersionBytes();
            }

            @Override
            public String getPlacementReferenceId() {
                return ((SDKMetric)this.instance).getPlacementReferenceId();
            }

            @Override
            public ByteString getPlacementReferenceIdBytes() {
                return ((SDKMetric)this.instance).getPlacementReferenceIdBytes();
            }

            @Override
            public SDKMetricType getType() {
                return ((SDKMetric)this.instance).getType();
            }

            @Override
            public int getTypeValue() {
                return ((SDKMetric)this.instance).getTypeValue();
            }

            @Override
            public long getValue() {
                return ((SDKMetric)this.instance).getValue();
            }

            public Builder setConnectionType(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setConnectionType(string2);
                return this;
            }

            public Builder setConnectionTypeBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setConnectionTypeBytes(byteString);
                return this;
            }

            public Builder setConnectionTypeDetail(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setConnectionTypeDetail(string2);
                return this;
            }

            public Builder setConnectionTypeDetailBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setConnectionTypeDetailBytes(byteString);
                return this;
            }

            public Builder setCreativeId(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setCreativeId(string2);
                return this;
            }

            public Builder setCreativeIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setCreativeIdBytes(byteString);
                return this;
            }

            public Builder setEventId(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setEventId(string2);
                return this;
            }

            public Builder setEventIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setEventIdBytes(byteString);
                return this;
            }

            public Builder setMake(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setMake(string2);
                return this;
            }

            public Builder setMakeBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setMakeBytes(byteString);
                return this;
            }

            public Builder setMeta(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setMeta(string2);
                return this;
            }

            public Builder setMetaBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setMetaBytes(byteString);
                return this;
            }

            public Builder setModel(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setModel(string2);
                return this;
            }

            public Builder setModelBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setModelBytes(byteString);
                return this;
            }

            public Builder setOs(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setOs(string2);
                return this;
            }

            public Builder setOsBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setOsBytes(byteString);
                return this;
            }

            public Builder setOsVersion(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setOsVersion(string2);
                return this;
            }

            public Builder setOsVersionBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setOsVersionBytes(byteString);
                return this;
            }

            public Builder setPlacementReferenceId(String string2) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setPlacementReferenceId(string2);
                return this;
            }

            public Builder setPlacementReferenceIdBytes(ByteString byteString) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setPlacementReferenceIdBytes(byteString);
                return this;
            }

            public Builder setType(SDKMetricType sDKMetricType) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setType(sDKMetricType);
                return this;
            }

            public Builder setTypeValue(int n) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setTypeValue(n);
                return this;
            }

            public Builder setValue(long l) {
                this.copyOnWrite();
                ((SDKMetric)this.instance).setValue(l);
                return this;
            }
        }

        public static final class SDKMetricType
        extends Enum<SDKMetricType>
        implements Internal.EnumLite {
            private static final /* synthetic */ SDKMetricType[] $VALUES;
            public static final /* enum */ SDKMetricType AD_DISPLAY_TO_CLICK_DURATION_MS;
            public static final int AD_DISPLAY_TO_CLICK_DURATION_MS_VALUE = 4;
            public static final /* enum */ SDKMetricType AD_EXPIRED_BEFORE_PLAY;
            public static final int AD_EXPIRED_BEFORE_PLAY_VALUE = 22;
            public static final /* enum */ SDKMetricType AD_LOAD_FAIL;
            public static final int AD_LOAD_FAIL_VALUE = 24;
            public static final /* enum */ SDKMetricType AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS;
            public static final int AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS_VALUE = 12;
            public static final /* enum */ SDKMetricType AD_REQUEST_TO_CALLBACK_DURATION_MS;
            public static final int AD_REQUEST_TO_CALLBACK_DURATION_MS_VALUE = 11;
            public static final /* enum */ SDKMetricType AD_REQUEST_TO_RESPONSE_DURATION_MS;
            public static final int AD_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 1;
            public static final /* enum */ SDKMetricType AD_RESPONSE_TO_SHOW_DURATION_MS;
            public static final int AD_RESPONSE_TO_SHOW_DURATION_MS_VALUE = 2;
            public static final /* enum */ SDKMetricType AD_SHOW_TO_DISPLAY_DURATION_MS;
            public static final int AD_SHOW_TO_DISPLAY_DURATION_MS_VALUE = 3;
            public static final /* enum */ SDKMetricType ASSET_DOWNLOAD_DURATION_MS;
            public static final int ASSET_DOWNLOAD_DURATION_MS_VALUE = 7;
            public static final /* enum */ SDKMetricType ASSET_FILE_SIZE;
            public static final int ASSET_FILE_SIZE_VALUE = 13;
            public static final /* enum */ SDKMetricType CACHED_ASSETS_USED;
            public static final int CACHED_ASSETS_USED_VALUE = 16;
            public static final /* enum */ SDKMetricType IDFV_RESTRICTED;
            public static final int IDFV_RESTRICTED_VALUE = 2007;
            public static final /* enum */ SDKMetricType IDFV_VALUE_CHANGED;
            public static final int IDFV_VALUE_CHANGED_VALUE = 2009;
            public static final /* enum */ SDKMetricType INIT_REQUEST_TO_RESPONSE_DURATION_MS;
            public static final int INIT_REQUEST_TO_RESPONSE_DURATION_MS_VALUE = 6;
            public static final /* enum */ SDKMetricType IOS_STORE_KIT_LOAD_TIME_MS;
            public static final int IOS_STORE_KIT_LOAD_TIME_MS_VALUE = 5;
            public static final /* enum */ SDKMetricType LAUNCH_SAFARI_REQUEST;
            public static final int LAUNCH_SAFARI_REQUEST_VALUE = 2006;
            public static final /* enum */ SDKMetricType LAUNCH_SKOVERLAY_REQUEST;
            public static final int LAUNCH_SKOVERLAY_REQUEST_VALUE = 2005;
            public static final /* enum */ SDKMetricType LAUNCH_STORE_KIT_REQUEST;
            public static final int LAUNCH_STORE_KIT_REQUEST_VALUE = 2004;
            public static final /* enum */ SDKMetricType LOAD_AD_API;
            public static final int LOAD_AD_API_VALUE = 17;
            public static final /* enum */ SDKMetricType LOCAL_ASSETS_USED;
            public static final int LOCAL_ASSETS_USED_VALUE = 8;
            public static final /* enum */ SDKMetricType MRAID_DOWNLOAD_JS_RETRY_SUCCESS;
            public static final int MRAID_DOWNLOAD_JS_RETRY_SUCCESS_VALUE = 26;
            public static final /* enum */ SDKMetricType NOTIFICATION_REDIRECT;
            public static final int NOTIFICATION_REDIRECT_VALUE = 29;
            public static final /* enum */ SDKMetricType NOTIFICATION_WAIT_FOR_CONNECTIVITY;
            public static final int NOTIFICATION_WAIT_FOR_CONNECTIVITY_VALUE = 2008;
            public static final /* enum */ SDKMetricType OMSDK_DOWNLOAD_JS_RETRY_SUCCESS;
            public static final int OMSDK_DOWNLOAD_JS_RETRY_SUCCESS_VALUE = 27;
            public static final /* enum */ SDKMetricType PLAY_AD_API;
            public static final int PLAY_AD_API_VALUE = 23;
            public static final /* enum */ SDKMetricType PRIVACY_URL_OPENED;
            public static final int PRIVACY_URL_OPENED_VALUE = 28;
            public static final /* enum */ SDKMetricType REMOTE_ASSETS_USED;
            public static final int REMOTE_ASSETS_USED_VALUE = 9;
            public static final /* enum */ SDKMetricType SAFARI_PRESENTED_FOR_AD;
            public static final int SAFARI_PRESENTED_FOR_AD_VALUE = 2001;
            public static final /* enum */ SDKMetricType SKOVERLAY_PRESENTED_FOR_AD;
            public static final int SKOVERLAY_PRESENTED_FOR_AD_VALUE = 2000;
            public static final /* enum */ SDKMetricType STORE_KIT_NOT_READY;
            public static final int STORE_KIT_NOT_READY_VALUE = 2003;
            public static final /* enum */ SDKMetricType STORE_KIT_PRESENTED_FOR_AD;
            public static final int STORE_KIT_PRESENTED_FOR_AD_VALUE = 2002;
            public static final /* enum */ SDKMetricType TEMPLATE_DOWNLOAD_DURATION_MS;
            public static final int TEMPLATE_DOWNLOAD_DURATION_MS_VALUE = 10;
            public static final /* enum */ SDKMetricType TEMPLATE_ZIP_SIZE;
            public static final int TEMPLATE_ZIP_SIZE_VALUE = 15;
            public static final /* enum */ SDKMetricType TPAT_FIRED;
            public static final int TPAT_FIRED_VALUE = 18;
            public static final /* enum */ SDKMetricType TPAT_SUCCESS;
            public static final int TPAT_SUCCESS_VALUE = 19;
            public static final /* enum */ SDKMetricType UNKNOWN_METRIC_TYPE;
            public static final int UNKNOWN_METRIC_TYPE_VALUE = 0;
            public static final /* enum */ SDKMetricType UNRECOGNIZED;
            public static final /* enum */ SDKMetricType USER_AGENT_LOAD_DURATION_MS;
            public static final int USER_AGENT_LOAD_DURATION_MS_VALUE = 14;
            public static final /* enum */ SDKMetricType VIEW_NOT_VISIBLE_ON_PLAY;
            public static final int VIEW_NOT_VISIBLE_ON_PLAY_VALUE = 25;
            public static final /* enum */ SDKMetricType WIN_NOTIF_FIRED;
            public static final int WIN_NOTIF_FIRED_VALUE = 20;
            public static final /* enum */ SDKMetricType WIN_NOTIF_SUCCESS;
            public static final int WIN_NOTIF_SUCCESS_VALUE = 21;
            private static final Internal.EnumLiteMap<SDKMetricType> internalValueMap;
            private final int value;

            static {
                UNKNOWN_METRIC_TYPE = new SDKMetricType(0);
                AD_REQUEST_TO_RESPONSE_DURATION_MS = new SDKMetricType(1);
                AD_RESPONSE_TO_SHOW_DURATION_MS = new SDKMetricType(2);
                AD_SHOW_TO_DISPLAY_DURATION_MS = new SDKMetricType(3);
                AD_DISPLAY_TO_CLICK_DURATION_MS = new SDKMetricType(4);
                IOS_STORE_KIT_LOAD_TIME_MS = new SDKMetricType(5);
                INIT_REQUEST_TO_RESPONSE_DURATION_MS = new SDKMetricType(6);
                ASSET_DOWNLOAD_DURATION_MS = new SDKMetricType(7);
                LOCAL_ASSETS_USED = new SDKMetricType(8);
                REMOTE_ASSETS_USED = new SDKMetricType(9);
                TEMPLATE_DOWNLOAD_DURATION_MS = new SDKMetricType(10);
                AD_REQUEST_TO_CALLBACK_DURATION_MS = new SDKMetricType(11);
                AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS = new SDKMetricType(12);
                ASSET_FILE_SIZE = new SDKMetricType(13);
                USER_AGENT_LOAD_DURATION_MS = new SDKMetricType(14);
                TEMPLATE_ZIP_SIZE = new SDKMetricType(15);
                CACHED_ASSETS_USED = new SDKMetricType(16);
                LOAD_AD_API = new SDKMetricType(17);
                TPAT_FIRED = new SDKMetricType(18);
                TPAT_SUCCESS = new SDKMetricType(19);
                WIN_NOTIF_FIRED = new SDKMetricType(20);
                WIN_NOTIF_SUCCESS = new SDKMetricType(21);
                AD_EXPIRED_BEFORE_PLAY = new SDKMetricType(22);
                PLAY_AD_API = new SDKMetricType(23);
                AD_LOAD_FAIL = new SDKMetricType(24);
                VIEW_NOT_VISIBLE_ON_PLAY = new SDKMetricType(25);
                MRAID_DOWNLOAD_JS_RETRY_SUCCESS = new SDKMetricType(26);
                OMSDK_DOWNLOAD_JS_RETRY_SUCCESS = new SDKMetricType(27);
                PRIVACY_URL_OPENED = new SDKMetricType(28);
                NOTIFICATION_REDIRECT = new SDKMetricType(29);
                SKOVERLAY_PRESENTED_FOR_AD = new SDKMetricType(2000);
                SAFARI_PRESENTED_FOR_AD = new SDKMetricType(2001);
                STORE_KIT_PRESENTED_FOR_AD = new SDKMetricType(2002);
                STORE_KIT_NOT_READY = new SDKMetricType(2003);
                LAUNCH_STORE_KIT_REQUEST = new SDKMetricType(2004);
                LAUNCH_SKOVERLAY_REQUEST = new SDKMetricType(2005);
                LAUNCH_SAFARI_REQUEST = new SDKMetricType(2006);
                IDFV_RESTRICTED = new SDKMetricType(2007);
                NOTIFICATION_WAIT_FOR_CONNECTIVITY = new SDKMetricType(2008);
                IDFV_VALUE_CHANGED = new SDKMetricType(2009);
                UNRECOGNIZED = new SDKMetricType(-1);
                $VALUES = arrsDKMetricType = new SDKMetricType[]{SDKMetricType.UNKNOWN_METRIC_TYPE, SDKMetricType.AD_REQUEST_TO_RESPONSE_DURATION_MS, SDKMetricType.AD_RESPONSE_TO_SHOW_DURATION_MS, SDKMetricType.AD_SHOW_TO_DISPLAY_DURATION_MS, SDKMetricType.AD_DISPLAY_TO_CLICK_DURATION_MS, SDKMetricType.IOS_STORE_KIT_LOAD_TIME_MS, SDKMetricType.INIT_REQUEST_TO_RESPONSE_DURATION_MS, SDKMetricType.ASSET_DOWNLOAD_DURATION_MS, SDKMetricType.LOCAL_ASSETS_USED, SDKMetricType.REMOTE_ASSETS_USED, SDKMetricType.TEMPLATE_DOWNLOAD_DURATION_MS, SDKMetricType.AD_REQUEST_TO_CALLBACK_DURATION_MS, SDKMetricType.AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS, SDKMetricType.ASSET_FILE_SIZE, SDKMetricType.USER_AGENT_LOAD_DURATION_MS, SDKMetricType.TEMPLATE_ZIP_SIZE, SDKMetricType.CACHED_ASSETS_USED, SDKMetricType.LOAD_AD_API, SDKMetricType.TPAT_FIRED, SDKMetricType.TPAT_SUCCESS, SDKMetricType.WIN_NOTIF_FIRED, SDKMetricType.WIN_NOTIF_SUCCESS, SDKMetricType.AD_EXPIRED_BEFORE_PLAY, SDKMetricType.PLAY_AD_API, SDKMetricType.AD_LOAD_FAIL, SDKMetricType.VIEW_NOT_VISIBLE_ON_PLAY, SDKMetricType.MRAID_DOWNLOAD_JS_RETRY_SUCCESS, SDKMetricType.OMSDK_DOWNLOAD_JS_RETRY_SUCCESS, SDKMetricType.PRIVACY_URL_OPENED, SDKMetricType.NOTIFICATION_REDIRECT, SDKMetricType.SKOVERLAY_PRESENTED_FOR_AD, SDKMetricType.SAFARI_PRESENTED_FOR_AD, SDKMetricType.STORE_KIT_PRESENTED_FOR_AD, SDKMetricType.STORE_KIT_NOT_READY, SDKMetricType.LAUNCH_STORE_KIT_REQUEST, SDKMetricType.LAUNCH_SKOVERLAY_REQUEST, SDKMetricType.LAUNCH_SAFARI_REQUEST, SDKMetricType.IDFV_RESTRICTED, SDKMetricType.NOTIFICATION_WAIT_FOR_CONNECTIVITY, SDKMetricType.IDFV_VALUE_CHANGED, SDKMetricType.UNRECOGNIZED};
                internalValueMap = new Internal.EnumLiteMap<SDKMetricType>(){

                    public SDKMetricType findValueByNumber(int n) {
                        return SDKMetricType.forNumber(n);
                    }
                };
            }

            private SDKMetricType(int n2) {
                this.value = n2;
            }

            public static SDKMetricType forNumber(int n) {
                switch (n) {
                    default: {
                        switch (n) {
                            default: {
                                return null;
                            }
                            case 2009: {
                                return IDFV_VALUE_CHANGED;
                            }
                            case 2008: {
                                return NOTIFICATION_WAIT_FOR_CONNECTIVITY;
                            }
                            case 2007: {
                                return IDFV_RESTRICTED;
                            }
                            case 2006: {
                                return LAUNCH_SAFARI_REQUEST;
                            }
                            case 2005: {
                                return LAUNCH_SKOVERLAY_REQUEST;
                            }
                            case 2004: {
                                return LAUNCH_STORE_KIT_REQUEST;
                            }
                            case 2003: {
                                return STORE_KIT_NOT_READY;
                            }
                            case 2002: {
                                return STORE_KIT_PRESENTED_FOR_AD;
                            }
                            case 2001: {
                                return SAFARI_PRESENTED_FOR_AD;
                            }
                            case 2000: 
                        }
                        return SKOVERLAY_PRESENTED_FOR_AD;
                    }
                    case 29: {
                        return NOTIFICATION_REDIRECT;
                    }
                    case 28: {
                        return PRIVACY_URL_OPENED;
                    }
                    case 27: {
                        return OMSDK_DOWNLOAD_JS_RETRY_SUCCESS;
                    }
                    case 26: {
                        return MRAID_DOWNLOAD_JS_RETRY_SUCCESS;
                    }
                    case 25: {
                        return VIEW_NOT_VISIBLE_ON_PLAY;
                    }
                    case 24: {
                        return AD_LOAD_FAIL;
                    }
                    case 23: {
                        return PLAY_AD_API;
                    }
                    case 22: {
                        return AD_EXPIRED_BEFORE_PLAY;
                    }
                    case 21: {
                        return WIN_NOTIF_SUCCESS;
                    }
                    case 20: {
                        return WIN_NOTIF_FIRED;
                    }
                    case 19: {
                        return TPAT_SUCCESS;
                    }
                    case 18: {
                        return TPAT_FIRED;
                    }
                    case 17: {
                        return LOAD_AD_API;
                    }
                    case 16: {
                        return CACHED_ASSETS_USED;
                    }
                    case 15: {
                        return TEMPLATE_ZIP_SIZE;
                    }
                    case 14: {
                        return USER_AGENT_LOAD_DURATION_MS;
                    }
                    case 13: {
                        return ASSET_FILE_SIZE;
                    }
                    case 12: {
                        return AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS;
                    }
                    case 11: {
                        return AD_REQUEST_TO_CALLBACK_DURATION_MS;
                    }
                    case 10: {
                        return TEMPLATE_DOWNLOAD_DURATION_MS;
                    }
                    case 9: {
                        return REMOTE_ASSETS_USED;
                    }
                    case 8: {
                        return LOCAL_ASSETS_USED;
                    }
                    case 7: {
                        return ASSET_DOWNLOAD_DURATION_MS;
                    }
                    case 6: {
                        return INIT_REQUEST_TO_RESPONSE_DURATION_MS;
                    }
                    case 5: {
                        return IOS_STORE_KIT_LOAD_TIME_MS;
                    }
                    case 4: {
                        return AD_DISPLAY_TO_CLICK_DURATION_MS;
                    }
                    case 3: {
                        return AD_SHOW_TO_DISPLAY_DURATION_MS;
                    }
                    case 2: {
                        return AD_RESPONSE_TO_SHOW_DURATION_MS;
                    }
                    case 1: {
                        return AD_REQUEST_TO_RESPONSE_DURATION_MS;
                    }
                    case 0: 
                }
                return UNKNOWN_METRIC_TYPE;
            }

            public static Internal.EnumLiteMap<SDKMetricType> internalGetValueMap() {
                return internalValueMap;
            }

            public static Internal.EnumVerifier internalGetVerifier() {
                return SDKMetricTypeVerifier.INSTANCE;
            }

            @Deprecated
            public static SDKMetricType valueOf(int n) {
                return SDKMetricType.forNumber(n);
            }

            public static SDKMetricType valueOf(String string2) {
                return (SDKMetricType)Enum.valueOf(SDKMetricType.class, (String)string2);
            }

            public static SDKMetricType[] values() {
                return (SDKMetricType[])$VALUES.clone();
            }

            public final int getNumber() {
                if (this != UNRECOGNIZED) {
                    return this.value;
                }
                throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
            }

            private static final class SDKMetricTypeVerifier
            implements Internal.EnumVerifier {
                static final Internal.EnumVerifier INSTANCE = new SDKMetricTypeVerifier();

                private SDKMetricTypeVerifier() {
                }

                public boolean isInRange(int n) {
                    return SDKMetricType.forNumber(n) != null;
                }
            }

        }

    }

    public static interface SDKMetricOrBuilder
    extends MessageLiteOrBuilder {
        public String getConnectionType();

        public ByteString getConnectionTypeBytes();

        public String getConnectionTypeDetail();

        public ByteString getConnectionTypeDetailBytes();

        public String getCreativeId();

        public ByteString getCreativeIdBytes();

        public String getEventId();

        public ByteString getEventIdBytes();

        public String getMake();

        public ByteString getMakeBytes();

        public String getMeta();

        public ByteString getMetaBytes();

        public String getModel();

        public ByteString getModelBytes();

        public String getOs();

        public ByteString getOsBytes();

        public String getOsVersion();

        public ByteString getOsVersionBytes();

        public String getPlacementReferenceId();

        public ByteString getPlacementReferenceIdBytes();

        public SDKMetric.SDKMetricType getType();

        public int getTypeValue();

        public long getValue();
    }

}

