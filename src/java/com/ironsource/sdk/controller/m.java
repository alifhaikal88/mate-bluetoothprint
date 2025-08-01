/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Message
 *  android.text.TextUtils
 *  com.ironsource.environment.a
 *  com.ironsource.environment.a$1
 *  com.ironsource.environment.h
 *  com.ironsource.sdk.controller.o
 *  com.ironsource.sdk.controller.p
 *  com.ironsource.sdk.h.a
 *  com.ironsource.sdk.h.c
 *  com.ironsource.sdk.h.d
 *  com.ironsource.sdk.l.d
 *  com.ironsource.sdk.l.f
 *  com.ironsource.sdk.utils.IronSourceStorageUtils
 *  com.ironsource.sdk.utils.SDKUtils
 *  java.io.File
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.ArrayList
 *  java.util.concurrent.ConcurrentHashMap
 *  org.json.JSONObject
 */
package com.ironsource.sdk.controller;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.environment.a;
import com.ironsource.environment.h;
import com.ironsource.sdk.controller.A;
import com.ironsource.sdk.controller.o;
import com.ironsource.sdk.controller.p;
import com.ironsource.sdk.g.e;
import com.ironsource.sdk.h.b;
import com.ironsource.sdk.h.c;
import com.ironsource.sdk.h.d;
import com.ironsource.sdk.l.f;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.SDKUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

final class m {
    private final String a;
    private final b b;

    m(String string2, b b2) {
        this.a = string2;
        this.b = b2;
    }

    private static JSONObject a(o o2, long l2) {
        try {
            JSONObject jSONObject = o2.a().put("result", l2);
            return jSONObject;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return new JSONObject();
        }
    }

    static JSONObject a(o o2, String string2) {
        try {
            JSONObject jSONObject = o2.a().put("errMsg", (Object)string2);
            return jSONObject;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return new JSONObject();
        }
    }

