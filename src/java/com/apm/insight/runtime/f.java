/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  com.apm.insight.entity.Header
 *  com.apm.insight.i
 *  java.lang.Object
 *  java.lang.String
 *  org.json.JSONObject
 */
package com.apm.insight.runtime;

import android.content.Context;
import com.apm.insight.entity.Header;
import com.apm.insight.i;
import org.json.JSONObject;

public class f {
    private static final f b = new f(){
        Header a = null;

        @Override
        public Object b(String string2) {
            if (this.a == null) {
                this.a = Header.b((Context)i.g());
            }
            return this.a.f().opt(string2);
        }
    };
    private f a = null;

    f() {
        this(b);
    }

    f(f f2) {
        this.a = f2;
    }

    public Object a(String string2) {
        f f2 = this.a;
        if (f2 != null) {
            return f2.a(string2);
        }
        return null;
    }

    public Object b(String string2) {
        f f2 = this.a;
        if (f2 != null) {
            return f2.b(string2);
        }
        return null;
    }

}

