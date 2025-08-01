/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  java.io.File
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.d.a.a;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.io.File;

public class c
extends d<Pair<File, UpdatePackage>, Pair<String, Long>> {
    @Override
    public final /* synthetic */ Object a(b b2, Object object) throws Throwable {
        Pair pair = (Pair)object;
        Object[] arrobject = new Object[]{"start active full single file, channel:", ((UpdatePackage)pair.second).getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        File file = ((File)pair.first).getParentFile().getParentFile();
        long l2 = ((UpdatePackage)pair.second).getVersion();
        File file2 = new File(file.getParentFile(), String.valueOf((long)l2));
        com.bykv.vk.openvk.preload.geckox.utils.c.a((File)file2);
        if (file.renameTo(file2)) {
            return b2.a(new Pair((Object)((UpdatePackage)pair.second).getChannel(), (Object)l2));
        }
        StringBuilder stringBuilder = new StringBuilder("active full single file failed: ");
        stringBuilder.append(file.getAbsolutePath());
        throw new RuntimeException(stringBuilder.toString());
    }
}

