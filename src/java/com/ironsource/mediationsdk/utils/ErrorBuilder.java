/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.ironsource.mediationsdk.logger.IronSourceError
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.ironsource.mediationsdk.utils;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;

public class ErrorBuilder {
    public static IronSourceError adContainerIsNull(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" banner container is null");
        return new IronSourceError(617, stringBuilder.toString());
    }

    public static IronSourceError buildCappedPerPlacementError(String string) {
        return new IronSourceError(524, string);
    }

    public static IronSourceError buildCappedPerSessionError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Show Fail - Networks have reached their cap per session");
        return new IronSourceError(526, stringBuilder.toString());
    }

    public static IronSourceError buildGenericError(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            string = "An error occurred";
        }
        return new IronSourceError(510, string);
    }

    public static IronSourceError buildInitFailedError(String string, String string2) {
        String string3;
        if (TextUtils.isEmpty((CharSequence)string)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" init failed due to an unknown error");
            string3 = stringBuilder.toString();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" - ");
            stringBuilder.append(string);
            string3 = stringBuilder.toString();
        }
        return new IronSourceError(508, string3);
    }

    public static IronSourceError buildInvalidConfigurationError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Init Fail - Configurations from the server are not valid");
        return new IronSourceError(501, stringBuilder.toString());
    }

    public static IronSourceError buildInvalidCredentialsError(String string, String string2, String string3) {
        String string4;
        StringBuilder stringBuilder = new StringBuilder("Init Fail - ");
        stringBuilder.append(string);
        stringBuilder.append(" value ");
        stringBuilder.append(string2);
        stringBuilder.append(" is not valid");
        if (!TextUtils.isEmpty((CharSequence)string3)) {
            StringBuilder stringBuilder2 = new StringBuilder(" - ");
            stringBuilder2.append(string3);
            string4 = stringBuilder2.toString();
        } else {
            string4 = "";
        }
        stringBuilder.append(string4);
        return new IronSourceError(506, stringBuilder.toString());
    }

    public static IronSourceError buildInvalidKeyValueError(String string, String string2, String string3) {
        if (!TextUtils.isEmpty((CharSequence)string) && !TextUtils.isEmpty((CharSequence)string2)) {
            String string4;
            StringBuilder stringBuilder = new StringBuilder("Mediation - ");
            stringBuilder.append(string);
            stringBuilder.append(" value is not valid for ");
            stringBuilder.append(string2);
            if (!TextUtils.isEmpty((CharSequence)string3)) {
                StringBuilder stringBuilder2 = new StringBuilder(" - ");
                stringBuilder2.append(string3);
                string4 = stringBuilder2.toString();
            } else {
                string4 = "";
            }
            stringBuilder.append(string4);
            return new IronSourceError(506, stringBuilder.toString());
        }
        return ErrorBuilder.buildGenericError("Mediation - wrong configuration");
    }

    public static IronSourceError buildKeyNotSetError(String string, String string2, String string3) {
        if (!TextUtils.isEmpty((CharSequence)string) && !TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" Mediation - ");
            stringBuilder.append(string);
            stringBuilder.append(" is not set for ");
            stringBuilder.append(string2);
            return new IronSourceError(505, stringBuilder.toString());
        }
        return ErrorBuilder.buildGenericError("Mediation - wrong configuration");
    }

    public static IronSourceError buildLoadFailedError(String string) {
        String string2;
        if (TextUtils.isEmpty((CharSequence)string)) {
            string2 = "Load failed due to an unknown error";
        } else {
            StringBuilder stringBuilder = new StringBuilder("Load failed - ");
            stringBuilder.append(string);
            string2 = stringBuilder.toString();
        }
        return new IronSourceError(510, string2);
    }

    public static IronSourceError buildLoadFailedError(String string, String string2, String string3) {
        String string4;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Load Fail");
        if (!TextUtils.isEmpty((CharSequence)string2)) {
            StringBuilder stringBuilder2 = new StringBuilder(" ");
            stringBuilder2.append(string2);
            string4 = stringBuilder2.toString();
        } else {
            string4 = "";
        }
        stringBuilder.append(string4);
        stringBuilder.append(" - ");
        String string5 = stringBuilder.toString();
        if (TextUtils.isEmpty((CharSequence)string3)) {
            string3 = "unknown error";
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(string5);
        stringBuilder3.append(string3);
        return new IronSourceError(510, stringBuilder3.toString());
    }

    public static IronSourceError buildNoAdsToShowError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Show Fail - No ads to show");
        return new IronSourceError(509, stringBuilder.toString());
    }

    public static IronSourceError buildNoConfigurationAvailableError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Init Fail - Unable to retrieve configurations from the server");
        return new IronSourceError(501, stringBuilder.toString());
    }

    public static IronSourceError buildNoInternetConnectionInitFailError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Init Fail - No Internet connection");
        return new IronSourceError(520, stringBuilder.toString());
    }

    public static IronSourceError buildNoInternetConnectionLoadFailError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Load Fail - No Internet connection");
        return new IronSourceError(520, stringBuilder.toString());
    }

    public static IronSourceError buildNoInternetConnectionShowFailError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Show Fail - No Internet connection");
        return new IronSourceError(520, stringBuilder.toString());
    }

    public static IronSourceError buildNonExistentInstanceError(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" The requested instance does not exist");
        return new IronSourceError(527, stringBuilder.toString());
    }

    public static IronSourceError buildShowFailedError(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" Show Fail - ");
        stringBuilder.append(string2);
        return new IronSourceError(509, stringBuilder.toString());
    }

    public static IronSourceError buildUsingCachedConfigurationError(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder("Mediation - Unable to retrieve configurations from IronSource server, using cached configurations with appKey:");
        stringBuilder.append(string);
        stringBuilder.append(" and userId:");
        stringBuilder.append(string2);
        return new IronSourceError(502, stringBuilder.toString());
    }

    public static IronSourceError unsupportedBannerSize(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(" unsupported banner size");
        return new IronSourceError(616, stringBuilder.toString());
    }
}

