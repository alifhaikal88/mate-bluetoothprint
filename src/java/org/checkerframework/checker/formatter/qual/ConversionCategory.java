/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Byte
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Float
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.Short
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 *  java.math.BigDecimal
 *  java.math.BigInteger
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Calendar
 *  java.util.Collection
 *  java.util.Date
 *  java.util.HashSet
 *  java.util.Set
 *  java.util.StringJoiner
 *  org.checkerframework.dataflow.qual.Pure
 */
package org.checkerframework.checker.formatter.qual;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;
import org.checkerframework.dataflow.qual.Pure;

public final class ConversionCategory
extends Enum<ConversionCategory> {
    private static final /* synthetic */ ConversionCategory[] $VALUES;
    public static final /* enum */ ConversionCategory CHAR;
    public static final /* enum */ ConversionCategory CHAR_AND_INT;
    public static final /* enum */ ConversionCategory FLOAT;
    public static final /* enum */ ConversionCategory GENERAL;
    public static final /* enum */ ConversionCategory INT;
    public static final /* enum */ ConversionCategory INT_AND_TIME;
    public static final /* enum */ ConversionCategory NULL;
    public static final /* enum */ ConversionCategory TIME;
    public static final /* enum */ ConversionCategory UNUSED;
    public final String chars;
    public final Class<?>[] types;

    static {
        ConversionCategory conversionCategory;
        ConversionCategory conversionCategory2;
        ConversionCategory conversionCategory3;
        ConversionCategory conversionCategory4;
        ConversionCategory conversionCategory5;
        ConversionCategory conversionCategory6;
        ConversionCategory conversionCategory7;
        ConversionCategory conversionCategory8;
        ConversionCategory conversionCategory9;
        Class[] arrclass = null;
        GENERAL = conversionCategory9 = new ConversionCategory("bBhHsS", arrclass);
        CHAR = conversionCategory4 = new ConversionCategory("cC", Character.class, Byte.class, Short.class, Integer.class);
        INT = conversionCategory6 = new ConversionCategory("doxX", Byte.class, Short.class, Integer.class, Long.class, BigInteger.class);
        FLOAT = conversionCategory8 = new ConversionCategory("eEfgGaA", Float.class, Double.class, BigDecimal.class);
        TIME = conversionCategory = new ConversionCategory("tT", Long.class, Calendar.class, Date.class);
        CHAR_AND_INT = conversionCategory7 = new ConversionCategory(null, Byte.class, Short.class, Integer.class);
        INT_AND_TIME = conversionCategory5 = new ConversionCategory(null, Long.class);
        NULL = conversionCategory3 = new ConversionCategory(null, new Class[0]);
        UNUSED = conversionCategory2 = new ConversionCategory(null, arrclass);
        $VALUES = new ConversionCategory[]{conversionCategory9, conversionCategory4, conversionCategory6, conversionCategory8, conversionCategory, conversionCategory7, conversionCategory5, conversionCategory3, conversionCategory2};
    }

    private /* varargs */ ConversionCategory(String string2, Class<?> ... arrclass) {
        this.chars = string2;
        if (arrclass == null) {
            this.types = arrclass;
            return;
        }
        ArrayList arrayList = new ArrayList(arrclass.length);
        for (Class<?> class_ : arrclass) {
            arrayList.add(class_);
            Class<? extends Object> class_2 = ConversionCategory.unwrapPrimitive(class_);
            if (class_2 == null) continue;
            arrayList.add(class_2);
        }
        this.types = (Class[])arrayList.toArray((Object[])new Class[arrayList.size()]);
    }

    private static <E> Set<E> arrayToSet(E[] arrE) {
        return new HashSet((Collection)Arrays.asList((Object[])arrE));
    }

    public static ConversionCategory fromConversionChar(char c) {
        IllegalArgumentException illegalArgumentException;
        ConversionCategory[] arrconversionCategory = new ConversionCategory[5];
        ConversionCategory conversionCategory = GENERAL;
        arrconversionCategory[0] = conversionCategory;
        arrconversionCategory[1] = CHAR;
        arrconversionCategory[2] = INT;
        arrconversionCategory[3] = FLOAT;
        arrconversionCategory[4] = TIME;
        for (int i = 0; i < 5; ++i) {
            ConversionCategory conversionCategory2 = arrconversionCategory[i];
            if (!conversionCategory2.chars.contains((CharSequence)String.valueOf((char)c))) continue;
            return conversionCategory2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Bad conversion character ");
        stringBuilder.append(c);
        illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
        throw illegalArgumentException;
    }

    public static ConversionCategory intersect(ConversionCategory conversionCategory, ConversionCategory conversionCategory2) {
        RuntimeException runtimeException;
        ConversionCategory conversionCategory3 = UNUSED;
        if (conversionCategory == conversionCategory3) {
            return conversionCategory2;
        }
        if (conversionCategory2 == conversionCategory3) {
            return conversionCategory;
        }
        ConversionCategory conversionCategory4 = GENERAL;
        if (conversionCategory == conversionCategory4) {
            return conversionCategory2;
        }
        if (conversionCategory2 == conversionCategory4) {
            return conversionCategory;
        }
        Set<Class<?>> set = ConversionCategory.arrayToSet(conversionCategory.types);
        set.retainAll(ConversionCategory.arrayToSet(conversionCategory2.types));
        ConversionCategory[] arrconversionCategory = new ConversionCategory[7];
        ConversionCategory conversionCategory5 = CHAR;
        arrconversionCategory[0] = conversionCategory5;
        arrconversionCategory[1] = INT;
        arrconversionCategory[2] = FLOAT;
        arrconversionCategory[3] = TIME;
        arrconversionCategory[4] = CHAR_AND_INT;
        arrconversionCategory[5] = INT_AND_TIME;
        arrconversionCategory[6] = NULL;
        for (int i = 0; i < 7; ++i) {
            ConversionCategory conversionCategory6 = arrconversionCategory[i];
            if (!ConversionCategory.arrayToSet(conversionCategory6.types).equals(set)) continue;
            return conversionCategory6;
        }
        runtimeException = new RuntimeException();
        throw runtimeException;
    }

    public static boolean isSubsetOf(ConversionCategory conversionCategory, ConversionCategory conversionCategory2) {
        return ConversionCategory.intersect(conversionCategory, conversionCategory2) == conversionCategory;
    }

    public static ConversionCategory union(ConversionCategory conversionCategory, ConversionCategory conversionCategory2) {
        ConversionCategory conversionCategory3 = UNUSED;
        if (conversionCategory != conversionCategory3) {
            if (conversionCategory2 == conversionCategory3) {
                return conversionCategory3;
            }
            conversionCategory3 = GENERAL;
            if (conversionCategory != conversionCategory3) {
                ConversionCategory conversionCategory4;
                if (conversionCategory2 == conversionCategory3) {
                    return conversionCategory3;
                }
                ConversionCategory conversionCategory5 = CHAR_AND_INT;
                if (conversionCategory == conversionCategory5 && conversionCategory2 == INT_AND_TIME || conversionCategory == (conversionCategory4 = INT_AND_TIME) && conversionCategory2 == conversionCategory5) {
                    return INT;
                }
                Set<Class<?>> set = ConversionCategory.arrayToSet(conversionCategory.types);
                set.addAll(ConversionCategory.arrayToSet(conversionCategory2.types));
                ConversionCategory[] arrconversionCategory = new ConversionCategory[7];
                ConversionCategory conversionCategory6 = NULL;
                arrconversionCategory[0] = conversionCategory6;
                arrconversionCategory[1] = conversionCategory5;
                arrconversionCategory[2] = conversionCategory4;
                arrconversionCategory[3] = CHAR;
                arrconversionCategory[4] = INT;
                arrconversionCategory[5] = FLOAT;
                arrconversionCategory[6] = TIME;
                for (int i = 0; i < 7; ++i) {
                    ConversionCategory conversionCategory7 = arrconversionCategory[i];
                    if (!ConversionCategory.arrayToSet(conversionCategory7.types).equals(set)) continue;
                    return conversionCategory7;
                }
                return GENERAL;
            }
        }
        return conversionCategory3;
    }

    private static Class<? extends Object> unwrapPrimitive(Class<?> class_) {
        if (class_ == Byte.class) {
            return Byte.TYPE;
        }
        if (class_ == Character.class) {
            return Character.TYPE;
        }
        if (class_ == Short.class) {
            return Short.TYPE;
        }
        if (class_ == Integer.class) {
            return Integer.TYPE;
        }
        if (class_ == Long.class) {
            return Long.TYPE;
        }
        if (class_ == Float.class) {
            return Float.TYPE;
        }
        if (class_ == Double.class) {
            return Double.TYPE;
        }
        if (class_ == Boolean.class) {
            return Boolean.TYPE;
        }
        return null;
    }

    public static ConversionCategory valueOf(String string) {
        return (ConversionCategory)Enum.valueOf(ConversionCategory.class, (String)string);
    }

    public static ConversionCategory[] values() {
        return (ConversionCategory[])$VALUES.clone();
    }

    public boolean isAssignableFrom(Class<?> class_) {
        if (this.types == null) {
            return true;
        }
        if (class_ == Void.TYPE) {
            return true;
        }
        Class<?>[] arrclass = this.types;
        int n = arrclass.length;
        for (int i = 0; i < n; ++i) {
            if (!arrclass[i].isAssignableFrom(class_)) continue;
            return true;
        }
        return false;
    }

    @Pure
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.name());
        stringBuilder.append(" conversion category");
        Class<?>[] arrclass = this.types;
        if (arrclass != null && arrclass.length != 0) {
            StringJoiner stringJoiner = new StringJoiner((CharSequence)", ", (CharSequence)"(one of: ", (CharSequence)")");
            Class<?>[] arrclass2 = this.types;
            int n = arrclass2.length;
            for (int i = 0; i < n; ++i) {
                stringJoiner.add((CharSequence)arrclass2[i].getSimpleName());
            }
            stringBuilder.append(" ");
            stringBuilder.append((Object)stringJoiner);
            return stringBuilder.toString();
        }
        return stringBuilder.toString();
    }
}

