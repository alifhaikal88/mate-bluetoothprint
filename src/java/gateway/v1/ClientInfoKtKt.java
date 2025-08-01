/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.protobuf.GeneratedMessageLite
 *  com.google.protobuf.GeneratedMessageLite$Builder
 *  dalvik.annotation.SourceDebugExtension
 *  gateway.v1.ClientInfoOuterClass
 *  gateway.v1.ClientInfoOuterClass$ClientInfo
 *  gateway.v1.ClientInfoOuterClass$ClientInfo$Builder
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
import gateway.v1.ClientInfoKt;
import gateway.v1.ClientInfoOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@SourceDebugExtension(value="SMAP\nClientInfoKt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClientInfoKt.kt\ngateway/v1/ClientInfoKtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,251:1\n1#2:252\n*E\n")
@Metadata(d1={"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\b\u0006H\u0087\b\u00f8\u0001\u0000\u00a2\u0006\u0002\b\u0007\u001a)\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\b\u0006H\u0086\b\u00f8\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\t"}, d2={"clientInfo", "Lgateway/v1/ClientInfoOuterClass$ClientInfo;", "block", "Lkotlin/Function1;", "Lgateway/v1/ClientInfoKt$Dsl;", "", "Lkotlin/ExtensionFunctionType;", "-initializeclientInfo", "copy", "unity-ads_release"}, k=2, mv={1, 8, 0}, xi=48)
public final class ClientInfoKtKt {
    public static final ClientInfoOuterClass.ClientInfo -initializeclientInfo(Function1<? super ClientInfoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, (String)"block");
        ClientInfoKt.Dsl.Companion companion = ClientInfoKt.Dsl.Companion;
        ClientInfoOuterClass.ClientInfo.Builder builder = ClientInfoOuterClass.ClientInfo.newBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"newBuilder()");
        ClientInfoKt.Dsl dsl = companion._create(builder);
        function1.invoke((Object)dsl);
        return dsl._build();
    }

    public static final ClientInfoOuterClass.ClientInfo copy(ClientInfoOuterClass.ClientInfo clientInfo, Function1<? super ClientInfoKt.Dsl, Unit> function1) {
        Intrinsics.checkNotNullParameter((Object)clientInfo, (String)"<this>");
        Intrinsics.checkNotNullParameter(function1, (String)"block");
        ClientInfoKt.Dsl.Companion companion = ClientInfoKt.Dsl.Companion;
        GeneratedMessageLite.Builder builder = clientInfo.toBuilder();
        Intrinsics.checkNotNullExpressionValue((Object)builder, (String)"this.toBuilder()");
        ClientInfoKt.Dsl dsl = companion._create((ClientInfoOuterClass.ClientInfo.Builder)builder);
        function1.invoke((Object)dsl);
        return dsl._build();
    }
}

