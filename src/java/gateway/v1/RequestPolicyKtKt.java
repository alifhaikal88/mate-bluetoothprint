/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.GeneratedMessageLite
 *  com.google.protobuf.GeneratedMessageLite$Builder
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.NativeConfigurationOuterClass
 *  gateway.v1.NativeConfigurationOuterClass$RequestPolicy
 *  gateway.v1.NativeConfigurationOuterClass$RequestPolicy$Builder
 *  gateway.v1.NativeConfigurationOuterClass$RequestPolicyOrBuilder
 *  gateway.v1.NativeConfigurationOuterClass$RequestRetryPolicy
 *  gateway.v1.NativeConfigurationOuterClass$RequestTimeoutPolicy
 *  java.lang.Object
 *  java.lang.String
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 */
package gateway.v1;

import com.google.protobuf.GeneratedMessageLite;
import dalvik.annotation.SourceDebugExtension;
import gateway.v1.NativeConfigurationOuterClass;
import gateway.v1.RequestPolicyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@SourceDebugExtension(value="SMAP\nRequestPolicyKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestPolicyKt.kt\ngateway/v1/RequestPolicyKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1#2:84\n*E\n")
@Metadata(d1={"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\t\u001a\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u00a2\u0006\u0002\b\u000fH\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0002\b\u0010\u001a)\u0010\u0011\u001a\u00020\n*\u00020\n2\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u00a2\u0006\u0002\b\u000fH\u0086\b\u00f8\u0001\u0000\"\u0017\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0012"}, d2={"retryPolicyOrNull", "Lgateway/v1/NativeConfigurationOuterClass$RequestRetryPolicy;", "Lgateway/v1/NativeConfigurationOuterClass$RequestPolicyOrBuilder;", "getRetryPolicyOrNull", "(Lgateway/v1/NativeConfigurationOuterClass$RequestPolicyOrBuilder;)Lgateway/v1/NativeConfigurationOuterClass$RequestRetryPolicy;", "timeoutPolicyOrNull", "Lgateway/v1/NativeConfigurationOuterClass$RequestTimeoutPolicy;", "getTimeoutPolicyOrNull", "(Lgateway/v1/NativeConfigurationOuterClass$RequestPolicyOrBuilder;)Lgateway/v1/NativeConfigurationOuterClass$RequestTimeoutPolicy;", "requestPolicy", "Lgateway/v1/NativeConfigurationOuterClass$RequestPolicy;", "block", "Lkotlin/Function1;", "Lgateway/v1/RequestPolicyKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializerequestPolicy", "copy", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class RequestPolicyKtKt {
    public static final NativeConfigurationOuterClass.RequestPolicy -initializerequestPolicy(Function1<? super RequestPolicyKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, (String)"block");
        RequestPolicyKt.Dsl.Companion companion = RequestPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestPolicy.Builder builder = NativeConfigurationOuterClass.RequestPolicy.newBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"newBuilder()");
        RequestPolicyKt.Dsl dsl = companion._create(builder);
        function1.invoke((Object)dsl);
        return dsl._build();
    }

    public static final NativeConfigurationOuterClass.RequestPolicy copy(NativeConfigurationOuterClass.RequestPolicy requestPolicy, Function1<? super RequestPolicyKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter((Object)requestPolicy, (String)"<this>");
        Intrinsics.checkNotNullParameter(function1, (String)"block");
        RequestPolicyKt.Dsl.Companion companion = RequestPolicyKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = requestPolicy.toBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"this.toBuilder()");
        RequestPolicyKt.Dsl dsl = companion._create((NativeConfigurationOuterClass.RequestPolicy.Builder)builder);
        function1.invoke((Object)dsl);
        return dsl._build();
    }

    public static final NativeConfigurationOuterClass.RequestRetryPolicy getRetryPolicyOrNull(NativeConfigurationOuterClass.RequestPolicyOrBuilder requestPolicyOrBuilder) {
        Intrinsics.checkNotNullParameter((Object)requestPolicyOrBuilder, (String)"<this>");
        if (requestPolicyOrBuilder.hasRetryPolicy()) {
            return requestPolicyOrBuilder.getRetryPolicy();
        }
        return null;
    }

    public static final NativeConfigurationOuterClass.RequestTimeoutPolicy getTimeoutPolicyOrNull(NativeConfigurationOuterClass.RequestPolicyOrBuilder requestPolicyOrBuilder) {
        Intrinsics.checkNotNullParameter((Object)requestPolicyOrBuilder, (String)"<this>");
        if (requestPolicyOrBuilder.hasTimeoutPolicy()) {
            return requestPolicyOrBuilder.getTimeoutPolicy();
        }
        return null;
    }
}

