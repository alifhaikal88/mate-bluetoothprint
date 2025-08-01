/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Character
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.reflect.Field
 *  java.util.Locale
 */
package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.e;
import java.lang.reflect.Field;
import java.util.Locale;

public abstract class d
extends Enum<d>
implements e {
    public static final /* enum */ d a;
    public static final /* enum */ d b;
    public static final /* enum */ d c;
    public static final /* enum */ d d;
    public static final /* enum */ d e;
    public static final /* enum */ d f;
    private static final /* synthetic */ d[] g;

    static {
        d d2;
        d d3;
        d d4;
        d d5;
        d d6;
        d d7;
        a = d6 = new d(){

            @Override
            public final String a(Field field) {
                return field.getName();
            }
        };
        b = d7 = new d(){

            @Override
            public final String a(Field field) {
                return 2.a(field.getName());
            }
        };
        c = d4 = new d(){

            @Override
            public final String a(Field field) {
                return 3.a(3.a(field.getName(), " "));
            }
        };
        d = d2 = new d(){

            @Override
            public final String a(Field field) {
                return 4.a(field.getName(), "_").toLowerCase(Locale.ENGLISH);
            }
        };
        e = d3 = new d(){

            @Override
            public final String a(Field field) {
                return 5.a(field.getName(), "-").toLowerCase(Locale.ENGLISH);
            }
        };
        f = d5 = new d(){

            @Override
            public final String a(Field field) {
                return 6.a(field.getName(), ".").toLowerCase(Locale.ENGLISH);
            }
        };
        g = new d[]{d6, d7, d4, d2, d3, d5};
    }

    private d() {
    }

    /* synthetic */ d(String string, int n2, byte by) {
        this();
    }

    static String a(String string) {
        int n2;
        int n3 = string.length() - 1;
        for (n2 = 0; !Character.isLetter((char)string.charAt(n2)) && n2 < n3; ++n2) {
        }
        char c2 = string.charAt(n2);
        if (Character.isUpperCase((char)c2)) {
            return string;
        }
        char c3 = Character.toUpperCase((char)c2);
        if (n2 == 0) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(c3);
            stringBuilder.append(string.substring(1));
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string.substring(0, n2));
        stringBuilder.append(c3);
        stringBuilder.append(string.substring(n2 + 1));
        return stringBuilder.toString();
    }

    static String a(String string, String string2) {
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = string.length();
        for (int i2 = 0; i2 < n2; ++i2) {
            char c2 = string.charAt(i2);
            if (Character.isUpperCase((char)c2) && stringBuilder.length() != 0) {
                stringBuilder.append(string2);
            }
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    public static d valueOf(String string) {
        return (d)Enum.valueOf(d.class, (String)string);
    }

    public static d[] values() {
        return (d[])g.clone();
    }

}

