/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedInputStream
 *  java.io.BufferedOutputStream
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Enumeration
 *  java.util.List
 *  java.util.zip.ZipEntry
 *  java.util.zip.ZipFile
 */
package com.bytedance.sdk.component.utils;

import com.bytedance.sdk.component.utils.l;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class y {
    private static File a(String string) {
        if (y.b(string)) {
            return null;
        }
        return new File(string);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static List<File> a(File file, File file2, String string) throws IOException {
        if (file == null) return null;
        if (file2 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ZipFile zipFile = new ZipFile(file);
        Enumeration enumeration = zipFile.entries();
        try {
            boolean bl = y.b(string);
            if (bl) {
                while (enumeration.hasMoreElements()) {
                    ZipEntry zipEntry = (ZipEntry)enumeration.nextElement();
                    String string2 = zipEntry.getName();
                    if (string2.contains((CharSequence)"../")) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("entryName: ");
                        stringBuilder.append(string2);
                        stringBuilder.append(" is dangerous!");
                        l.d("ZipUtils", stringBuilder.toString());
                        continue;
                    }
                    boolean bl2 = y.a(file2, (List<File>)arrayList, zipFile, zipEntry, string2);
                    if (bl2) continue;
                    return arrayList;
                }
                return arrayList;
            } else {
                while (enumeration.hasMoreElements()) {
                    boolean bl3;
                    ZipEntry zipEntry = (ZipEntry)enumeration.nextElement();
                    String string3 = zipEntry.getName();
                    if (string3.contains((CharSequence)"../")) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("entryName: ");
                        stringBuilder.append(string3);
                        stringBuilder.append(" is dangerous!");
                        l.d("ZipUtils", stringBuilder.toString());
                        continue;
                    }
                    if (!string3.contains((CharSequence)string) || (bl3 = y.a(file2, (List<File>)arrayList, zipFile, zipEntry, string3))) continue;
                    return arrayList;
                }
            }
            return arrayList;
        }
        finally {
            zipFile.close();
        }
    }

    public static List<File> a(String string, String string2) throws IOException {
        return y.a(string, string2, null);
    }

    public static List<File> a(String string, String string2, String string3) throws IOException {
        return y.a(y.a(string), y.a(string2), string3);
    }

    private static boolean a(File file) {
        return file != null && (file.exists() ? file.isDirectory() : file.mkdirs());
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static boolean a(File file, List<File> list, ZipFile zipFile, ZipEntry zipEntry, String string) throws IOException {
        BufferedInputStream bufferedInputStream;
        void var10_12;
        BufferedOutputStream bufferedOutputStream;
        FileOutputStream fileOutputStream;
        block13 : {
            void var13_16;
            block14 : {
                File file2 = new File(file, string);
                list.add((Object)file2);
                if (zipEntry.isDirectory()) {
                    return y.a(file2);
                }
                if (!y.b(file2)) {
                    return false;
                }
                fileOutputStream = new FileOutputStream(file2);
                bufferedInputStream = new BufferedInputStream(zipFile.getInputStream(zipEntry));
                bufferedOutputStream = new BufferedOutputStream((OutputStream)fileOutputStream);
                try {
                    int n2;
                    byte[] arrby = new byte[8192];
                    while ((n2 = bufferedInputStream.read(arrby)) != -1) {
                        bufferedOutputStream.write(arrby, 0, n2);
                    }
                }
                catch (Throwable throwable) {
                    break block13;
                }
                bufferedInputStream.close();
                bufferedOutputStream.close();
                fileOutputStream.close();
                return true;
                catch (Throwable throwable) {
                    bufferedOutputStream = null;
                    break block14;
                }
                catch (Throwable throwable) {
                    bufferedOutputStream = null;
                    bufferedInputStream = null;
                    break block14;
                }
                catch (Throwable throwable) {
                    bufferedOutputStream = null;
                    fileOutputStream = null;
                    bufferedInputStream = null;
                }
            }
            var10_12 = var13_16;
        }
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        if (bufferedOutputStream != null) {
            bufferedOutputStream.close();
        }
        if (fileOutputStream == null) throw var10_12;
        fileOutputStream.close();
        throw var10_12;
    }

    private static boolean b(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return file.isFile();
        }
        if (!y.a(file.getParentFile())) {
            return false;
        }
        try {
            boolean bl = file.createNewFile();
            return bl;
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    private static boolean b(String string) {
        if (string == null) {
            return true;
        }
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (Character.isWhitespace((char)string.charAt(i2))) continue;
            return false;
        }
        return true;
    }
}

