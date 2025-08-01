/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.geckox.utils.c
 *  com.bykv.vk.openvk.preload.geckox.utils.c$1
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.a.a;

import com.bykv.vk.openvk.preload.geckox.a.a.a;
import com.bykv.vk.openvk.preload.geckox.a.a.b;
import com.bykv.vk.openvk.preload.geckox.a.c;
import com.bykv.vk.openvk.preload.geckox.utils.c;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

final class e
extends b {
    e() {
    }

    @Override
    public final void a() {
        for (String string : this.f) {
            Object object;
            File file = new File(this.e, string);
            if (file.exists() && file.isDirectory()) {
                Object[] arrobject = file.listFiles();
                object = arrobject != null && arrobject.length > 0 ? Arrays.asList((Object[])arrobject) : new ArrayList();
                if (object != null && object.size() > 0) {
                    Collections.sort((List)object, (Comparator)new c.1());
                }
            } else {
                object = null;
            }
            if (object == null || object.size() <= this.d.a) continue;
            for (File file2 : object.subList(0, object.size() - this.d.a)) {
                c.b(file2.getAbsolutePath());
                if (this.d.c == null) continue;
                file2.getName();
            }
        }
    }

    @Override
    public final void a(a a2, File file, List<String> list) {
        super.a(a2, file, list);
    }
}

