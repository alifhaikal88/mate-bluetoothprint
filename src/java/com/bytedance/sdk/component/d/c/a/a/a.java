/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Log
 *  com.bytedance.sdk.component.d.c.a.a.c
 *  com.bytedance.sdk.component.d.c.a.a.d
 *  com.bytedance.sdk.component.d.c.c.b
 *  java.io.BufferedWriter
 *  java.io.Closeable
 *  java.io.EOFException
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.FilterOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.Writer
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.IllegalArgumentException
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.lang.Void
 *  java.nio.charset.Charset
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Future
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.bytedance.sdk.component.d.c.a.a;

import android.util.Log;
import com.bytedance.sdk.component.d.c.a.a.d;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class a
implements Closeable {
    static final Pattern a = Pattern.compile((String)"[a-z0-9_-]{1,120}");
    public static final OutputStream c = new OutputStream(){

        public void write(int n2) throws IOException {
        }
    };
    final ExecutorService b;
    private final File d;
    private final File e;
    private final File f;
    private final File g;
    private final int h;
    private long i;
    private final int j;
    private long k = 0L;
    private Writer l;
    private final LinkedHashMap<String, b> m = new LinkedHashMap(0, 0.75f, true);
    private int n;
    private long o = -1L;
    private long p = 0L;
    private final Callable<Void> q = new Callable<Void>(){

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public Void a() throws Exception {
            a a2;
            a a3 = a2 = a.this;
            synchronized (a3) {
                if (a.this.l == null) {
                    return null;
                }
                a.this.h();
                if (a.this.f()) {
                    a.this.e();
                    a.this.n = 0;
                }
                return null;
            }
        }

        public /* synthetic */ Object call() throws Exception {
            return this.a();
        }
    };

    private a(File file, int n2, int n3, long l2, ExecutorService executorService) {
        this.d = file;
        this.h = n2;
        this.e = new File(file, "journal");
        this.f = new File(file, "journal.tmp");
        this.g = new File(file, "journal.bkp");
        this.j = n3;
        this.i = l2;
        this.b = executorService;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private a a(String string, long l2) throws IOException {
        a a2 = this;
        synchronized (a2) {
            long l3;
            this.g();
            this.e(string);
            b b2 = (b)this.m.get((Object)string);
            if (l2 != -1L && (b2 == null || (l3 = b2.f) != l2)) {
                return null;
            }
            if (b2 == null) {
                b2 = new b(string);
                this.m.put((Object)string, (Object)b2);
            } else {
                a a3 = b2.e;
                if (a3 != null) {
                    return null;
                }
            }
            a a4 = new a(b2);
            b2.e = a4;
            Writer writer = this.l;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("DIRTY ");
            stringBuilder.append(string);
            stringBuilder.append('\n');
            writer.write(stringBuilder.toString());
            this.l.flush();
            return a4;
        }
    }

    public static a a(File file, int n2, int n3, long l2, ExecutorService executorService) throws IOException {
        if (l2 > 0L) {
            if (n3 > 0) {
                File file2 = new File(file, "journal.bkp");
                if (file2.exists()) {
                    File file3 = new File(file, "journal");
                    if (file3.exists()) {
                        file2.delete();
                    } else {
                        a.a(file2, file3, false);
                    }
                }
                a a2 = new a(file, n2, n3, l2, executorService);
                if (a2.e.exists()) {
                    try {
                        a2.c();
                        a2.d();
                        return a2;
                    }
                    catch (IOException iOException) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((Object)file);
                        stringBuilder.append(" is corrupt: ");
                        stringBuilder.append(iOException.getMessage());
                        stringBuilder.append(", removing");
                        Log.w((String)"DiskLruCache ", (String)stringBuilder.toString());
                        a2.b();
                    }
                }
                file.mkdirs();
                a a3 = new a(file, n2, n3, l2, executorService);
                a3.e();
                return a3;
            }
            throw new IllegalArgumentException("valueCount <= 0");
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(a var1_1, boolean var2_2) throws IOException {
        var38_3 = this;
        synchronized (var38_3) {
            block17 : {
                var4_4 = a.a(var1_1);
                if (b.a(var4_4) != var1_1) throw new IllegalStateException();
                var5_5 = 0;
                if (var2_2) {
                    var6_6 = b.d(var4_4);
                    var5_5 = 0;
                    if (!var6_6) {
                        var33_7 = 0;
                        do {
                            var34_8 = this.j;
                            var5_5 = 0;
                            if (var33_7 >= var34_8) break block17;
                            if (!a.b(var1_1)[var33_7]) break;
                            if (!var4_4.b(var33_7).exists()) {
                                var1_1.b();
                                return;
                            }
                            ++var33_7;
                        } while (true);
                        var1_1.b();
                        var35_9 = new StringBuilder();
                        var35_9.append("Newly created entry didn't create value for index ");
                        var35_9.append(var33_7);
                        throw new IllegalStateException(var35_9.toString());
                    }
                }
            }
lbl28: // 2 sources:
            do {
                if (var5_5 < this.j) {
                    var26_10 = var4_4.b(var5_5);
                    if (var2_2) {
                        if (var26_10.exists()) {
                            var27_11 = var4_4.a(var5_5);
                            var26_10.renameTo(var27_11);
                            var29_12 = b.b(var4_4)[var5_5];
                            b.b((b)var4_4)[var5_5] = var31_13 = var27_11.length();
                            this.k = var31_13 + (this.k - var29_12);
                        }
                    } else {
                        a.a(var26_10);
                    }
                    break;
                }
                this.n = 1 + this.n;
                b.a(var4_4, null);
                if (var2_2 | b.d(var4_4)) {
                    b.a(var4_4, true);
                    var16_14 = this.l;
                    var17_15 = new StringBuilder();
                    var17_15.append("CLEAN ");
                    var17_15.append(b.c(var4_4));
                    var17_15.append(var4_4.a());
                    var17_15.append('\n');
                    var16_14.write(var17_15.toString());
                    if (var2_2) {
                        var22_16 = this.p;
                        this.p = 1L + var22_16;
                        b.a(var4_4, var22_16);
                    }
                } else {
                    this.m.remove((Object)b.c(var4_4));
                    var9_17 = this.l;
                    var10_18 = new StringBuilder();
                    var10_18.append("REMOVE ");
                    var10_18.append(b.c(var4_4));
                    var10_18.append('\n');
                    var9_17.write(var10_18.toString());
                }
                this.l.flush();
                if (this.k <= this.i) {
                    if (this.f() == false) return;
                }
                this.b.submit(this.q);
                return;
                break;
            } while (true);
            ++var5_5;
            ** continue;
        }
    }

    private static void a(File file) throws IOException {
        if (file.exists()) {
            if (file.delete()) {
                return;
            }
            throw new IOException();
        }
    }

    private static void a(File file, File file2, boolean bl) throws IOException {
        if (bl) {
            a.a(file2);
        }
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException();
    }

    /*
     * Loose catch block
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void c() throws IOException {
        String string4;
        String string;
        String string3;
        com.bytedance.sdk.component.d.c.a.a.c c2;
        String string2;
        block8 : {
            boolean bl;
            c2 = new com.bytedance.sdk.component.d.c.a.a.c((InputStream)new FileInputStream(this.e), d.a);
            string4 = c2.a();
            string3 = c2.a();
            String string5 = c2.a();
            string = c2.a();
            string2 = c2.a();
            if (!"libcore.io.DiskLruCache".equals((Object)string4) || !"1".equals((Object)string3) || !Integer.toString((int)this.h).equals((Object)string5) || !Integer.toString((int)this.j).equals((Object)string) || !(bl = "".equals((Object)string2))) break block8;
            int n2 = 0;
            do {
                this.d(c2.a());
                ++n2;
            } while (true);
            catch (EOFException eOFException) {
                block9 : {
                    this.n = n2 - this.m.size();
                    if (c2.b()) {
                        this.e();
                        break block9;
                    }
                    this.l = new BufferedWriter((Writer)new OutputStreamWriter((OutputStream)new FileOutputStream(this.e, true), d.a));
                }
                com.bytedance.sdk.component.d.c.c.b.a((Closeable)c2);
                return;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unexpected journal header: [");
        stringBuilder.append(string4);
        stringBuilder.append(", ");
        stringBuilder.append(string3);
        stringBuilder.append(", ");
        stringBuilder.append(string);
        stringBuilder.append(", ");
        stringBuilder.append(string2);
        stringBuilder.append("]");
        throw new IOException(stringBuilder.toString());
        {
            catch (Throwable throwable) {
                com.bytedance.sdk.component.d.c.c.b.a((Closeable)c2);
                throw throwable;
            }
        }
    }

    private void d() throws IOException {
        a.a(this.f);
        Iterator iterator = this.m.values().iterator();
        while (iterator.hasNext()) {
            int n2;
            b b2 = (b)iterator.next();
            a a2 = b2.e;
            if (a2 == null) {
                for (n2 = 0; n2 < this.j; ++n2) {
                    this.k += b2.c[n2];
                }
                continue;
            }
            b2.e = null;
            while (n2 < this.j) {
                a.a(b2.a(n2));
                a.a(b2.b(n2));
                ++n2;
            }
            iterator.remove();
        }
    }

    private void d(String string) throws IOException {
        int n2 = string.indexOf(32);
        if (n2 != -1) {
            b b2;
            String string2;
            int n3 = n2 + 1;
            int n4 = string.indexOf(32, n3);
            if (n4 == -1) {
                string2 = string.substring(n3);
                if (n2 == 6 && string.startsWith("REMOVE")) {
                    this.m.remove((Object)string2);
                    return;
                }
            } else {
                string2 = string.substring(n3, n4);
            }
            if ((b2 = (b)this.m.get((Object)string2)) == null) {
                b2 = new b(string2);
                this.m.put((Object)string2, (Object)b2);
            }
            if (n4 != -1 && n2 == 5 && string.startsWith("CLEAN")) {
                String[] arrstring = string.substring(n4 + 1).split(" ");
                b2.d = true;
                b2.e = null;
                b2.a(arrstring);
                return;
            }
            if (n4 == -1 && n2 == 5 && string.startsWith("DIRTY")) {
                b2.e = new a(b2);
                return;
            }
            if (n4 == -1 && n2 == 4 && string.startsWith("READ")) {
                return;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected journal line: ");
            stringBuilder.append(string);
            throw new IOException(stringBuilder.toString());
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unexpected journal line: ");
        stringBuilder.append(string);
        throw new IOException(stringBuilder.toString());
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    private void e() throws IOException {
        a2 = this;
        // MONITORENTER : a2
        writer = this.l;
        if (writer != null) {
            writer.close();
        }
        bufferedWriter = new BufferedWriter((Writer)new OutputStreamWriter((OutputStream)new FileOutputStream(this.f), d.a));
        bufferedWriter.write("libcore.io.DiskLruCache");
        bufferedWriter.write("\n");
        bufferedWriter.write("1");
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString((int)this.h));
        bufferedWriter.write("\n");
        bufferedWriter.write(Integer.toString((int)this.j));
        bufferedWriter.write("\n");
        bufferedWriter.write("\n");
        var5_4 = this.m.values().iterator();
        {
            catch (Throwable throwable) {
                bufferedWriter.close();
                throw throwable;
            }
            while (var5_4.hasNext()) {
                b2 = (b)var5_4.next();
                if (b.a(b2) != null) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("DIRTY ");
                    stringBuilder.append(b.c(b2));
                    stringBuilder.append('\n');
                    bufferedWriter.write(stringBuilder.toString());
                    continue;
                }
                stringBuilder = new StringBuilder();
                stringBuilder.append("CLEAN ");
                stringBuilder.append(b.c(b2));
                stringBuilder.append(b2.a());
                stringBuilder.append('\n');
                bufferedWriter.write(stringBuilder.toString());
            }
            ** try [egrp 2[TRYBLOCK] [6 : 270->362)] { 
lbl40: // 1 sources:
            bufferedWriter.close();
            if (this.e.exists()) {
                a.a(this.e, this.g, true);
            }
            a.a(this.f, this.e, false);
            this.g.delete();
            this.l = new BufferedWriter((Writer)new OutputStreamWriter((OutputStream)new FileOutputStream(this.e, true), d.a));
            // MONITOREXIT : a2
            return;
        }
lbl48: // 2 sources:
        catch (Throwable throwable) {
            // MONITOREXIT : a2
            throw throwable;
        }
    }

    private void e(String string) {
        if (a.matcher((CharSequence)string).matches()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("keys must match regex [a-z0-9_-]{1,120}: \"");
        stringBuilder.append(string);
        stringBuilder.append("\"");
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    private boolean f() {
        int n2 = this.n;
        return n2 >= 2000 && n2 >= this.m.size();
    }

    private void g() {
        if (this.l != null) {
            return;
        }
        throw new IllegalStateException("cache is closed");
    }

    private void h() throws IOException {
        long l2 = this.i;
        long l3 = this.o;
        if (l3 >= 0L) {
            l2 = l3;
        }
        while (this.k > l2) {
            this.c((String)((Map.Entry)this.m.entrySet().iterator().next()).getKey());
        }
        this.o = -1L;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Converted monitor instructions to comments
     * Lifted jumps to return sites
     */
    public c a(String var1_1) throws IOException {
        block12 : {
            block11 : {
                var17_2 = this;
                // MONITORENTER : var17_2
                this.g();
                this.e(var1_1);
                var3_3 = (b)this.m.get((Object)var1_1);
                if (var3_3 != null) break block11;
                // MONITOREXIT : var17_2
                return null;
            }
            var4_4 = b.d(var3_3);
            if (var4_4) break block12;
            // MONITOREXIT : var17_2
            return null;
        }
        var5_5 = new InputStream[this.j];
        var7_7 = 0;
        do {
            var8_8 = this.j;
            var6_6 = 0;
            if (var7_7 >= var8_8) ** break;
            var5_5[var7_7] = new FileInputStream(var3_3.a(var7_7));
            ++var7_7;
        } while (true);
        {
            catch (FileNotFoundException v0) {}
        }
        this.n = 1 + this.n;
        var9_9 = this.l;
        var10_10 = new StringBuilder();
        var10_10.append("READ ");
        var10_10.append(var1_1);
        var10_10.append('\n');
        var9_9.append((CharSequence)var10_10.toString());
        if (this.f()) {
            this.b.submit(this.q);
        }
        var15_11 = new c(var1_1, b.e(var3_3), var5_5, b.b(var3_3));
        // MONITOREXIT : var17_2
        return var15_11;
        {
            for (var6_6 = 0; var6_6 < this.j && var5_5[var6_6] != null; ++var6_6) {
                com.bytedance.sdk.component.d.c.c.b.a((Closeable)var5_5[var6_6]);
            }
            // MONITOREXIT : var17_2
            return null;
        }
    }

    public void a() throws IOException {
        a a2 = this;
        synchronized (a2) {
            this.g();
            this.h();
            this.l.flush();
            return;
        }
    }

    public a b(String string) throws IOException {
        return this.a(string, -1L);
    }

    public void b() throws IOException {
        this.close();
        d.a((File)this.d);
    }

    public boolean c(String string) throws IOException {
        a a2 = this;
        synchronized (a2) {
            block9 : {
                this.g();
                this.e(string);
                b b2 = (b)this.m.get((Object)string);
                if (b2 == null) break block9;
                a a3 = b2.e;
                int n2 = 0;
                if (a3 != null) break block9;
                do {
                    if (n2 >= this.j) break;
                    File file = b2.a(n2);
                    if (file.exists() && !file.delete()) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("failed to delete ");
                        stringBuilder.append((Object)file);
                        throw new IOException(stringBuilder.toString());
                    }
                    this.k -= b2.c[n2];
                    b.b((b)b2)[n2] = 0L;
                    ++n2;
                } while (true);
                try {
                    this.n = 1 + this.n;
                    Writer writer = this.l;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("REMOVE ");
                    stringBuilder.append(string);
                    stringBuilder.append('\n');
                    writer.append((CharSequence)stringBuilder.toString());
                    this.m.remove((Object)string);
                    if (this.f()) {
                        this.b.submit(this.q);
                    }
                    return true;
                }
                catch (Throwable throwable) {}
                {
                    throw throwable;
                }
            }
            return false;
        }
    }

    public void close() throws IOException {
        a a2 = this;
        synchronized (a2) {
            block5 : {
                Writer writer = this.l;
                if (writer != null) break block5;
                return;
            }
            try {
                for (b b2 : new ArrayList(this.m.values())) {
                    if (b2.e == null) continue;
                    b2.e.b();
                }
                this.h();
                this.l.close();
                this.l = null;
                return;
            }
            catch (Throwable throwable) {
                throw throwable;
            }
        }
    }

    public final class com.bytedance.sdk.component.d.c.a.a.a$a {
        private final b b;
        private final boolean[] c;
        private boolean d;
        private boolean e;

        private com.bytedance.sdk.component.d.c.a.a.a$a(b b2) {
            this.b = b2;
            boolean[] arrbl = b2.d ? null : new boolean[a.this.j];
            this.c = arrbl;
        }

        static /* synthetic */ b a(com.bytedance.sdk.component.d.c.a.a.a$a a2) {
            return a2.b;
        }

        static /* synthetic */ boolean[] b(com.bytedance.sdk.component.d.c.a.a.a$a a2) {
            return a2.c;
        }

        /*
         * Exception decompiling
         */
        public OutputStream a(int var1) throws IOException {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl50 : NEW : trying to set 1 previously set to 0
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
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

        public void a() throws IOException {
            if (this.d) {
                a.this.a(this, false);
                a.this.c(this.b.b);
            } else {
                a.this.a(this, true);
            }
            this.e = true;
        }

        public void b() throws IOException {
            a.this.a(this, false);
        }

        private class a
        extends FilterOutputStream {
            private a(OutputStream outputStream) {
                super(outputStream);
            }

            public void close() {
                try {
                    this.out.close();
                    return;
                }
                catch (IOException iOException) {
                    a.this.d = true;
                    return;
                }
            }

            public void flush() {
                try {
                    this.out.flush();
                    return;
                }
                catch (IOException iOException) {
                    a.this.d = true;
                    return;
                }
            }

            public void write(int n2) {
                try {
                    this.out.write(n2);
                    return;
                }
                catch (IOException iOException) {
                    a.this.d = true;
                    return;
                }
            }

            public void write(byte[] arrby, int n2, int n3) {
                try {
                    this.out.write(arrby, n2, n3);
                    return;
                }
                catch (IOException iOException) {
                    a.this.d = true;
                    return;
                }
            }
        }

    }

    private final class b {
        private final String b;
        private final long[] c;
        private boolean d;
        private a e;
        private long f;

        private b(String string) {
            this.b = string;
            this.c = new long[a.this.j];
        }

        static /* synthetic */ long a(b b2, long l2) {
            b2.f = l2;
            return l2;
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        private void a(String[] arrstring) throws IOException {
            if (arrstring.length != a.this.j) {
                IOException iOException = this.b(arrstring);
                throw iOException;
            }
            int n2 = 0;
            try {
                while (n2 < arrstring.length) {
                    this.c[n2] = Long.parseLong((String)arrstring[n2]);
                    ++n2;
                }
                return;
            }
            catch (NumberFormatException numberFormatException) {
                throw this.b(arrstring);
            }
        }

        private IOException b(String[] arrstring) throws IOException {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("unexpected journal line: ");
            stringBuilder.append(Arrays.toString((Object[])arrstring));
            throw new IOException(stringBuilder.toString());
        }

        public File a(int n2) {
            File file = a.this.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.b);
            stringBuilder.append(".");
            stringBuilder.append(n2);
            return new File(file, stringBuilder.toString());
        }

        public String a() throws IOException {
            StringBuilder stringBuilder = new StringBuilder();
            for (long l2 : this.c) {
                stringBuilder.append(' ');
                stringBuilder.append(l2);
            }
            return stringBuilder.toString();
        }

        public File b(int n2) {
            File file = a.this.d;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.b);
            stringBuilder.append(".");
            stringBuilder.append(n2);
            stringBuilder.append(".tmp");
            return new File(file, stringBuilder.toString());
        }
    }

    public final class c
    implements Closeable {
        private final String b;
        private final long c;
        private final InputStream[] d;
        private final long[] e;

        private c(String string, long l2, InputStream[] arrinputStream, long[] arrl) {
            this.b = string;
            this.c = l2;
            this.d = arrinputStream;
            this.e = arrl;
        }

        public InputStream a(int n2) {
            return this.d[n2];
        }

        public void close() {
            InputStream[] arrinputStream = this.d;
            int n2 = arrinputStream.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                com.bytedance.sdk.component.d.c.c.b.a((Closeable)arrinputStream[i2]);
            }
        }
    }

}

