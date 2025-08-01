/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.net.Uri
 *  com.applovin.impl.sdk.c.b
 *  com.applovin.impl.sdk.d.e
 *  com.applovin.impl.sdk.d.f
 *  com.applovin.impl.sdk.d.g
 *  com.applovin.impl.sdk.o
 *  com.applovin.impl.sdk.utils.w
 *  com.safedk.android.internal.partials.AppLovinFilesBridge
 *  com.safedk.android.internal.partials.AppLovinNetworkBridge
 *  java.io.ByteArrayOutputStream
 *  java.io.Closeable
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.InterruptedException
 *  java.lang.Long
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.HttpURLConnection
 *  java.net.URL
 *  java.net.URLConnection
 *  java.util.Arrays
 *  java.util.Collections
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Set
 *  java.util.concurrent.TimeUnit
 */
package com.applovin.impl.sdk;

import android.content.Context;
import android.net.Uri;
import com.applovin.impl.sdk.c.b;
import com.applovin.impl.sdk.d.e;
import com.applovin.impl.sdk.d.f;
import com.applovin.impl.sdk.d.g;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.s;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sdk.utils.w;
import com.applovin.impl.sdk.y;
import com.safedk.android.internal.partials.AppLovinFilesBridge;
import com.safedk.android.internal.partials.AppLovinNetworkBridge;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public class u {
    private final String a = "FileManager";
    private final o b;
    private final y c;
    private final Object d = new Object();
    private final Set<String> e = new HashSet();

    u(o o2) {
        this.b = o2;
        this.c = o2.F();
    }

    private long a() {
        long l2 = (Long)this.b.a(b.bz);
        if (l2 >= 0L && this.b()) {
            return l2;
        }
        return -1L;
    }

    private long a(long l2) {
        return l2 / 0x100000L;
    }

    private File a(String string, boolean bl, Context context) {
        if (!StringUtils.isValidString(string)) {
            if (y.a()) {
                this.c.b("FileManager", "Nothing to look up, skipping...");
            }
            return null;
        }
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Looking up cached resource: ");
            stringBuilder.append(string);
            y2.b("FileManager", stringBuilder.toString());
        }
        if (string.contains((CharSequence)"icon")) {
            string = string.replace((CharSequence)"/", (CharSequence)"_").replace((CharSequence)".", (CharSequence)"_");
        }
        File file = this.e(context);
        File file2 = new File(file, string);
        if (bl) {
            try {
                file.mkdirs();
                return file2;
            }
            catch (Throwable throwable) {
                if (y.a()) {
                    y y3 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to make cache directory at ");
                    stringBuilder.append((Object)file);
                    y3.b("FileManager", stringBuilder.toString(), throwable);
                }
                this.b.ag().a("FileManager", "createCacheDir", throwable);
                return null;
            }
        }
        return file2;
    }

    private void a(long l2, Context context) {
        if (!this.b()) {
            return;
        }
        long l3 = ((Integer)this.b.a(b.bA)).intValue();
        if (l3 == -1L) {
            if (y.a()) {
                this.c.b("FileManager", "Cache has no maximum size set; skipping drop...");
                return;
            }
        } else {
            if (this.a(l2) > l3) {
                if (y.a()) {
                    this.c.b("FileManager", "Cache has exceeded maximum size; dropping...");
                }
                Iterator iterator = this.d(context).iterator();
                while (iterator.hasNext()) {
                    this.b((File)iterator.next());
                }
                this.b.J().a(f.h);
                return;
            }
            if (y.a()) {
                this.c.b("FileManager", "Cache is present but under size limit; not dropping...");
            }
        }
    }

    private boolean a(File file, String string, List<String> list, boolean bl, e e2) {
        boolean bl2;
        if (file != null && file.exists() && !file.isDirectory()) {
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("File exists for ");
                stringBuilder.append(string);
                y2.b("FileManager", stringBuilder.toString());
            }
            if (e2 != null) {
                e2.b(file.length());
            }
            return true;
        }
        InputStream inputStream = null;
        try {
            inputStream = this.a(string, list, bl, e2);
            bl2 = this.b(inputStream, file);
        }
        catch (Throwable throwable) {
            w.a(inputStream, (o)this.b);
            throw throwable;
        }
        w.a((Closeable)inputStream, (o)this.b);
        return bl2;
    }

    private boolean b() {
        return (Boolean)this.b.a(b.by);
    }

    private boolean b(File file) {
        boolean bl;
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Removing file ");
            stringBuilder.append(file.getName());
            stringBuilder.append(" from filesystem...");
            y2.b("FileManager", stringBuilder.toString());
        }
        try {
            this.c(file);
            bl = file.delete();
        }
        catch (Throwable throwable) {
            try {
                if (y.a()) {
                    y y3 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to remove file ");
                    stringBuilder.append(file.getName());
                    stringBuilder.append(" from filesystem!");
                    y3.b("FileManager", stringBuilder.toString(), throwable);
                }
                this.b.ag().a("FileManager", "removeFile", throwable);
                return false;
            }
            finally {
                this.d(file);
            }
        }
        this.d(file);
        return bl;
    }

    private long c(Context context) {
        long l2 = this.a();
        boolean bl = l2 != -1L;
        long l3 = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
        List list = this.b.b(b.bF);
        Iterator iterator = this.d(context).iterator();
        long l4 = 0L;
        while (iterator.hasNext()) {
            boolean bl2;
            File file = (File)iterator.next();
            if (bl && !list.contains((Object)file.getName()) && !this.e(file) && l3 - TimeUnit.MILLISECONDS.toSeconds(file.lastModified()) > l2) {
                if (y.a()) {
                    y y2 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("File ");
                    stringBuilder.append(file.getName());
                    stringBuilder.append(" has expired, removing...");
                    y2.b("FileManager", stringBuilder.toString());
                }
                bl2 = this.b(file);
            } else {
                bl2 = false;
            }
            if (bl2) {
                this.b.J().a(f.g);
                continue;
            }
            l4 += file.length();
        }
        return l4;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(File file) {
        Object object;
        String string = file.getAbsolutePath();
        Object object2 = object = this.d;
        synchronized (object2) {
            boolean bl = this.e.add((Object)string);
            while (!bl) {
                try {
                    this.d.wait();
                    bl = this.e.add((Object)string);
                }
                catch (InterruptedException interruptedException) {
                    if (!y.a()) throw new RuntimeException((Throwable)interruptedException);
                    y y2 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Lock '");
                    stringBuilder.append(string);
                    stringBuilder.append("' interrupted");
                    y2.b("FileManager", stringBuilder.toString(), interruptedException);
                    throw new RuntimeException((Throwable)interruptedException);
                }
            }
            return;
        }
    }

    private List<File> d(Context context) {
        Object[] arrobject;
        File file = this.e(context);
        if (file.isDirectory() && (arrobject = file.listFiles()) != null) {
            return Arrays.asList((Object[])arrobject);
        }
        return Collections.emptyList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(File file) {
        Object object;
        String string = file.getAbsolutePath();
        Object object2 = object = this.d;
        synchronized (object2) {
            this.e.remove((Object)string);
            this.d.notifyAll();
            return;
        }
    }

    private File e(Context context) {
        return new File(context.getFilesDir(), "al");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(File file) {
        Object object;
        String string = file.getAbsolutePath();
        Object object2 = object = this.d;
        synchronized (object2) {
            return this.e.contains((Object)string);
        }
    }

    public File a(String string, Context context) {
        return this.a(string, true, context);
    }

    public InputStream a(String string, List<String> list, boolean bl, e e2) {
        block10 : {
            HttpURLConnection httpURLConnection;
            block11 : {
                if (bl && !w.a((String)string, list)) {
                    if (y.a()) {
                        y y2 = this.c;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Domain is not whitelisted, skipping precache for url: ");
                        stringBuilder.append(string);
                        y2.b("FileManager", stringBuilder.toString());
                    }
                    return null;
                }
                if (((Boolean)this.b.a(b.dx)).booleanValue() && !string.contains((CharSequence)"https://")) {
                    if (y.a()) {
                        this.c.d("FileManager", "Plaintext HTTP operation requested; upgrading to HTTPS due to universal SSL setting...");
                    }
                    string = string.replace((CharSequence)"http://", (CharSequence)"https://");
                }
                if (y.a()) {
                    y y3 = this.c;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Loading ");
                    stringBuilder.append(string);
                    stringBuilder.append("...");
                    y3.b("FileManager", stringBuilder.toString());
                }
                try {
                    httpURLConnection = (HttpURLConnection)new URL(string).openConnection();
                    httpURLConnection.setConnectTimeout(((Integer)this.b.a(b.dv)).intValue());
                    httpURLConnection.setReadTimeout(((Integer)this.b.a(b.dw)).intValue());
                    httpURLConnection.setDefaultUseCaches(true);
                    httpURLConnection.setUseCaches(true);
                    httpURLConnection.setAllowUserInteraction(false);
                    httpURLConnection.setInstanceFollowRedirects(true);
                    int n2 = AppLovinNetworkBridge.httpUrlConnectionGetResponseCode((HttpURLConnection)httpURLConnection);
                    e2.a(n2);
                    if (n2 < 200) break block10;
                    if (n2 < 300) break block11;
                    return null;
                }
                catch (Throwable throwable) {
                    if (y.a()) {
                        y y4 = this.c;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Error loading ");
                        stringBuilder.append(string);
                        y4.b("FileManager", stringBuilder.toString(), throwable);
                    }
                    this.b.ag().a("FileManager", "loadResource", throwable);
                    e2.a(throwable);
                    return null;
                }
            }
            if (y.a()) {
                y y5 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Opened stream to resource ");
                stringBuilder.append(string);
                y5.b("FileManager", stringBuilder.toString());
            }
            InputStream inputStream = AppLovinNetworkBridge.urlConnectionGetInputStream((URLConnection)httpURLConnection);
            return inputStream;
        }
        return null;
    }

    public String a(Context context, String string, String string2, List<String> list, boolean bl, e e2) {
        return this.a(context, string, string2, list, bl, false, e2);
    }

    public String a(Context context, String string, String string2, List<String> list, boolean bl, boolean bl2, e e2) {
        if (!StringUtils.isValidString(string)) {
            if (y.a()) {
                this.c.b("FileManager", "Nothing to cache, skipping...");
            }
            return null;
        }
        String string3 = w.a((Uri)Uri.parse((String)string), (String)string2, (o)this.b);
        File file = this.a(string3, context);
        if (this.a(file, string, list, bl, e2)) {
            if (y.a()) {
                y y2 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Caching succeeded for file ");
                stringBuilder.append(string3);
                y2.b("FileManager", stringBuilder.toString());
            }
            if (bl2) {
                string3 = Uri.fromFile((File)file).toString();
            }
            return string3;
        }
        return null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public String a(File var1_1) {
        block22 : {
            if (var1_1 == null) {
                return null;
            }
            if (y.a()) {
                var21_2 = this.c;
                var22_3 = new StringBuilder();
                var22_3.append("Reading resource from filesystem: ");
                var22_3.append(var1_1.getName());
                var21_2.b("FileManager", var22_3.toString());
            }
            this.c(var1_1);
            var3_4 = new FileInputStream(var1_1);
            var16_5 = new ByteArrayOutputStream();
            var17_6 = new byte[8192];
            break block22;
            catch (Throwable var15_11) {
                var3_4 = null;
                ** GOTO lbl46
            }
            catch (IOException var9_15) {
                var3_4 = null;
                ** GOTO lbl52
            }
            catch (FileNotFoundException var2_18) {
                var3_4 = null;
                ** GOTO lbl61
            }
        }
        ** while ((var18_7 = var3_4.read((byte[])var17_6, (int)0, (int)8192)) >= 0)
lbl-1000: // 1 sources:
        {
            try {
                var16_5.write(var17_6, 0, var18_7);
                continue;
            }
            catch (Throwable var20_8) {
                block21 : {
                    w.a((Closeable)var16_5, (o)this.b);
                    this.b.ag().a("FileManager", "readFile", var20_8);
                    return null;
lbl35: // 1 sources:
                    try {
                        var19_9 = var16_5.toString("UTF-8");
                    }
                    catch (Throwable var15_10) {
                        break block21;
                    }
                    catch (IOException var9_13) {
                        ** GOTO lbl52
                    }
                    catch (FileNotFoundException var2_16) {
                        ** GOTO lbl61
                    }
                    w.a((Closeable)var3_4, (o)this.b);
                    this.d(var1_1);
                    return var19_9;
                }
                try {
                    if (y.a()) {
                        this.c.b("FileManager", "Unknown failure to read file.", (Throwable)var15_12);
                    }
                    this.b.ag().a("FileManager", "readFile", (Throwable)var15_12);
                    return null;
lbl52: // 2 sources:
                    if (y.a()) {
                        var10_19 = this.c;
                        var11_20 = new StringBuilder();
                        var11_20.append("Failed to read file: ");
                        var11_20.append(var1_1.getName());
                        var11_20.append((Object)var9_14);
                        var10_19.b("FileManager", var11_20.toString());
                    }
                    this.b.ag().a("FileManager", "readFileIO", (Throwable)var9_14);
                    return null;
lbl61: // 2 sources:
                    if (y.a()) {
                        var5_21 = this.c;
                        var6_22 = new StringBuilder();
                        var6_22.append("File not found. ");
                        var6_22.append((Object)var2_17);
                        var5_21.c("FileManager", var6_22.toString());
                    }
                    this.b.ag().a("FileManager", "readFileNotFound", (Throwable)var2_17);
                    return null;
                }
                finally {
                    w.a((Closeable)var3_4, (o)this.b);
                    this.d(var1_1);
lbl73: // 1 sources:
                    ** GOTO lbl35
                }
            }
        }
    }

    public void a(Context context) {
        if (this.b() && this.b.c()) {
            if (y.a()) {
                this.c.b("FileManager", "Compacting cache...");
            }
            this.a(this.c(context), context);
        }
    }

    public boolean a(File file, String string, List<String> list, e e2) {
        return this.a(file, string, list, true, e2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive exception aggregation
     */
    public boolean a(InputStream var1_1, File var2_2) {
        block14 : {
            if (y.a()) {
                var10_3 = this.c;
                var11_4 = new StringBuilder();
                var11_4.append("Writing resource to filesystem: ");
                var11_4.append(var2_2.getName());
                var10_3.b("FileManager", var11_4.toString());
            }
            var3_5 = null;
            this.c(var2_2);
            var6_6 = AppLovinFilesBridge.fileOutputStreamCtor((File)var2_2);
            var7_7 = new byte[8192];
            ** while ((var8_8 = var1_1.read((byte[])var7_7, (int)0, (int)8192)) >= 0)
lbl-1000: // 1 sources:
            {
                try {
                    var6_6.write(var7_7, 0, var8_8);
                    continue;
                }
                catch (Throwable var9_9) {
                    if (y.a()) {
                        this.c.b("FileManager", "Failed to write next buffer to file", var9_9);
                    }
                    this.b.ag().a("FileManager", "writeResourceStream", var9_9);
                    w.a((Closeable)var6_6, (o)this.b);
lbl23: // 2 sources:
                    do {
                        this.d(var2_2);
                        return false;
                        break;
                    } while (true);
                }
            }
lbl26: // 1 sources:
            w.a((Closeable)var6_6, (o)this.b);
            this.d(var2_2);
            return true;
            {
                catch (Throwable var4_10) {
                    var3_5 = var6_6;
                }
            }
            break block14;
            catch (Throwable var4_11) {
                // empty catch block
            }
        }
        try {
            if (y.a()) {
                this.c.b("FileManager", "Unknown failure to write file.", (Throwable)var4_12);
            }
            this.b.ag().a("FileManager", "writeResource", (Throwable)var4_12);
        }
        catch (Throwable var5_13) {
            w.a(var3_5, (o)this.b);
            this.d(var2_2);
            throw var5_13;
        }
        w.a((Closeable)var3_5, (o)this.b);
        ** while (true)
    }

    public void b(Context context) {
        block6 : {
            try {
                this.a(".nomedia", context);
                File file = new File(this.e(context), ".nomedia");
                if (!file.exists()) {
                    if (y.a()) {
                        y y2 = this.c;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Creating .nomedia file at ");
                        stringBuilder.append(file.getAbsolutePath());
                        y2.b("FileManager", stringBuilder.toString());
                    }
                    if (file.createNewFile()) {
                        return;
                    }
                    if (y.a()) {
                        this.c.e("FileManager", "Failed to create .nomedia file");
                        return;
                    }
                }
            }
            catch (IOException iOException) {
                if (!y.a()) break block6;
                this.c.b("FileManager", "Failed to create .nomedia file", iOException);
            }
        }
    }

    public boolean b(InputStream inputStream, File file) {
        if (file == null) {
            return false;
        }
        if (y.a()) {
            y y2 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Caching ");
            stringBuilder.append(file.getAbsolutePath());
            stringBuilder.append("...");
            y2.b("FileManager", stringBuilder.toString());
        }
        if (!this.a(inputStream, file)) {
            if (y.a()) {
                y y3 = this.c;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to cache ");
                stringBuilder.append(file.getAbsolutePath());
                y3.e("FileManager", stringBuilder.toString());
            }
            return false;
        }
        if (y.a()) {
            y y4 = this.c;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Caching completed for ");
            stringBuilder.append((Object)file);
            y4.b("FileManager", stringBuilder.toString());
        }
        return true;
    }

    public boolean b(String string, Context context) {
        File file = this.a(string, false, context);
        boolean bl = false;
        if (file != null) {
            boolean bl2 = file.exists();
            bl = false;
            if (bl2) {
                boolean bl3 = file.isDirectory();
                bl = false;
                if (!bl3) {
                    bl = true;
                }
            }
        }
        return bl;
    }
}

