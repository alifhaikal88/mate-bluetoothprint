/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.apm.insight.l.i
 *  com.apm.insight.l.k
 *  dalvik.system.BaseDexClassLoader
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.zip.ZipEntry
 *  java.util.zip.ZipFile
 */
package com.apm.insight.h;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.apm.insight.l.i;
import com.apm.insight.l.k;
import dalvik.system.BaseDexClassLoader;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class c {
    private static List<String> a = new ArrayList();

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(Context context, String string2, File file) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String string3 = c.a(applicationInfo.sourceDir, string2, file);
        if (string3 == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT < 21) {
            return "low";
        }
        String[] arrstring = applicationInfo.splitSourceDirs;
        int n2 = arrstring.length;
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            string3 = c.a(arrstring[i2], string2, file);
            if (string3 != null) continue;
            return null;
        }
        ClassLoader classLoader = c.class.getClassLoader();
        while (!(classLoader instanceof BaseDexClassLoader) && classLoader.getParent() != null) {
            classLoader = classLoader.getParent();
        }
        if (!(classLoader instanceof BaseDexClassLoader)) return string3;
        Field field = BaseDexClassLoader.class.getDeclaredField("pathList");
        field.setAccessible(true);
        Object object = field.get((Object)classLoader);
        Field field2 = object.getClass().getDeclaredField("nativeLibraryDirectories");
        field2.setAccessible(true);
        String[] arrstring2 = (String[])field2.get(object);
        int n4 = arrstring2.length;
        while (n3 < n4) {
            try {
                File file2 = new File(arrstring2[n3], System.mapLibraryName((String)string2));
                if (file2.exists()) {
                    i.a((File)file2, (File)file);
                    k.a((String)file.getAbsolutePath(), (int)493);
                    return null;
                }
            }
            catch (Throwable throwable) {
                return throwable.getMessage();
            }
            ++n3;
        }
        return "not_found";
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    public static String a(String var0, String var1_1, File var2_2) {
        block16 : {
            block14 : {
                block15 : {
                    var3_3 = null;
                    var4_4 = new ZipFile(new File(var0), 1);
                    var5_5 = new StringBuilder();
                    var5_5.append("lib/");
                    var5_5.append(Build.CPU_ABI);
                    var5_5.append("/");
                    var5_5.append(System.mapLibraryName((String)var1_1));
                    var14_6 = var4_4.getEntry(var5_5.toString());
                    if (var14_6 != null) break block14;
                    var15_7 = Build.CPU_ABI.indexOf(45);
                    var16_8 = new StringBuilder();
                    var16_8.append("lib/");
                    var18_9 = Build.CPU_ABI;
                    if (var15_7 <= 0) {
                        var15_7 = Build.CPU_ABI.length();
                    }
                    var16_8.append(var18_9.substring(0, var15_7));
                    var16_8.append("/");
                    var16_8.append(System.mapLibraryName((String)var1_1));
                    var22_10 = var16_8.toString();
                    var23_11 = var4_4.getEntry(var22_10);
                    if (var23_11 != null) break block15;
                    var24_12 = new StringBuilder();
                    var24_12.append("Library entry not found:");
                    var24_12.append(var22_10);
                    var9_13 = var24_12.toString();
                    k.a(null);
                    k.a(null);
lbl30: // 2 sources:
                    do {
                        k.a((ZipFile)var4_4);
                        return var9_13;
                        break;
                    } while (true);
                }
                var14_6 = var23_11;
            }
            var2_2.createNewFile();
            var28_14 = var4_4.getInputStream(var14_6);
            var29_15 = new FileOutputStream(var2_2);
            try {
                var31_16 = new byte[4096];
                while ((var32_17 = var28_14.read(var31_16)) > 0) {
                    var29_15.write(var31_16, 0, var32_17);
                }
                k.a((String)var2_2.getAbsolutePath(), (int)493);
            }
            catch (Throwable var30_18) {
                var3_3 = var29_15;
                var7_19 = var28_14;
                var6_20 = var30_18;
            }
            k.a((Closeable)var29_15);
            k.a((Closeable)var28_14);
            k.a((ZipFile)var4_4);
            return null;
            break block16;
            catch (Throwable var33_23) {
                var7_19 = var28_14;
                var6_20 = var33_23;
                var3_3 = null;
                break block16;
            }
            catch (Throwable var6_21) {
                var3_3 = null;
                var7_19 = null;
            }
            break block16;
            catch (Throwable var6_22) {
                var7_19 = null;
                var4_4 = null;
            }
        }
        try {
            var9_13 = var6_20.getMessage();
        }
        catch (Throwable var8_24) {
            k.a(var3_3);
            k.a(var7_19);
            k.a((ZipFile)var4_4);
            throw var8_24;
        }
        k.a(var3_3);
        k.a(var7_19);
        ** while (true)
    }
}

