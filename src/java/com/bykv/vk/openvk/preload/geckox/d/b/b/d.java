/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.utils.BsPatch
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  java.io.File
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.geckox.d.b.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.buffer.a.a;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.BsPatch;
import com.bykv.vk.openvk.preload.geckox.utils.c;
import java.io.File;

public class d
extends com.bykv.vk.openvk.preload.b.d<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> {
    private b g;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private static Object a(com.bykv.vk.openvk.preload.b.b<Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage>> b2, Pair<com.bykv.vk.openvk.preload.geckox.buffer.a, UpdatePackage> pair) throws Throwable {
        Throwable throwable2222;
        Object[] arrobject = new Object[]{"start merge patch zip file, channel:", ((UpdatePackage)pair.second).getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        com.bykv.vk.openvk.preload.geckox.buffer.a a2 = (com.bykv.vk.openvk.preload.geckox.buffer.a)pair.first;
        File file = a2.f();
        a2.a();
        a2.e();
        File file2 = file.getParentFile().getParentFile();
        UpdatePackage updatePackage = (UpdatePackage)pair.second;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(updatePackage.getLocalVersion());
        stringBuilder.append(File.separator);
        stringBuilder.append("res.zip");
        File file3 = new File(file2, stringBuilder.toString());
        File file4 = new File(file.getParentFile(), "res.zip");
        c.a((File)file4);
        BsPatch.a((File)file3, (File)file, (File)file4.getParentFile(), (String)file4.getName());
        c.a((File)file);
        com.bykv.vk.openvk.preload.geckox.buffer.a a3 = a.a(file4, file4.length());
        try {
            Object object = b2.a((Object)new Pair((Object)a3, (Object)updatePackage));
            return object;
        }
        finally {
            a3.e();
        }
        {
            catch (Throwable throwable2222) {
            }
            catch (Exception exception) {}
            {
                StringBuilder stringBuilder2 = new StringBuilder("merged patch zip file failed, channel\uff1a");
                stringBuilder2.append(updatePackage.getChannel());
                stringBuilder2.append(", pkg id:");
                stringBuilder2.append(updatePackage.getPatch().getId());
                stringBuilder2.append(", caused by:");
                stringBuilder2.append(exception.getMessage());
                throw new RuntimeException(stringBuilder2.toString(), (Throwable)exception);
            }
        }
        c.a((File)file);
        throw throwable2222;
    }

    public final /* varargs */ void a(Object ... arrobject) {
        super.a(arrobject);
        this.g = (b)arrobject[0];
    }
}

