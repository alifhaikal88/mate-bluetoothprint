/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  android.text.TextUtils
 *  com.applovin.exoplayer2.common.a.u
 *  com.applovin.exoplayer2.k.i
 *  com.applovin.exoplayer2.k.k
 *  com.applovin.exoplayer2.k.t
 *  com.applovin.exoplayer2.k.t$b
 *  com.applovin.exoplayer2.k.t$e
 *  com.applovin.exoplayer2.k.z
 *  java.io.Closeable
 *  java.io.InputStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 */
package com.applovin.exoplayer2.d;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.a.u;
import com.applovin.exoplayer2.d.m;
import com.applovin.exoplayer2.d.r;
import com.applovin.exoplayer2.d.s;
import com.applovin.exoplayer2.h;
import com.applovin.exoplayer2.k.i;
import com.applovin.exoplayer2.k.k;
import com.applovin.exoplayer2.k.l;
import com.applovin.exoplayer2.k.t;
import com.applovin.exoplayer2.k.z;
import com.applovin.exoplayer2.l.a;
import com.applovin.exoplayer2.l.ai;
import java.io.Closeable;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class p
implements r {
    private final t.b a;
    private final String b;
    private final boolean c;
    private final Map<String, String> d;

    public p(String string, boolean bl, t.b b2) {
        boolean bl2 = !bl || !TextUtils.isEmpty((CharSequence)string);
        a.a(bl2);
        this.a = b2;
        this.b = string;
        this.c = bl;
        this.d = new HashMap();
    }

    private static String a(t.e e2, int n2) {
        List list;
        boolean bl = (e2.d == 307 || e2.d == 308) && n2 < 5;
        if (!bl) {
            return null;
        }
        Map map = e2.f;
        if (map != null && (list = (List)map.get((Object)"Location")) != null && !list.isEmpty()) {
            return (String)list.get(0);
        }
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
    private static byte[] a(t.b b2, String string, byte[] arrby, Map<String, String> map) throws s {
        z z2 = new z((i)b2.c());
        l l2 = new l.a().a(string).a(map).a(2).a(arrby).b(1).a();
        int n2 = 0;
        l l3 = l2;
        do {
            k k2 = new k((i)z2, l3);
            {
                catch (Exception exception) {
                    s s2 = new s(l2, a.b(z2.e()), (Map<String, List<String>>)z2.b(), z2.d(), exception);
                    throw s2;
                }
            }
            byte[] arrby2 = ai.a((InputStream)k2);
            ai.a((Closeable)k2);
            return arrby2;
            {
                Throwable throwable22;
                block12 : {
                    String string2;
                    catch (Throwable throwable22) {
                        break block12;
                    }
                    catch (t.e e2) {}
                    {
                        string2 = p.a(e2, n2);
                        if (string2 == null) throw e2;
                    }
                    ++n2;
                    {
                        l3 = l3.b().a(string2).a();
                    }
                    ai.a((Closeable)k2);
                    continue;
                }
                ai.a((Closeable)k2);
                throw throwable22;
            }
            break;
        } while (true);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string, String string2) {
        Map<String, String> map;
        a.b(string);
        a.b(string2);
        Map<String, String> map2 = map = this.d;
        synchronized (map2) {
            this.d.put((Object)string, (Object)string2);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public byte[] a(UUID uUID, m.a a2) throws s {
        Map<String, String> map;
        String string = a2.b();
        if (this.c || TextUtils.isEmpty((CharSequence)string)) {
            string = this.b;
        }
        if (TextUtils.isEmpty((CharSequence)string)) {
            s s2 = new s(new l.a().a(Uri.EMPTY).a(), Uri.EMPTY, (Map<String, List<String>>)u.a(), 0L, (Throwable)new IllegalStateException("No license URL"));
            throw s2;
        }
        HashMap hashMap = new HashMap();
        String string2 = h.e.equals((Object)uUID) ? "text/xml" : (h.c.equals((Object)uUID) ? "application/json" : "application/octet-stream");
        hashMap.put((Object)"Content-Type", (Object)string2);
        if (h.e.equals((Object)uUID)) {
            hashMap.put((Object)"SOAPAction", (Object)"http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        Map<String, String> map2 = map = this.d;
        synchronized (map2) {
            hashMap.putAll(this.d);
            return p.a(this.a, string, a2.a(), (Map<String, String>)hashMap);
        }
    }

    @Override
    public byte[] a(UUID uUID, m.d d2) throws s {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(d2.b());
        stringBuilder.append("&signedRequest=");
        stringBuilder.append(ai.a(d2.a()));
        String string = stringBuilder.toString();
        return p.a(this.a, string, null, (Map<String, String>)Collections.emptyMap());
    }
}

