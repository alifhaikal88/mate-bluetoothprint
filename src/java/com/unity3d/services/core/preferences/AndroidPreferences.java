/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.SharedPreferences
 *  android.content.SharedPreferences$Editor
 *  java.lang.Boolean
 *  java.lang.ClassCastException
 *  java.lang.Double
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.unity3d.services.core.preferences;

import android.content.SharedPreferences;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.properties.ClientProperties;

public class AndroidPreferences {
    public static Boolean getBoolean(String string, String string2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null && sharedPreferences.contains(string2)) {
            try {
                Boolean bl = sharedPreferences.getBoolean(string2, false);
                return bl;
            }
            catch (ClassCastException classCastException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unity Ads failed to cast ");
                stringBuilder.append(string2);
                stringBuilder.append(": ");
                stringBuilder.append(classCastException.getMessage());
                DeviceLog.error(stringBuilder.toString());
            }
        }
        return null;
    }

    public static Float getFloat(String string, String string2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null && sharedPreferences.contains(string2)) {
            try {
                Float f2 = Float.valueOf((float)sharedPreferences.getFloat(string2, Float.NaN));
                return f2;
            }
            catch (ClassCastException classCastException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unity Ads failed to cast ");
                stringBuilder.append(string2);
                stringBuilder.append(": ");
                stringBuilder.append(classCastException.getMessage());
                DeviceLog.error(stringBuilder.toString());
            }
        }
        return null;
    }

    public static Integer getInteger(String string, String string2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null && sharedPreferences.contains(string2)) {
            try {
                Integer n2 = sharedPreferences.getInt(string2, -1);
                return n2;
            }
            catch (ClassCastException classCastException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unity Ads failed to cast ");
                stringBuilder.append(string2);
                stringBuilder.append(": ");
                stringBuilder.append(classCastException.getMessage());
                DeviceLog.error(stringBuilder.toString());
            }
        }
        return null;
    }

    public static Long getLong(String string, String string2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null && sharedPreferences.contains(string2)) {
            try {
                Long l2 = sharedPreferences.getLong(string2, -1L);
                return l2;
            }
            catch (ClassCastException classCastException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unity Ads failed to cast ");
                stringBuilder.append(string2);
                stringBuilder.append(": ");
                stringBuilder.append(classCastException.getMessage());
                DeviceLog.error(stringBuilder.toString());
            }
        }
        return null;
    }

    public static String getString(String string, String string2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null && sharedPreferences.contains(string2)) {
            try {
                String string3 = sharedPreferences.getString(string2, "");
                return string3;
            }
            catch (ClassCastException classCastException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unity Ads failed to cast ");
                stringBuilder.append(string2);
                stringBuilder.append(": ");
                stringBuilder.append(classCastException.getMessage());
                DeviceLog.error(stringBuilder.toString());
            }
        }
        return null;
    }

    public static boolean hasKey(String string, String string2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        return sharedPreferences != null && sharedPreferences.contains(string2);
    }

    public static void removeKey(String string, String string2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.remove(string2);
            editor.commit();
        }
    }

    public static void setBoolean(String string, String string2, Boolean bl) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putBoolean(string2, bl.booleanValue());
            editor.commit();
        }
    }

    public static void setFloat(String string, String string2, Double d2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putFloat(string2, d2.floatValue());
            editor.commit();
        }
    }

    public static void setInteger(String string, String string2, Integer n2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putInt(string2, n2.intValue());
            editor.commit();
        }
    }

    public static void setLong(String string, String string2, Long l2) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putLong(string2, l2.longValue());
            editor.commit();
        }
    }

    public static void setString(String string, String string2, String string3) {
        SharedPreferences sharedPreferences = ClientProperties.getApplicationContext().getSharedPreferences(string, 0);
        if (sharedPreferences != null) {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putString(string2, string3);
            editor.commit();
        }
    }
}

