/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.SparseArray
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.bytedance.sdk.openadsdk.e;

import android.util.SparseArray;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.e.c;
import java.lang.reflect.Method;

public abstract class a
implements c {
    private final SparseArray<Method> a;
    private Object b;

    @Override
    public /* varargs */ <T> T a(int n2, Object ... arrobject) {
        Object object;
        Method method = (Method)this.a.get(n2);
        if (method != null && (object = this.b) != null) {
            Object object2;
            try {
                if (object instanceof Class) {
                    return (T)method.invoke(null, arrobject);
                }
                object2 = method.invoke(object, arrobject);
            }
            catch (Throwable throwable) {
                String string = this.a();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("call method ");
                stringBuilder.append(n2);
                stringBuilder.append(" failed: ");
                stringBuilder.append(throwable.getMessage());
                l.d(string, stringBuilder.toString());
                return null;
            }
            return (T)object2;
        }
        String string = this.a();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("call method ");
        stringBuilder.append(n2);
        stringBuilder.append(" failed for null ");
        l.d(string, stringBuilder.toString());
        return null;
    }

    public abstract String a();
}

