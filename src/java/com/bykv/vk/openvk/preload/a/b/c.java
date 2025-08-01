/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.b.b.b
 *  com.bykv.vk.openvk.preload.a.b.i
 *  com.bykv.vk.openvk.preload.a.b.l
 *  com.bykv.vk.openvk.preload.a.h
 *  com.bykv.vk.openvk.preload.a.l
 *  java.lang.AssertionError
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.InstantiationException
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.AccessibleObject
 *  java.lang.reflect.Constructor
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.ParameterizedType
 *  java.lang.reflect.Type
 *  java.util.ArrayDeque
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.EnumSet
 *  java.util.LinkedHashMap
 *  java.util.LinkedHashSet
 *  java.util.Map
 *  java.util.Queue
 *  java.util.Set
 *  java.util.SortedMap
 *  java.util.SortedSet
 *  java.util.TreeMap
 *  java.util.TreeSet
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ConcurrentMap
 *  java.util.concurrent.ConcurrentNavigableMap
 *  java.util.concurrent.ConcurrentSkipListMap
 */
package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.b.b.b;
import com.bykv.vk.openvk.preload.a.b.i;
import com.bykv.vk.openvk.preload.a.c.a;
import com.bykv.vk.openvk.preload.a.h;
import com.bykv.vk.openvk.preload.a.l;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.ConcurrentSkipListMap;

public final class c {
    private final Map<Type, h<?>> a;
    private final b b = b.a();

    public c(Map<Type, h<?>> map) {
        this.a = map;
    }

    private <T> i<T> a(Class<? super T> class_) {
        try {
            final Constructor constructor = class_.getDeclaredConstructor(new Class[0]);
            if (!constructor.isAccessible()) {
                this.b.a((AccessibleObject)constructor);
            }
            i i2 = new i<T>(){

                public final T a() {
                    Object object;
                    try {
                        object = constructor.newInstance(null);
                    }
                    catch (IllegalAccessException illegalAccessException) {
                        throw new AssertionError((Object)illegalAccessException);
                    }
                    catch (InvocationTargetException invocationTargetException) {
                        StringBuilder stringBuilder = new StringBuilder("Failed to invoke ");
                        stringBuilder.append((Object)constructor);
                        stringBuilder.append(" with no args");
                        throw new RuntimeException(stringBuilder.toString(), invocationTargetException.getTargetException());
                    }
                    catch (InstantiationException instantiationException) {
                        StringBuilder stringBuilder = new StringBuilder("Failed to invoke ");
                        stringBuilder.append((Object)constructor);
                        stringBuilder.append(" with no args");
                        throw new RuntimeException(stringBuilder.toString(), (Throwable)instantiationException);
                    }
                    return (T)object;
                }
            };
            return i2;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            return null;
        }
    }

    public final <T> i<T> a(a<T> a2) {
        final Type type = a2.c;
        final Class class_ = a2.b;
        final h h2 = (h)this.a.get((Object)type);
        if (h2 != null) {
            return new i<T>(){

                public final T a() {
                    return (T)h2.a();
                }
            };
        }
        final h h3 = (h)this.a.get(class_);
        if (h3 != null) {
            return new i<T>(){

                public final T a() {
                    return (T)h3.a();
                }
            };
        }
        i i2 = this.a(class_);
        if (i2 != null) {
            return i2;
        }
        Object object = Collection.class.isAssignableFrom(class_) ? (SortedSet.class.isAssignableFrom(class_) ? new i<T>(){

            public final T a() {
                return (T)new TreeSet();
            }
        } : (EnumSet.class.isAssignableFrom(class_) ? new i<T>(){

            public final T a() {
                Type type3 = type;
                if (type3 instanceof ParameterizedType) {
                    Type type2 = ((ParameterizedType)type3).getActualTypeArguments()[0];
                    if (type2 instanceof Class) {
                        return (T)EnumSet.noneOf((Class)((Class)type2));
                    }
                    StringBuilder stringBuilder = new StringBuilder("Invalid EnumSet type: ");
                    stringBuilder.append(type.toString());
                    throw new l(stringBuilder.toString());
                }
                StringBuilder stringBuilder = new StringBuilder("Invalid EnumSet type: ");
                stringBuilder.append(type.toString());
                throw new l(stringBuilder.toString());
            }
        } : (Set.class.isAssignableFrom(class_) ? new i<T>(){

            public final T a() {
                return (T)new LinkedHashSet();
            }
        } : (Queue.class.isAssignableFrom(class_) ? new i<T>(){

            public final T a() {
                return (T)new ArrayDeque();
            }
        } : new i<T>(){

            public final T a() {
                return (T)new ArrayList();
            }
        })))) : (Map.class.isAssignableFrom(class_) ? (ConcurrentNavigableMap.class.isAssignableFrom(class_) ? new i<T>(){

            public final T a() {
                return (T)new ConcurrentSkipListMap();
            }
        } : (ConcurrentMap.class.isAssignableFrom(class_) ? new i<T>(){

            public final T a() {
                return (T)new ConcurrentHashMap();
            }
        } : (SortedMap.class.isAssignableFrom(class_) ? new i<T>(){

            public final T a() {
                return (T)new TreeMap();
            }
        } : (type instanceof ParameterizedType && !String.class.isAssignableFrom(a.a((Type)((ParameterizedType)type).getActualTypeArguments()[0]).b) ? new i<T>(){

            public final T a() {
                return (T)new LinkedHashMap();
            }
        } : new i<T>(){

            public final T a() {
                return (T)((Object)new com.bykv.vk.openvk.preload.a.b.h());
            }
        })))) : null);
        if (object != null) {
            return object;
        }
        return new i<T>(){
            private final com.bykv.vk.openvk.preload.a.b.l d = com.bykv.vk.openvk.preload.a.b.l.a();

            public final T a() {
                Object object;
                try {
                    object = this.d.a(class_);
                }
                catch (Exception exception) {
                    StringBuilder stringBuilder = new StringBuilder("Unable to invoke no-args constructor for ");
                    stringBuilder.append((Object)type);
                    stringBuilder.append(". Registering an InstanceCreator with Gson for this type may fix this problem.");
                    throw new RuntimeException(stringBuilder.toString(), (Throwable)exception);
                }
                return (T)object;
            }
        };
    }

    public final String toString() {
        return this.a.toString();
    }

}

