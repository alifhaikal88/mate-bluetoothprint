/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 */
package com.bykv.vk.openvk.preload.b.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class a
extends Exception {
    private List<Throwable> a;

    public a(List<Throwable> list) {
        this.a = list;
        if (list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            a.a((Throwable)iterator.next(), (List<StackTraceElement>)arrayList);
        }
        this.setStackTrace((StackTraceElement[])arrayList.toArray((Object[])new StackTraceElement[arrayList.size()]));
    }

    private static void a(Throwable throwable, List<StackTraceElement> list) {
        while (throwable != null) {
            StackTraceElement[] arrstackTraceElement = throwable.getStackTrace();
            int n2 = arrstackTraceElement.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                StackTraceElement stackTraceElement = arrstackTraceElement[i2];
                if (i2 == 0) {
                    String string2 = throwable.getMessage();
                    StringBuilder stringBuilder = new StringBuilder("\b\b\b\nCaused by:");
                    if (string2 == null) {
                        string2 = "";
                    }
                    stringBuilder.append(string2);
                    stringBuilder.append("\n\t");
                    stringBuilder.append(stackTraceElement.getClassName());
                    list.add((Object)new StackTraceElement(stringBuilder.toString(), stackTraceElement.getMethodName(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber()));
                    continue;
                }
                list.add((Object)stackTraceElement);
            }
            throwable = throwable.getCause();
        }
        return;
    }
}

