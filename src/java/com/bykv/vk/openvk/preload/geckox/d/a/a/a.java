/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.buffer.stream.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.utils.g
 *  java.io.File
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.d.a.a;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.File;
import java.io.InputStream;

public class a
extends d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<File, UpdatePackage>> {
    private static Object a(b<Pair<File, UpdatePackage>> b2, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> pair) throws Throwable {
        Object[] arrobject = new Object[]{"start check full single file channel:", ((UpdatePackage)pair.second).getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        com.bykv.vk.openvk.preload.geckox.buffer.a a2 = (com.bykv.vk.openvk.preload.geckox.buffer.a)pair.first;
        UpdatePackage updatePackage = (UpdatePackage)pair.second;
        a2.b(0L);
        try {
            g.a((InputStream)new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(a2), (String)updatePackage.getFullPackage().getMd5());
            a2.a();
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("check full single file failed, channel:");
            stringBuilder.append(updatePackage.getChannel());
            stringBuilder.append(", pkg id:");
            stringBuilder.append(updatePackage.getFullPackage().getId());
            stringBuilder.append(", caused by:");
            stringBuilder.append(throwable.getMessage());
            throw new com.bykv.vk.openvk.preload.geckox.b.b(stringBuilder.toString(), throwable);
        }
        return b2.a((Pair<File, UpdatePackage>)new Pair((Object)a2.f(), (Object)updatePackage));
    }
}

