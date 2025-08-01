/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.List
 */
package com.bytedance.sdk.component.utils;

import java.util.List;

public class j {
    public static boolean a(List<?> list) {
        return list == null || list.size() == 0;
        {
        }
    }

    public static boolean b(List<?> list) {
        return true ^ j.a(list);
    }
}

