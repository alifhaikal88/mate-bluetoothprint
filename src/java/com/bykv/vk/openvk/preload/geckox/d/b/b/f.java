/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.buffer.stream.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  com.bykv.vk.openvk.preload.geckox.utils.k
 *  java.io.File
 *  java.io.InputStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.d.b.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.buffer.a;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.c;
import com.bykv.vk.openvk.preload.geckox.utils.k;
import java.io.File;
import java.io.InputStream;

public class f
extends d<Pair<a, UpdatePackage>, Pair<File, UpdatePackage>> {
    private static Object a(b<Pair<File, UpdatePackage>> b2, Pair<a, UpdatePackage> pair) throws Throwable {
        Object[] arrobject = new Object[]{"start unzip merged zip file, channel:", ((UpdatePackage)pair.second).getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        a a2 = (a)pair.first;
        UpdatePackage updatePackage = (UpdatePackage)pair.second;
        a2.b(0L);
        File file = a2.f().getParentFile();
        try {
            k.a((InputStream)new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(a2), (String)file.getAbsolutePath(), (String)updatePackage.getChannel());
            a2.a();
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder("unzip merged zip file failed, channel:");
            stringBuilder.append(updatePackage.getChannel());
            stringBuilder.append(", pkg id:");
            stringBuilder.append(updatePackage.getPatch().getId());
            stringBuilder.append(exception.getMessage());
            throw new RuntimeException(stringBuilder.toString(), (Throwable)exception);
        }
        File file2 = new File(file, "res");
        c.a((File)file2);
        if (new File(file, updatePackage.getChannel()).renameTo(file2)) {
            return b2.a((Object)new Pair((Object)a2.f(), (Object)updatePackage));
        }
        StringBuilder stringBuilder = new StringBuilder("rename unzip merged zip file failed:");
        stringBuilder.append(file.getAbsolutePath());
        throw new RuntimeException(stringBuilder.toString());
    }
}

