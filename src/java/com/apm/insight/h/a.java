/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  java.lang.Boolean
 *  java.lang.Byte
 *  java.lang.Character
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.Short
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Objects
 */
package com.apm.insight.h;

import android.util.Log;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class a {
    private static final Map<Class<?>, Class<?>> a;

    static {
        HashMap hashMap;
        a = hashMap = new HashMap();
        hashMap.put(Boolean.class, (Object)Boolean.TYPE);
        hashMap.put(Byte.class, (Object)Byte.TYPE);
        hashMap.put(Character.class, (Object)Character.TYPE);
        hashMap.put(Short.class, (Object)Short.TYPE);
        hashMap.put(Integer.class, (Object)Integer.TYPE);
        hashMap.put(Float.class, (Object)Float.TYPE);
        hashMap.put(Long.class, (Object)Long.TYPE);
        hashMap.put(Double.class, (Object)Double.TYPE);
        hashMap.put((Object)Boolean.TYPE, (Object)Boolean.TYPE);
        hashMap.put((Object)Byte.TYPE, (Object)Byte.TYPE);
        hashMap.put((Object)Character.TYPE, (Object)Character.TYPE);
        hashMap.put((Object)Short.TYPE, (Object)Short.TYPE);
        hashMap.put((Object)Integer.TYPE, (Object)Integer.TYPE);
        hashMap.put((Object)Float.TYPE, (Object)Float.TYPE);
        hashMap.put((Object)Long.TYPE, (Object)Long.TYPE);
        hashMap.put((Object)Double.TYPE, (Object)Double.TYPE);
    }

    public static /* varargs */ <T> T a(Class<?> class_, String string2, Object ... arrobject) {
        return (T)a.a(class_, string2, a.a(arrobject)).invoke(null, a.b(arrobject));
    }

    public static /* varargs */ <T> T a(String string2, String string3, Object ... arrobject) {
        T t2;
        try {
            t2 = a.a(Class.forName((String)string2), string3, arrobject);
        }
        catch (Exception exception) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Meet exception when call Method '");
            stringBuilder.append(string3);
            stringBuilder.append("' in ");
            stringBuilder.append(string2);
            Log.w((String)"JavaCalls", (String)stringBuilder.toString(), (Throwable)exception);
            return null;
        }
        return t2;
    }

    private static /* varargs */ Method a(Class<?> class_, String string2, Class<?> ... arrclass) {
        Method method = a.a(class_.getDeclaredMethods(), string2, arrclass);
        if (method == null) {
            if (class_.getSuperclass() != null) {
                return a.a(class_.getSuperclass(), string2, arrclass);
            }
            throw new NoSuchMethodException();
        }
        method.setAccessible(true);
        return method;
    }

    private static Method a(Method[] arrmethod, String string2, Class<?>[] arrclass) {
        Objects.requireNonNull((Object)string2, (String)"Method name must not be null.");
        for (Method method : arrmethod) {
            if (!method.getName().equals((Object)string2) || !a.a(method.getParameterTypes(), arrclass)) continue;
            return method;
        }
        return null;
    }

    private static boolean a(Class<?>[] arrclass, Class<?>[] arrclass2) {
        boolean bl = true;
        if (arrclass == null) {
            if (arrclass2 != null) {
                if (arrclass2.length == 0) {
                    return bl;
                }
                bl = false;
            }
            return bl;
        }
        if (arrclass2 == null) {
            if (arrclass.length == 0) {
                return bl;
            }
            return false;
        }
        if (arrclass.length != arrclass2.length) {
            return false;
        }
        for (int i2 = 0; i2 < arrclass.length; ++i2) {
            Map<Class<?>, Class<?>> map;
            if (arrclass[i2].isAssignableFrom(arrclass2[i2]) || (map = a).containsKey(arrclass[i2]) && ((Class)map.get(arrclass[i2])).equals(map.get(arrclass2[i2]))) continue;
            return false;
        }
        return bl;
    }

    private static /* varargs */ Class<?>[] a(Object ... arrobject) {
        Class[] arrclass = null;
        if (arrobject != null) {
            int n2 = arrobject.length;
            arrclass = null;
            if (n2 > 0) {
                Class[] arrclass2 = new Class[arrobject.length];
                for (int i2 = 0; i2 < arrobject.length; ++i2) {
                    Object object = arrobject[i2];
                    if (object != null && object instanceof a) {
                        arrclass2[i2] = ((a)object).a;
                        continue;
                    }
                    Class class_ = object == null ? null : object.getClass();
                    arrclass2[i2] = class_;
                }
                arrclass = arrclass2;
            }
        }
        return arrclass;
    }

    private static /* varargs */ Object[] b(Object ... arrobject) {
        Object[] arrobject2;
        if (arrobject != null && arrobject.length > 0) {
            arrobject2 = new Object[arrobject.length];
            for (int i2 = 0; i2 < arrobject.length; ++i2) {
                Object object = arrobject[i2];
                arrobject2[i2] = object != null && object instanceof a ? ((a)object).b : object;
            }
        } else {
            arrobject2 = null;
        }
        return arrobject2;
    }

    public static class a<T> {
        public final Class<? extends T> a;
        public final T b;
    }

}

