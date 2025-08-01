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
 *  com.bykv.vk.openvk.preload.geckox.utils.g
 *  java.io.InputStream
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
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.InputStream;

public class a
extends d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    private static Object a(b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> b2, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> pair) throws Throwable {
        Object[] arrobject = new Object[]{"start check merged zip file, channel:", ((UpdatePackage)pair.second).getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        com.bykv.vk.openvk.preload.geckox.buffer.a a2 = (com.bykv.vk.openvk.preload.geckox.buffer.a)pair.first;
        a2.b(0L);
        UpdatePackage updatePackage = (UpdatePackage)pair.second;
        try {
            g.a((InputStream)new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(a2), (String)updatePackage.getFullPackage().getMd5());
        }
        catch (Throwable throwable) {
            a2.e();
            StringBuilder stringBuilder = new StringBuilder("check merged zip file failed, channel:");
            stringBuilder.append(updatePackage.getChannel());
            stringBuilder.append(", pkg id\uff1a");
            stringBuilder.append(updatePackage.getPatch().getId());
            stringBuilder.append(", caused by:");
            stringBuilder.append(throwable.getMessage());
            throw new RuntimeException(stringBuilder.toString(), throwable);
        }
        return b2.a(pair);
    }
}

