/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.a.a
 *  com.bykv.vk.openvk.preload.a.a.b
 *  com.bykv.vk.openvk.preload.a.a.c
 *  com.bykv.vk.openvk.preload.a.a.d
 *  com.bykv.vk.openvk.preload.a.a.e
 *  com.bykv.vk.openvk.preload.a.b.a.d
 *  com.bykv.vk.openvk.preload.a.b.a.m
 *  com.bykv.vk.openvk.preload.a.b.b.b
 *  com.bykv.vk.openvk.preload.a.b.d
 *  com.bykv.vk.openvk.preload.a.b.i
 *  com.bykv.vk.openvk.preload.a.d.a
 *  com.bykv.vk.openvk.preload.a.d.b
 *  com.bykv.vk.openvk.preload.a.d.c
 *  java.io.IOException
 *  java.lang.AssertionError
 *  java.lang.Class
 *  java.lang.IllegalAccessException
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.annotation.Annotation
 *  java.lang.reflect.AccessibleObject
 *  java.lang.reflect.Field
 *  java.lang.reflect.Type
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 */
package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.d;
import com.bykv.vk.openvk.preload.a.b.a.m;
import com.bykv.vk.openvk.preload.a.c;
import com.bykv.vk.openvk.preload.a.e;
import com.bykv.vk.openvk.preload.a.f;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.t;
import com.bykv.vk.openvk.preload.a.u;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class i
implements u {
    private final com.bykv.vk.openvk.preload.a.b.c a;
    private final e b;
    private final com.bykv.vk.openvk.preload.a.b.d c;
    private final d d;
    private final com.bykv.vk.openvk.preload.a.b.b.b e = com.bykv.vk.openvk.preload.a.b.b.b.a();

    public i(com.bykv.vk.openvk.preload.a.b.c c2, e e2, com.bykv.vk.openvk.preload.a.b.d d2, d d3) {
        this.a = c2;
        this.b = e2;
        this.c = d2;
        this.d = d3;
    }

    private List<String> a(Field field) {
        com.bykv.vk.openvk.preload.a.a.c c2 = (com.bykv.vk.openvk.preload.a.a.c)field.getAnnotation(com.bykv.vk.openvk.preload.a.a.c.class);
        if (c2 == null) {
            return Collections.singletonList((Object)this.b.a(field));
        }
        String string2 = c2.a();
        String[] arrstring = c2.b();
        if (arrstring.length == 0) {
            return Collections.singletonList((Object)string2);
        }
        ArrayList arrayList = new ArrayList(1 + arrstring.length);
        arrayList.add((Object)string2);
        int n2 = arrstring.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrayList.add((Object)arrstring[i2]);
        }
        return arrayList;
    }

    private Map<String, b> a(final f f2, com.bykv.vk.openvk.preload.a.c.a<?> a2, Class<?> class_) {
        i i2 = this;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (class_.isInterface()) {
            return linkedHashMap;
        }
        Type type = a2.c;
        Object object = class_;
        com.bykv.vk.openvk.preload.a.c.a<?> a3 = a2;
        while (object != Object.class) {
            Field[] arrfield = object.getDeclaredFields();
            int n2 = arrfield.length;
            int n3 = 0;
            while (n3 < n2) {
                Type type2;
                b b2;
                block11 : {
                    int n4;
                    int n5;
                    com.bykv.vk.openvk.preload.a.c.a<?> a4;
                    Field[] arrfield2;
                    Object object2;
                    block10 : {
                        boolean bl;
                        Field field;
                        boolean bl2;
                        block9 : {
                            field = arrfield[n3];
                            bl = i2.a(field, true);
                            bl2 = i2.a(field, false);
                            if (bl || bl2) break block9;
                            n4 = n3;
                            n5 = n2;
                            arrfield2 = arrfield;
                            object2 = object;
                            type2 = type;
                            a4 = a3;
                            break block10;
                        }
                        i2.e.a((AccessibleObject)field);
                        Type type3 = com.bykv.vk.openvk.preload.a.b.b.a(a3.c, object, field.getGenericType());
                        List<String> list = i2.a(field);
                        int n6 = list.size();
                        a4 = a3;
                        b2 = null;
                        int n7 = 0;
                        while (n7 < n6) {
                            Object object3 = list.get(n7);
                            Type type4 = type;
                            String string2 = (String)object3;
                            boolean bl3 = n7 != 0 ? false : bl;
                            final com.bykv.vk.openvk.preload.a.c.a<?> a5 = com.bykv.vk.openvk.preload.a.c.a.a(type3);
                            Class class_2 = a5.b;
                            final boolean bl4 = class_2 instanceof Class && class_2.isPrimitive();
                            com.bykv.vk.openvk.preload.a.a.b b3 = (com.bykv.vk.openvk.preload.a.a.b)field.getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
                            t<?> t2 = b3 != null ? d.a((com.bykv.vk.openvk.preload.a.b.c)i2.a, (f)f2, a5, (com.bykv.vk.openvk.preload.a.a.b)b3) : null;
                            boolean bl5 = t2 != null;
                            if (t2 == null) {
                                t2 = f2.a(a5);
                            }
                            final t<?> t3 = t2;
                            int n8 = n7;
                            int n9 = n6;
                            List<String> list2 = list;
                            boolean bl6 = bl3;
                            Field field2 = field;
                            int n10 = n3;
                            final boolean bl7 = bl5;
                            int n11 = n2;
                            Field[] arrfield3 = arrfield;
                            Object object4 = object;
                            b b4 = new b(string2, bl6, bl2){

                                @Override
                                final void a(com.bykv.vk.openvk.preload.a.d.a a2, Object object) throws IOException, IllegalAccessException {
                                    Object t2 = t3.a(a2);
                                    if (t2 != null || !bl4) {
                                        field.set(object, t2);
                                    }
                                }

                                @Override
                                final void a(com.bykv.vk.openvk.preload.a.d.c c2, Object object) throws IOException, IllegalAccessException {
                                    Object object2 = field.get(object);
                                    t t2 = bl7 ? t3 : new m(f2, t3, a5.c);
                                    t2.a(c2, object2);
                                }

                                @Override
                                public final boolean a(Object object) throws IOException, IllegalAccessException {
                                    if (!this.i) {
                                        return false;
                                    }
                                    return field.get(object) != object;
                                }
                            };
                            b b5 = (b)linkedHashMap.put((Object)string2, (Object)b4);
                            if (b2 == null) {
                                b2 = b5;
                            }
                            n7 = n8 + 1;
                            i2 = this;
                            object = object4;
                            bl = bl3;
                            type = type4;
                            n2 = n11;
                            n6 = n9;
                            list = list2;
                            field = field2;
                            n3 = n10;
                            arrfield = arrfield3;
                        }
                        n4 = n3;
                        n5 = n2;
                        arrfield2 = arrfield;
                        object2 = object;
                        type2 = type;
                        if (b2 != null) break block11;
                    }
                    n3 = n4 + 1;
                    i2 = this;
                    a3 = a4;
                    object = object2;
                    type = type2;
                    n2 = n5;
                    arrfield = arrfield2;
                    continue;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((Object)type2);
                stringBuilder.append(" declares multiple JSON fields named ");
                stringBuilder.append(b2.h);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
            Class<?> class_3 = object;
            a3 = com.bykv.vk.openvk.preload.a.c.a.a(com.bykv.vk.openvk.preload.a.b.b.a(a3.c, class_3, class_3.getGenericSuperclass()));
            object = a3.b;
            i2 = this;
        }
        return linkedHashMap;
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean a(Field field, boolean bl) {
        block6 : {
            com.bykv.vk.openvk.preload.a.b.d d2;
            block7 : {
                d2 = this.c;
                if (d2.a(field.getType())) return false;
                if (d2.a(bl)) {
                    return false;
                }
                boolean bl2 = false;
                if (bl2) return false;
                if ((d2.c & field.getModifiers()) != 0) return false;
                if (d2.b != -1.0 && !d2.a((com.bykv.vk.openvk.preload.a.a.d)field.getAnnotation(com.bykv.vk.openvk.preload.a.a.d.class), (com.bykv.vk.openvk.preload.a.a.e)field.getAnnotation(com.bykv.vk.openvk.preload.a.a.e.class)) || field.isSynthetic()) break block6;
                if (!d2.e) break block7;
                com.bykv.vk.openvk.preload.a.a.a a2 = (com.bykv.vk.openvk.preload.a.a.a)field.getAnnotation(com.bykv.vk.openvk.preload.a.a.a.class);
                if (a2 == null) return false;
                if (!bl ? !a2.b() : !a2.a()) break block6;
            }
            if (!(!d2.d && com.bykv.vk.openvk.preload.a.b.d.c((Class)field.getType()) || com.bykv.vk.openvk.preload.a.b.d.b((Class)field.getType()))) {
                List list = bl ? d2.f : d2.g;
                if (list.isEmpty()) return true;
                new c(field);
                Iterator iterator = list.iterator();
                do {
                    if (!iterator.hasNext()) return true;
                } while (!((com.bykv.vk.openvk.preload.a.b)iterator.next()).a());
            }
        }
        return false;
    }

    @Override
    public final <T> t<T> a(f f2, com.bykv.vk.openvk.preload.a.c.a<T> a2) {
        Class class_ = a2.b;
        if (!Object.class.isAssignableFrom(class_)) {
            return null;
        }
        return new a<T>(this.a.a(a2), this.a(f2, a2, class_));
    }

    public static final class a<T>
    extends t<T> {
        private final com.bykv.vk.openvk.preload.a.b.i<T> a;
        private final Map<String, b> b;

        a(com.bykv.vk.openvk.preload.a.b.i<T> i2, Map<String, b> map) {
            this.a = i2;
            this.b = map;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public final T a(com.bykv.vk.openvk.preload.a.d.a a2) throws IOException {
            if (a2.f() == com.bykv.vk.openvk.preload.a.d.b.i) {
                a2.k();
                return null;
            }
            Object object = this.a.a();
            try {
                a2.c();
                while (a2.e()) {
                    String string2 = a2.h();
                    b b2 = (b)this.b.get((Object)string2);
                    if (b2 != null && b2.j) {
                        b2.a(a2, object);
                        continue;
                    }
                    a2.o();
                }
            }
            catch (IllegalAccessException illegalAccessException) {
                throw new AssertionError((Object)illegalAccessException);
            }
            catch (IllegalStateException illegalStateException) {
                r r2 = new r(illegalStateException);
                throw r2;
            }
            a2.d();
            return (T)object;
        }

        @Override
        public final void a(com.bykv.vk.openvk.preload.a.d.c c2, T t2) throws IOException {
            if (t2 == null) {
                c2.e();
                return;
            }
            c2.c();
            try {
                for (b b2 : this.b.values()) {
                    if (!b2.a(t2)) continue;
                    c2.a(b2.h);
                    b2.a(c2, t2);
                }
            }
            catch (IllegalAccessException illegalAccessException) {
                AssertionError assertionError = new AssertionError((Object)illegalAccessException);
                throw assertionError;
            }
            c2.d();
        }
    }

    static abstract class b {
        final String h;
        final boolean i;
        final boolean j;

        protected b(String string2, boolean bl, boolean bl2) {
            this.h = string2;
            this.i = bl;
            this.j = bl2;
        }

        abstract void a(com.bykv.vk.openvk.preload.a.d.a var1, Object var2) throws IOException, IllegalAccessException;

        abstract void a(com.bykv.vk.openvk.preload.a.d.c var1, Object var2) throws IOException, IllegalAccessException;

        abstract boolean a(Object var1) throws IOException, IllegalAccessException;
    }

}

