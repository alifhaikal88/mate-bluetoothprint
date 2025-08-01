/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashSet
 *  java.util.Set
 */
package com.bytedance.sdk.openadsdk.b;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class b {
    public static final Set<String> a = new HashSet((Collection)Arrays.asList((Object[])new String[]{"click", "show", "insight_log"}));

    public static boolean a(String string) {
        return "embeded_ad".equals((Object)string) || "banner_ad".equals((Object)string) || "interaction".equals((Object)string) || "slide_banner_ad".equals((Object)string);
        {
        }
    }

    public static class a {
        public static int a = 1;
        public static int b = 2;
        public static int c = 100;
    }

}

