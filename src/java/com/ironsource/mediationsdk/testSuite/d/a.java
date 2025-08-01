/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.Iterator
 *  java.util.List
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 */
package com.ironsource.mediationsdk.testSuite.d;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0011\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J+\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b2\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\n\"\u0004\u0018\u00010\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0014\u0010\f\u001a\u00020\u00042\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u0016\u0010\u000e\u001a\u00020\u00042\u000e\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bJ\u0012\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/ironsource/mediationsdk/testSuite/utils/TestSuiteUtils;", "", "()V", "CONST_COMMA", "", "CONST_END_OF_ARRAY", "CONST_START_OF_ARRAY", "createArgsList", "", "items", "", "([Ljava/lang/Object;)Ljava/util/List;", "stringifyList", "list", "stringifyMethodArgs", "methodArgs", "stringifyObject", "elem", "mediationsdk_release"}, k=1, mv={1, 7, 1}, xi=48)
public final class a {
    public static final a a = new a();

    private a() {
    }

    private static String a(Object object) {
        if (object instanceof String) {
            StringBuilder stringBuilder = new StringBuilder("'");
            stringBuilder.append(object);
            stringBuilder.append('\'');
            return stringBuilder.toString();
        }
        return String.valueOf((Object)object);
    }

    public static String a(List<? extends Object> list) {
        Intrinsics.checkNotNullParameter(list, (String)"methodArgs");
        String string = new String();
        for (Object object : (Iterable)list) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            String string2 = object instanceof List ? a.b((List)object) : a.a(object);
            stringBuilder.append(string2);
            String string3 = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string3);
            stringBuilder2.append(',');
            string = stringBuilder2.toString();
        }
        return StringsKt.removeSuffix((String)string, (CharSequence)",");
    }

    public static /* varargs */ List<Object> a(Object ... arrobject) {
        Intrinsics.checkNotNullParameter((Object)arrobject, (String)"items");
        return CollectionsKt.listOf((Object[])Arrays.copyOf((Object[])arrobject, (int)arrobject.length));
    }

    private static String b(List<?> list) {
        Iterator iterator = ((Iterable)list).iterator();
        String string = "[";
        while (iterator.hasNext()) {
            String string2 = a.a(iterator.next());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(string2);
            stringBuilder.append(',');
            string = stringBuilder.toString();
        }
        String string3 = StringsKt.removeSuffix((String)string, (CharSequence)",");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(']');
        return stringBuilder.toString();
    }
}

