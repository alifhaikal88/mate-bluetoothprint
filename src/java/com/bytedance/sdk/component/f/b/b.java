/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.bytedance.sdk.component.b.a.a
 *  com.bytedance.sdk.component.b.a.a$a
 *  com.bytedance.sdk.component.b.a.b
 *  com.bytedance.sdk.component.b.a.c
 *  com.bytedance.sdk.component.b.a.f
 *  com.bytedance.sdk.component.b.a.j
 *  com.bytedance.sdk.component.b.a.l
 *  com.bytedance.sdk.component.b.a.l$a
 *  com.bytedance.sdk.component.b.a.n
 *  com.bytedance.sdk.component.b.a.o
 *  com.bytedance.sdk.component.f.a.a
 *  com.bytedance.sdk.component.f.b
 *  com.bytedance.sdk.component.f.d.d
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.net.URLEncoder
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package com.bytedance.sdk.component.f.b;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.a;
import com.bytedance.sdk.component.b.a.f;
import com.bytedance.sdk.component.b.a.g;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.n;
import com.bytedance.sdk.component.b.a.o;
import com.bytedance.sdk.component.f.a.a;
import com.bytedance.sdk.component.f.b.c;
import com.bytedance.sdk.component.f.d.d;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class b
extends c {
    public static final com.bytedance.sdk.component.b.a.a a = new a.a().a().b();
    public static final com.bytedance.sdk.component.b.a.a b = new a.a().b();
    private com.bytedance.sdk.component.b.a.a g = a;
    private boolean h = false;
    private Map<String, String> i = new HashMap();

    public b(j j2) {
        super(j2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public com.bytedance.sdk.component.f.b a() {
        try {
            o o2;
            l.a a2 = new l.a();
            boolean bl = this.h;
            String string = "";
            if (bl) {
                a2.a(this.f);
            } else {
                Set set;
                g.a a3 = new g.a();
                Uri uri = Uri.parse((String)this.f);
                a3.a(uri.getScheme());
                a3.b(uri.getHost());
                String string2 = uri.getEncodedPath();
                if (!TextUtils.isEmpty((CharSequence)string2)) {
                    if (string2.startsWith("/")) {
                        string2 = string2.substring(1);
                    }
                    a3.c(string2);
                }
                if ((set = uri.getQueryParameterNames()) != null && set.size() > 0) {
                    for (String string3 : set) {
                        this.i.put((Object)string3, (Object)uri.getQueryParameter(string3));
                    }
                }
                for (Map.Entry entry : this.i.entrySet()) {
                    String string4 = (String)entry.getKey();
                    String string5 = (String)entry.getValue();
                    if (TextUtils.isEmpty((CharSequence)string4)) continue;
                    String string6 = URLEncoder.encode((String)string4, (String)"UTF-8");
                    if (string5 == null) {
                        string5 = string;
                    }
                    a3.a(string6, URLEncoder.encode((String)string5, (String)"UTF-8"));
                }
                a2.a(a3.b());
            }
            this.a(a2);
            a2.a(this.g);
            a2.a((Object)this.b());
            l l2 = a2.a().b();
            n n2 = this.c.a(l2).a();
            if (n2 == null) return null;
            HashMap hashMap = new HashMap();
            f f2 = n2.g();
            if (f2 != null) {
                for (int i2 = 0; i2 < f2.a(); ++i2) {
                    hashMap.put((Object)f2.a(i2), (Object)f2.b(i2));
                }
            }
            if ((o2 = n2.f()) != null) {
                string = o2.b();
            }
            String string7 = string;
            return new com.bytedance.sdk.component.f.b(n2.d(), n2.c(), n2.e(), (Map)hashMap, string7, n2.b(), n2.a());
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(final a a2) {
        try {
            l.a a3 = new l.a();
            if (this.h) {
                a3.a(this.f);
            } else {
                Set set;
                g.a a4 = new g.a();
                Uri uri = Uri.parse((String)this.f);
                a4.a(uri.getScheme());
                a4.b(uri.getHost());
                String string = uri.getEncodedPath();
                if (!TextUtils.isEmpty((CharSequence)string)) {
                    if (string.startsWith("/")) {
                        string = string.substring(1);
                    }
                    a4.c(string);
                }
                if ((set = uri.getQueryParameterNames()) != null && set.size() > 0) {
                    for (String string2 : set) {
                        this.i.put((Object)string2, (Object)uri.getQueryParameter(string2));
                    }
                }
                for (Map.Entry entry : this.i.entrySet()) {
                    String string3 = (String)entry.getKey();
                    String string4 = (String)entry.getValue();
                    if (TextUtils.isEmpty((CharSequence)string3)) continue;
                    String string5 = URLEncoder.encode((String)string3, (String)"UTF-8");
                    if (string4 == null) {
                        string4 = "";
                    }
                    a4.a(string5, URLEncoder.encode((String)string4, (String)"UTF-8"));
                }
                a3.a(a4.b());
            }
            this.a(a3);
            a3.a(this.g);
            a3.a((Object)this.b());
            l l2 = a3.a().b();
            this.c.a(l2).a(new com.bytedance.sdk.component.b.a.c(){

                public void a(com.bytedance.sdk.component.b.a.b b2, n n2) throws IOException {
                    if (a2 != null) {
                        HashMap hashMap = new HashMap();
                        if (n2 != null) {
                            o o2;
                            f f2 = n2.g();
                            if (f2 != null) {
                                for (int i2 = 0; i2 < f2.a(); ++i2) {
                                    hashMap.put((Object)f2.a(i2), (Object)f2.b(i2));
                                }
                            }
                            String string = (o2 = n2.f()) == null ? "" : o2.b();
                            String string2 = string;
                            com.bytedance.sdk.component.f.b b3 = new com.bytedance.sdk.component.f.b(n2.d(), n2.c(), n2.e(), (Map)hashMap, string2, n2.b(), n2.a());
                            a2.a((c)b.this, b3);
                        }
                    }
                }

                public void a(com.bytedance.sdk.component.b.a.b b2, IOException iOException) {
                    a a22 = a2;
                    if (a22 != null) {
                        a22.a((c)b.this, iOException);
                    }
                }
            });
            return;
        }
        catch (Throwable throwable) {
            if (d.a()) {
                throwable.printStackTrace();
            }
            if (a2 != null) {
                a2.a((c)this, new IOException(throwable.getMessage()));
            }
            return;
        }
    }

    public void a(String string, String string2) {
        if (string == null) {
            d.b((String)"GetExecutor", (String)"name cannot be null !!!");
            return;
        }
        this.i.put((Object)string, (Object)string2);
    }

    public void a(boolean bl) {
        this.h = bl;
    }

}

