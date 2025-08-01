/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.SystemClock
 *  android.text.TextUtils
 *  androidx.core.util.Consumer
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.e.r
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.aa
 *  com.applovin.impl.sdk.utils.ab
 *  com.applovin.impl.sdk.utils.i
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassCastException
 *  java.lang.IllegalArgumentException
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.SocketTimeoutException
 *  java.net.UnknownHostException
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.concurrent.Executor
 *  org.json.JSONException
 *  org.json.JSONObject
 *  org.xml.sax.SAXException
 */
package com.applovin.impl.sdk.network;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.util.Consumer;
import com.applovin.impl.sdk.EventServiceImpl;
import com.applovin.impl.sdk.e.r;
import com.applovin.impl.sdk.network.e;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.aa;
import com.applovin.impl.sdk.utils.ab;
import com.applovin.impl.sdk.utils.i;
import com.applovin.impl.sdk.utils.r;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import org.xml.sax.SAXException;

public class b {
    private static final List<String> a = Arrays.asList((Object[])new String[]{"5.0/i", "4.0/ad", "1.0/mediate"});
    private final o b;
    private final y c;
    private final e d;
    private c e;

    public b(o o2) {
        e e2;
        this.b = o2;
        this.c = o2.F();
        this.d = e2 = new e(o2);
        e2.a();
    }

    static /* synthetic */ int a(b b2, Throwable throwable) {
        return b2.a(throwable);
    }

    private int a(Throwable throwable) {
        if (throwable instanceof UnknownHostException) {
            return -1009;
        }
        if (throwable instanceof SocketTimeoutException) {
            return -1001;
        }
        if (throwable instanceof IOException) {
            return -100;
        }
        if (throwable instanceof JSONException) {
            return -104;
        }
        return -1;
    }

    static /* synthetic */ c a(b b2, c c2) {
        b2.e = c2;
        return c2;
    }

    static /* synthetic */ o a(b b2) {
        return b2.b;
    }

    static /* synthetic */ Object a(b b2, String string, Object object) throws JSONException, SAXException, ClassCastException {
        return b2.a(string, object);
    }

