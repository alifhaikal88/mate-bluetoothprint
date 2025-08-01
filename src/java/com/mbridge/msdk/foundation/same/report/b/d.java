/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.ApplicationInfo
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.pm.PackageManager$NameNotFoundException
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Environment
 *  android.os.Handler
 *  android.os.Message
 *  android.os.Process
 *  android.text.TextUtils
 *  android.text.format.Formatter
 *  android.util.Log
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.same.b.c
 *  com.mbridge.msdk.foundation.same.b.e
 *  com.mbridge.msdk.foundation.same.report.b.c
 *  com.mbridge.msdk.foundation.same.report.m
 *  com.mbridge.msdk.foundation.same.report.p
 *  java.io.BufferedWriter
 *  java.io.File
 *  java.io.FileWriter
 *  java.io.PrintWriter
 *  java.io.StringWriter
 *  java.io.Writer
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuffer
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Thread$UncaughtExceptionHandler
 *  java.lang.Throwable
 *  java.lang.ref.WeakReference
 *  java.text.SimpleDateFormat
 *  java.util.ArrayList
 *  java.util.Date
 *  java.util.HashMap
 *  java.util.List
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.same.report.b;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.Log;
import com.mbridge.msdk.foundation.a.a.a;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.same.report.b.c;
import com.mbridge.msdk.foundation.same.report.m;
import com.mbridge.msdk.foundation.same.report.p;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

