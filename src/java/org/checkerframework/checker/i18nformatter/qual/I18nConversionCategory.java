/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Void
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Date
 *  java.util.HashSet
 *  java.util.Set
 *  java.util.StringJoiner
 */
package org.checkerframework.checker.i18nformatter.qual;

import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.StringJoiner;

public final class I18nConversionCategory
extends Enum<I18nConversionCategory> {
    private static final /* synthetic */ I18nConversionCategory[] $VALUES;
    public static final /* enum */ I18nConversionCategory DATE;
    public static final /* enum */ I18nConversionCategory GENERAL;
    public static final /* enum */ I18nConversionCategory NUMBER;
    public static final /* enum */ I18nConversionCategory UNUSED;
    static I18nConversionCategory[] namedCategories;
    public final String[] strings;
    public final Class<?>[] types;

    static {
        I18nConversionCategory i18nConversionCategory;
        I18nConversionCategory i18nConversionCategory2;
        I18nConversionCategory i18nConversionCategory3;
        I18nConversionCategory i18nConversionCategory4;
        UNUSED = i18nConversionCategory = new I18nConversionCategory(null, null);
        GENERAL = i18nConversionCategory4 = new I18nConversionCategory(null, null);
        DATE = i18nConversionCategory2 = new I18nConversionCategory(new Class[]{Date.class, Number.class}, new String[]{"date", "time"});
        NUMBER = i18nConversionCategory3 = new I18nConversionCategory(new Class[]{Number.class}, new String[]{"number", "choice"});
        $VALUES = new I18nConversionCategory[]{i18nConversionCategory, i18nConversionCategory4, i18nConversionCategory2, i18nConversionCategory3};
        namedCategories = new I18nConversionCategory[]{i18nConversionCategory2, i18nConversionCategory3};
    }

    private I18nConversionCategory(Class<?>[] arrclass, String[] arrstring) {
        this.types = arrclass;
        this.strings = arrstring;
    }

    private static <E> Set<E> arrayToSet(E[] arrE) {
        return new HashSet((Collection)Arrays.asList((Object[])arrE));
    }

    public static I18nConversionCategory intersect(I18nConversionCategory i18nConversionCategory, I18nConversionCategory i18nConversionCategory2) {
        RuntimeException runtimeException;
        I18nConversionCategory i18nConversionCategory3 = UNUSED;
        if (i18nConversionCategory == i18nConversionCategory3) {
            return i18nConversionCategory2;
        }
        if (i18nConversionCategory2 == i18nConversionCategory3) {
            return i18nConversionCategory;
        }
        I18nConversionCategory i18nConversionCategory4 = GENERAL;
        if (i18nConversionCategory == i18nConversionCategory4) {
            return i18nConversionCategory2;
        }
        if (i18nConversionCategory2 == i18nConversionCategory4) {
            return i18nConversionCategory;
        }
        Set<Class<?>> set = I18nConversionCategory.arrayToSet(i18nConversionCategory.types);
        set.retainAll(I18nConversionCategory.arrayToSet(i18nConversionCategory2.types));
        I18nConversionCategory[] arri18nConversionCategory = new I18nConversionCategory[2];
        I18nConversionCategory i18nConversionCategory5 = DATE;
        arri18nConversionCategory[0] = i18nConversionCategory5;
        arri18nConversionCategory[1] = NUMBER;
        for (int i = 0; i < 2; ++i) {
            I18nConversionCategory i18nConversionCategory6 = arri18nConversionCategory[i];
            if (!I18nConversionCategory.arrayToSet(i18nConversionCategory6.types).equals(set)) continue;
            return i18nConversionCategory6;
        }
        runtimeException = new RuntimeException();
        throw runtimeException;
    }

    public static boolean isSubsetOf(I18nConversionCategory i18nConversionCategory, I18nConversionCategory i18nConversionCategory2) {
        return I18nConversionCategory.intersect(i18nConversionCategory, i18nConversionCategory2) == i18nConversionCategory;
    }

    public static I18nConversionCategory stringToI18nConversionCategory(String string) {
        IllegalArgumentException illegalArgumentException;
        String string2 = string.toLowerCase();
        for (I18nConversionCategory i18nConversionCategory : namedCategories) {
            String[] arrstring = i18nConversionCategory.strings;
            int n = arrstring.length;
            for (int i = 0; i < n; ++i) {
                if (!arrstring[i].equals((Object)string2)) continue;
                return i18nConversionCategory;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid format type ");
        stringBuilder.append(string2);
        illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
        throw illegalArgumentException;
    }

    public static I18nConversionCategory union(I18nConversionCategory i18nConversionCategory, I18nConversionCategory i18nConversionCategory2) {
        I18nConversionCategory i18nConversionCategory3 = UNUSED;
        if (i18nConversionCategory != i18nConversionCategory3) {
            if (i18nConversionCategory2 == i18nConversionCategory3) {
                return i18nConversionCategory3;
            }
            i18nConversionCategory3 = GENERAL;
            if (i18nConversionCategory != i18nConversionCategory3) {
                if (i18nConversionCategory2 == i18nConversionCategory3) {
                    return i18nConversionCategory3;
                }
                i18nConversionCategory3 = DATE;
                if (i18nConversionCategory != i18nConversionCategory3) {
                    if (i18nConversionCategory2 == i18nConversionCategory3) {
                        return i18nConversionCategory3;
                    }
                    return NUMBER;
                }
            }
        }
        return i18nConversionCategory3;
    }

    public static I18nConversionCategory valueOf(String string) {
        return (I18nConversionCategory)Enum.valueOf(I18nConversionCategory.class, (String)string);
    }

    public static I18nConversionCategory[] values() {
        return (I18nConversionCategory[])$VALUES.clone();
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

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder(this.name());
        if (this.types == null) {
            stringBuilder.append(" conversion category (all types)");
        } else {
            StringJoiner stringJoiner = new StringJoiner((CharSequence)", ", (CharSequence)" conversion category (one of: ", (CharSequence)")");
            Class<?>[] arrclass = this.types;
            int n = arrclass.length;
            for (int i = 0; i < n; ++i) {
                stringJoiner.add((CharSequence)arrclass[i].getCanonicalName());
            }
            stringBuilder.append((Object)stringJoiner);
        }
        return stringBuilder.toString();
    }
}

