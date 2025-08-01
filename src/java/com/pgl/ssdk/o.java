/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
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
 *  java.lang.reflect.Method
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Objects
 */
package com.pgl.ssdk;

import com.pgl.ssdk.n;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class o {
    private static final Map a;

    static {
        HashMap hashMap = new HashMap();
        a = hashMap;
        hashMap.put(Boolean.class, (Object)Boolean.TYPE);
        hashMap.put(Byte.class, (Object)Byte.TYPE);
        hashMap.put(Character.class, (Object)Character.TYPE);
        hashMap.put(Short.class, (Object)Short.TYPE);
        hashMap.put(Integer.class, (Object)Integer.TYPE);
        hashMap.put(Float.class, (Object)Float.TYPE);
        hashMap.put(Long.class, (Object)Long.TYPE);
        hashMap.put(Double.class, (Object)Double.TYPE);
        Class class_ = Boolean.TYPE;
        hashMap.put((Object)class_, (Object)class_);
        Class class_2 = Byte.TYPE;
        hashMap.put((Object)class_2, (Object)class_2);
        Class class_3 = Character.TYPE;
        hashMap.put((Object)class_3, (Object)class_3);
        Class class_4 = Short.TYPE;
        hashMap.put((Object)class_4, (Object)class_4);
        Class class_5 = Integer.TYPE;
        hashMap.put((Object)class_5, (Object)class_5);
        Class class_6 = Float.TYPE;
        hashMap.put((Object)class_6, (Object)class_6);
        Class class_7 = Long.TYPE;
        hashMap.put((Object)class_7, (Object)class_7);
        Class class_8 = Double.TYPE;
        hashMap.put((Object)class_8, (Object)class_8);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static /* varargs */ Method a(Class var0, String var1_1, Class ... var2_2) {
        var3_3 = var0.getDeclaredMethods();
        Objects.requireNonNull((Object)var1_1, (String)"Method name must not be null.");
        var5_4 = var3_3.length;
        var6_5 = 0;
        do {
            block5 : {
                block3 : {
                    block7 : {
                        block9 : {
                            block4 : {
                                block8 : {
                                    block6 : {
                                        if (var6_5 >= var5_4) break block4;
                                        var7_6 = var3_3[var6_5];
                                        if (!var7_6.getName().equals((Object)var1_1)) break block5;
                                        var8_7 = var7_6.getParameterTypes();
                                        if (var8_7 != null) break block6;
                                        if (var2_2 != null && var2_2.length != 0) ** GOTO lbl26
                                        break block7;
                                    }
                                    if (var2_2 != null) break block8;
                                    if (var8_7.length != 0) ** GOTO lbl26
                                    break block7;
                                }
                                if (var8_7.length != var2_2.length) ** GOTO lbl26
                                break block9;
                            }
                            var7_6 = null;
                            break;
                        }
                        for (var9_8 = 0; var9_8 < var8_7.length; ++var9_8) {
                            if (var8_7[var9_8].isAssignableFrom(var2_2[var9_8]) || (var11_10 = o.a).containsKey((Object)var8_7[var9_8]) && ((Class)var11_10.get((Object)var8_7[var9_8])).equals(var11_10.get((Object)var2_2[var9_8]))) continue;
lbl26: // 4 sources:
                            var10_9 = false;
                            break block3;
                        }
                    }
                    var10_9 = true;
                }
                if (var10_9) break;
            }
            ++var6_5;
        } while (true);
        if (var7_6 == null) {
            if (var0.getSuperclass() == null) throw new NoSuchMethodException();
            return o.a(var0.getSuperclass(), var1_1, var2_2);
        }
        var7_6.setAccessible(true);
        return var7_6;
    }

    public static /* varargs */ void a(Class class_, String string, Object ... arrobject) {
        Object[] arrobject2;
        Class[] arrclass;
        int n2 = 0;
        if (arrobject != null && arrobject.length > 0) {
            arrclass = new Class[arrobject.length];
            for (int i = 0; i < arrobject.length; ++i) {
                Object object = arrobject[i];
                if (object != null && object instanceof n) {
                    arrclass[i] = ((n)object).a;
                    continue;
                }
                Class class_2 = object == null ? null : object.getClass();
                arrclass[i] = class_2;
            }
        } else {
            arrclass = null;
        }
        Method method = o.a(class_, string, arrclass);
        if (arrobject != null && arrobject.length > 0) {
            arrobject2 = new Object[arrobject.length];
            while (n2 < arrobject.length) {
                Object object = arrobject[n2];
                arrobject2[n2] = object != null && object instanceof n ? ((n)object).b : object;
                ++n2;
            }
        } else {
            arrobject2 = null;
        }
        method.invoke(null, arrobject2);
    }

    public static /* varargs */ void a(String string, String string2, Object ... arrobject) {
        try {
            o.a(Class.forName((String)string), string2, arrobject);
        }
        catch (Exception exception) {}
    }
}