public class d
implements Thread.UncaughtExceptionHandler {
    private static volatile d c;
    Handler a = new Handler(){

        public final void handleMessage(Message message) {
            HashMap hashMap;
            super.handleMessage(message);
            if (message.what != 101) {
                return;
            }
            Context context = (Context)d.this.b.get();
            if (context == null) {
                return;
            }
            if (message.obj instanceof HashMap && (hashMap = (HashMap)message.obj) != null) {
                new p(context).a((String)hashMap.get((Object)"crashinfo"), (File)hashMap.get((Object)"file"));
            }
        }
    };
    private final WeakReference<Context> b;
    private Thread.UncaughtExceptionHandler d;
    private Throwable e;

    private d(Context context) {
        this.b = new WeakReference((Object)context);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static d a(Context context) {
        if (c != null) return c;
        Class<d> class_ = d.class;
        synchronized (d.class) {
            if (c != null) return c;
            c = new d(context);
            // ** MonitorExit[var2_1] (shouldn't be in output)
            return c;
        }
    }

    private String a(Throwable throwable) {
        StackTraceElement[] arrstackTraceElement = throwable.getStackTrace();
        StringBuilder stringBuilder = new StringBuilder();
        for (int i2 = 0; i2 < arrstackTraceElement.length; ++i2) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(arrstackTraceElement[i2].toString());
            stringBuilder2.append("\n");
            stringBuilder.append(stringBuilder2.toString());
        }
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String a(Throwable throwable, String string) {
        try {
            JSONObject jSONObject = this.a(string);
            if (jSONObject == null) {
                return "";
            }
            StringWriter stringWriter = new StringWriter();
            throwable.printStackTrace(new PrintWriter((Writer)stringWriter));
            jSONObject.put("crashinfo", (Object)stringWriter.toString());
            String string2 = jSONObject.toString();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("key=2000052");
            if (throwable != null) {
                stringBuffer.append("&");
                stringBuffer.append("crash_first_index_from_mtg=");
                stringBuffer.append(c.a((StackTraceElement[])throwable.getStackTrace()));
            } else {
                stringBuffer.append("&");
                stringBuffer.append("crash_first_index_from_mtg=0");
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("&exception=");
            stringBuilder.append(string2);
            stringBuffer.append(stringBuilder.toString());
            return stringBuffer.toString();
        }
        catch (Throwable throwable2) {
            throwable2.printStackTrace();
            return "";
        }
    }

    private static List<String> a(String string, String string2) {
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = Pattern.compile((String)string2).matcher((CharSequence)string);
            while (matcher.find()) {
                arrayList.add((Object)matcher.group(1));
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return arrayList;
    }

    private void a(String string, String string2, Throwable throwable, Thread thread) {
        if (string.contains((CharSequence)string2)) {
            HashMap<String, Object> hashMap = this.c();
            if (hashMap != null && hashMap.get((Object)"file") != null) {
                Message message = Message.obtain();
                HashMap hashMap2 = new HashMap();
                hashMap2.put((Object)"crashinfo", (Object)this.a(throwable, (String)hashMap.get((Object)"time")));
                hashMap2.put((Object)"file", hashMap.get((Object)"file"));
                message.obj = hashMap2;
                message.what = 101;
                this.a.sendMessage(message);
                this.a(thread, throwable);
                return;
            }
        } else {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.d;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, throwable);
            }
        }
    }

    private void a(Thread thread, Throwable throwable) {
        try {
            Thread.sleep((long)2000L);
        }
        catch (InterruptedException interruptedException) {
            interruptedException.printStackTrace();
        }
        Process.killProcess((int)Process.myPid());
    }

    private int b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            int n2 = packageManager.getPackageInfo((String)context.getPackageName(), (int)0).versionCode;
            return n2;
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            nameNotFoundException.printStackTrace();
            return 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String b() {
        String string = "<mvpackage>mbridge</mvpackage>";
        try {
            boolean bl;
            String string2;
            com.mbridge.msdk.c.c c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
            if (c2 == null) {
                c2 = com.mbridge.msdk.c.d.a().b();
            }
            if (!(bl = TextUtils.isEmpty((CharSequence)(string2 = c2.N())))) return string2;
            return string;
        }
        catch (Exception exception) {}
        return string;
    }

    public static List<String> b(String string) {
        ArrayList arrayList;
        block3 : {
            try {
                arrayList = d.a(string, "<mvpackage>(.*?)</mvpackage>");
                if (arrayList != null) break block3;
            }
            catch (Exception exception) {
                return new ArrayList();
            }
            arrayList = new ArrayList();
        }
        return arrayList;
    }

    private static String c(Context context) {
        try {
            String string = context.getApplicationContext().getPackageManager().getPackageInfo((String)context.getPackageName(), (int)0).versionName;
            return string;
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            Log.e((String)"", (String)nameNotFoundException.getMessage());
            return "";
        }
    }

    private HashMap<String, Object> c() {
        HashMap hashMap = new HashMap();
        if (this.e == null) {
            return null;
        }
        String string = e.b((com.mbridge.msdk.foundation.same.b.c)com.mbridge.msdk.foundation.same.b.c.h);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append("/");
        File file = new File(stringBuilder.toString());
        if (!file.exists()) {
            file.mkdirs();
        }
        String string2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis()));
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(string);
        stringBuilder2.append("/");
        stringBuilder2.append("sdkcrash");
        stringBuilder2.append(string2);
        stringBuilder2.append(".txt");
        File file2 = new File(stringBuilder2.toString());
        try {
            PrintWriter printWriter = new PrintWriter((Writer)new BufferedWriter((Writer)new FileWriter(file2)));
            printWriter.println(this.a(this.e, string2));
            printWriter.println("====");
            this.e.printStackTrace(printWriter);
            printWriter.close();
            hashMap.put((Object)"file", (Object)file2);
            hashMap.put((Object)"time", (Object)string2);
            return hashMap;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return null;
        }
    }

    private String d(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            int n2 = packageManager.getPackageInfo((String)context.getPackageName(), (int)0).applicationInfo.labelRes;
            String string = context.getResources().getString(n2);
            return string;
        }
        catch (PackageManager.NameNotFoundException nameNotFoundException) {
            nameNotFoundException.printStackTrace();
            return null;
        }
    }

    public final JSONObject a(String string) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Context context = (Context)this.b.get();
        if (context == null) {
            return null;
        }
        double d2 = Runtime.getRuntime().maxMemory();
        Double.isNaN((double)d2);
        float f2 = (float)(d2 * 1.0 / 1048576.0);
        double d3 = Runtime.getRuntime().totalMemory();
        Double.isNaN((double)d3);
        float f3 = (float)(d3 * 1.0 / 1048576.0);
        double d4 = Runtime.getRuntime().freeMemory();
        Double.isNaN((double)d4);
        float f4 = (float)(d4 * 1.0 / 1048576.0);
        File file = Environment.getExternalStorageDirectory();
        long l2 = file.getUsableSpace();
        long l3 = file.getTotalSpace();
        String string2 = Formatter.formatFileSize((Context)context, (long)l2);
        String string3 = Formatter.formatFileSize((Context)context, (long)l3);
        jSONObject.put("max_memory", (Object)String.valueOf((float)f2));
        jSONObject.put("memoryby_app", (Object)String.valueOf((float)f3));
        jSONObject.put("remaining_memory", (double)f4);
        jSONObject.put("sdcard_remainder", (Object)string2);
        jSONObject.put("totalspacestr", (Object)string3);
        jSONObject.put("crashtime", (Object)string);
        String string4 = a.a().b("sdk_app_id");
        if (!TextUtils.isEmpty((CharSequence)string4)) {
            jSONObject.put("appid", (Object)string4);
        }
        try {
            jSONObject.put("osversion", Build.VERSION.SDK_INT);
            jSONObject.put("appversioncode", this.b(context));
            jSONObject.put("appversionname", (Object)d.c(context));
            jSONObject.put("appname", (Object)this.d(context));
            return jSONObject;
        }
        catch (Exception exception) {
            jSONObject.put("osversion", 0);
            jSONObject.put("appversioncode", (Object)"-1");
            jSONObject.put("appversionname", (Object)"-1");
            jSONObject.put("appname", (Object)"");
            return jSONObject;
        }
    }

    public final void a() {
        this.d = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler((Thread.UncaughtExceptionHandler)this);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void uncaughtException(Thread thread, Throwable throwable) {
        String string;
        block5 : {
            m.a().b();
            this.e = throwable;
            string = d.b();
            List<String> list = d.b(string);
            if (list.size() <= 0) break block5;
            int n2 = 0;
            do {
                if (n2 >= list.size()) return;
                String string2 = (String)list.get(n2);
                this.a(this.a(throwable), string2, throwable, thread);
                ++n2;
            } while (true);
        }
        try {
            this.a(this.a(throwable), string, throwable, thread);
            return;
        }
        catch (Exception exception) {
            this.a(thread, throwable);
            exception.printStackTrace();
        }
    }

}

