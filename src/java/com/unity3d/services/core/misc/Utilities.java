/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Handler
 *  android.os.Looper
 *  com.safedk.android.internal.partials.UnityCoreFilesBridge
 *  com.unity3d.services.core.di.IServicesRegistry
 *  com.unity3d.services.core.di.ServiceProvider
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.nio.file.Files
 *  java.nio.file.Path
 *  java.security.MessageDigest
 *  java.security.NoSuchAlgorithmException
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  kotlin.jvm.JvmClassMappingKt
 *  kotlin.reflect.KClass
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.misc;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import com.safedk.android.internal.partials.UnityCoreFilesBridge;
import com.unity3d.services.core.di.IServicesRegistry;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.log.DeviceLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.reflect.KClass;
import org.json.JSONException;
import org.json.JSONObject;

public class Utilities {
    public static String Sha256(InputStream inputStream) throws IOException {
        int n2;
        MessageDigest messageDigest;
        if (inputStream == null) {
            return null;
        }
        try {
            messageDigest = MessageDigest.getInstance((String)"SHA-256");
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            DeviceLog.exception("SHA-256 algorithm not found", (Exception)((Object)noSuchAlgorithmException));
            return null;
        }
        byte[] arrby = new byte[4096];
        while ((n2 = inputStream.read(arrby)) != -1) {
            messageDigest.update(arrby, 0, n2);
        }
        return Utilities.toHexString(messageDigest.digest());
    }

    public static String Sha256(String string) {
        return Utilities.Sha256(string.getBytes());
    }

    public static String Sha256(byte[] arrby) {
        MessageDigest messageDigest;
        if (arrby == null) {
            return null;
        }
        try {
            messageDigest = MessageDigest.getInstance((String)"SHA-256");
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            DeviceLog.exception("SHA-256 algorithm not found", (Exception)((Object)noSuchAlgorithmException));
            return null;
        }
        messageDigest.update(arrby, 0, arrby.length);
        return Utilities.toHexString(messageDigest.digest());
    }

    public static Map<String, Object> combineJsonIntoMap(Map<String, Object> map, JSONObject jSONObject) {
        return Utilities.combineJsonIntoMap(map, jSONObject, "");
    }

    public static Map<String, Object> combineJsonIntoMap(Map<String, Object> map, JSONObject jSONObject, String string) {
        HashMap hashMap = new HashMap(map);
        Iterator iterator = jSONObject.keys();
        while (iterator.hasNext()) {
            String string2 = (String)iterator.next();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(string2);
            hashMap.put((Object)stringBuilder.toString(), jSONObject.opt(string2));
        }
        return hashMap;
    }

    public static Map<String, Object> convertJsonToMap(JSONObject jSONObject) {
        return Utilities.combineJsonIntoMap((Map<String, Object>)new HashMap(), jSONObject);
    }

    public static <T> T getService(Class class_) {
        return Utilities.getService("", class_);
    }

    public static <T> T getService(String string, Class class_) {
        return (T)ServiceProvider.INSTANCE.getRegistry().getService(string, JvmClassMappingKt.getKotlinClass((Class)class_));
    }

