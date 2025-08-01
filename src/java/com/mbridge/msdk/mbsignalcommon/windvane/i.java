/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Handler$Callback
 *  android.os.Looper
 *  android.os.Message
 *  android.text.TextUtils
 *  com.mbridge.msdk.mbsignalcommon.base.e
 *  com.mbridge.msdk.mbsignalcommon.c.a
 *  com.mbridge.msdk.mbsignalcommon.c.a$b
 *  com.mbridge.msdk.mbsignalcommon.c.a$b$a
 *  com.mbridge.msdk.mbsignalcommon.c.a$d
 *  com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Method
 *  java.util.HashMap
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.mbridge.msdk.mbsignalcommon.windvane;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.mbridge.msdk.mbsignalcommon.base.e;
import com.mbridge.msdk.mbsignalcommon.c.a;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.a;
import com.mbridge.msdk.mbsignalcommon.windvane.c;
import com.mbridge.msdk.mbsignalcommon.windvane.h;
import com.mbridge.msdk.mbsignalcommon.windvane.j;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class i
implements Handler.Callback,
c {
    protected Pattern a;
    protected String b;
    protected final int c = 1;
    protected Context d;
    protected WindVaneWebView e;
    protected Handler f;

    public i(Context context) {
        this.d = context;
        this.f = new Handler(Looper.getMainLooper(), (Handler.Callback)this);
    }

    @Override
    public final void a(WindVaneWebView windVaneWebView) {
        this.e = windVaneWebView;
    }

    @Override
    public final boolean a(String string) {
        if (j.a(string)) {
            this.a = j.b(string);
            this.b = string;
            return true;
        }
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final void b(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        if (string == null) return;
        a a2 = com.mbridge.msdk.mbsignalcommon.mraid.c.a(this.e, string);
        if (a2 != null) {
            a2.a = this.e;
        } else {
            Matcher matcher = this.a.matcher((CharSequence)string);
            if (!matcher.matches()) return;
            a2 = new a();
            int n2 = matcher.groupCount();
            if (n2 >= 5) {
                a2.f = matcher.group(5);
            }
            if (n2 < 3) return;
            a2.d = matcher.group(1);
            a2.g = matcher.group(2);
            a2.e = matcher.group(3);
            if (e.k != null && e.k.containsKey((Object)a2.e)) {
                a2.e = (String)e.k.get((Object)a2.e);
            }
            a2.a = this.e;
        }
        if (a2 == null) {
            return;
        }
        if (a2.a == null) {
            return;
        }
        Object object = a2.a.getJsObject(a2.d);
        if (object == null) {
            return;
        }
        a.d d2 = com.mbridge.msdk.mbsignalcommon.c.a.a((ClassLoader)this.d.getClassLoader(), (String)object.getClass().getName()).a(a2.e, new Class[]{Object.class, String.class});
        d2.a();
        if (object == null) return;
        try {
            if (!(object instanceof h)) return;
            a2.b = object;
            a2.c = d2;
            a2.b = object;
            Message message = Message.obtain();
            message.what = 1;
            message.obj = a2;
            this.f.sendMessage(message);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        catch (a.b.a a3) {
            a3.printStackTrace();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final boolean handleMessage(Message message) {
        a a2 = (a)message.obj;
        if (a2 == null) {
            return false;
        }
        try {
            if (message.what != 1) {
                return false;
            }
            Object object = a2.b;
            a.d d2 = a2.c;
            Object[] arrobject = new Object[2];
            arrobject[0] = a2;
            String string = TextUtils.isEmpty((CharSequence)a2.f) ? "{}" : a2.f;
            arrobject[1] = string;
            d2.a(object, arrobject);
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }
}

