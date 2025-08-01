/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.CharSequence
 *  java.lang.CloneNotSupportedException
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  java.util.concurrent.TimeUnit
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.bytedance.sdk.component.b.a.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.a.a.f;
import com.bytedance.sdk.component.b.a.b;
import com.bytedance.sdk.component.b.a.c;
import com.bytedance.sdk.component.b.a.d;
import com.bytedance.sdk.component.b.a.g;
import com.bytedance.sdk.component.b.a.h;
import com.bytedance.sdk.component.b.a.i;
import com.bytedance.sdk.component.b.a.j;
import com.bytedance.sdk.component.b.a.l;
import com.bytedance.sdk.component.b.a.m;
import com.bytedance.sdk.component.b.a.n;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

public class a
implements b {
    l a;
    d b;
    private AtomicBoolean c = new AtomicBoolean(false);

    a(l l2, d d2) {
        this.a = l2;
        this.b = d2;
    }

    private boolean a(m m2) {
        if (m2 != null) {
            l l2 = this.a;
            if (l2 == null) {
                return false;
            }
            if (!"POST".equalsIgnoreCase(l2.c())) {
                return false;
            }
            if (m2.f != m.a.b) {
                return false;
            }
            if (m2.e != null) {
                return m2.e.length > 0;
            }
        }
        return false;
    }

    private boolean b(m m2) {
        if (m2 != null) {
            l l2 = this.a;
            if (l2 == null) {
                return false;
            }
            if (!"POST".equalsIgnoreCase(l2.c())) {
                return false;
            }
            if (m2.f != m.a.a) {
                return false;
            }
            return !TextUtils.isEmpty((CharSequence)m2.d);
        }
        return false;
    }

    private boolean c() {
        if (this.a.d() == null) {
            return false;
        }
        return this.a.d().containsKey((Object)"Content-Type");
    }

    @Override
    public n a() throws IOException {
        this.b.c().remove((Object)this);
        this.b.d().add((Object)this);
        if (this.b.c().size() + this.b.d().size() <= this.b.a() && !this.c.get()) {
            try {
                if (this.a.a != null && this.a.a.a != null && this.a.a.a.size() > 0) {
                    ArrayList arrayList = new ArrayList(this.a.a.a);
                    arrayList.add((Object)new h(){

                        @Override
                        public n a(h.a a2) throws IOException {
                            return a.this.a(a2.a());
                        }
                    });
                    return ((h)arrayList.get(0)).a(new com.bytedance.sdk.component.b.a.a.a.b((List<h>)arrayList, this.a));
                }
                n n2 = this.a(this.a);
                return n2;
            }
            catch (Throwable throwable) {
                throw new IOException(throwable.getMessage());
            }
        }
        this.b.d().remove((Object)this);
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public n a(l l2) throws IOException {
        Throwable throwable2222;
        block19 : {
            HttpURLConnection httpURLConnection;
            block18 : {
                httpURLConnection = (HttpURLConnection)new URL(l2.b().a().toString()).openConnection();
                if (l2.d() != null && l2.d().size() > 0) {
                    for (Map.Entry entry : l2.d().entrySet()) {
                        for (String string : (List)entry.getValue()) {
                            httpURLConnection.addRequestProperty((String)entry.getKey(), string);
                        }
                    }
                }
                if (l2.a != null) {
                    if (l2.a.c != null) {
                        httpURLConnection.setConnectTimeout((int)l2.a.c.toMillis(l2.a.b));
                    }
                    if (l2.a.c != null) {
                        httpURLConnection.setReadTimeout((int)l2.a.e.toMillis(l2.a.d));
                    }
                }
                if (l2.f() == null) {
                    httpURLConnection.setRequestMethod("GET");
                } else {
                    if (!this.c() && l2.f().c != null) {
                        httpURLConnection.addRequestProperty("Content-Type", l2.f().c.a());
                    }
                    httpURLConnection.setRequestMethod(l2.c());
                    if ("POST".equalsIgnoreCase(l2.c())) {
                        OutputStream outputStream = httpURLConnection.getOutputStream();
                        if (this.a(l2.f())) {
                            outputStream.write(l2.f().e);
                        } else if (this.b(l2.f())) {
                            outputStream.write(l2.f().d.getBytes());
                        }
                        outputStream.flush();
                        outputStream.close();
                    }
                }
                httpURLConnection.connect();
                httpURLConnection.getResponseCode();
                if (!this.c.get()) break block18;
                httpURLConnection.disconnect();
                this.b.d().remove((Object)this);
                return null;
            }
            f f2 = new f(httpURLConnection, l2);
            this.b.d().remove((Object)this);
            return f2;
            {
                catch (Throwable throwable2222) {
                    break block19;
                }
                catch (Exception exception) {}
                {
                    throw new IOException(exception.getMessage());
                }
            }
        }
        this.b.d().remove((Object)this);
        throw throwable2222;
    }

    @Override
    public void a(final c c2) {
        this.b.b().submit(new Runnable(){

            /*
             * Enabled aggressive block sorting
             * Enabled unnecessary exception pruning
             * Enabled aggressive exception aggregation
             */
            public void run() {
                try {
                    n n2 = a.this.a();
                    if (n2 == null) {
                        c2.a((b)a.this, new IOException("response is null"));
                        return;
                    }
                    c2.a((b)a.this, n2);
                    return;
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                    c2.a((b)a.this, iOException);
                    return;
                }
            }
        });
    }

    public b b() {
        return new a(this.a, this.b);
    }

    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        return this.b();
    }

}

