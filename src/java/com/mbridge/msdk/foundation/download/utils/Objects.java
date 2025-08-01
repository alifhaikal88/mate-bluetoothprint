/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.thrid.okhttp.Response
 *  com.mbridge.msdk.thrid.okhttp.ResponseBody
 *  java.io.File
 *  java.io.FileFilter
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 */
package com.mbridge.msdk.foundation.download.utils;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.resource.stream.DownloadFileOutputStream;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.thrid.okhttp.Response;
import com.mbridge.msdk.thrid.okhttp.ResponseBody;
import java.io.File;
import java.io.FileFilter;
import java.io.InputStream;
import java.util.Arrays;

public class Objects {
    public static void closeInputStream(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
            return;
        }
        catch (Exception exception) {
            aa.a("closeStream", exception.getLocalizedMessage());
            return;
        }
    }

    public static void closeOutputStream(DownloadFileOutputStream downloadFileOutputStream) {
        if (downloadFileOutputStream == null) {
            return;
        }
        try {
            downloadFileOutputStream.close();
            return;
        }
        catch (Exception exception) {
            aa.a("closeStream", exception.getLocalizedMessage());
            return;
        }
    }

    public static void closeResponse(Response response) {
        if (response == null) {
            return;
        }
        try {
            if (response.body() != null) {
                response.body().close();
            }
            response.close();
            return;
        }
        catch (Exception exception) {
            aa.a("closeStream", exception.getLocalizedMessage());
            return;
        }
    }

    public static void closeResponseBody(ResponseBody responseBody) {
        if (responseBody == null) {
            return;
        }
        try {
            responseBody.close();
            return;
        }
        catch (Exception exception) {
            aa.a("closeStream", exception.getLocalizedMessage());
            return;
        }
    }

    private static boolean doubleCheckExists(File file, final String string, final String string2) {
        File[] arrfile;
        File file2 = file.getParentFile();
        FileFilter fileFilter = new FileFilter(){

            public final boolean accept(File file) {
                String string3 = file.getAbsolutePath();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append(string2);
                return TextUtils.equals((CharSequence)string3, (CharSequence)stringBuilder.toString());
            }
        };
        try {
            arrfile = file2.listFiles(fileFilter);
        }
        catch (Exception exception) {
            aa.a("doubleCheckExists", exception.getLocalizedMessage());
            arrfile = null;
        }
        return arrfile != null && file.length() > 0L;
    }

    public static boolean exists(File file, String string, String string2) {
        if (file != null && !TextUtils.isEmpty((CharSequence)string)) {
            boolean bl = file.exists();
            if (!bl) {
                bl = Objects.doubleCheckExists(file, string, string2);
            }
            return bl;
        }
        return false;
    }

    public static /* varargs */ int hash(Object ... arrobject) {
        return Arrays.hashCode((Object[])arrobject);
    }

    public static boolean isNotNull(Object object) {
        return true ^ Objects.isNull(object);
    }

    public static boolean isNull(Object object) {
        return object == null;
    }

}

