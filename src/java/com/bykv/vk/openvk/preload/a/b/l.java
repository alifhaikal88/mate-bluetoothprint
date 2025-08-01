/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.ObjectInputStream
 *  java.io.ObjectStreamClass
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.UnsupportedOperationException
 *  java.lang.reflect.Field
 *  java.lang.reflect.Method
 *  java.lang.reflect.Modifier
 */
package com.bykv.vk.openvk.preload.a.b;

import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public abstract class l {
    public static l a() {
        try {
            Class class_ = Class.forName((String)"sun.misc.Unsafe");
            Field field = class_.getDeclaredField("theUnsafe");
            field.setAccessible(true);
            Object object = field.get(null);
            l l2 = new l(class_.getMethod("allocateInstance", new Class[]{Class.class}), object){
                final /* synthetic */ Method a;
                final /* synthetic */ Object b;
                {
                    this.a = method;
                    this.b = object;
                }

                @Override
                public final <T> T a(Class<T> class_) throws Exception {
                    1.b(class_);
                    return (T)this.a.invoke(this.b, new Object[]{class_});
                }
            };
            return l2;
        }
        catch (Exception exception) {
            try {
                Method method = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", new Class[]{Class.class});
                method.setAccessible(true);
                final int n2 = (Integer)method.invoke(null, new Object[]{Object.class});
                Class[] arrclass = new Class[]{Class.class, Integer.TYPE};
                final Method method2 = ObjectStreamClass.class.getDeclaredMethod("newInstance", arrclass);
                method2.setAccessible(true);
                l l3 = new l(){

                    @Override
                    public final <T> T a(Class<T> class_) throws Exception {
                        2.b(class_);
                        Method method = method2;
                        Object[] arrobject = new Object[]{class_, n2};
                        return (T)method.invoke(null, arrobject);
                    }
                };
                return l3;
            }
            catch (Exception exception2) {
                try {
                    final Method method = ObjectInputStream.class.getDeclaredMethod("newInstance", new Class[]{Class.class, Class.class});
                    method.setAccessible(true);
                    l l4 = new l(){

                        @Override
                        public final <T> T a(Class<T> class_) throws Exception {
                            3.b(class_);
                            return (T)method.invoke(null, new Object[]{class_, Object.class});
                        }
                    };
                    return l4;
                }
                catch (Exception exception3) {
                    return new l(){

                        @Override
                        public final <T> T a(Class<T> class_) {
                            throw new UnsupportedOperationException("Cannot allocate ".concat(String.valueOf(class_)));
                        }
                    };
                }
            }
        }
    }

    static void b(Class<?> class_) {
        int n2 = class_.getModifiers();
        if (!Modifier.isInterface((int)n2)) {
            if (!Modifier.isAbstract((int)n2)) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder("Abstract class can't be instantiated! Class name: ");
            stringBuilder.append(class_.getName());
            throw new UnsupportedOperationException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder("Interface can't be instantiated! Interface name: ");
        stringBuilder.append(class_.getName());
        throw new UnsupportedOperationException(stringBuilder.toString());
    }

    public abstract <T> T a(Class<T> var1) throws Exception;

}

