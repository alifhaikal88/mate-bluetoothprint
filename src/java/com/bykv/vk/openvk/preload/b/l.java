/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.b.d
 *  com.bykv.vk.openvk.preload.b.f
 *  java.lang.Class
 *  java.lang.ClassCastException
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.b;

import com.bykv.vk.openvk.preload.b.d;
import com.bykv.vk.openvk.preload.b.f;
import com.bykv.vk.openvk.preload.b.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class l<IN, OUT>
extends d<IN, OUT> {
    Map<String, a> g;

    l() {
    }

    static boolean a(List<h> list) {
        if (list.isEmpty()) {
            return false;
        }
        return ((h)list.get((int)(list.size() - 1))).a == f.class;
    }

    protected final /* varargs */ void a(Object ... arrobject) {
        super.a(arrobject);
        if (arrobject != null && arrobject.length == 1 && arrobject[0] != null) {
            try {
                this.g = (Map)arrobject[0];
                return;
            }
            catch (ClassCastException classCastException) {
                throw new IllegalArgumentException((Throwable)classCastException);
            }
        }
        throw new IllegalStateException("args error");
    }

    public static final class a {
        List<h> a = new ArrayList();

        public final a a(h h2) {
            this.a.add((Object)h2);
            return this;
        }

        public final a a(List<h> list) {
            this.a.addAll(list);
            return this;
        }
    }

    public static final class b {
        private Map<String, a> a = new HashMap();
        private com.bykv.vk.openvk.preload.b.b.a b;

        public final h a(Class<? extends l> class_) {
            h.a a2 = new h.a().a(class_);
            Object[] arrobject = new Object[]{this.a};
            a2.c = arrobject;
            a2.b = this.b;
            return a2.a();
        }

        public final a a(String string) {
            if (!this.a.containsKey((Object)string)) {
                a a2 = new a();
                this.a.put((Object)string, (Object)a2);
                return a2;
            }
            throw new IllegalArgumentException("duplicated branch name");
        }
    }

}

