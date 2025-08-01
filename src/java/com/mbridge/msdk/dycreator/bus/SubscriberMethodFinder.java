/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.ConcurrentHashMap
 */
package com.mbridge.msdk.dycreator.bus;

import com.mbridge.msdk.dycreator.bus.EventBusException;
import com.mbridge.msdk.dycreator.bus.SubscriberMethod;
import com.mbridge.msdk.dycreator.bus.ThreadMode;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

class SubscriberMethodFinder {
    private static final Map<String, List<SubscriberMethod>> a = new HashMap();
    private static final Map<Class<?>, Class<?>> b = new ConcurrentHashMap();

    SubscriberMethodFinder() {
    }

    static void a() {
        a.clear();
    }

    static void a(Class<?> class_) {
        if (a.isEmpty()) {
            b.put(class_, class_);
            return;
        }
        throw new IllegalStateException("This method must be called before registering anything");
    }

    public static void clearSkipMethodNameVerifications() {
        b.clear();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    final List<SubscriberMethod> a(Class<?> class_, String string) {
        String string2;
        block18 : {
            Map<String, List<SubscriberMethod>> map;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(class_.getName());
            stringBuilder.append('.');
            stringBuilder.append(string);
            string2 = stringBuilder.toString();
            Map<String, List<SubscriberMethod>> map2 = map = a;
            // MONITORENTER : map2
            List list = (List)map.get((Object)string2);
            // MONITOREXIT : map2
            if (list == null) break block18;
            return list;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder stringBuilder = new StringBuilder();
        Class class_2 = class_;
        do {
            int n2;
            String string3;
            Method[] arrmethod;
            if (!(class_2 == null || (string3 = class_2.getName()).startsWith("java.") || string3.startsWith("javax.") || string3.startsWith("android."))) {
                arrmethod = class_2.getDeclaredMethods();
                n2 = arrmethod.length;
            } else {
                if (!arrayList.isEmpty()) {
                    Map<String, List<SubscriberMethod>> map;
                    Map<String, List<SubscriberMethod>> map3 = map = a;
                    // MONITORENTER : map3
                    map.put((Object)string2, (Object)arrayList);
                    // MONITOREXIT : map3
                    return arrayList;
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Subscriber ");
                stringBuilder2.append((Object)class_);
                stringBuilder2.append(" has no methods called ");
                stringBuilder2.append(string);
                throw new EventBusException(stringBuilder2.toString());
            }
            for (int i2 = 0; i2 < n2; ++i2) {
                Class[] arrclass;
                ThreadMode threadMode;
                Method method = arrmethod[i2];
                String string4 = method.getName();
                if (!string4.startsWith(string) || (arrclass = method.getParameterTypes()).length != 1) continue;
                String string5 = string4.substring(string.length());
                if (string5.length() == 0) {
                    threadMode = ThreadMode.PostThread;
                } else if (string5.equals((Object)"MainThread")) {
                    threadMode = ThreadMode.MainThread;
                } else if (string5.equals((Object)"BackgroundThread")) {
                    threadMode = ThreadMode.BackgroundThread;
                } else {
                    if (!string5.equals((Object)"Async")) {
                        if (b.containsKey((Object)class_2)) continue;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("Illegal onEvent method, check for typos: ");
                        stringBuilder3.append((Object)method);
                        throw new EventBusException(stringBuilder3.toString());
                    }
                    threadMode = ThreadMode.Async;
                }
                Class class_3 = arrclass[0];
                stringBuilder.setLength(0);
                stringBuilder.append(string4);
                stringBuilder.append('>');
                stringBuilder.append(class_3.getName());
                if (!hashSet.add((Object)stringBuilder.toString())) continue;
                arrayList.add((Object)new SubscriberMethod(method, threadMode, class_3));
            }
            class_2 = class_2.getSuperclass();
        } while (true);
        {
            catch (Throwable throwable) {}
            {
                // MONITOREXIT : map2
                throw throwable;
            }
        }
    }
}

