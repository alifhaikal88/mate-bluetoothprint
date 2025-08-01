/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.drawable.Drawable
 *  android.webkit.URLUtil
 *  java.io.Closeable
 *  java.io.File
 *  java.io.InputStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.ironsource.sdk.utils.a;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import com.ironsource.sdk.utils.a.a;
import com.ironsource.sdk.utils.a.b;
import com.ironsource.sdk.utils.a.d;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\b\r\u0010\u000bJ&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0002\u00f8\u0001\u0000\u00f8\u0001\u0001\u00f8\u0001\u0002\u00a2\u0006\u0004\b\u000f\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000f\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b\u0019\u00a8\u0006\u0012"}, d2={"Lcom/ironsource/sdk/utils/loaders/ImageLoader;", "Lcom/ironsource/sdk/utils/loaders/ImageLoaderInterface;", "connectionFactory", "Lcom/ironsource/sdk/utils/loaders/ConnectionFactoryInterface;", "(Lcom/ironsource/sdk/utils/loaders/ConnectionFactoryInterface;)V", "createDrawable", "Lkotlin/Result;", "Landroid/graphics/drawable/Drawable;", "url", "", "createDrawable-IoAF18A", "(Ljava/lang/String;)Ljava/lang/Object;", "createDrawableFromLocalFile", "createDrawableFromLocalFile-IoAF18A", "createDrawableFromRemoteUrl", "createDrawableFromRemoteUrl-IoAF18A", "isRemoteUrl", "", "sdk5_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class c
implements d {
    private final a a;

    public c() {
        this(null, 1);
    }

    private c(a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"connectionFactory");
        this.a = a2;
    }

    public /* synthetic */ c(a a2, int n2) {
        this(b.a);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final Object b(String string) {
        Drawable drawable;
        void var5_5;
        Closeable closeable = (Closeable)this.a.a(string);
        try {
            drawable = Drawable.createFromStream((InputStream)((InputStream)closeable), (String)new File(string).getName());
        }
        catch (Throwable throwable) {
            try {
                throw throwable;
            }
            catch (Throwable throwable2) {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
                throw throwable2;
            }
        }
        CloseableKt.closeFinally((Closeable)closeable, null);
        if (drawable != null) return Result.constructor-impl((Object)var5_5);
        {
            Object object = ResultKt.createFailure((Throwable)new Exception("failed to create a drawable"));
            do {
                return Result.constructor-impl((Object)var5_5);
                break;
            } while (true);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final Object a(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"url");
        try {
            if (URLUtil.isHttpsUrl((String)string)) {
                return this.b(string);
            }
            File file = new File(string);
            if (!file.exists()) {
                return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new Exception("file does not exists")));
            }
            Drawable drawable = Drawable.createFromPath((String)file.getPath());
            if (drawable != null) return Result.constructor-impl((Object)drawable);
        }
        catch (Exception exception) {
            return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)exception));
        }
        return Result.constructor-impl((Object)ResultKt.createFailure((Throwable)new Exception("failed to create a drawable")));
    }
}

