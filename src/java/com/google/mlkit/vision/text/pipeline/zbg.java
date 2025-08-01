/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabn
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 */
package com.google.mlkit.vision.text.pipeline;

import com.google.android.gms.internal.mlkit_vision_text_bundled_common.zbabn;
import java.util.Iterator;
import java.util.List;

final class zbg {
    static String zba(List list) {
        Iterator iterator = list.iterator();
        float f2 = 0.0f;
        String string = "und";
        while (iterator.hasNext()) {
            zbabn zbabn2 = (zbabn)iterator.next();
            if (f2 >= zbabn2.zbc()) continue;
            f2 = zbabn2.zbc();
            string = zbabn2.zbf();
        }
        return string;
    }
}

