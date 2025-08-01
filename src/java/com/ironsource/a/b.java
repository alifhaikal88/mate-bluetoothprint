/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.net.Uri$Builder
 *  android.util.Log
 *  com.ironsource.a.a
 *  com.ironsource.d.b
 *  com.ironsource.d.b$a
 *  com.ironsource.d.b$a$a
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.security.InvalidParameterException
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 */
package com.ironsource.a;

import android.net.Uri;
import android.util.Log;
import com.ironsource.a.a;
import com.ironsource.a.c;
import com.ironsource.a.d;
import com.ironsource.d.b;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class b {
    a a;
    private c b;
    private d c;
    private ExecutorService d;

    public b(a a2, c c2) {
        if (a2 != null) {
            if (a2.d != null) {
                this.a = a2;
                this.b = c2;
                this.c = a2.d;
                this.d = Executors.newSingleThreadExecutor();
                return;
            }
            throw new InvalidParameterException("Null formatter not supported ");
        }
        throw new InvalidParameterException("Null configuration not supported ");
    }

    private static void a(Map<String, Object> map, Map<String, Object> map2) {
        try {
            map.putAll(map2);
        }
        catch (Exception exception) {}
    }

    void a(String string) {
        if (this.a.e) {
            Log.d((String)"EventsTracker", (String)string);
        }
    }

    public final void a(String string, Map<String, Object> map) {
        Locale locale = Locale.ENGLISH;
        Object[] arrobject = new Object[]{string, map.toString()};
        this.a(String.format((Locale)locale, (String)"%s %s", (Object[])arrobject));
        if (!this.a.b) {
            return;
        }
        if (string.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put((Object)"eventname", (Object)string);
        b.a((Map<String, Object>)hashMap, this.b.a());
        b.a((Map<String, Object>)hashMap, map);
        String string2 = this.c.a((Map<String, Object>)hashMap);
        this.d.submit(new Runnable(this, string2){
            private /* synthetic */ String a;
            private /* synthetic */ b b;
            {
                this.b = b2;
                this.a = string;
            }

            public final void run() {
                try {
                    com.ironsource.d.c c2 = new com.ironsource.d.c();
                    ArrayList arrayList = new ArrayList((Collection)this.b.a.f);
                    if ("POST".equals((Object)this.b.a.c)) {
                        c2 = com.ironsource.d.b.a((String)this.b.a.a, (String)this.a, (List)arrayList);
                    } else if ("GET".equals((Object)this.b.a.c)) {
                        String string = this.b.a.a;
                        String string2 = this.a;
                        Uri uri = Uri.parse((String)string).buildUpon().encodedQuery(string2).build();
                        b.a.a a2 = new b.a.a();
                        a2.b = uri.toString();
                        a2.d = string2;
                        a2.c = "GET";
                        a2.a((List)arrayList);
                        c2 = com.ironsource.d.b.a((b.a)a2.a());
                    }
                    b b2 = this.b;
                    StringBuilder stringBuilder = new StringBuilder("response status code: ");
                    stringBuilder.append(c2.a);
                    b2.a(stringBuilder.toString());
                    return;
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return;
                }
            }
        });
    }

}