    static JSONObject a(o o2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = o2.a().put("result", (Object)jSONObject);
            return jSONObject2;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return new JSONObject();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    final void a(JSONObject jSONObject, A.d.a a2) {
        o o2 = new o(jSONObject);
        p p2 = new p(a2);
        try {
            String string2 = o2.a;
            JSONObject jSONObject2 = o2.b;
            String string3 = this.a;
            boolean bl = jSONObject2.has("filePath");
            if (bl && jSONObject2.has("fileName")) {
                String string4 = jSONObject2.getString("filePath");
                String string5 = jSONObject2.getString("fileName");
                c c2 = new c(IronSourceStorageUtils.buildAbsolutePathToDirInCache((String)string3, (String)string4), string5);
                IronSourceStorageUtils.ensurePathSafety((File)c2, (String)this.a);
                int n2 = -1;
                switch (string2.hashCode()) {
                    case 1953259713: {
                        if (!string2.equals((Object)"getFiles")) break;
                        n2 = 3;
                        break;
                    }
                    case 1764172231: {
                        if (!string2.equals((Object)"deleteFile")) break;
                        n2 = 1;
                        break;
                    }
                    case 537556755: {
                        if (!string2.equals((Object)"updateAttributesOfFile")) break;
                        n2 = 5;
                        break;
                    }
                    case -318115535: {
                        if (!string2.equals((Object)"getTotalSizeOfFiles")) break;
                        n2 = 4;
                        break;
                    }
                    case -1137024519: {
                        if (!string2.equals((Object)"deleteFolder")) break;
                        n2 = 2;
                        break;
                    }
                    case -2073025383: {
                        boolean bl2 = string2.equals((Object)"saveFile");
                        if (!bl2) break;
                        n2 = 0;
                        break;
                    }
                    default: {
                        break;
                    }
                }
                if (n2 != 0) {
                    JSONObject jSONObject3;
                    if (n2 != 1) {
                        if (n2 != 2) {
                            if (n2 != 3) {
                                if (n2 != 4) {
                                    if (n2 != 5) {
                                        return;
                                    }
                                    JSONObject jSONObject4 = jSONObject2.optJSONObject("attributesToUpdate");
                                    b b2 = this.b;
                                    if (jSONObject4 == null) {
                                        throw new Exception("Missing attributes to update");
                                    }
                                    if (!c2.exists()) {
                                        throw new Exception("File does not exist");
                                    }
                                    if (b2.d.b(c2.getName(), jSONObject4)) {
                                        p2.a(o2, m.a(o2, c2.a()));
                                        return;
                                    }
                                    throw new Exception("Failed to update attribute");
                                }
                                if (!c2.exists()) {
                                    throw new Exception("Folder does not exist");
                                }
                                jSONObject3 = m.a(o2, IronSourceStorageUtils.getTotalSizeOfDir((c)c2));
                            } else {
                                b b3 = this.b;
                                if (!c2.exists()) {
                                    throw new Exception("Folder does not exist");
                                }
                                jSONObject3 = m.a(o2, IronSourceStorageUtils.buildFilesMapOfDirectory((c)c2, (JSONObject)b3.d.a()));
                            }
                        } else {
                            b b4 = this.b;
                            if (c2.exists()) {
                                ArrayList arrayList = IronSourceStorageUtils.getFilesInFolderRecursive((c)c2);
                                boolean bl3 = IronSourceStorageUtils.deleteFolderContentRecursive((File)c2);
                                boolean bl4 = false;
                                if (bl3) {
                                    boolean bl5 = c2.delete();
                                    bl4 = false;
                                    if (bl5) {
                                        bl4 = true;
                                    }
                                }
                                if (!bl4) {
                                    throw new Exception("Failed to delete folder");
                                }
                                b4.d.a(arrayList);
                            }
                            jSONObject3 = m.a(o2, c2.a());
                        }
                    } else {
                        b b5 = this.b;
                        if (c2.exists()) {
                            if (!c2.delete()) {
                                throw new Exception("Failed to delete file");
                            }
                            b5.d.a(c2.getName());
                        }
                        jSONObject3 = m.a(o2, c2.a());
                    }
                    p2.a(o2, jSONObject3);
                    return;
                }
                String string6 = jSONObject2.optString("fileUrl");
                int n3 = jSONObject2.optInt("connectionTimeout");
                int n4 = jSONObject2.optInt("readTimeout");
                f f2 = new f(this, p2, o2){
                    private /* synthetic */ p a;
                    private /* synthetic */ o b;
                    private /* synthetic */ m c;
                    {
                        this.c = m2;
                        this.a = p2;
                        this.b = o2;
                    }

                    public final void a(c c2) {
                        try {
                            p p2 = this.a;
                            o o2 = this.b;
                            p2.a(o2, m.a(o2, c2.a()));
                            return;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                    }

                    public final void a(c c2, e e2) {
                        try {
                            p p2 = this.a;
                            o o2 = this.b;
                            p2.b(o2, m.a(o2, e2.a));
                            return;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                    }
                };
                b b6 = this.b;
                if (TextUtils.isEmpty((CharSequence)string6)) {
                    throw new Exception("Missing params for file");
                }
                if (h.a((String)b6.b.b) <= 0L) {
                    throw new Exception("no_disk_space");
                }
                if (!SDKUtils.isExternalStorageAvailable()) {
                    throw new Exception("storage_unavailable");
                }
                if (!a.1.b((Context)b6.a)) {
                    throw new Exception("no_network_connection");
                }
                com.ironsource.sdk.h.a a3 = b6.c;
                String string7 = c2.getPath();
                f f3 = new f(b6, f2){
                    private /* synthetic */ f a;
                    private /* synthetic */ b b;
                    {
                        this.b = b2;
                        this.a = f2;
                    }

                    public final void a(c c2) {
                        this.a.a(c2);
                        try {
                            JSONObject jSONObject = new JSONObject(this){
                                private /* synthetic */ b.1 a;
                                {
                                    this.a = var1_1;
                                    this.put("lastReferencedTime", java.lang.System.currentTimeMillis());
                                }
                            };
                            this.b.d.a(c2.getName(), jSONObject);
                            return;
                        }
                        catch (Exception exception) {
                            exception.printStackTrace();
                            return;
                        }
                    }

                    public final void a(c c2, e e2) {
                        this.a.a(c2, e2);
                    }
                };
                if (string7 != null) {
                    a3.a.put((Object)string7, (Object)f3);
                }
                if (c2.exists()) {
                    Message message = new Message();
                    message.obj = c2;
                    message.what = 1015;
                    b6.c.sendMessage(message);
                    return;
                }
                b6.b.a(c2, string6, n3, n4, (Handler)b6.c).start();
                return;
            }
            throw new Exception("Missing params for file");
        }
        catch (Exception exception) {
            p2.b(o2, m.a(o2, exception.getMessage()));
            return;
        }
    }

}

