/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  com.bykv.vk.openvk.preload.geckox.b.b
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.buffer.stream.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.utils.g
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.d.a.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.buffer.a;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.g;
import java.io.InputStream;

public class b
extends d<Pair<a, UpdatePackage>, Pair<a, UpdatePackage>> {
    private static Object a(com.bykv.vk.openvk.preload.b.b<Pair<a, UpdatePackage>> b2, Pair<a, UpdatePackage> pair) throws Throwable {
        Object[] arrobject = new Object[]{"start check patch single file, channel:", ((UpdatePackage)pair.second).getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        a a2 = (a)pair.first;
        a2.b(0L);
        UpdatePackage updatePackage = (UpdatePackage)pair.second;
        try {
            g.a((InputStream)new com.bykv.vk.openvk.preload.geckox.buffer.stream.a(a2), (String)updatePackage.getPatch().getMd5());
        }
        catch (Throwable throwable) {
            StringBuilder stringBuilder = new StringBuilder("check patch single file failed, channel:");
            stringBuilder.append(updatePackage.getChannel());
            stringBuilder.append(", pkg id:");
            stringBuilder.append(updatePackage.getPatch().getId());
            stringBuilder.append(", caused by:");
            stringBuilder.append(throwable.getMessage());
            throw new com.bykv.vk.openvk.preload.geckox.b.b(stringBuilder.toString(), throwable);
        }
        return b2.a(pair);
    }
}