    public static JSONObject mergeJsonObjects(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        if (jSONObject == null) {
            return jSONObject2;
        }
        if (jSONObject2 == null) {
            return jSONObject;
        }
        JSONObject jSONObject3 = new JSONObject();
        Iterator iterator = jSONObject2.keys();
        while (iterator.hasNext()) {
            String string = (String)iterator.next();
            jSONObject3.put(string, jSONObject2.get(string));
        }
        Iterator iterator2 = jSONObject.keys();
        while (iterator2.hasNext()) {
            String string = (String)iterator2.next();
            if (jSONObject3.has(string) && jSONObject3.get(string) instanceof JSONObject && jSONObject.get(string) instanceof JSONObject) {
                jSONObject3.put(string, (Object)Utilities.mergeJsonObjects(jSONObject.getJSONObject(string), jSONObject3.getJSONObject(string)));
                continue;
            }
            jSONObject3.put(string, jSONObject.get(string));
        }
        return jSONObject3;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static byte[] readFileBytes(File file) throws IOException {
        FileInputStream fileInputStream;
        void var3_9;
        block8 : {
            FileInputStream fileInputStream2;
            block7 : {
                fileInputStream = null;
                if (file == null) return null;
                if (!file.exists()) {
                    return null;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    return Files.readAllBytes((Path)file.toPath());
                }
                fileInputStream2 = new FileInputStream(file);
                int n2 = (int)file.length();
                byte[] arrby = new byte[n2];
                int n3 = fileInputStream2.read(arrby);
                if (n3 != n2) break block7;
                fileInputStream2.close();
                return arrby;
            }
            try {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Failed to read all bytes from input file path: ");
                stringBuilder.append(file.getPath());
                throw new IOException(stringBuilder.toString());
            }
            catch (Throwable throwable) {
                fileInputStream = fileInputStream2;
            }
            break block8;
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        if (fileInputStream == null) throw var3_9;
        fileInputStream.close();
        throw var3_9;
    }

    public static void runOnUiThread(Runnable runnable) {
        Utilities.runOnUiThread(runnable, 0L);
    }

    public static void runOnUiThread(Runnable runnable, long l2) {
        Handler handler = new Handler(Looper.getMainLooper());
        if (l2 > 0L) {
            handler.postDelayed(runnable, l2);
            return;
        }
        handler.post(runnable);
    }

    public static String toHexString(byte[] arrby) {
        int n2 = arrby.length;
        String string = "";
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = 255 & arrby[i2];
            if (n3 <= 15) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("0");
                string = stringBuilder.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string);
            stringBuilder.append(Integer.toHexString((int)n3));
            string = stringBuilder.toString();
        }
        return string;
    }

    public static void wrapCustomerListener(Runnable runnable) {
        try {
            runnable.run();
            return;
        }
        catch (Exception exception) {
            Object[] arrobject = new Object[]{exception.getMessage()};
            DeviceLog.error("An uncaught exception has occurred in the client application.  Exception: %s", arrobject);
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static boolean writeFile(File var0, String var1_1) {
        block14 : {
            block15 : {
                if (var0 == null) {
                    return false;
                }
                var2_2 = null;
                var11_3 = UnityCoreFilesBridge.fileOutputStreamCtor((File)var0);
                var11_3.write(var1_1.getBytes());
                var11_3.flush();
                try {
                    var11_3.close();
                }
                catch (Exception var12_4) {
                    DeviceLog.exception("Error closing FileOutputStream", var12_4);
                }
                var4_5 = true;
                break block15;
                catch (Throwable var9_6) {
                    var2_2 = var11_3;
                    break block14;
                }
                catch (Exception var3_9) {
                    var2_2 = var11_3;
                    ** GOTO lbl-1000
                }
                catch (Throwable var9_7) {
                    break block14;
                }
                catch (Exception var3_10) {
                    // empty catch block
                }
lbl-1000: // 2 sources:
                {
                    DeviceLog.exception("Could not write file", (Exception)var3_11);
                    var4_5 = false;
                    if (var2_2 == null) break block15;
                }
                try {
                    var2_2.close();
                    var4_5 = false;
                }
                catch (Exception var8_12) {
                    DeviceLog.exception("Error closing FileOutputStream", var8_12);
                }
            }
            if (var4_5 == false) return var4_5;
            var5_13 = new StringBuilder();
            var5_13.append("Wrote file: ");
            var5_13.append(var0.getAbsolutePath());
            DeviceLog.debug(var5_13.toString());
            return var4_5;
        }
        if (var2_2 == null) throw var9_8;
        try {
            var2_2.close();
            throw var9_8;
        }
        catch (Exception var10_14) {
            DeviceLog.exception("Error closing FileOutputStream", var10_14);
        }
        throw var9_8;
    }
}

