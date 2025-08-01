/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.vungle.ads.internal.locale.LocaleInfo
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Locale
 *  java.util.TimeZone
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.vungle.ads.internal.locale;

import com.vungle.ads.internal.locale.LocaleInfo;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u00a8\u0006\t"}, d2={"Lcom/vungle/ads/internal/locale/SystemLocaleInfo;", "Lcom/vungle/ads/internal/locale/LocaleInfo;", "()V", "language", "", "getLanguage", "()Ljava/lang/String;", "timeZoneId", "getTimeZoneId", "vungle-ads_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class SystemLocaleInfo
implements LocaleInfo {
    public String getLanguage() {
        String string = Locale.getDefault().getLanguage();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDefault().language");
        return string;
    }

    public String getTimeZoneId() {
        String string = TimeZone.getDefault().getID();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getDefault().id");
        return string;
    }
}