    private <T> T a(String string, T t2) throws JSONException, SAXException, ClassCastException {
        if (t2 == null) {
            return (T)string;
        }
        if (string != null) {
            if (string.length() < 3) {
                return t2;
            }
            if (t2 instanceof JSONObject) {
                return (T)new JSONObject(string);
            }
            if (t2 instanceof aa) {
                return (T)ab.a((String)string, (o)this.b);
            }
            if (t2 instanceof String) {
                return (T)string;
            }
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to process response of type '");
                stringBuilder.append(t2.getClass().getName());
                stringBuilder.append("'");
                y2.e("ConnectionManager", stringBuilder.toString());
            }
        }
        return t2;
    }

    private String a(String string) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("#");
        stringBuilder.append(string.hashCode());
        stringBuilder.append(" \"");
        stringBuilder.append(StringUtils.getHostAndPath(string));
        stringBuilder.append("\"");
        return stringBuilder.toString();
    }

    static /* synthetic */ void a(b b2, String string, String string2, int n2, long l2) {
        b2.a(string, string2, n2, l2);
    }

    static /* synthetic */ void a(b b2, String string, String string2, int n2, long l2, Throwable throwable) {
        b2.a(string, string2, n2, l2, throwable);
    }

    private void a(String string, String string2, int n2, long l2) {
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Successful ");
            stringBuilder.append(string);
            stringBuilder.append(" returned ");
            stringBuilder.append(n2);
            stringBuilder.append(" in ");
            stringBuilder.append((float)l2 / 1000.0f);
            stringBuilder.append(" s over ");
            stringBuilder.append(i.f((o)this.b));
            stringBuilder.append(" to ");
            stringBuilder.append(this.a(string2));
            y2.c("ConnectionManager", stringBuilder.toString());
        }
    }

    private void a(String string, String string2, int n2, long l2, Throwable throwable) {
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Failed ");
            stringBuilder.append(string);
            stringBuilder.append(" returned ");
            stringBuilder.append(n2);
            stringBuilder.append(" in ");
            stringBuilder.append((float)l2 / 1000.0f);
            stringBuilder.append(" s over ");
            stringBuilder.append(i.f((o)this.b));
            stringBuilder.append(" to ");
            stringBuilder.append(this.a(string2));
            y2.b("ConnectionManager", stringBuilder.toString(), throwable);
        }
    }

    static /* synthetic */ y b(b b2) {
        return b2.c;
    }

    public c a() {
        return this.e;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public <T> void a(com.applovin.impl.sdk.network.c<T> c2, a a2, d<T> d2) {
        void var19_44;
        long l2;
        String string;
        String string2;
        block27 : {
            boolean bl;
            String string3;
            HashMap hashMap;
            e.b$a b$a2;
            block24 : {
                byte[] arrby;
                byte[] arrby2;
                block26 : {
                    block25 : {
                        byte[] arrby3;
                        int n3;
                        int n2;
                        if (c2 == null) throw new IllegalArgumentException("No request specified");
                        String string4 = c2.a();
                        string = c2.b();
                        if (string4 == null) throw new IllegalArgumentException("No endpoint specified");
                        if (string == null) throw new IllegalArgumentException("No method specified");
                        if (d2 == null) throw new IllegalArgumentException("No callback specified");
                        if (!string4.toLowerCase().startsWith("http")) {
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Requested postback submission to non HTTP endpoint ");
                            stringBuilder.append(string4);
                            stringBuilder.append("; skipping...");
                            String string5 = stringBuilder.toString();
                            y.j("ConnectionManager", string5);
                            d2.a(-900, string5, null);
                            return;
                        }
                        if (((Boolean)this.b.a(com.applovin.impl.sdk.c.b.dx)).booleanValue() && !string4.contains((CharSequence)"https://")) {
                            this.b.F();
                            if (y.a()) {
                                this.b.F().d("ConnectionManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
                            }
                            string4 = string4.replace((CharSequence)"http://", (CharSequence)"https://");
                        }
                        hashMap = new HashMap(2);
                        bl = c2.o();
                        r.a a3 = (Boolean)this.b.a(com.applovin.impl.sdk.c.b.fB) != false ? r.a.a((Integer)this.b.a(com.applovin.impl.sdk.c.b.fy)) : c2.p();
                        long l3 = w.a(this.b);
                        if (c2.c() != null && !c2.c().isEmpty() || c2.i() > 0) {
                            Map<String, String> map = c2.c();
                            Boolean bl2 = (Boolean)this.b.a(com.applovin.impl.sdk.c.b.dM);
                            if (map != null && c2.i() > 0) {
                                map.put((Object)"current_retry_attempt", (Object)String.valueOf((int)c2.i()));
                            }
                            if (bl) {
                                String string6 = w.a(map, (boolean)bl2);
                                String string7 = this.b.ax();
                                o o2 = this.b;
                                String string8 = com.applovin.impl.sdk.utils.r.a(string6, l3, a3, string7, o2);
                                if (StringUtils.isValidString(string6) && TextUtils.isEmpty((CharSequence)string8)) {
                                    hashMap.put((Object)"query", (Object)string6);
                                }
                                string4 = StringUtils.appendQueryParameter(string4, "p", string8);
                            } else {
                                string4 = StringUtils.appendQueryParameters(string4, map, bl2);
                            }
                        }
                        string3 = string4;
                        l2 = SystemClock.elapsedRealtime();
                        Boolean bl3 = StringUtils.endsWith(StringUtils.getHostAndPath(string3), a);
                        if (y.a()) {
                            y y2 = this.c;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("Sending ");
                            stringBuilder.append(string);
                            stringBuilder.append(" request to id=#");
                            stringBuilder.append(string3.hashCode());
                            stringBuilder.append(" \"");
                            String string9 = bl3 != false ? string3 : StringUtils.getHostAndPath(string3);
                            stringBuilder.append(string9);
                            stringBuilder.append("\"...");
                            y2.c("ConnectionManager", stringBuilder.toString());
                        }
                        b$a2 = new e.b$a().a(string3).b(string).a(c2.d()).a(c2.j());
                        if (c2.e() == null) break block24;
                        if (bl) {
                            String string10;
                            o o3;
                            String string11 = c2.e().toString();
                            arrby3 = com.applovin.impl.sdk.utils.r.b(string11, l3, a3, string10 = this.b.ax(), o3 = this.b);
                            if (arrby3 == null) {
                                hashMap.put((Object)"body", (Object)c2.e().toString());
                            }
                        } else {
                            arrby3 = c2.e().toString().getBytes("UTF-8");
                        }
                        arrby = arrby3;
                        if (bl && a3 == r.a.c || !c2.r() || arrby == null || (n2 = arrby.length) <= (n3 = ((Integer)this.b.a(com.applovin.impl.sdk.c.b.fV)).intValue())) break block25;
                        {
                            catch (Throwable throwable) {
                                string2 = string3;
                                break block27;
                            }
                        }
                        try {
                            arrby2 = w.b(arrby);
                            break block26;
                        }
                        catch (Throwable throwable) {
                            if (y.a()) {
                                y y3 = this.c;
                                StringBuilder stringBuilder = new StringBuilder();
                                stringBuilder.append("Failed to gzip POST body for request ");
                                stringBuilder.append(this.a(string3));
                                y3.b("ConnectionManager", stringBuilder.toString(), throwable);
                            }
                            s s2 = this.b.ag();
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append("gzip:");
                            stringBuilder.append(StringUtils.getHost(string3));
                            s2.a("ConnectionManager", stringBuilder.toString(), throwable);
                        }
                    }
                    arrby2 = null;
                }
                b$a2.a("Content-Type", "application/json; charset=utf-8");
                if (c2.r() && arrby2 != null) {
                    b$a2.a("Content-Encoding", "gzip");
                    b$a2.a(arrby2);
                } else if (arrby != null) {
                    b$a2.a(arrby);
                }
            }
            if (!hashMap.isEmpty()) {
                hashMap.put((Object)"request", (Object)StringUtils.getHostAndPath(string3));
                this.b.x().trackEvent("ref", (Map<String, String>)hashMap);
            }
            e e2 = this.d;
            T t2 = c2.g();
            string2 = string3;
            try {
                b b2 = new b(string3, c2, string, t2, bl, a2, d2);
                e2.a(b$a2.a(b2).a(this.b.G().b()).a());
                return;
            }
            catch (Throwable throwable) {}
        }
        long l4 = SystemClock.elapsedRealtime() - l2;
        this.a(string, string2, 0, l4, (Throwable)var19_44);
        d2.a(0, var19_44.getMessage(), null);
    }

    public static class a {
        private long a;
        private long b;

        private void a(long l2) {
            this.a = l2;
        }

        static /* synthetic */ void a(a a2, long l2) {
            a2.a(l2);
        }

        private void b(long l2) {
            this.b = l2;
        }

        static /* synthetic */ void b(a a2, long l2) {
            a2.b(l2);
        }

        public long a() {
            return this.a;
        }

        public long b() {
            return this.b;
        }
    }

    private class b<T>
    implements Consumer<e.c> {
        private final String b;
        private final com.applovin.impl.sdk.network.c<T> c;
        private final String d;
        private final T e;
        private final boolean f;
        private final a g;
        private final d<T> h;

        private b(String string, com.applovin.impl.sdk.network.c<T> c2, String string2, T t2, boolean bl, a a2, d<T> d2) {
            this.b = string;
            this.c = c2;
            this.d = string2;
            this.e = t2;
            this.f = bl;
            this.g = a2;
            this.h = d2;
        }

        /*
         * Exception decompiling
         */
        public void a(e.c var1) {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
            // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
            // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
            // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
            // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
            // org.benf.cfr.reader.b.a(Driver.java:128)
            // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
            // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
            // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
            // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
            // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
            // java.lang.Thread.run(Thread.java:929)
            throw new IllegalStateException("Decompilation failed");
        }

        public /* synthetic */ void accept(Object object) {
            this.a((e.c)object);
        }
    }

    public static class c {
        private final long a = System.currentTimeMillis();
        private final String b;
        private final long c;
        private final long d;

        public c(String string, long l2, long l3) {
            this.b = string;
            this.c = l2;
            this.d = l3;
        }

        public long a() {
            return this.a;
        }

        protected boolean a(Object object) {
            return object instanceof c;
        }

        public String b() {
            return this.b;
        }

        public long c() {
            return this.c;
        }

        public long d() {
            return this.d;
        }

        public boolean equals(Object object) {
            if (object == this) {
                return true;
            }
            if (!(object instanceof c)) {
                return false;
            }
            c c2 = (c)object;
            if (!c2.a(this)) {
                return false;
            }
            if (this.a() != c2.a()) {
                return false;
            }
            if (this.c() != c2.c()) {
                return false;
            }
            if (this.d() != c2.d()) {
                return false;
            }
            String string = this.b();
            String string2 = c2.b();
            return !(string == null ? string2 != null : !string.equals((Object)string2));
        }

        public int hashCode() {
            long l2 = this.a();
            int n2 = 59 + (int)(l2 ^ l2 >>> 32);
            long l3 = this.c();
            int n3 = n2 * 59 + (int)(l3 ^ l3 >>> 32);
            long l4 = this.d();
            int n4 = n3 * 59 + (int)(l4 ^ l4 >>> 32);
            String string = this.b();
            int n5 = n4 * 59;
            int n6 = string == null ? 43 : string.hashCode();
            return n5 + n6;
        }

        public String toString() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ConnectionManager.RequestMeasurement(timestampMillis=");
            stringBuilder.append(this.a());
            stringBuilder.append(", urlHostAndPathString=");
            stringBuilder.append(this.b());
            stringBuilder.append(", responseSizeBytes=");
            stringBuilder.append(this.c());
            stringBuilder.append(", connectionTimeMillis=");
            stringBuilder.append(this.d());
            stringBuilder.append(")");
            return stringBuilder.toString();
        }
    }

}

