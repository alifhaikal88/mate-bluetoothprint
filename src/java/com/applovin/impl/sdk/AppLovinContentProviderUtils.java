/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.database.Cursor
 *  android.database.MatrixCursor
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.net.Uri
 *  android.os.ParcelFileDescriptor
 *  android.webkit.MimeTypeMap
 *  com.applovin.impl.sdk.w
 *  java.io.File
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.impl.sdk;

import android.database.Cursor;
import android.database.MatrixCursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.applovin.impl.sdk.n;
import com.applovin.impl.sdk.w;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class AppLovinContentProviderUtils {
    private static final String[] a = new String[]{"_display_name", "_size"};

    private static Uri a(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n.M().getPackageName());
        stringBuilder.append(".applovincontentprovider/");
        stringBuilder.append(string);
        String string2 = stringBuilder.toString();
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("content://");
        stringBuilder2.append(string2);
        return Uri.parse((String)stringBuilder2.toString());
    }

    private static File a(Uri uri) {
        String string = uri.getLastPathSegment();
        if (string == null) {
            return null;
        }
        return AppLovinContentProviderUtils.b(string);
    }

    /*
     * Exception decompiling
     */
    private static File b(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl34.1 : NEW : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public static Uri cacheJPEGImageWithFileName(Bitmap bitmap, String string) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(AppLovinContentProviderUtils.b(string));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, (OutputStream)fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            Uri uri = AppLovinContentProviderUtils.a(string);
            return uri;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to create jpeg file '");
                stringBuilder.append(string);
                stringBuilder.append("' for content provider with exception: ");
                stringBuilder.append((Object)throwable);
                w.i((String)"AppLovinContentProvider", (String)stringBuilder.toString());
            }
            return null;
        }
    }

    public static Uri cacheTextWithFileName(String string, String string2) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(AppLovinContentProviderUtils.b(string2));
            fileOutputStream.write(string.getBytes());
            fileOutputStream.close();
            Uri uri = AppLovinContentProviderUtils.a(string2);
            return uri;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to create text file '");
                stringBuilder.append(string2);
                stringBuilder.append("' for content provider with exception: ");
                stringBuilder.append((Object)throwable);
                w.i((String)"AppLovinContentProvider", (String)stringBuilder.toString());
            }
            return null;
        }
    }

    public static String getType(Uri uri) {
        block3 : {
            File file = AppLovinContentProviderUtils.a(uri);
            try {
                String string = file.getName().substring(1 + file.getName().indexOf(46));
                if (MimeTypeMap.getSingleton().hasExtension(string)) {
                    String string2 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(string);
                    return string2;
                }
            }
            catch (Throwable throwable) {
                if (!w.a()) break block3;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to get file type for '");
                stringBuilder.append(uri.toString());
                stringBuilder.append("'");
                w.c((String)"AppLovinContentProvider", (String)stringBuilder.toString(), (Throwable)throwable);
            }
        }
        return null;
    }

    public static ParcelFileDescriptor openFile(Uri uri) {
        File file = AppLovinContentProviderUtils.a(uri);
        try {
            ParcelFileDescriptor parcelFileDescriptor = ParcelFileDescriptor.open((File)file, (int)268435456);
            return parcelFileDescriptor;
        }
        catch (FileNotFoundException fileNotFoundException) {
            if (w.a()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to open file '");
                stringBuilder.append(uri.toString());
                stringBuilder.append("'");
                w.c((String)"AppLovinContentProvider", (String)stringBuilder.toString(), (Throwable)fileNotFoundException);
            }
            return null;
        }
    }

    public static Cursor query(Uri uri) {
        File file = AppLovinContentProviderUtils.a(uri);
        try {
            MatrixCursor matrixCursor = new MatrixCursor(a, 1);
            Object[] arrobject = new Object[]{file.getName(), file.length()};
            matrixCursor.addRow(arrobject);
            return matrixCursor;
        }
        catch (Throwable throwable) {
            if (w.a()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to query file '");
                stringBuilder.append(uri.toString());
                stringBuilder.append("'");
                w.c((String)"AppLovinContentProvider", (String)stringBuilder.toString(), (Throwable)throwable);
            }
            return null;
        }
    }
}

