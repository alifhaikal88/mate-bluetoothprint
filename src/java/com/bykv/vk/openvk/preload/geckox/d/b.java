/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.b.j
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.d;

import com.bykv.vk.openvk.preload.b.j;
import com.bykv.vk.openvk.preload.geckox.model.UpdatePackage;
import java.util.List;

public class b
extends j<UpdatePackage, UpdatePackage> {
    public final /* synthetic */ String a(Object object) {
        UpdatePackage updatePackage = (UpdatePackage)object;
        UpdatePackage.Package package_ = updatePackage.getPatch();
        if (package_ == null) {
            Object[] arrobject = new Object[]{"start full update, channel:", updatePackage.getChannel()};
            com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
            return "full";
        }
        List<String> list = package_.getUrlList();
        if (list != null && !list.isEmpty()) {
            Object[] arrobject = new Object[]{"start full update, channel:", updatePackage.getChannel()};
            com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
            return "patch";
        }
        Object[] arrobject = new Object[]{"start full update, channel:", updatePackage.getChannel()};
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
        return "full";
    }

    public final /* synthetic */ String a(Object object, Throwable throwable, String string) {
        UpdatePackage updatePackage = (UpdatePackage)object;
        if ("patch".equals((Object)string)) {
            Object[] arrobject = new Object[]{"start full update, channel:", updatePackage.getChannel()};
            com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])arrobject);
            return "full";
        }
        StringBuilder stringBuilder = new StringBuilder("full update failed, caused by:");
        stringBuilder.append(throwable.getMessage());
        throw new RuntimeException(stringBuilder.toString(), throwable);
    }
}

