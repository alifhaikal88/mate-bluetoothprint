/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.b.b
 *  com.bykv.vk.openvk.preload.b.d
 *  com.bykv.vk.openvk.preload.geckox.buffer.a
 *  com.bykv.vk.openvk.preload.geckox.d.a.a.b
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
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.d.a.b;

import android.util.Pair;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.buffer.a.a;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import com.bykv.vk.openvk.preload.geckox.utils.BsPatch;
import com.bykv.vk.openvk.preload.geckox.utils.c;
import java.io.File;
import java.util.List;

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
        Object[] arrobject = new Object[]{"start merge patch single file, channel:", ((UpdatePackage)pair.second).getChannel()};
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
        stringBuilder.append("res");
        File file3 = new File(file2, stringBuilder.toString());
        File[] arrfile = file3.listFiles();
        if (arrfile != null && arrfile.length != 0) {
            File file4 = arrfile[0];
            File file5 = file.getParentFile();
            StringBuilder stringBuilder2 = new StringBuilder("res");
            stringBuilder2.append(File.separator);
            stringBuilder2.append(com.bykv.vk.openvk.preload.geckox.d.a.a.b.a((UpdatePackage)updatePackage, (String)((String)updatePackage.getFullPackage().getUrlList().get(0))));
            File file6 = new File(file5, stringBuilder2.toString());
            c.a((File)file6);
            BsPatch.a((File)file4, (File)file, (File)file6.getParentFile(), (String)file6.getName());
            c.a((File)file);
            com.bykv.vk.openvk.preload.geckox.buffer.a a3 = a.a(file6, file6.length());
            try {
                Object object = b2.a((Object)new Pair((Object)a3, (Object)updatePackage));
                return object;
            }
            finally {
                a3.e();
            }
        }
        StringBuilder stringBuilder3 = new StringBuilder("can not found old full single file,:");
        stringBuilder3.append(file3.getAbsolutePath());
        throw new RuntimeException(stringBuilder3.toString());
        {
            catch (Throwable throwable2222) {
            }
            catch (Exception exception) {}
            {
                StringBuilder stringBuilder4 = new StringBuilder("merge patch single file failed, channel\uff1a");
                stringBuilder4.append(updatePackage.getChannel());
                stringBuilder4.append(", pkg id:");
                stringBuilder4.append(updatePackage.getPatch().getId());
                stringBuilder4.append(", caused by:");
                stringBuilder4.append(exception.getMessage());
                throw new RuntimeException(stringBuilder4.toString(), (Throwable)exception);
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

