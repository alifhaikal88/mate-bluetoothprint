/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.util.AttributeSet
 *  android.util.Xml
 *  android.view.InflateException
 *  android.view.View
 *  android.view.ViewGroup
 *  android.view.ViewGroup$LayoutParams
 *  com.safedk.android.internal.partials.MintegralFilesBridge
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.PrintStream
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.ClassLoader
 *  java.lang.ClassNotFoundException
 *  java.lang.Exception
 *  java.lang.NoSuchMethodException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.lang.reflect.Constructor
 *  java.util.HashMap
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 */
package com.mbridge.msdk.dycreator.a;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import com.safedk.android.internal.partials.MintegralFilesBridge;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public final class a {
    private static final Class[] f = new Class[]{Context.class, AttributeSet.class};
    private static final HashMap<String, Constructor> g = new HashMap();
    private static String j = "com.mbridge.msdk.dycreator.baseview.MB";
    protected final Context a;
    private final boolean b = true;
    private a c;
    private b d;
    private final Object[] e = new Object[2];
    private HashMap<String, Boolean> h;
    private long i;

    public a(Context context) {
        this.a = context;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private View a(String string2, AttributeSet attributeSet) {
        if (string2.equals((Object)"view")) {
            string2 = attributeSet.getAttributeValue(null, "class");
        }
        PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("******** Creating view: ");
        stringBuilder.append(string2);
        printStream.println(stringBuilder.toString());
        try {
            a a2 = this.c;
            View view = a2 == null ? null : a2.a(string2, this.a, attributeSet);
            if (view == null) {
                view = -1 == string2.indexOf(46) ? (!string2.equals((Object)"MBStarLevelLayoutView") && !string2.equals((Object)"LuckPan") ? this.a(string2, j, attributeSet) : this.a(string2, "", attributeSet)) : this.a(string2, null, attributeSet);
            }
            PrintStream printStream2 = System.out;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Created view is: ");
            stringBuilder2.append((Object)view);
            printStream2.println(stringBuilder2.toString());
            return view;
        }
        catch (Exception exception) {
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(attributeSet.getPositionDescription());
            stringBuilder3.append(": Error inflating class ");
            stringBuilder3.append(string2);
            InflateException inflateException = new InflateException(stringBuilder3.toString());
            inflateException.initCause((Throwable)exception);
            throw inflateException;
        }
        catch (ClassNotFoundException classNotFoundException) {
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append(attributeSet.getPositionDescription());
            stringBuilder4.append(": Error inflating class ");
            stringBuilder4.append(string2);
            InflateException inflateException = new InflateException(stringBuilder4.toString());
            inflateException.initCause((Throwable)classNotFoundException);
            throw inflateException;
        }
        catch (InflateException inflateException) {
            throw inflateException;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private View a(String var1_1, String var2_2, AttributeSet var3_3) throws ClassNotFoundException, InflateException {
        var4_4 = a.g;
        var5_5 = (Constructor)var4_4.get((Object)var1_1);
        var6_6 = null;
        if (var5_5 != null) ** GOTO lbl22
        try {
            block15 : {
                var38_7 = this.a.getClassLoader();
                var6_6 = null;
                if (var2_2 != null) {
                    var39_8 = new StringBuilder();
                    var39_8.append(var2_2);
                    var39_8.append(var1_1);
                    var42_9 = var39_8.toString();
                } else {
                    var42_9 = var1_1;
                }
                var6_6 = var38_7.loadClass(var42_9);
                var43_10 = this.d;
                if (var43_10 != null && var6_6 != null && !var43_10.a(var6_6)) {
                    this.b(var1_1, var2_2, var3_3);
                }
                var5_5 = var6_6.getConstructor(a.f);
                var4_4.put((Object)var1_1, (Object)var5_5);
                break block15;
lbl22: // 1 sources:
                var26_11 = this.d;
                var6_6 = null;
                if (var26_11 != null) {
                    var27_12 = (Boolean)this.h.get((Object)var1_1);
                    var6_6 = null;
                    if (var27_12 == null) {
                        var28_13 = this.a.getClassLoader();
                        var6_6 = null;
                        if (var2_2 != null) {
                            var29_14 = new StringBuilder();
                            var29_14.append(var2_2);
                            var29_14.append(var1_1);
                            var32_15 = var29_14.toString();
                        } else {
                            var32_15 = var1_1;
                        }
                        var33_16 = (var6_6 = var28_13.loadClass(var32_15)) != null && this.d.a(var6_6) != false;
                        this.h.put((Object)var1_1, (Object)var33_16);
                        if (!var33_16) {
                            this.b(var1_1, var2_2, var3_3);
                        }
                    } else {
                        var37_17 = var27_12.equals((Object)Boolean.FALSE);
                        var6_6 = null;
                        if (var37_17) {
                            this.b(var1_1, var2_2, var3_3);
                        }
                    }
                }
            }
            var35_18 = this.e;
            var35_18[1] = var3_3;
            return (View)var5_5.newInstance(var35_18);
        }
        catch (Exception var18_20) {
            var19_21 = new StringBuilder();
            var19_21.append(var3_3.getPositionDescription());
            var19_21.append(": Error inflating class ");
            var22_22 = var6_6 == null ? "<unknown>" : var6_6.getName();
            var19_21.append(var22_22);
            var24_23 = new InflateException(var19_21.toString());
            var24_23.initCause((Throwable)var18_20);
            throw var24_23;
        }
        catch (ClassNotFoundException var17_24) {
            throw var17_24;
        }
        catch (NoSuchMethodException var7_25) {
            var8_26 = new StringBuilder();
            var8_26.append(var3_3.getPositionDescription());
            var8_26.append(": Error inflating class ");
            if (var2_2 != null) {
                var11_27 = new StringBuilder();
                var11_27.append(var2_2);
                var11_27.append(var1_1);
                var1_1 = var11_27.toString();
            }
            var8_26.append(var1_1);
            var15_28 = new InflateException(var8_26.toString());
            var15_28.initCause((Throwable)var7_25);
            throw var15_28;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private View a(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean bl) {
        Object[] arrobject;
        Object[] arrobject2 = arrobject = this.e;
        synchronized (arrobject2) {
            block12 : {
                block13 : {
                    int n2;
                    AttributeSet attributeSet = Xml.asAttributeSet((XmlPullParser)xmlPullParser);
                    this.e[0] = this.a;
                    while ((n2 = xmlPullParser.next()) != 2 && n2 != 1) {
                    }
                    if (n2 != 2) break block12;
                    String string2 = xmlPullParser.getName();
                    System.out.println("**************************");
                    PrintStream printStream = System.out;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Creating root view: ");
                    stringBuilder.append(string2);
                    printStream.println(stringBuilder.toString());
                    System.out.println("**************************");
                    if ("merge".equals((Object)string2)) {
                        if (viewGroup == null) throw new InflateException("<merge /> can be used only with a valid ViewGroup root and attachToRoot=true");
                        if (!bl) throw new InflateException("<merge /> can be used only with a valid ViewGroup root and attachToRoot=true");
                        this.a(xmlPullParser, (View)viewGroup, attributeSet);
                        break block13;
                    }
                    View view = this.a(string2, attributeSet);
                    ViewGroup.LayoutParams layoutParams = null;
                    if (viewGroup != null) {
                        PrintStream printStream2 = System.out;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Creating params from root: ");
                        stringBuilder2.append((Object)viewGroup);
                        printStream2.println(stringBuilder2.toString());
                        layoutParams = viewGroup.generateLayoutParams(attributeSet);
                        if (!bl) {
                            view.setLayoutParams(layoutParams);
                        }
                    }
                    System.out.println("-----> start inflating children");
                    this.a(xmlPullParser, view, attributeSet);
                    System.out.println("-----> done inflating children");
                    if (viewGroup != null && bl) {
                        viewGroup.addView(view, layoutParams);
                    }
                    if (viewGroup == null) return view;
                    if (bl) return viewGroup;
                    return view;
                }
                return viewGroup;
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(xmlPullParser.getPositionDescription());
                stringBuilder.append(": No start tag found!");
                throw new InflateException(stringBuilder.toString());
            }
            catch (IOException iOException) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(xmlPullParser.getPositionDescription());
                stringBuilder.append(": ");
                stringBuilder.append(iOException.getMessage());
                InflateException inflateException = new InflateException(stringBuilder.toString());
                inflateException.initCause((Throwable)iOException);
                throw inflateException;
            }
            catch (XmlPullParserException xmlPullParserException) {
                InflateException inflateException = new InflateException(xmlPullParserException.getMessage());
                inflateException.initCause((Throwable)xmlPullParserException);
                throw inflateException;
            }
        }
    }

    private XmlPullParser a(String string2) {
        XmlPullParser xmlPullParser = Xml.newPullParser();
        try {
            xmlPullParser.setInput((InputStream)MintegralFilesBridge.fileInputStreamCtor((String)string2), "utf-8");
            return xmlPullParser;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return xmlPullParser;
        }
    }

    private void a(XmlPullParser xmlPullParser, View view, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int n2;
        int n3 = xmlPullParser.getDepth();
        while (((n2 = xmlPullParser.next()) != 3 || xmlPullParser.getDepth() > n3) && n2 != 1) {
            if (n2 != 2) continue;
            String string2 = xmlPullParser.getName();
            if ("requestFocus".equals((Object)string2)) {
                int n4;
                view.requestFocus();
                int n5 = xmlPullParser.getDepth();
                while (((n4 = xmlPullParser.next()) != 3 || xmlPullParser.getDepth() > n5) && n4 != 1) {
                }
                continue;
            }
            if ("include".equals((Object)string2)) {
                if (xmlPullParser.getDepth() != 0) {
                    this.b(xmlPullParser, view, attributeSet);
                    continue;
                }
                throw new InflateException("<include /> cannot be the root element");
            }
            if (!"merge".equals((Object)string2)) {
                View view2 = this.a(string2, attributeSet);
                ViewGroup viewGroup = (ViewGroup)view;
                ViewGroup.LayoutParams layoutParams = viewGroup.generateLayoutParams(attributeSet);
                this.a(xmlPullParser, view2, attributeSet);
                viewGroup.addView(view2, layoutParams);
                continue;
            }
            throw new InflateException("<merge /> must be the root element");
        }
    }

    private void b(String string2, String string3, AttributeSet attributeSet) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(attributeSet.getPositionDescription());
        stringBuilder.append(": Class not allowed to be inflated ");
        if (string3 != null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(string3);
            stringBuilder2.append(string2);
            string2 = stringBuilder2.toString();
        }
        stringBuilder.append(string2);
        throw new InflateException(stringBuilder.toString());
    }

    /*
     * Exception decompiling
     */
    private void b(XmlPullParser var1, View var2, AttributeSet var3) throws XmlPullParserException, IOException {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl95 : FAKE_TRY : trying to set 1 previously set to 0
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

    public final View a(String string2, ViewGroup viewGroup) {
        boolean bl = viewGroup != null;
        this.i = System.currentTimeMillis();
        PrintStream printStream = System.out;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("INFLATING from resource: ");
        stringBuilder.append(string2);
        printStream.println(stringBuilder.toString());
        return this.a(this.a(string2), viewGroup, bl);
    }

    public static interface a {
        public View a(String var1, Context var2, AttributeSet var3);
    }

    public static interface b {
        public boolean a(Class var1);
    }

}

