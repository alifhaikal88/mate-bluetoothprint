/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.configuration.Configuration
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.unity3d.services.core.domain.task;

import com.unity3d.services.core.configuration.Configuration;
import com.unity3d.services.core.configuration.ErrorState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00060\u0001j\u0002`\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0004H\u00c6\u0003J\r\u0010\u0010\u001a\u00060\u0001j\u0002`\u0002H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\f\b\u0002\u0010\u0005\u001a\u00060\u0001j\u0002`\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u00d6\u0003J\t\u0010\u0017\u001a\u00020\u0018H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0005\u001a\u00060\u0001j\u0002`\u0002\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b"}, d2={"Lcom/unity3d/services/core/domain/task/InitializationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorState", "Lcom/unity3d/services/core/configuration/ErrorState;", "originalException", "config", "Lcom/unity3d/services/core/configuration/Configuration;", "(Lcom/unity3d/services/core/configuration/ErrorState;Ljava/lang/Exception;Lcom/unity3d/services/core/configuration/Configuration;)V", "getConfig", "()Lcom/unity3d/services/core/configuration/Configuration;", "getErrorState", "()Lcom/unity3d/services/core/configuration/ErrorState;", "getOriginalException", "()Ljava/lang/Exception;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class InitializationException
extends Exception {
    private final Configuration config;
    private final ErrorState errorState;
    private final Exception originalException;

    public InitializationException(ErrorState errorState, Exception exception, Configuration configuration) {
        Intrinsics.checkNotNullParameter((Object)((Object)errorState), (String)"errorState");
        Intrinsics.checkNotNullParameter((Object)((Object)exception), (String)"originalException");
        Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
        super((Throwable)exception);
        this.errorState = errorState;
        this.originalException = exception;
        this.config = configuration;
    }

    public static /* synthetic */ InitializationException copy$default(InitializationException initializationException, ErrorState errorState, Exception exception, Configuration configuration, int n2, Object object) {
        if ((n2 & 1) != 0) {
            errorState = initializationException.errorState;
        }
        if ((n2 & 2) != 0) {
            exception = initializationException.originalException;
        }
        if ((n2 & 4) != 0) {
            configuration = initializationException.config;
        }
        return initializationException.copy(errorState, exception, configuration);
    }

    public final ErrorState component1() {
        return this.errorState;
    }

    public final Exception component2() {
        return this.originalException;
    }

    public final Configuration component3() {
        return this.config;
    }

    public final InitializationException copy(ErrorState errorState, Exception exception, Configuration configuration) {
        Intrinsics.checkNotNullParameter((Object)((Object)errorState), (String)"errorState");
        Intrinsics.checkNotNullParameter((Object)((Object)exception), (String)"originalException");
        Intrinsics.checkNotNullParameter((Object)configuration, (String)"config");
        return new InitializationException(errorState, exception, configuration);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof InitializationException)) {
            return false;
        }
        InitializationException initializationException = (InitializationException)((Object)object);
        if (this.errorState != initializationException.errorState) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)((Object)this.originalException), (Object)((Object)initializationException.originalException))) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.config, (Object)initializationException.config);
    }

    public final Configuration getConfig() {
        return this.config;
    }

    public final ErrorState getErrorState() {
        return this.errorState;
    }

    public final Exception getOriginalException() {
        return this.originalException;
    }

    public int hashCode() {
        return 31 * (31 * this.errorState.hashCode() + this.originalException.hashCode()) + this.config.hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("InitializationException(errorState=");
        stringBuilder.append((Object)this.errorState);
        stringBuilder.append(", originalException=");
        stringBuilder.append((Object)this.originalException);
        stringBuilder.append(", config=");
        stringBuilder.append((Object)this.config);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}

