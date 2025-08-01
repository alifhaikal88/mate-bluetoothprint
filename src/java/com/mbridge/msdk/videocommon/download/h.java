/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.iab.omid.library.mmadbridge.ScriptInjector
 *  com.mbridge.msdk.c.c
 *  com.mbridge.msdk.c.d
 *  com.mbridge.msdk.foundation.same.b.e
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.mbridge.msdk.videocommon.download;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.ScriptInjector;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.d;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.same.b.c;
import com.mbridge.msdk.foundation.same.b.e;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.al;
import com.mbridge.msdk.foundation.tools.y;
import java.io.File;

public final class h {
    private String a = e.b((c)c.g);

    private h() {
    }

    public static h a() {
        return a.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final String a(String string2) {
        try {
            String string3 = SameMD5.getMD5(al.a(string2));
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.a);
            stringBuilder.append("/");
            stringBuilder.append(string3);
            stringBuilder.append(".html");
            String string4 = stringBuilder.toString();
            File file = new File(string4);
            if (!file.exists()) return null;
            com.mbridge.msdk.c.c c2 = d.a().b(b.d().h());
            if (c2 != null && !TextUtils.isEmpty((CharSequence)c2.aw())) {
                String string5 = y.a(file);
                y.a(com.mbridge.msdk.a.b.c(ScriptInjector.injectScriptContentIntoHtml((String)MBridgeConstans.OMID_JS_SERVICE_CONTENT, (String)string5)).getBytes(), file);
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("file:////");
            stringBuilder2.append(string4);
            return stringBuilder2.toString();
        }
        catch (Throwable throwable) {
            if (!MBridgeConstans.DEBUG) return null;
            throwable.printStackTrace();
        }
        return null;
    }

    public final boolean a(String string2, byte[] arrby) {
        block5 : {
            if (arrby != null) {
                try {
                    if (arrby.length > 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append(this.a);
                        stringBuilder.append("/");
                        stringBuilder.append(SameMD5.getMD5(al.a(string2)));
                        stringBuilder.append(".html");
                        boolean bl = y.a(arrby, new File(stringBuilder.toString()));
                        if (bl) {
                            return true;
                        }
                    }
                }
                catch (Exception exception) {
                    if (!MBridgeConstans.DEBUG) break block5;
                    exception.printStackTrace();
                }
            }
        }
        return false;
    }

    public final String b(String string2) {
        block3 : {
            try {
                String string3 = SameMD5.getMD5(al.a(string2));
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(this.a);
                stringBuilder.append("/");
                stringBuilder.append(string3);
                stringBuilder.append(".html");
                File file = new File(stringBuilder.toString());
                if (file.exists()) {
                    String string4 = y.a(file);
                    return string4;
                }
            }
            catch (Throwable throwable) {
                if (!MBridgeConstans.DEBUG) break block3;
                throwable.printStackTrace();
            }
        }
        return null;
    }

    private static final class a {
        public static h a = new h();
    }

}

