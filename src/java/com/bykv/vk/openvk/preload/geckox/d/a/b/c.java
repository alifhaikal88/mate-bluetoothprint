/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  com.bykv.vk.openvk.preload.geckox.b.a
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.net.INetWork
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.d.a.b;

import android.net.Uri;
import android.util.Pair;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.buffer.a.a;
import com.bykv.vk.openvk.preload.geckox.buffer.stream.BufferOutputStream;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import java.io.File;

public class c
extends d<Pair<Uri, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    private b g;
    private File h;

    private Object a(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> b2, Pair<Uri, UpdatePackage> pair) throws Throwable {
        Object[] arrobject = new Object[]{"start download patch single file, channel:", ((UpdatePackage)pair.second).getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        UpdatePackage updatePackage = (UpdatePackage)pair.second;
        String string2 = ((Uri)pair.first).toString();
        long l2 = updatePackage.getPatch().getLength();
        File file = this.h;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(updatePackage.getAccessKey());
        stringBuilder.append(File.separator);
        stringBuilder.append(updatePackage.getChannel());
        stringBuilder.append(File.separator);
        stringBuilder.append(updatePackage.getVersion());
        stringBuilder.append("--updating");
        File file2 = new File(file, stringBuilder.toString());
        file2.mkdirs();
        com.bykv.vk.openvk.preload.geckox.buffer.a a2 = a.a(new File(file2, "patch.tmp"), l2);
        try {
            this.g.f.downloadFile(string2, l2, new BufferOutputStream(a2));
        }
        catch (Throwable throwable) {
            a2.e();
            StringBuilder stringBuilder2 = new StringBuilder("download patch single file failed, url:");
            stringBuilder2.append(string2);
            stringBuilder2.append(", channel:");
            stringBuilder2.append(updatePackage.getChannel());
            stringBuilder2.append(", pkg id:");
            stringBuilder2.append(updatePackage.getPatch().getId());
            stringBuilder2.append(", caused by:");
            stringBuilder2.append(throwable.getMessage());
            throw new com.bykv.vk.openvk.preload.geckox.b.a(stringBuilder2.toString(), throwable);
        }
        try {
            Object object = b2.a((Object)new Pair((Object)a2, (Object)updatePackage));
            return object;
        }
        finally {
            a2.e();
        }
    }

    public final /* varargs */ void a(Object ... arrobject) {
        super.a(arrobject);
        this.g = (b)arrobject[0];
        this.h = (File)arrobject[1];
    }
}

