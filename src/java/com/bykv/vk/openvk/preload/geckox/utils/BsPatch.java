/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.FileNotFoundException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 */
package com.bykv.vk.openvk.preload.geckox.utils;

import java.io.File;
import java.io.FileNotFoundException;

public class BsPatch {
    static {
        System.loadLibrary((String)"geckox_bspatch");
    }

    public static void a(File file, File file2, File file3, String string) throws Exception {
        if (file.exists()) {
            if (file2.exists()) {
                file3.mkdirs();
                File file4 = new File(file3, string);
                file4.delete();
                int n2 = BsPatch.patch(file.getAbsolutePath(), file4.getAbsolutePath(), file2.getAbsolutePath());
                if (n2 == 0) {
                    return;
                }
                StringBuilder stringBuilder = new StringBuilder("patch merged failed, code\uff1a");
                stringBuilder.append(n2);
                stringBuilder.append(" full:");
                stringBuilder.append(file.getAbsolutePath());
                stringBuilder.append(" patch:");
                stringBuilder.append(file2.getAbsolutePath());
                stringBuilder.append(" dest:");
                stringBuilder.append(file4.getAbsolutePath());
                throw new RuntimeException(stringBuilder.toString());
            }
            StringBuilder stringBuilder = new StringBuilder("patch package not exist\uff1a");
            stringBuilder.append(file2.getAbsolutePath());
            throw new FileNotFoundException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder("full package not exist\uff1a");
        stringBuilder.append(file.getAbsolutePath());
        throw new FileNotFoundException(stringBuilder.toString());
    }

    private static native int patch(String var0, String var1, String var2) throws Exception;
}

