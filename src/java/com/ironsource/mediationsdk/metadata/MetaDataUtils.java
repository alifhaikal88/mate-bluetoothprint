/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.ironsource.environment.StringUtils
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package com.ironsource.mediationsdk.metadata;

import android.text.TextUtils;
import com.ironsource.environment.StringUtils;
import com.ironsource.mediationsdk.metadata.MetaData;
import java.util.ArrayList;
import java.util.List;

public class MetaDataUtils {
    public static String checkMetaDataKeyValidity(String string) {
        if (string != null && string.length() <= 64 && string.matches("[A-Za-z0-9_\\-.]+")) {
            return "";
        }
        return "The MetaData key you entered is invalid. Please enter a key of maximum 64 characters that consists of only letters, digits and the following characters: . - _";
    }

    public static String checkMetaDataValueValidity(List<String> list) {
        if (list.size() == 0) {
            return "The MetaData list should include at least one element.";
        }
        for (String string : list) {
            if (string != null && string.length() <= 64 && string.matches("[A-Za-z0-9_\\-.]+")) continue;
            return "The MetaData value(s) you entered is invalid. Please enter a value of maximum 64 characters that consists of only letters, digits and the following characters: . - _";
        }
        return "";
    }

    public static MetaData formatMetaData(String string, List<String> list) {
        if (!MetaDataUtils.isKnownKey(string)) {
            return new MetaData(string, list);
        }
        String string2 = StringUtils.toLowerCase((String)string);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String string3 : list) {
            MetaData.MetaDataValueTypes metaDataValueTypes = MetaDataUtils.getValueTypeForKey(string2);
            String string4 = MetaDataUtils.formatValueForType(string3, metaDataValueTypes);
            arrayList.add((Object)metaDataValueTypes);
            arrayList2.add((Object)string4);
        }
        return new MetaData(string2, (List<String>)arrayList2, (List<MetaData.MetaDataValueTypes>)arrayList);
    }

    public static String formatValueForType(String string, MetaData.MetaDataValueTypes metaDataValueTypes) {
        if (metaDataValueTypes == MetaData.MetaDataValueTypes.META_DATA_VALUE_BOOLEAN) {
            if (!string.equalsIgnoreCase("true") && !string.equalsIgnoreCase("yes")) {
                if (!string.equalsIgnoreCase("false") && !string.equalsIgnoreCase("no")) {
                    return "";
                }
                return "false";
            }
            string = "true";
        }
        return string;
    }

    public static boolean getMetaDataBooleanValue(String string) {
        return !string.equals((Object)"false");
    }

    public static MetaData.MetaDataValueTypes getValueTypeForKey(String string) {
        if (!(string.equalsIgnoreCase("do_not_sell") || string.equalsIgnoreCase("is_child_directed") || string.equalsIgnoreCase("is_deviceid_optout") || string.equalsIgnoreCase("google_family_self_certified_sdks"))) {
            return MetaData.MetaDataValueTypes.META_DATA_VALUE_STRING;
        }
        return MetaData.MetaDataValueTypes.META_DATA_VALUE_BOOLEAN;
    }

    public static boolean isKnownKey(String string) {
        return string.equalsIgnoreCase("do_not_sell") || string.equalsIgnoreCase("is_child_directed") || string.equalsIgnoreCase("is_deviceid_optout") || string.equalsIgnoreCase("is_test_suite") || string.equalsIgnoreCase("google_family_self_certified_sdks");
        {
        }
    }

    public static boolean isMediationKeysBeforeInit(String string) {
        return string.equalsIgnoreCase("is_deviceid_optout") || string.equalsIgnoreCase("google_family_self_certified_sdks");
        {
        }
    }

    public static boolean isMediationOnlyKey(String string) {
        return string.equalsIgnoreCase("is_child_directed") || string.equalsIgnoreCase("is_deviceid_optout") || string.equalsIgnoreCase("is_test_suite") || string.equalsIgnoreCase("google_family_self_certified_sdks");
        {
        }
    }

    public static boolean isValidCCPAMetaData(String string, String string2) {
        return MetaDataUtils.isValidMetaData(string, "do_not_sell", string2);
    }

    public static boolean isValidMetaData(String string, String string2, String string3) {
        return string.equalsIgnoreCase(string2) && !TextUtils.isEmpty((CharSequence)string3);
    }
}

