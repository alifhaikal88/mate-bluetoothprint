/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.text.TextUtils
 *  com.bytedance.sdk.openadsdk.core.g.a.a
 *  com.bytedance.sdk.openadsdk.core.g.a.b
 *  com.bytedance.sdk.openadsdk.core.g.a.b$a
 *  com.bytedance.sdk.openadsdk.core.g.b.c
 *  com.bytedance.sdk.openadsdk.core.g.b.c$a
 *  com.bytedance.sdk.openadsdk.core.g.c.a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$a
 *  com.bytedance.sdk.openadsdk.core.g.c.a$b
 *  com.bytedance.sdk.openadsdk.core.g.d
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.IllegalStateException
 *  java.lang.Integer
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.List
 *  org.xmlpull.v1.XmlPullParser
 *  org.xmlpull.v1.XmlPullParserException
 */
package com.bytedance.sdk.openadsdk.core.g.a.a;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.g.a.a.b;
import com.bytedance.sdk.openadsdk.core.g.a.a.c;
import com.bytedance.sdk.openadsdk.core.g.a.b;
import com.bytedance.sdk.openadsdk.core.g.b.c;
import com.bytedance.sdk.openadsdk.core.g.c.a;
import com.bytedance.sdk.openadsdk.core.g.d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class e
extends com.bytedance.sdk.openadsdk.core.g.a.b {
    public static final String g;

    public e(Context context, int n2, int n3) {
        super(context, n2, n3);
    }

    private com.bytedance.sdk.openadsdk.core.g.a a(XmlPullParser xmlPullParser, List<com.bytedance.sdk.openadsdk.core.g.b.c> list) throws IOException, XmlPullParserException {
        xmlPullParser.require(2, g, "VAST");
        boolean bl = false;
        String string = null;
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() != 2) continue;
            String string2 = xmlPullParser.getName();
            if ("Error".equals((Object)string2)) {
                string = e.b(xmlPullParser, string2);
                continue;
            }
            if ("Ad".equals((Object)string2)) {
                if (this.a(xmlPullParser.getAttributeValue(g, "sequence"))) {
                    while (xmlPullParser.next() != 3 || !"Ad".equals((Object)xmlPullParser.getName())) {
                        if (xmlPullParser.getEventType() != 2) continue;
                        String string3 = xmlPullParser.getName();
                        if ("InLine".equals((Object)string3)) {
                            com.bytedance.sdk.openadsdk.core.g.a a2 = b.a(this.b, xmlPullParser, list, this.c, this.d);
                            if (a2 == null) continue;
                            if (TextUtils.isEmpty((CharSequence)a2.g())) {
                                this.e = -6;
                                return null;
                            }
                            return a2;
                        }
                        if ("Wrapper".equals((Object)string3)) {
                            com.bytedance.sdk.openadsdk.core.g.a a3 = this.b(xmlPullParser, list);
                            if (a3 == null) continue;
                            return a3;
                        }
                        e.a(xmlPullParser);
                    }
                } else {
                    e.a(xmlPullParser);
                }
                bl = true;
                continue;
            }
            e.a(xmlPullParser);
        }
        if (!bl) {
            this.e = -4;
            this.c(string);
        }
        if (this.e == 0) {
            this.e = -5;
        }
        return null;
    }

    private static List<com.bytedance.sdk.openadsdk.core.g.b.c> a(String string, boolean bl) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return new ArrayList();
        }
        return Collections.singletonList((Object)new c.a(string).a(bl).a());
    }

    public static List<com.bytedance.sdk.openadsdk.core.g.b.c> a(XmlPullParser xmlPullParser, String string) throws IOException, XmlPullParserException {
        return e.d(e.b(xmlPullParser, string));
    }

    private void a(com.bytedance.sdk.openadsdk.core.g.a a2) {
        if (this.f == null) {
            this.f = new b.a();
        }
        this.f.a = this.e;
        this.f.b = this.a;
        if (a2 != null) {
            b.a a3 = this.f;
            boolean bl = a2.a().b.size() <= 0;
            a3.c = bl;
        }
    }

    public static void a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        IllegalStateException illegalStateException;
        if (xmlPullParser.getEventType() == 2) {
            int n2 = 1;
            while (n2 != 0) {
                int n3 = xmlPullParser.next();
                if (n3 != 2) {
                    if (n3 != 3) continue;
                    --n2;
                    continue;
                }
                ++n2;
            }
            return;
        }
        illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }

    public static void a(XmlPullParser xmlPullParser, String string, int n2) throws XmlPullParserException, IOException {
        while (!(xmlPullParser.getEventType() == 1 || string.equals((Object)xmlPullParser.getName()) && xmlPullParser.getEventType() == n2)) {
            xmlPullParser.next();
        }
    }

    public static int b(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return Integer.MIN_VALUE;
        }
        try {
            int n2 = Integer.parseInt((String)string);
            return n2;
        }
        catch (NumberFormatException numberFormatException) {
            return Integer.MIN_VALUE;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private com.bytedance.sdk.openadsdk.core.g.a b(XmlPullParser var1_1, List<com.bytedance.sdk.openadsdk.core.g.b.c> var2_2) throws XmlPullParserException, IOException {
        if (this.a >= 5) {
            e.a(var1_1);
            return null;
        }
        var3_3 = new d(null);
        var4_4 = null;
        var5_5 = null;
        block16 : do {
            block22 : {
                block23 : {
                    if (var1_1.getEventType() == 3 && "Wrapper".equals((Object)var1_1.getName())) {
                        var13_10 = this.a(var4_4, var2_2);
                        if (var13_10 == null) return var13_10;
                        if (var13_10.c() == null) {
                            var13_10.a(var5_5);
                        }
                        var13_10.a().a(var3_3);
                        return var13_10;
                    }
                    var1_1.next();
                    var7_6 = var1_1.getEventType();
                    var8_7 = 2;
                    if (var7_6 != var8_7) continue;
                    var9_8 = var1_1.getName();
                    var9_8.hashCode();
                    switch (var9_8.hashCode()) {
                        case 2114088489: {
                            if (!var9_8.equals((Object)"Impression")) break;
                            var8_7 = 5;
                            ** break;
                        }
                        case 2107600959: {
                            if (!var9_8.equals((Object)"ClickTracking")) break;
                            var8_7 = 4;
                            ** break;
                        }
                        case 1150879268: {
                            if (!var9_8.equals((Object)"CompanionAds")) break;
                            var8_7 = 3;
                            ** break;
                        }
                        case 611554000: {
                            if (!var9_8.equals((Object)"TrackingEvents")) {
                                break;
                            }
                            break block22;
                        }
                        case 67232232: {
                            if (!var9_8.equals((Object)"Error")) break;
                            var8_7 = 1;
                            ** break;
                        }
                        case -587420703: {
                            if (var9_8.equals((Object)"VASTAdTagURI")) break block23;
                        }
                    }
                    var8_7 = -1;
                    ** break;
                }
                var8_7 = 0;
            }
            switch (var8_7) {
                default: {
                    continue block16;
                }
                case 5: {
                    var3_3.a(e.a(var1_1, var9_8));
                    continue block16;
                }
                case 4: {
                    var3_3.g(e.a(var1_1, "ClickTracking"));
                    continue block16;
                }
                case 3: {
                    var5_5 = com.bytedance.sdk.openadsdk.core.g.a.a.a.a(this.b, var1_1);
                    continue block16;
                }
                case 2: {
                    c.a(var1_1, var3_3);
                    continue block16;
                }
                case 1: {
                    var2_2.add((Object)new c.a(e.b(var1_1, "Error")).a());
                    continue block16;
                }
                case 0: 
            }
            var11_9 = this.b(e.b(var1_1, "VASTAdTagURI"), var2_2);
            if (TextUtils.isEmpty((CharSequence)var11_9)) {
                e.a(var1_1, "Wrapper", 3);
                this.e = -2;
                return null;
            }
            var4_4 = var11_9;
        } while (true);
    }

    public static String b(XmlPullParser xmlPullParser, String string) throws IOException, XmlPullParserException {
        String string2;
        String string3 = g;
        xmlPullParser.require(2, string3, string);
        if (xmlPullParser.next() == 4) {
            string2 = xmlPullParser.getText().trim();
            xmlPullParser.nextTag();
        } else {
            string2 = "";
        }
        xmlPullParser.require(3, string3, string);
        return string2;
    }

    private void c(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return;
        }
        List list = Collections.singletonList((Object)new c.a(string).a());
        com.bytedance.sdk.openadsdk.core.g.a.a a2 = this.a > 0 ? com.bytedance.sdk.openadsdk.core.g.a.a.d : com.bytedance.sdk.openadsdk.core.g.a.a.g;
        com.bytedance.sdk.openadsdk.core.g.b.c.a((List)com.bytedance.sdk.openadsdk.core.g.b.c.a((List)list, (com.bytedance.sdk.openadsdk.core.g.a.a)a2, (long)-1L, null), null);
    }

    private static List<com.bytedance.sdk.openadsdk.core.g.b.c> d(String string) {
        return e.a(string, false);
    }

    /*
     * Exception decompiling
     */
    public com.bytedance.sdk.openadsdk.core.g.a a(String var1, List<com.bytedance.sdk.openadsdk.core.g.b.c> var2) {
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

    static class a {
        String a;
        a.a b;
        a.b c;
        String d;
        final List<com.bytedance.sdk.openadsdk.core.g.b.c> e = new ArrayList();
        final List<com.bytedance.sdk.openadsdk.core.g.b.c> f = new ArrayList();
        float g = Float.MIN_VALUE;

        public a() {
        }

        public a(String string, a.a a2, a.b b2) {
            this.a(string, a2, b2);
        }

        public void a(String string) {
            this.e.add((Object)new c.a(string).a());
        }

        public void a(String string, a.a a2, a.b b2) {
            this.a = string;
            this.b = a2;
            this.c = b2;
        }

        public void b(String string) {
            this.f.add((Object)new c.a(string).a());
        }
    }

}

