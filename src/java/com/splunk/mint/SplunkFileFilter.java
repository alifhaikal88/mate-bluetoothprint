/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.FileFilter
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 */
package com.splunk.mint;

import com.splunk.mint.Properties;
import java.io.File;
import java.io.FileFilter;

class SplunkFileFilter
implements FileFilter {
    private static final String POSTFIX = ".json";
    private static final String PREFIX = "MintSavedData-1-";
    private static final String VERSION = "1";
    private static SplunkFileFilter fileFilterSingleton;

    SplunkFileFilter() {
    }

    public static String createNewFile() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Properties.FILES_PATH);
        stringBuilder.append("/");
        stringBuilder.append(PREFIX);
        stringBuilder.append(String.valueOf((long)System.currentTimeMillis()));
        stringBuilder.append(POSTFIX);
        return stringBuilder.toString();
    }

    public static SplunkFileFilter getInstance() {
        if (fileFilterSingleton == null) {
            fileFilterSingleton = new SplunkFileFilter();
        }
        return fileFilterSingleton;
    }

    public boolean accept(File file) {
        return file.getName().startsWith(PREFIX) && file.getName().endsWith(POSTFIX);
    }
}

