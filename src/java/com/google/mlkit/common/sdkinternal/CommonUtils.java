/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.text.TextUtils
 *  com.google.android.gms.common.internal.GmsLogger
 *  com.google.android.gms.common.util.PlatformVersion
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Locale
 */
package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.Locale;

public class CommonUtils {
    private static final GmsLogger zza = new GmsLogger("CommonUtils", "");

    private CommonUtils() {
    }

    public static String getAppVersion(Context context) {
        try {
            String string = String.valueOf((int)context.getPackageManager().getPackageInfo((String)context.getPackageName(), (int)0).versionCode);
            return string;
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            zza.e("CommonUtils", "Exception thrown when trying to get app version ".concat(nameNotFoundException.toString()));
            return "";
        }
    }

    public static String languageTagFromLocale(Locale locale) {
        if (PlatformVersion.isAtLeastLollipop()) {
            return locale.toLanguageTag();
        }
        StringBuilder stringBuilder = new StringBuilder(locale.getLanguage());
        if (!TextUtils.isEmpty((CharSequence)locale.getCountry())) {
            stringBuilder.append("-");
            stringBuilder.append(locale.getCountry());
        }
        if (!TextUtils.isEmpty((CharSequence)locale.getVariant())) {
            stringBuilder.append("-");
            stringBuilder.append(locale.getVariant());
        }
        return stringBuilder.toString();
    }
}

