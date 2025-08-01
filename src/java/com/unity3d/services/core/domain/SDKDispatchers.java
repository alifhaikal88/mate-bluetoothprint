/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  kotlin.Metadata
 *  kotlinx.coroutines.CoroutineDispatcher
 *  kotlinx.coroutines.Dispatchers
 */
package com.unity3d.services.core.domain;

import com.unity3d.services.core.domain.ISDKDispatchers;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Dispatchers;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006\u00a8\u0006\u000b"}, d2={"Lcom/unity3d/services/core/domain/SDKDispatchers;", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "()V", "default", "Lkotlinx/coroutines/CoroutineDispatcher;", "getDefault", "()Lkotlinx/coroutines/CoroutineDispatcher;", "io", "getIo", "main", "getMain", "unity-ads_release"}, k=1, mv={1, 8, 0}, xi=48)
public final class SDKDispatchers
implements ISDKDispatchers {
    private final CoroutineDispatcher default = Dispatchers.getDefault();
    private final CoroutineDispatcher io = Dispatchers.getIO();
    private final CoroutineDispatcher main = (CoroutineDispatcher)Dispatchers.getMain();

    @Override
    public CoroutineDispatcher getDefault() {
        return this.default;
    }

    @Override
    public CoroutineDispatcher getIo() {
        return this.io;
    }

    @Override
    public CoroutineDispatcher getMain() {
        return this.main;
    }
}

