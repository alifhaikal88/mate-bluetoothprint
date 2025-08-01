/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Pair
 *  com.bykv.vk.openvk.preload.geckox.h.b
 *  com.bykv.vk.openvk.preload.geckox.utils.j
 *  java.io.File
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class d
extends com.bykv.vk.openvk.preload.b.d<List<String>, List<Pair<String, Long>>> {
    private File g;
    private String h;

    @Override
    public final /* synthetic */ Object a(b b2, Object object) throws Throwable {
        List list = (List)object;
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])new Object[]{"get local channel version:", list});
        File file = new File(this.g, this.h);
        ArrayList arrayList = new ArrayList();
        for (String string2 : list) {
            Long l2 = j.a((File)new File(file, string2));
            long l3 = l2 == null ? 0L : l2;
            arrayList.add((Object)new Pair((Object)string2, (Object)l3));
        }
        return b2.a(arrayList);
    }

    @Override
    public final /* varargs */ void a(Object ... arrobject) {
        super.a(arrobject);
        this.g = (File)arrobject[0];
        this.h = (String)arrobject[1];
    }
}

