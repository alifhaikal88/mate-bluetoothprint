/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bytedance.sdk.component.g.h
 *  com.bytedance.sdk.openadsdk.core.o
 *  com.bytedance.sdk.openadsdk.utils.aa
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 */
package com.bytedance.sdk.openadsdk.component.reward;

import com.bytedance.sdk.component.utils.h;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.util.Iterator;
import java.util.List;

public class b
extends com.bytedance.sdk.component.g.h {
    private final List<? extends com.bytedance.sdk.component.g.h> a;

    public b(String string, List<? extends com.bytedance.sdk.component.g.h> list) {
        super(string);
        this.a = list;
    }

    public void run() {
        List<? extends com.bytedance.sdk.component.g.h> list;
        if (com.bytedance.sdk.component.utils.o.c(o.a()) != 0 && (list = this.a) != null) {
            Iterator iterator = list.iterator();
            while (iterator.hasNext()) {
                aa.a((com.bytedance.sdk.component.g.h)((com.bytedance.sdk.component.g.h)iterator.next()), (int)1);
                iterator.remove();
            }
        }
        try {
            h.a().removeCallbacks((Runnable)this);
        }
        catch (Exception exception) {}
    }
}

