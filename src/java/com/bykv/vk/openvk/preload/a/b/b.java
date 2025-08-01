/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.bykv.vk.openvk.preload.a.b.a
 *  java.io.Serializable
 *  java.lang.Class
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Array
 *  java.lang.reflect.GenericArrayType
 *  java.lang.reflect.GenericDeclaration
 *  java.lang.reflect.Modifier
 *  java.lang.reflect.ParameterizedType
 *  java.lang.reflect.Type
 *  java.lang.reflect.TypeVariable
 *  java.lang.reflect.WildcardType
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Map
 *  java.util.NoSuchElementException
 *  java.util.Properties
 */
package com.bykv.vk.openvk.preload.a.b;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;

public final class b {
    static final Type[] a = new Type[0];

    static int a(Object object) {
        if (object != null) {
            return object.hashCode();
        }
        return 0;
    }

    public static Type a(Type type) {
        if (type instanceof Class) {
            Object object = (Class)type;
            if (object.isArray()) {
                object = new a(b.a((Type)object.getComponentType()));
            }
            return (Type)object;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType)type;
            return new b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType)type).getGenericComponentType());
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType)type;
            return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
        return type;
    }

    public static Type a(Type type, Class<?> class_) {
        Type type2 = b.b(type, class_, Collection.class);
        if (type2 instanceof WildcardType) {
            type2 = ((WildcardType)type2).getUpperBounds()[0];
        }
        if (type2 instanceof ParameterizedType) {
            return ((ParameterizedType)type2).getActualTypeArguments()[0];
        }
        return Object.class;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private static Type a(Type var0, Class<?> var1_1, Class<?> var2_2) {
        block0 : do {
            block9 : {
                if (var2_2 == var1_1) {
                    return var0;
                }
                if (!var2_2.isInterface()) break block9;
                var6_6 = var1_1.getInterfaces();
                var8_8 = var6_6.length;
                for (var7_7 = 0; var7_7 < var8_8; ++var7_7) {
                    if (var6_6[var7_7] == var2_2) {
                        return var1_1.getGenericInterfaces()[var7_7];
                    }
                    if (!var2_2.isAssignableFrom(var6_6[var7_7])) continue;
                    var4_4 = var1_1.getGenericInterfaces()[var7_7];
                    var3_3 = var6_6[var7_7];
                    ** GOTO lbl22
                }
            }
            if (var1_1.isInterface() != false) return var2_2;
            while (var1_1 != Object.class) {
                block10 : {
                    var3_3 = var1_1.getSuperclass();
                    if (var3_3 == var2_2) {
                        return var1_1.getGenericSuperclass();
                    }
                    if (!var2_2.isAssignableFrom(var3_3)) break block10;
                    var4_4 = var1_1.getGenericSuperclass();
lbl22: // 2 sources:
                    var5_5 = var4_4;
                    var1_1 = var3_3;
                    var0 = var5_5;
                    continue block0;
                }
                var1_1 = var3_3;
            }
            return var2_2;
            break;
        } while (true);
    }

    public static Type a(Type type, Class<?> class_, Type type2) {
        return b.a(type, class_, type2, (Collection<TypeVariable>)new HashSet());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Type a(Type type, Class<?> class_, Type type2, Collection<TypeVariable> collection) {
        int n2;
        Class class_2;
        block13 : {
            TypeVariable typeVariable;
            block2 : do {
                Type type3;
                boolean bl = type2 instanceof TypeVariable;
                if (!bl) break block13;
                typeVariable = (TypeVariable)type2;
                if (collection.contains((Object)typeVariable)) {
                    return type2;
                }
                collection.add((Object)typeVariable);
                GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
                Class class_3 = genericDeclaration instanceof Class ? (Class)genericDeclaration : null;
                if (class_3 != null && (type3 = b.a(type, class_, class_3)) instanceof ParameterizedType) {
                    TypeVariable[] arrtypeVariable = class_3.getTypeParameters();
                    int n3 = arrtypeVariable.length;
                    for (n2 = 0; n2 < n3; ++n2) {
                        if (!typeVariable.equals((Object)arrtypeVariable[n2])) continue;
                        type2 = ((ParameterizedType)type3).getActualTypeArguments()[n2];
                        continue block2;
                    }
                    throw new NoSuchElementException();
                }
                type2 = typeVariable;
            } while (type2 != typeVariable);
            return type2;
        }
        if (type2 instanceof Class && (class_2 = (Class)type2).isArray()) {
            Type type4;
            Class class_4 = class_2.getComponentType();
            if (class_4 != (type4 = b.a(type, class_, (Type)class_4, collection))) return b.f(type4);
            return class_2;
        }
        if (type2 instanceof GenericArrayType) {
            Type type5;
            GenericArrayType genericArrayType = (GenericArrayType)type2;
            Type type6 = genericArrayType.getGenericComponentType();
            if (type6 != (type5 = b.a(type, class_, type6, collection))) return b.f(type5);
            return genericArrayType;
        }
        if (type2 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType)type2;
            Type type7 = parameterizedType.getOwnerType();
            Type type8 = b.a(type, class_, type7, collection);
            boolean bl = type8 != type7;
            Type[] arrtype = parameterizedType.getActualTypeArguments();
            int n4 = arrtype.length;
            while (n2 < n4) {
                Type type9 = b.a(type, class_, arrtype[n2], collection);
                if (type9 != arrtype[n2]) {
                    if (!bl) {
                        arrtype = (Type[])arrtype.clone();
                        bl = true;
                    }
                    arrtype[n2] = type9;
                }
                ++n2;
            }
            if (!bl) return parameterizedType;
            return new b(type8, parameterizedType.getRawType(), arrtype);
        }
        if (!(type2 instanceof WildcardType)) return type2;
        type2 = (WildcardType)type2;
        Type[] arrtype = type2.getLowerBounds();
        Type[] arrtype2 = type2.getUpperBounds();
        if (arrtype.length == 1) {
            Type type10 = b.a(type, class_, arrtype[0], collection);
            if (type10 == arrtype[0]) return type2;
            Type[] arrtype3 = type10 instanceof WildcardType ? ((WildcardType)type10).getLowerBounds() : new Type[]{type10};
            return new c(new Type[]{Object.class}, arrtype3);
        }
        if (arrtype2.length != 1) return type2;
        Type type11 = arrtype2[0];
        Type type12 = b.a(type, class_, type11, collection);
        if (type12 == arrtype2[0]) return type2;
        Type[] arrtype4 = type12 instanceof WildcardType ? ((WildcardType)type12).getUpperBounds() : new Type[]{type12};
        return new c(arrtype4, a);
    }

    public static boolean a(Type type, Type type2) {
        do {
            if (type == type2) {
                return true;
            }
            if (type instanceof Class) {
                return type.equals((Object)type2);
            }
            if (type instanceof ParameterizedType) {
                Type type3;
                if (!(type2 instanceof ParameterizedType)) {
                    return false;
                }
                ParameterizedType parameterizedType = (ParameterizedType)type;
                ParameterizedType parameterizedType2 = (ParameterizedType)type2;
                Type type4 = parameterizedType.getOwnerType();
                boolean bl = type4 == (type3 = parameterizedType2.getOwnerType()) || type4 != null && type4.equals((Object)type3);
                return bl && parameterizedType.getRawType().equals((Object)parameterizedType2.getRawType()) && Arrays.equals((Object[])parameterizedType.getActualTypeArguments(), (Object[])parameterizedType2.getActualTypeArguments());
            }
            if (!(type instanceof GenericArrayType)) break;
            if (!(type2 instanceof GenericArrayType)) {
                return false;
            }
            GenericArrayType genericArrayType = (GenericArrayType)type;
            GenericArrayType genericArrayType2 = (GenericArrayType)type2;
            type = genericArrayType.getGenericComponentType();
            type2 = genericArrayType2.getGenericComponentType();
        } while (true);
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType)type;
            WildcardType wildcardType2 = (WildcardType)type2;
            return Arrays.equals((Object[])wildcardType.getUpperBounds(), (Object[])wildcardType2.getUpperBounds()) && Arrays.equals((Object[])wildcardType.getLowerBounds(), (Object[])wildcardType2.getLowerBounds());
        }
        if (type instanceof TypeVariable) {
            if (!(type2 instanceof TypeVariable)) {
                return false;
            }
            TypeVariable typeVariable = (TypeVariable)type;
            TypeVariable typeVariable2 = (TypeVariable)type2;
            if (typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals((Object)typeVariable2.getName())) {
                return true;
            }
        }
        return false;
    }

    public static Class<?> b(Type type) {
        IllegalArgumentException illegalArgumentException;
        do {
            if (type instanceof Class) {
                return (Class)type;
            }
            if (type instanceof ParameterizedType) {
                Type type2 = ((ParameterizedType)type).getRawType();
                com.bykv.vk.openvk.preload.a.b.a.a((boolean)(type2 instanceof Class));
                return (Class)type2;
            }
            if (type instanceof GenericArrayType) {
                return Array.newInstance(b.b(((GenericArrayType)type).getGenericComponentType()), (int)0).getClass();
            }
            if (type instanceof TypeVariable) {
                return Object.class;
            }
            if (!(type instanceof WildcardType)) break;
            type = ((WildcardType)type).getUpperBounds()[0];
        } while (true);
        String string = type == null ? "null" : type.getClass().getName();
        StringBuilder stringBuilder = new StringBuilder("Expected a Class, ParameterizedType, or GenericArrayType, but <");
        stringBuilder.append((Object)type);
        stringBuilder.append("> is of type ");
        stringBuilder.append(string);
        illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
        throw illegalArgumentException;
    }

    private static Type b(Type type, Class<?> class_, Class<?> class_2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType)type).getUpperBounds()[0];
        }
        com.bykv.vk.openvk.preload.a.b.a.a((boolean)class_2.isAssignableFrom(class_));
        return b.a(type, class_, b.a(type, class_, class_2));
    }

    public static Type[] b(Type type, Class<?> class_) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type type2 = b.b(type, class_, Map.class);
        if (type2 instanceof ParameterizedType) {
            return ((ParameterizedType)type2).getActualTypeArguments();
        }
        return new Type[]{Object.class, Object.class};
    }

    public static String c(Type type) {
        if (type instanceof Class) {
            return ((Class)type).getName();
        }
        return type.toString();
    }

    public static Type d(Type type) {
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType)type).getGenericComponentType();
        }
        return ((Class)type).getComponentType();
    }

    static void e(Type type) {
        boolean bl = !(type instanceof Class) || !((Class)type).isPrimitive();
        com.bykv.vk.openvk.preload.a.b.a.a((boolean)bl);
    }

    private static GenericArrayType f(Type type) {
        return new a(type);
    }

    static final class a
    implements Serializable,
    GenericArrayType {
        private final Type a;

        public a(Type type) {
            this.a = b.a(type);
        }

        public final boolean equals(Object object) {
            return object instanceof GenericArrayType && b.a((Type)this, (Type)((GenericArrayType)object));
        }

        public final Type getGenericComponentType() {
            return this.a;
        }

        public final int hashCode() {
            return this.a.hashCode();
        }

        public final String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(b.c(this.a));
            stringBuilder.append("[]");
            return stringBuilder.toString();
        }
    }

    static final class b
    implements Serializable,
    ParameterizedType {
        private final Type a;
        private final Type b;
        private final Type[] c;

        public /* varargs */ b(Type type, Type type2, Type ... arrtype) {
            boolean bl = type2 instanceof Class;
            int n2 = 0;
            if (bl) {
                Class class_ = (Class)type2;
                boolean bl2 = Modifier.isStatic((int)class_.getModifiers());
                boolean bl3 = true;
                boolean bl4 = bl2 || class_.getEnclosingClass() == null;
                if (type == null && !bl4) {
                    bl3 = false;
                }
                com.bykv.vk.openvk.preload.a.b.a.a((boolean)bl3);
            }
            Type type3 = type == null ? null : b.a(type);
            this.a = type3;
            this.b = b.a(type2);
            Type[] arrtype2 = (Type[])arrtype.clone();
            this.c = arrtype2;
            int n3 = arrtype2.length;
            while (n2 < n3) {
                com.bykv.vk.openvk.preload.a.b.a.a((Object)this.c[n2]);
                b.e(this.c[n2]);
                Type[] arrtype3 = this.c;
                arrtype3[n2] = b.a(arrtype3[n2]);
                ++n2;
            }
        }

        public final boolean equals(Object object) {
            return object instanceof ParameterizedType && b.a((Type)this, (Type)((ParameterizedType)object));
        }

        public final Type[] getActualTypeArguments() {
            return (Type[])this.c.clone();
        }

        public final Type getOwnerType() {
            return this.a;
        }

        public final Type getRawType() {
            return this.b;
        }

        public final int hashCode() {
            return Arrays.hashCode((Object[])this.c) ^ this.b.hashCode() ^ b.a((Object)this.a);
        }

        public final String toString() {
            int n2 = this.c.length;
            if (n2 == 0) {
                return b.c(this.b);
            }
            StringBuilder stringBuilder = new StringBuilder(30 * (n2 + 1));
            stringBuilder.append(b.c(this.b));
            stringBuilder.append("<");
            stringBuilder.append(b.c(this.c[0]));
            for (int i2 = 1; i2 < n2; ++i2) {
                stringBuilder.append(", ");
                stringBuilder.append(b.c(this.c[i2]));
            }
            stringBuilder.append(">");
            return stringBuilder.toString();
        }
    }

    static final class c
    implements Serializable,
    WildcardType {
        private final Type a;
        private final Type b;

        public c(Type[] arrtype, Type[] arrtype2) {
            int n2 = arrtype2.length;
            int n3 = 1;
            boolean bl = n2 <= n3;
            com.bykv.vk.openvk.preload.a.b.a.a((boolean)bl);
            boolean bl2 = arrtype.length == n3;
            com.bykv.vk.openvk.preload.a.b.a.a((boolean)bl2);
            if (arrtype2.length == n3) {
                com.bykv.vk.openvk.preload.a.b.a.a((Object)arrtype2[0]);
                b.e(arrtype2[0]);
                if (arrtype[0] != Object.class) {
                    n3 = 0;
                }
                com.bykv.vk.openvk.preload.a.b.a.a((boolean)n3);
                this.b = b.a(arrtype2[0]);
                this.a = Object.class;
                return;
            }
            com.bykv.vk.openvk.preload.a.b.a.a((Object)arrtype[0]);
            b.e(arrtype[0]);
            this.b = null;
            this.a = b.a(arrtype[0]);
        }

        public final boolean equals(Object object) {
            return object instanceof WildcardType && b.a((Type)this, (Type)((WildcardType)object));
        }

        public final Type[] getLowerBounds() {
            Type type = this.b;
            if (type != null) {
                return new Type[]{type};
            }
            return b.a;
        }

        public final Type[] getUpperBounds() {
            Type[] arrtype = new Type[]{this.a};
            return arrtype;
        }

        public final int hashCode() {
            Type type = this.b;
            int n2 = type != null ? 31 + type.hashCode() : 1;
            return n2 ^ 31 + this.a.hashCode();
        }

        public final String toString() {
            if (this.b != null) {
                StringBuilder stringBuilder = new StringBuilder("? super ");
                stringBuilder.append(b.c(this.b));
                return stringBuilder.toString();
            }
            if (this.a == Object.class) {
                return "?";
            }
            StringBuilder stringBuilder = new StringBuilder("? extends ");
            stringBuilder.append(b.c(this.a));
            return stringBuilder.toString();
        }
    }

}

