/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  dalvik.annotation.SourceDebugExtension
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  kotlin.Metadata
 */
package _COROUTINE;

import dalvik.annotation.SourceDebugExtension;
import kotlin.Metadata;

@SourceDebugExtension(value="SMAP\nCoroutineDebugging.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoroutineDebugging.kt\n_COROUTINE/CoroutineDebuggingKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,66:1\n1#2:67\n*E\n")
@Metadata(d1={"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\"\u0014\u0010\u0000\u001a\u00020\u0001XD\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\u00a8\u0006\b"}, d2={"ARTIFICIAL_FRAME_PACKAGE_NAME", "", "getARTIFICIAL_FRAME_PACKAGE_NAME", "()Ljava/lang/String;", "artificialFrame", "Ljava/lang/StackTraceElement;", "", "name", "kotlinx-coroutines-core"}, k=2, mv={1, 8, 0}, xi=48)
public final class CoroutineDebuggingKt {
    private static final String ARTIFICIAL_FRAME_PACKAGE_NAME = "_COROUTINE";

    public static final /* synthetic */ StackTraceElement access$artificialFrame(Throwable throwable, String string) {
        return CoroutineDebuggingKt.artificialFrame(throwable, string);
    }

    private static final StackTraceElement artificialFrame(Throwable throwable, String string) {
        StackTraceElement stackTraceElement = throwable.getStackTrace()[0];
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ARTIFICIAL_FRAME_PACKAGE_NAME);
        stringBuilder.append('.');
        stringBuilder.append(string);
        return new StackTraceElement(stringBuilder.toString(), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static final String getARTIFICIAL_FRAME_PACKAGE_NAME() {
        return ARTIFICIAL_FRAME_PACKAGE_NAME;
    }
}

