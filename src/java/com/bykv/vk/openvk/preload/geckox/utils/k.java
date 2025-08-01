/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.zip.ZipEntry
 *  java.util.zip.ZipInputStream
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import com.bykv.vk.openvk.preload.geckox.utils.CloseableUtils;
import com.bykv.vk.openvk.preload.geckox.utils.c;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public final class k {
    private static byte[] a = new byte[]{80, 75, 3, 4};
    private static byte[] b = new byte[]{80, 75, 5, 6};

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static void a(InputStream inputStream, String string, String string2) throws Exception {
        zipInputStream = null;
        try {
            string3 = new File(string).getCanonicalPath();
            zipInputStream2 = new ZipInputStream(inputStream);
            bl = false;
        }
        catch (Throwable throwable) {
            // empty catch block
            ** GOTO lbl57
        }
        do {
            block15 : {
                block16 : {
                    try {
                        block20 : {
                            block19 : {
                                block18 : {
                                    block17 : {
                                        zipEntry = zipInputStream2.getNextEntry();
                                        if (zipEntry == null) break block17;
                                        string4 = zipEntry.getName();
                                        if (!string4.startsWith("__MACOSX/") && !string4.equals((Object)".DS_Store") && !string4.contains((CharSequence)"../")) break block18;
                                        break block19;
                                    }
                                    if (!bl) {
                                        inputStream.reset();
                                        if (k.a(inputStream) != false) throw new RuntimeException("unzip file: channel:".concat(String.valueOf((Object)string2)));
                                        throw new RuntimeException("not zip file  channel:".concat(String.valueOf((Object)string2)));
                                    }
                                    CloseableUtils.close((Closeable)zipInputStream2);
                                    return;
                                }
                                bl2 = false;
                                break block20;
                            }
                            bl2 = true;
                        }
                        if (!bl2) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(string2);
                            stringBuilder.append(File.separator);
                            if (string4.startsWith(stringBuilder.toString()) == false) throw new RuntimeException("the zip package outermost folder is not named by channel channel:".concat(String.valueOf((Object)string2)));
                            if (zipEntry.isDirectory()) {
                                file = new File(string3, string4);
                                if (!file.getCanonicalPath().startsWith(string3)) {
                                    stringBuilder2 = new StringBuilder("directory traversal, dir:");
                                    stringBuilder2.append(string4);
                                    stringBuilder2.append(", channel:");
                                    stringBuilder2.append(string2);
                                    throw new RuntimeException(stringBuilder2.toString());
                                }
                                file.mkdirs();
                            } else {
                                string5 = new File(string3, string4).getCanonicalPath();
                                if (string5.startsWith(string3) == false) throw new RuntimeException("directory traversal, file name:".concat(String.valueOf((Object)string4)));
                                file = new File(string5);
                                file.getParentFile().mkdirs();
                                fileOutputStream2 = new FileOutputStream(file);
                                c.a((InputStream)zipInputStream2, (OutputStream)fileOutputStream2);
                                CloseableUtils.close((Closeable)fileOutputStream2);
                            }
                        }
                        break block15;
                    }
                    catch (Throwable throwable) {
                        zipInputStream = zipInputStream2;
                    }
lbl57: // 2 sources:
                    CloseableUtils.close(zipInputStream);
                    throw var4_22;
                    catch (Throwable throwable) {
                        fileOutputStream = fileOutputStream2;
                        break block16;
                    }
                    catch (Throwable throwable) {
                        fileOutputStream = null;
                    }
                }
                CloseableUtils.close(fileOutputStream);
                throw var25_16;
            }
            bl = true;
        } while (true);
    }

    private static boolean a(InputStream inputStream) throws Exception {
        block3 : {
            boolean bl;
            block4 : {
                try {
                    byte[] arrby = new byte[4];
                    if (inputStream.read(arrby, 0, 4) != 4) break block3;
                    if (!Arrays.equals((byte[])a, (byte[])arrby)) {
                        boolean bl2 = Arrays.equals((byte[])b, (byte[])arrby);
                        bl = false;
                        if (!bl2) break block4;
                    }
                    bl = true;
                }
                catch (Throwable throwable) {
                    CloseableUtils.close((Closeable)inputStream);
                    throw throwable;
                }
            }
            CloseableUtils.close((Closeable)inputStream);
            return bl;
        }
        CloseableUtils.close((Closeable)inputStream);
        return false;
    }
}

