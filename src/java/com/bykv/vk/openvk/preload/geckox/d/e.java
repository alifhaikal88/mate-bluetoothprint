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
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.geckox.d;

import android.util.Pair;
import com.bykv.vk.openvk.preload.b.b;
import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.geckox.utils.j;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class e
extends d<String, Map<String, List<Pair<String, Long>>>> {
    private File g;
    private List<String> h;

    @Override
    public final /* synthetic */ Object a(b b2, Object object) throws Throwable {
        com.bykv.vk.openvk.preload.geckox.h.b.a((String)"gecko-debug-tag", (Object[])new Object[]{"get local channel version:", (String)object});
        HashMap hashMap = new HashMap();
        for (String string2 : this.h) {
            File file = new File(this.g, string2);
            String[] arrstring = file.list();
            ArrayList arrayList = new ArrayList();
            if (arrstring != null && arrstring.length > 0) {
                for (String string3 : arrstring) {
                    Long l2;
                    File file2 = new File(file, string3);
                    if (!file2.isDirectory() || (l2 = j.a((File)file2)) == null) continue;
                    arrayList.add((Object)new Pair((Object)string3, (Object)l2));
                }
            }
            hashMap.put((Object)string2, (Object)arrayList);
        }
        return b2.a(hashMap);
    }

    @Override
    public final /* varargs */ void a(Object ... arrobject) {
        super.a(arrobject);
        this.g = (File)arrobject[0];
        this.h = (List)arrobject[1];
    }
}

