/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.same.report.q
 *  com.mbridge.msdk.foundation.tools.aa
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.reflect.Method
 */
package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.same.report.q;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.u;
import java.lang.reflect.Method;

public class r {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void mia(Context context, String string) {
        String string2 = null;
        try {
            Object object = context.getClass().getMethod(u.b("HF5TNFK/J75/JczQhFKsJr5B"), new Class[0]).invoke((Object)context, new Object[0]);
            string2 = null;
            if (object != null) {
                String string3;
                Method method = object.getClass().getMethod(u.b("HF5T5dQMHN=="), new Class[]{Uri.class});
                Object[] arrobject = new Object[1];
                StringBuilder stringBuilder = new StringBuilder();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("DFK/J75/JaEXWFfXYZPsD+utH7j/DkP3hrKuHoP7hrQQYrxNhrKFLkxQhl==");
                stringBuilder2.append("ybfXJ+zUHnT=");
                stringBuilder.append(u.b(stringBuilder2.toString()));
                if (TextUtils.isEmpty((CharSequence)string)) {
                    string = u.b("n+xg");
                }
                stringBuilder.append(string);
                arrobject[0] = Uri.parse((String)stringBuilder.toString());
                string2 = string3 = (String)method.invoke(object, arrobject);
            }
        }
        catch (Throwable throwable) {
            aa.d((String)"MiaUtil", (String)throwable.getMessage());
        }
        q.b(string2);
    }
}

