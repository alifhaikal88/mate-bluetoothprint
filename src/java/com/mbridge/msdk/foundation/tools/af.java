/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.pm.PackageInfo
 *  android.content.pm.PackageManager
 *  android.content.res.Resources
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.Shader
 *  android.graphics.Shader$TileMode
 *  android.graphics.drawable.BitmapDrawable
 *  android.graphics.drawable.Drawable
 *  android.net.ConnectivityManager
 *  android.net.NetworkInfo
 *  android.net.Proxy
 *  android.net.Uri
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Looper
 *  android.text.TextUtils
 *  android.util.Base64
 *  android.util.DisplayMetrics
 *  android.view.Display
 *  android.view.View
 *  android.view.View$OnClickListener
 *  android.view.WindowManager
 *  android.webkit.WebView
 *  android.widget.ImageView
 *  com.mbridge.msdk.MBridgeConstans
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.c.a
 *  com.mbridge.msdk.foundation.c.a.a
 *  com.mbridge.msdk.foundation.c.b
 *  com.mbridge.msdk.foundation.controller.b
 *  com.mbridge.msdk.foundation.db.g
 *  com.mbridge.msdk.foundation.db.h
 *  com.mbridge.msdk.foundation.db.j
 *  com.mbridge.msdk.foundation.db.k
 *  com.mbridge.msdk.foundation.entity.CampaignEx
 *  com.mbridge.msdk.foundation.entity.CampaignEx$a
 *  com.mbridge.msdk.foundation.entity.b
 *  com.mbridge.msdk.foundation.entity.f
 *  com.mbridge.msdk.foundation.same.a.d
 *  com.mbridge.msdk.foundation.same.net.f.d
 *  com.mbridge.msdk.foundation.tools.aa
 *  com.mbridge.msdk.foundation.tools.ad
 *  com.mbridge.msdk.foundation.tools.ae
 *  com.mbridge.msdk.foundation.tools.ak
 *  com.mbridge.msdk.foundation.tools.j
 *  com.mbridge.msdk.foundation.tools.q
 *  com.mbridge.msdk.foundation.tools.q$a
 *  com.mbridge.msdk.foundation.tools.s
 *  com.mbridge.msdk.foundation.tools.w
 *  java.io.File
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.IllegalAccessException
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.StackTraceElement
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.lang.reflect.Field
 *  java.lang.reflect.InvocationTargetException
 *  java.lang.reflect.Method
 *  java.net.URLEncoder
 *  java.text.DecimalFormat
 *  java.text.DecimalFormatSymbols
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.UUID
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.regex.Pattern
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.c;
import com.mbridge.msdk.foundation.c.a;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.db.k;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.f;
import com.mbridge.msdk.foundation.same.net.f.d;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.j;
import com.mbridge.msdk.foundation.tools.q;
import com.mbridge.msdk.foundation.tools.s;
import com.mbridge.msdk.foundation.tools.w;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class af
extends j {
    private static char[] a = new char[]{'A', 'p', 'p', 'l', 'i', 'c', 'a', 't', 'i', 'o', 'n', 'I', 'n', 'f', 'o'};
    private static char[] b = new char[]{'.', 'X'};
    private static int c = 0;
    private static int d = 1;
    private static int e = 2;
    private static int f = 3;
    private static int g = 0;
    private static int h = 7;
    private static int i = 14;
    private static int j = 19;
    private static int k = 16;
    private static int l = 26;
    private static String m = "[\u4e00-\u9fa5]";
    private static Pattern n = Pattern.compile((String)"[\u4e00-\u9fa5]");
    private static int o = 1;
    private static boolean p = true;
    private static Map<String, String> q;
    private static Map<String, String> r;
    private static volatile Boolean s;

    static {
        s = null;
    }

    public static double a(Double d2) {
        try {
            String string2 = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance((Locale)Locale.US)).format((Object)d2);
            if (ak.b((String)string2)) {
                double d3 = Double.parseDouble((String)string2);
                return d3;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return 0.0;
    }

    public static int a() {
        int n2 = o;
        o = n2 + 1;
        return n2;
    }

    public static int a(Context context, float f2) {
        float f3 = 2.5f;
        if (context != null) {
            try {
                float f4 = context.getResources().getDisplayMetrics().density;
                if (f4 != 0.0f) {
                    f3 = f4;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return (int)(0.5f + f2 / f3);
    }

    public static int a(Object object) {
        if (object != null) {
            try {
                if (object instanceof String) {
                    int n2 = Integer.parseInt((String)((String)object));
                    return n2;
                }
            }
            catch (Throwable throwable) {
                aa.b((String)"SameTools", (String)throwable.getMessage(), (Throwable)throwable);
            }
        }
        return 0;
    }

    /*
     * Exception decompiling
     */
    public static long a(File var0) throws Exception {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl54.1 : LLOAD_1 : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    public static ImageView a(ImageView imageView, BitmapDrawable bitmapDrawable, DisplayMetrics displayMetrics) {
        try {
            bitmapDrawable.setTargetDensity(displayMetrics);
            imageView.setBackground((Drawable)bitmapDrawable);
            imageView.setClickable(false);
            imageView.setFocusable(false);
            return imageView;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return imageView;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String a(int n2) {
        try {
            long[] arrl;
            c c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
            if (c2 == null) {
                c2 = com.mbridge.msdk.c.d.a().b();
            }
            JSONArray jSONArray = new JSONArray();
            if (c2 != null && c2.X() == 1 && (arrl = k.a((g)h.a((Context)b.d().g())).a()) != null) {
                int n3 = arrl.length;
                int n4 = n3 > n2 && n2 != 0 ? n3 - n2 : 0;
                while (n4 < n3) {
                    jSONArray.put(arrl[n4]);
                    ++n4;
                }
            }
            if (jSONArray.length() <= 0) return "";
            return af.a(jSONArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return "";
    }

    public static String a(Context context, String string2, String string3) {
        Class<af> class_ = af.class;
        synchronized (af.class) {
            StringBuilder stringBuilder;
            stringBuilder = new StringBuilder(string3);
            try {
                stringBuilder.append(af.a(string3, context, string2));
            }
            catch (Exception exception) {}
            String string4 = stringBuilder.toString();
            // ** MonitorExit[var8_3] (shouldn't be in output)
            return string4;
        }
    }

    /*
     * Exception decompiling
     */
    private static String a(String var0, Context var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl56 : ALOAD_3 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    public static String a(String string2, String string3, String string4) {
        block3 : {
            block4 : {
                try {
                    if (TextUtils.isEmpty((CharSequence)string2) || TextUtils.isEmpty((CharSequence)string3)) break block3;
                    if (!TextUtils.isEmpty((CharSequence)string4)) break block4;
                    return string2;
                }
                catch (Exception exception) {
                    aa.d((String)"SameTools", (String)exception.getMessage());
                    return string2;
                }
            }
            HashMap hashMap = new HashMap();
            hashMap.put((Object)string3, (Object)string4);
            string2 = af.a(string2, (Map<String, String>)hashMap);
        }
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String a(String string2, Map<String, String> map) {
        try {
            if (TextUtils.isEmpty((CharSequence)string2)) return string2;
            if (map == null) {
                return string2;
            }
            StringBuilder stringBuilder = new StringBuilder(string2);
            Iterator iterator = map.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = (Map.Entry)iterator.next();
                if (entry == null || TextUtils.isEmpty((CharSequence)((CharSequence)entry.getKey())) || TextUtils.isEmpty((CharSequence)((CharSequence)entry.getValue()))) continue;
                String string3 = (String)entry.getValue();
                boolean bl = string2.contains((CharSequence)entry.getKey());
                if (bl) {
                    boolean bl2 = string3.equals((Object)"0");
                    if (bl2) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("(");
                        stringBuilder2.append((String)entry.getKey());
                        stringBuilder2.append("[^&]*)");
                        stringBuilder = new StringBuilder(string2.replaceAll(stringBuilder2.toString(), ""));
                        continue;
                    }
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("(");
                    stringBuilder3.append((String)entry.getKey());
                    stringBuilder3.append("[^&]*)");
                    String string4 = stringBuilder3.toString();
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append((String)entry.getKey());
                    stringBuilder4.append((String)entry.getValue());
                    stringBuilder = new StringBuilder(string2.replaceAll(string4, stringBuilder4.toString()));
                    continue;
                }
                if (string3.equals((Object)"0")) continue;
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append((String)entry.getKey());
                stringBuilder5.append((String)entry.getValue());
                stringBuilder.append(stringBuilder5.toString());
            }
            return stringBuilder.toString();
        }
        catch (Exception exception) {
            aa.d((String)"SameTools", (String)exception.getMessage());
            return string2;
        }
    }

    public static String a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "";
        }
        String string2 = b.d().h();
        c c2 = com.mbridge.msdk.c.d.a().b(string2);
        if (c2 == null) {
            c2 = com.mbridge.msdk.c.d.a().b();
        }
        int n2 = c2.P();
        if (jSONArray.length() > n2) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < n2; ++i2) {
                try {
                    jSONArray2.put(jSONArray.get(i2));
                    continue;
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
            }
            return jSONArray2.toString();
        }
        return jSONArray.toString();
    }

    private static List<String> a(StackTraceElement[] arrstackTraceElement) {
        ArrayList arrayList = new ArrayList();
        if (arrstackTraceElement != null && arrstackTraceElement.length > 0) {
            int n2 = arrstackTraceElement.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                arrayList.add((Object)arrstackTraceElement[i2].getClassName());
            }
        }
        return arrayList;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static JSONArray a(Context context, String string2) {
        c c2;
        JSONArray jSONArray;
        block7 : {
            jSONArray = new JSONArray();
            c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
            if (c2 != null) break block7;
            c2 = com.mbridge.msdk.c.d.a().b();
        }
        if (c2 == null) return jSONArray;
        if (c2.X() != 1) return jSONArray;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fqci cfc:");
        stringBuilder.append(c2.X());
        aa.b((String)"SameTools", (String)stringBuilder.toString());
        long[] arrl = k.a((g)h.a((Context)context)).a();
        if (arrl == null) return jSONArray;
        int n2 = arrl.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                long l2 = arrl[i2];
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("cfc campaignIds:");
                stringBuilder2.append((Object)arrl);
                aa.b((String)"SameTools", (String)stringBuilder2.toString());
                jSONArray.put(l2);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                return jSONArray;
            }
        }
        return jSONArray;
    }

    public static final void a(final int n2, final ImageView imageView, final CampaignEx campaignEx, Context context, boolean bl, final a a2) {
        if (imageView == null) {
            return;
        }
        if (campaignEx == null) {
            return;
        }
        aa.a((String)"configPrivacyButton", (String)"configPrivacyButton");
        boolean bl2 = campaignEx.getPrivacyButtonTemplateVisibility() == 0;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("privacyButtonVisibilityGone: ");
        stringBuilder.append(bl2);
        stringBuilder.append(" isIgnoreCampaignPrivacyConfig: ");
        stringBuilder.append(bl);
        aa.a((String)"configPrivacyButton", (String)stringBuilder.toString());
        if (!bl && bl2) {
            try {
                imageView.setVisibility(8);
                return;
            }
            catch (Exception exception) {
                aa.d((String)"SameTools", (String)exception.getMessage());
                return;
            }
        }
        if (TextUtils.isEmpty((CharSequence)af.c(campaignEx))) {
            try {
                imageView.setVisibility(8);
                return;
            }
            catch (Exception exception) {
                aa.d((String)"SameTools", (String)exception.getMessage());
                return;
            }
        }
        try {
            imageView.setVisibility(0);
        }
        catch (Exception exception) {
            aa.d((String)"SameTools", (String)exception.getMessage());
        }
        imageView.setOnClickListener(new View.OnClickListener(){

            public final void onClick(View view) {
                try {
                    String string2 = (String)imageView.getTag();
                    af.a(campaignEx, a2, n2, string2);
                    return;
                }
                catch (Exception exception) {
                    aa.d((String)"SameTools", (String)exception.getMessage());
                    return;
                }
            }
        });
    }

    public static void a(View view) {
        if (view == null) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 11) {
                view.setSystemUiVisibility(4102);
                return;
            }
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
    }

    public static void a(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        try {
            imageView.setImageResource(0);
            imageView.setImageDrawable(null);
            imageView.setImageURI(null);
            imageView.setImageBitmap(null);
            return;
        }
        catch (Throwable throwable) {
            if (MBridgeConstans.DEBUG) {
                throwable.printStackTrace();
            }
            return;
        }
    }

    public static void a(CampaignEx campaignEx, a a2, int n2, String string2) {
        if (campaignEx == null) {
            return;
        }
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(campaignEx.getCampaignUnitId());
            stringBuilder.append("_");
            stringBuilder.append(n2);
            String string3 = stringBuilder.toString();
            com.mbridge.msdk.foundation.c.b.a().c(string3);
            com.mbridge.msdk.foundation.c.b.a().a(string3, campaignEx);
            com.mbridge.msdk.foundation.c.b.a().a(string3, a2);
            com.mbridge.msdk.foundation.c.b.a().b(string3, n2);
            com.mbridge.msdk.foundation.c.b.a().a(string3, string2);
            com.mbridge.msdk.foundation.c.b.a().a(string3).a();
            return;
        }
        catch (Throwable throwable) {
            aa.b((String)"SameTools", (String)"feedback error", (Throwable)throwable);
            return;
        }
    }

    public static void a(String string2, CampaignEx campaignEx, int n2) {
        if (!TextUtils.isEmpty((CharSequence)string2) && campaignEx != null && b.d().g() != null) {
            com.mbridge.msdk.foundation.db.j j2 = com.mbridge.msdk.foundation.db.j.a((g)h.a((Context)b.d().g()));
            f f2 = new f();
            f2.a(System.currentTimeMillis());
            f2.b(string2);
            f2.a(campaignEx.getId());
            f2.a(n2);
            j2.a(f2);
        }
    }

    public static void a(String string2, String string3) {
        Class<af> class_ = af.class;
        synchronized (af.class) {
            if (r == null) {
                r = new HashMap();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(b.d().h());
            stringBuilder.append("_");
            stringBuilder.append(string2);
            String string4 = stringBuilder.toString();
            r.put((Object)string4, (Object)string3);
            // ** MonitorExit[var9_2] (shouldn't be in output)
            return;
        }
    }

    public static boolean a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            return true ^ TextUtils.isEmpty((CharSequence)campaignEx.getDeepLinkURL());
        }
        return false;
    }

    public static <T extends String> boolean a(T t2) {
        return t2 == null || t2.length() == 0;
        {
        }
    }

    /*
     * Exception decompiling
     */
    public static boolean a(String var0, Context var1) {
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

    public static boolean a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        if (jSONObject.length() == 0) {
            return false;
        }
        return jSONObject.optInt("v", -1) == -1;
    }

    public static int b(int n2) {
        if (n2 > 100 && n2 < 199 || n2 == 2) {
            return 1;
        }
        if (n2 > 200 && n2 < 299 || n2 == 4) {
            return 2;
        }
        if (n2 > 500 && n2 < 599) {
            return 5;
        }
        return -1;
    }

    public static int b(Context context, float f2) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        if (resources == null) {
            return 0;
        }
        return (int)(0.5f + f2 * resources.getDisplayMetrics().density);
    }

    private static Object b(String string2, Context context) {
        Object object;
        object = null;
        try {
            Class class_ = Class.forName((String)String.valueOf((char[])af.c(c)));
            String string3 = String.valueOf((char[])af.c(e));
            Class[] arrclass = new Class[]{String.class, Integer.TYPE};
            Method method = class_.getMethod(string3, arrclass);
            Object object2 = Class.forName((String)String.valueOf((char[])af.c(d))).getMethod(String.valueOf((char[])af.c(f)), new Class[0]).invoke((Object)context, new Object[0]);
            Object[] arrobject = new Object[]{string2, 8192};
            object = method.invoke(object2, arrobject);
        }
        catch (Exception | Throwable exception) {}
        return object;
    }

    public static String b(Context context, String string2) {
        String string3 = "";
        try {
            JSONArray jSONArray = af.a(context, string2);
            if (jSONArray.length() > 0) {
                string3 = af.a(jSONArray);
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("get excludes:");
            stringBuilder.append(string3);
            aa.b((String)"SameTools", (String)stringBuilder.toString());
            return string3;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return string3;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String b(String string2, String string3, String string4) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty((CharSequence)string2)) return string2;
        if (TextUtils.isEmpty((CharSequence)string3)) return string2;
        if (TextUtils.isEmpty((CharSequence)string4)) {
            return string2;
        }
        try {
            jSONObject = new JSONObject(string2);
            JSONObject jSONObject2 = jSONObject.getJSONObject("device");
            if (jSONObject2 == null) {
                return string2;
            }
            boolean bl = jSONObject2.has(string3);
            if (bl) {
                if (string4.equals((Object)"0")) {
                    jSONObject2.remove(string3);
                    return jSONObject.toString();
                }
                jSONObject2.put(string3, (Object)string4);
                return jSONObject.toString();
            }
            if (string4.equals((Object)"0")) {
                return string2;
            }
            jSONObject2.put(string3, (Object)string4);
        }
        catch (Exception exception) {
            aa.d((String)"SameTools", (String)exception.getMessage());
        }
        return jSONObject.toString();
        return string2;
    }

    public static List<String> b(JSONArray jSONArray) {
        block5 : {
            if (jSONArray != null) {
                int n2;
                ArrayList arrayList;
                try {
                    if (jSONArray.length() <= 0) break block5;
                    arrayList = new ArrayList();
                    n2 = 0;
                }
                catch (Throwable throwable) {
                    aa.b((String)"SameTools", (String)throwable.getMessage(), (Throwable)throwable);
                }
                do {
                    block6 : {
                        if (n2 >= jSONArray.length()) break;
                        String string2 = jSONArray.optString(n2);
                        if (!ak.b((String)string2)) break block6;
                        arrayList.add((Object)string2);
                    }
                    ++n2;
                } while (true);
                return arrayList;
            }
        }
        return null;
    }

    public static boolean b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean b(Context context) {
        NetworkInfo networkInfo = ((ConnectivityManager)context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (networkInfo == null) return false;
        try {
            boolean bl = "wifi".equals((Object)networkInfo.getTypeName().toLowerCase(Locale.US));
            if (!bl) return false;
            return true;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return false;
    }

    public static boolean b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                int n2 = campaignEx.getRetarget_offer();
                return n2 == 1;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return false;
    }

    public static <T extends String> boolean b(T t2) {
        return t2 != null && t2.length() > 0;
    }

    /*
     * Exception decompiling
     */
    public static boolean b(String var0, String var1) {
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

    public static double c(String string2) {
        try {
            if (!TextUtils.isEmpty((CharSequence)string2)) {
                double d2 = Double.parseDouble((String)string2);
                return d2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return 0.0;
    }

    public static int c(String string2, String string3) {
        block5 : {
            String string4;
            long l2;
            block6 : {
                if (TextUtils.isEmpty((CharSequence)string2)) {
                    return 0;
                }
                Uri uri = Uri.parse((String)string2);
                if (uri == null) break block5;
                string4 = uri.getQueryParameter(string3);
                if (!TextUtils.isEmpty((CharSequence)string4)) break block6;
                return 0;
            }
            try {
                l2 = Math.round((double)Double.valueOf((String)String.valueOf((Object)string4)));
            }
            catch (Exception exception) {
                aa.d((String)"SameTools", (String)exception.getMessage());
            }
            return (int)l2;
        }
        return 0;
    }

    public static String c() {
        String string2;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(UUID.randomUUID().toString());
            stringBuilder.append(System.currentTimeMillis());
            string2 = stringBuilder.toString();
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            string2 = "";
        }
        if (ak.a((String)string2)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(System.currentTimeMillis());
            stringBuilder.append("");
            string2 = stringBuilder.toString();
        }
        return string2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static String c(CampaignEx var0) {
        var1_1 = "";
        if (var0 == null) ** GOTO lbl5
        try {
            var1_1 = var0.getPrivacyUrl();
lbl5: // 2 sources:
            if (TextUtils.isEmpty((CharSequence)var1_1) && var0 != null && (var3_2 = var0.getAdchoice()) != null) {
                var1_1 = var3_2.d();
            }
            if (TextUtils.isEmpty((CharSequence)var1_1) && (var5_3 = com.mbridge.msdk.c.d.a().b(b.d().h())) != null) {
                var1_1 = var5_3.al();
            }
            if (TextUtils.isEmpty((CharSequence)var1_1) == false) return var1_1;
            return d.a().j;
        }
        catch (Exception var2_5) {
            aa.d((String)"SameTools", (String)var2_5.getMessage());
        }
        return var1_1;
    }

    public static boolean c(Context context) {
        try {
            NetworkInfo networkInfo = ((ConnectivityManager)context.getSystemService("connectivity")).getActiveNetworkInfo();
            boolean bl = false;
            if (networkInfo != null) {
                bl = true;
            }
            return bl;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return false;
        }
    }

    /*
     * Exception decompiling
     */
    public static boolean c(Context var0, String var1) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl32.1 : ALOAD : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    private static final char[] c(int n2) {
        StringBuilder stringBuilder;
        if (n2 != 0) {
            if (n2 != 1) {
                if (n2 != 2) {
                    if (n2 != 3) {
                        stringBuilder = null;
                    } else {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(String.valueOf((char[])Arrays.copyOfRange((char[])ae.b, (int)k, (int)j)));
                        stringBuilder.append(String.valueOf((char[])ad.c));
                    }
                } else {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(String.valueOf((char[])Arrays.copyOfRange((char[])ae.b, (int)k, (int)j)));
                    stringBuilder.append(String.valueOf((char[])a));
                }
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append(String.valueOf((char[])Arrays.copyOf((char[])ae.b, (int)h)));
                stringBuilder.append(b[g]);
                stringBuilder.append(String.valueOf((char[])Arrays.copyOfRange((char[])ae.b, (int)h, (int)i)));
                stringBuilder.append(b[g]);
                stringBuilder.append(String.valueOf((char[])Arrays.copyOfRange((char[])ae.b, (int)j, (int)l)));
            }
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(String.valueOf((char[])Arrays.copyOf((char[])ae.b, (int)h)));
            stringBuilder.append(b[g]);
            stringBuilder.append(String.valueOf((char[])Arrays.copyOfRange((char[])ae.b, (int)h, (int)i)));
            stringBuilder.append(b[g]);
            stringBuilder.append(String.valueOf((char[])Arrays.copyOfRange((char[])ae.b, (int)i, (int)k)));
            stringBuilder.append(b[g]);
            stringBuilder.append(String.valueOf((char[])ad.c));
        }
        return stringBuilder.toString().toCharArray();
    }

    public static String d(String string2) {
        try {
            if (ak.b((String)string2)) {
                String string3 = URLEncoder.encode((String)string2, (String)"utf-8");
                return string3;
            }
        }
        catch (Throwable throwable) {
            aa.b((String)"SameTools", (String)throwable.getMessage(), (Throwable)throwable);
        }
        return "";
    }

    public static boolean d() {
        if (TextUtils.isEmpty((CharSequence)b.d().i())) {
            return false;
        }
        try {
            Class.forName((String)"com.tencent.mm.opensdk.openapi.WXAPIFactory");
            Class.forName((String)"com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram");
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            aa.d((String)"SameTools", (String)classNotFoundException.getMessage());
            return false;
        }
    }

    public static boolean d(Context context) {
        boolean bl;
        block5 : {
            NetworkInfo networkInfo;
            if (context == null) {
                return false;
            }
            try {
                networkInfo = ((ConnectivityManager)context.getSystemService("connectivity")).getActiveNetworkInfo();
                bl = false;
                if (networkInfo == null) break block5;
            }
            catch (Exception exception) {
                if (MBridgeConstans.DEBUG) {
                    aa.b((String)"SameTools", (String)"isNetworkAvailable", (Throwable)exception);
                }
                return false;
            }
            boolean bl2 = networkInfo.isConnected();
            bl = false;
            if (!bl2) break block5;
            bl = true;
        }
        return bl;
    }

    public static float e(Context context) {
        if (context != null) {
            try {
                float f2 = context.getResources().getDisplayMetrics().density;
                if (f2 == 0.0f) {
                    return 2.5f;
                }
                return f2;
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        return 2.5f;
    }

    public static int e() {
        try {
            int n2 = (Integer)Class.forName((String)"com.tencent.mm.opensdk.constants.Build").getField("SDK_INT").get(null);
            return n2;
        }
        catch (Throwable throwable) {
            aa.d((String)"SameTools", (String)throwable.getMessage());
            return 0;
        }
    }

    public static Object e(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        try {
            Method method = Class.forName((String)"com.tencent.mm.opensdk.openapi.WXAPIFactory").getMethod("createWXAPI", new Class[]{Context.class, String.class});
            Object[] arrobject = new Object[]{b.d().g(), string2};
            Object object = method.invoke(null, arrobject);
            return object;
        }
        catch (InvocationTargetException invocationTargetException) {
            aa.d((String)"SameTools", (String)invocationTargetException.getMessage());
            return null;
        }
        catch (IllegalAccessException illegalAccessException) {
            aa.d((String)"SameTools", (String)illegalAccessException.getMessage());
            return null;
        }
        catch (NoSuchMethodException noSuchMethodException) {
            aa.d((String)"SameTools", (String)noSuchMethodException.getMessage());
            return null;
        }
        catch (ClassNotFoundException classNotFoundException) {
            aa.d((String)"SameTools", (String)classNotFoundException.getMessage());
            return null;
        }
    }

    public static final int f() {
        if (s == null) {
            try {
                s = q.a.a().e();
            }
            catch (Exception exception) {
                aa.d((String)"SameTools", (String)exception.getMessage());
            }
        }
        if (s != null) {
            return s != false;
        }
        return -1;
    }

    public static int f(Context context) {
        try {
            Class class_ = Class.forName((String)"com.android.internal.R$dimen");
            Object object = class_.newInstance();
            int n2 = Integer.parseInt((String)class_.getField("status_bar_height").get(object).toString());
            int n3 = context.getResources().getDimensionPixelSize(n2);
            return n3;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public static int f(String string2) {
        try {
            Object object = w.b((String)string2);
            int n2 = (Integer)Class.forName((String)"com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("getWXAppSupportAPI", new Class[0]).invoke(object, new Object[0]);
            return n2;
        }
        catch (Throwable throwable) {
            aa.d((String)"SameTools", (String)throwable.getMessage());
            return 0;
        }
    }

    public static float g(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static final String g() {
        return q.a.a().f();
    }

    /*
     * Exception decompiling
     */
    public static final String g(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[FORLOOP]
        // org.benf.cfr.reader.b.a.a.j.a(Op04StructuredStatement.java:432)
        // org.benf.cfr.reader.b.a.a.j.d(Op04StructuredStatement.java:484)
        // org.benf.cfr.reader.b.a.a.i.a(Op03SimpleStatement.java:607)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:692)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    public static int h(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            int n2 = af.n((Context)context).heightPixels;
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    public static String h(String string2) {
        Class<af> class_ = af.class;
        synchronized (af.class) {
            block5 : {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(b.d().h());
                stringBuilder.append("_");
                stringBuilder.append(string2);
                String string3 = stringBuilder.toString();
                Map<String, String> map = r;
                if (map == null) break block5;
                if (!map.containsKey((Object)string3)) break block5;
                String string4 = (String)r.get((Object)string3);
                // ** MonitorExit[var9_1] (shouldn't be in output)
                return string4;
            }
            return null;
            finally {
                // ** MonitorExit[var9_1] (shouldn't be in output)
            }
        }
    }

    public static boolean h() {
        NetworkInfo networkInfo;
        block5 : {
            ConnectivityManager connectivityManager;
            block4 : {
                try {
                    connectivityManager = s.a();
                    if (connectivityManager != null) break block4;
                    return false;
                }
                catch (Exception exception) {
                    aa.d((String)"SameTools", (String)exception.getMessage());
                    return false;
                }
            }
            networkInfo = connectivityManager.getNetworkInfo(17);
            if (networkInfo != null) break block5;
            return false;
        }
        boolean bl = networkInfo.isConnected();
        return bl;
    }

    public static int i(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            int n2 = af.n((Context)context).widthPixels;
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static boolean i() {
        block6 : {
            block5 : {
                try {
                    if (b.d().g() == null) {
                        return false;
                    }
                    var1 = Build.VERSION.SDK_INT >= 14;
                    if (var1) {
                        var2_1 = System.getProperty((String)"http.proxyHost");
                        var3_2 = System.getProperty((String)"http.proxyPort");
                        if (var3_2 == null) break block5;
                        break block6;
                    }
                    var2_1 = Proxy.getHost((Context)b.d().g());
                    var4_3 = Proxy.getPort((Context)b.d().g());
lbl12: // 2 sources:
                    do {
                        var5_4 = new StringBuilder();
                        var5_4.append(var2_1);
                        var5_4.append("~");
                        aa.a((String)"address = ", (String)var5_4.toString());
                        var8_5 = new StringBuilder();
                        var8_5.append(var4_3);
                        var8_5.append("~");
                        aa.a((String)"port = ", (String)var8_5.toString());
                        var11_6 = TextUtils.isEmpty((CharSequence)var2_1);
                        if (var11_6 != false) return false;
                        if (var4_3 == -1) return false;
                        return true;
                        break;
                    } while (true);
                }
                catch (Throwable var0_7) {
                    aa.d((String)"SameTools", (String)var0_7.getMessage());
                }
                return false;
            }
            var3_2 = "-1";
        }
        var4_3 = Integer.parseInt((String)var3_2);
        ** while (true)
    }

    /*
     * Exception decompiling
     */
    public static boolean i(String var0) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl75 : ILOAD_2 : trying to set 0 previously set to 1
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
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

    public static int j(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            int n2 = context.getResources().getDisplayMetrics().widthPixels;
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean j(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return false;
        }
        Uri uri = Uri.parse((String)string2);
        if (uri == null) return false;
        try {
            String string3 = uri.getQueryParameter("isplayableec");
            if (TextUtils.isEmpty((CharSequence)string3)) return false;
            return string3.equals((Object)"0");
        }
        catch (Exception exception) {
            aa.d((String)"SameTools", (String)exception.getMessage());
        }
        return false;
    }

    public static int k(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            int n2 = context.getResources().getDisplayMetrics().heightPixels;
            return n2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return 0;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean k(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return false;
        }
        Uri uri = Uri.parse((String)string2);
        if (uri == null) return false;
        try {
            String string3 = uri.getQueryParameter("nativecananim");
            if (TextUtils.isEmpty((CharSequence)string3)) return false;
            return string3.equals((Object)"1");
        }
        catch (Exception exception) {
            aa.d((String)"SameTools", (String)exception.getMessage());
        }
        return false;
    }

    public static int l(Context context) {
        if (context != null) {
            return 0;
        }
        try {
            if (context.getResources().getIdentifier("config_showNavigationBar", "bool", "android") != 0) {
                int n2 = context.getResources().getIdentifier("navigation_bar_height", "dimen", "android");
                int n3 = context.getResources().getDimensionPixelSize(n2);
                return n3;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return 0;
    }

    /*
     * Exception decompiling
     */
    public static int l(String var0) {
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

    public static int m(Context context) {
        c c2;
        block8 : {
            PackageInfo packageInfo;
            block7 : {
                if (context == null) {
                    return 0;
                }
                try {
                    packageInfo = Build.VERSION.SDK_INT >= 26 ? WebView.getCurrentWebViewPackage() : context.getPackageManager().getPackageInfo("com.google.android.webview", 1);
                    c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
                    if (c2 != null) break block7;
                }
                catch (Exception exception) {
                    return 0;
                }
                c2 = com.mbridge.msdk.c.d.a().b();
            }
            if (packageInfo != null) {
                if (TextUtils.isEmpty((CharSequence)packageInfo.versionName) || !packageInfo.versionName.equals((Object)"77.0.3865.92")) break block8;
                return 5;
            }
        }
        int n2 = c2.aF();
        return n2;
    }

    public static String m(String string2) {
        String string3;
        block7 : {
            boolean bl = TextUtils.isEmpty((CharSequence)string2);
            string3 = "";
            if (bl) {
                return string3;
            }
            ConcurrentHashMap concurrentHashMap = com.mbridge.msdk.foundation.same.a.d.a((String)string2);
            if (concurrentHashMap == null || concurrentHashMap.size() <= 0) break block7;
            ArrayList arrayList = new ArrayList();
            for (com.mbridge.msdk.foundation.entity.b b2 : concurrentHashMap.values()) {
                List list;
                boolean bl2;
                block10 : {
                    block9 : {
                        long l2;
                        long l3;
                        block8 : {
                            if (b2 == null) continue;
                            long l4 = b2.d();
                            l2 = b2.e();
                            l3 = System.currentTimeMillis();
                            bl2 = true;
                            if (l4 <= 0L) break block8;
                            if (l2 + l4 * 1000L < l3) break block9;
                            break block10;
                        }
                        c c2 = com.mbridge.msdk.c.d.a().b(b.d().h());
                        if (c2 == null) {
                            c2 = com.mbridge.msdk.c.d.a().b();
                        }
                        if (l2 + 1000L * c2.Q() >= l3) break block10;
                    }
                    bl2 = false;
                }
                if (!bl2 || (list = b2.c()) == null || list.size() <= 0) continue;
                arrayList.addAll((Collection)list);
            }
            if (arrayList.size() > 0) {
                HashSet hashSet = new HashSet((Collection)arrayList);
                arrayList.clear();
                arrayList.addAll((Collection)hashSet);
                string3 = arrayList.toString();
            }
        }
        return string3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static BitmapDrawable n(String string2) {
        if (TextUtils.isEmpty((CharSequence)string2)) {
            return null;
        }
        byte[] arrby = Base64.decode((String)string2, (int)0);
        Bitmap bitmap = BitmapFactory.decodeByteArray((byte[])arrby, (int)0, (int)arrby.length);
        if (bitmap == null) return null;
        try {
            BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmap);
            bitmapDrawable.setTileModeXY(Shader.TileMode.REPEAT, Shader.TileMode.REPEAT);
            return bitmapDrawable;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
        }
        return null;
    }

    private static DisplayMetrics n(Context context) {
        Display display;
        DisplayMetrics displayMetrics;
        block4 : {
            if (context == null) {
                return null;
            }
            displayMetrics = new DisplayMetrics();
            try {
                display = ((WindowManager)context.getSystemService("window")).getDefaultDisplay();
                if (Build.VERSION.SDK_INT < 17) break block4;
                display.getRealMetrics(displayMetrics);
                return displayMetrics;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return context.getResources().getDisplayMetrics();
            }
        }
        display.getMetrics(displayMetrics);
        return displayMetrics;
    }

}

