/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Build
 *  android.os.Build$VERSION
 *  com.ironsource.environment.h
 *  com.ironsource.sdk.utils.SDKUtils
 *  com.safedk.android.internal.partials.IronSourceFilesBridge
 *  java.io.BufferedReader
 *  java.io.ByteArrayInputStream
 *  java.io.File
 *  java.io.FileOutputStream
 *  java.io.FileReader
 *  java.io.Reader
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.ironsource.sdk.utils;

import android.content.Context;
import android.os.Build;
import com.ironsource.environment.h;
import com.ironsource.sdk.h.c;
import com.ironsource.sdk.h.e;
import com.ironsource.sdk.utils.SDKUtils;
import com.safedk.android.internal.partials.IronSourceFilesBridge;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Collection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class IronSourceStorageUtils {
    private static e a;
    private static boolean b;

    private static void a(File file) {
        if (file != null) {
            IronSourceStorageUtils.deleteFolder(IronSourceStorageUtils.b(file).getPath());
        }
    }

    private static File b(File file) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(file.getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("supersonicads");
        stringBuilder.append(File.separator);
        return new File(stringBuilder.toString());
    }

    public static String buildAbsolutePathToDirInCache(String string, String string2) {
        if (string2 == null) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string);
        stringBuilder.append(File.separator);
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static JSONObject buildFilesMap(String string, String string2) {
        File file = new File(string, string2);
        JSONObject jSONObject = new JSONObject();
        File[] arrfile = file.listFiles();
        if (arrfile != null) {
            for (File file2 : arrfile) {
                try {
                    String string3;
                    Object object;
                    Object object2 = IronSourceStorageUtils.c(file2);
                    if (object2 instanceof JSONArray) {
                        string3 = "files";
                        object = IronSourceStorageUtils.c(file2);
                    } else {
                        if (!(object2 instanceof JSONObject)) continue;
                        string3 = file2.getName();
                        object = IronSourceStorageUtils.c(file2);
                    }
                    jSONObject.put(string3, object);
                }
                catch (JSONException jSONException) {
                    jSONException.printStackTrace();
                }
            }
        }
        return jSONObject;
    }

    public static JSONObject buildFilesMapOfDirectory(c c2, JSONObject jSONObject) {
        if (c2 != null && c2.isDirectory()) {
            File[] arrfile = c2.listFiles();
            if (arrfile == null) {
                return new JSONObject();
            }
            JSONObject jSONObject2 = new JSONObject();
            int n2 = arrfile.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                JSONObject jSONObject3;
                String string;
                c c3 = new c(arrfile[i2].getPath());
                if (c3.isFile()) {
                    string = c3.getName();
                    jSONObject3 = c3.a();
                    if (jSONObject.has(string)) {
                        jSONObject3 = SDKUtils.mergeJSONObjects((JSONObject)jSONObject3, (JSONObject)jSONObject.getJSONObject(string));
                    }
                } else {
                    if (!c3.isDirectory()) continue;
                    string = c3.getName();
                    jSONObject3 = IronSourceStorageUtils.buildFilesMapOfDirectory(c3, jSONObject);
                }
                jSONObject2.put(string, (Object)jSONObject3);
            }
            return jSONObject2;
        }
        return new JSONObject();
    }

    private static Object c(File file) {
        JSONArray jSONArray;
        JSONObject jSONObject;
        block6 : {
            jSONObject = new JSONObject();
            jSONArray = new JSONArray();
            if (!file.isFile()) break block6;
            jSONArray.put((Object)file.getName());
            return jSONArray;
        }
        File[] arrfile = file.listFiles();
        int n2 = arrfile.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            try {
                File file2 = arrfile[i2];
                if (file2.isDirectory()) {
                    jSONObject.put(file2.getName(), IronSourceStorageUtils.c(file2));
                    continue;
                }
                jSONArray.put((Object)file2.getName());
                jSONObject.put("files", (Object)jSONArray);
            }
            catch (JSONException jSONException) {
                jSONException.printStackTrace();
                break;
            }
            continue;
        }
        return jSONObject;
    }

    public static void deleteCacheDirectories(Context context) {
        IronSourceStorageUtils.a(h.r((Context)context));
        IronSourceStorageUtils.a(h.t((Context)context));
    }

    public static boolean deleteFile(c c2) {
        Class<IronSourceStorageUtils> class_ = IronSourceStorageUtils.class;
        synchronized (IronSourceStorageUtils.class) {
            if (c2.exists()) {
                boolean bl = c2.delete();
                // ** MonitorExit[var3_1] (shouldn't be in output)
                return bl;
            }
            return false;
        }
    }

    public static void deleteFilesDirectories(Context context) {
        IronSourceStorageUtils.a(h.s((Context)context));
        IronSourceStorageUtils.a(h.u((Context)context));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean deleteFolder(String string) {
        Class<IronSourceStorageUtils> class_ = IronSourceStorageUtils.class;
        synchronized (IronSourceStorageUtils.class) {
            File file = new File(string);
            if (!IronSourceStorageUtils.deleteFolderContentRecursive(file)) return false;
            boolean bl = file.delete();
            if (!bl) return false;
            return true;
        }
    }

    public static boolean deleteFolderContentRecursive(File file) {
        File[] arrfile = file.listFiles();
        boolean bl = true;
        if (arrfile != null) {
            for (File file2 : arrfile) {
                if (file2.isDirectory()) {
                    bl &= IronSourceStorageUtils.deleteFolderContentRecursive(file2);
                }
                if (file2.delete()) continue;
                bl = false;
            }
        }
        return bl;
    }

    public static void ensurePathSafety(File file, String string) {
        e e2 = a;
        if (e2 != null && e2.a.optBoolean("trvch", false)) {
            return;
        }
        String string2 = new File(string).getCanonicalPath();
        String string3 = file.getCanonicalPath();
        if (string3.startsWith(string2)) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder("illegal path access");
        stringBuilder.append(string3);
        throw new Exception(stringBuilder.toString());
    }

    public static String getCachedFilesMap(String string, String string2) {
        JSONObject jSONObject = IronSourceStorageUtils.buildFilesMap(string, string2);
        try {
            jSONObject.put("path", (Object)string2);
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        return jSONObject.toString();
    }

    public static String getDiskCacheDirPath(Context context) {
        e e2;
        File file;
        boolean bl;
        block5 : {
            block4 : {
                e e3 = a;
                if (e3 != null && e3.a.optBoolean("uxt", false)) break block4;
                int n2 = Build.VERSION.SDK_INT;
                bl = false;
                if (n2 <= 28) break block5;
            }
            bl = true;
        }
        if (bl && SDKUtils.isExternalStorageAvailable() && (file = (e2 = a) != null && e2.a() ? h.r((Context)context) : h.s((Context)context)) != null && file.canWrite()) {
            b = true;
            return file.getPath();
        }
        e e4 = a;
        File file2 = e4 != null && e4.a() ? h.t((Context)context) : h.u((Context)context);
        return file2.getPath();
    }

    public static ArrayList<c> getFilesInFolderRecursive(c c2) {
        if (c2 != null && c2.isDirectory()) {
            ArrayList arrayList = new ArrayList();
            File[] arrfile = c2.listFiles();
            if (arrfile != null) {
                int n2 = arrfile.length;
                for (int i2 = 0; i2 < n2; ++i2) {
                    c c3 = new c(arrfile[i2].getPath());
                    if (c3.isDirectory()) {
                        arrayList.addAll(IronSourceStorageUtils.getFilesInFolderRecursive(c3));
                    }
                    if (!c3.isFile()) continue;
                    arrayList.add((Object)c3);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static String getNetworkStorageDir(Context context) {
        File file = IronSourceStorageUtils.b(new File(IronSourceStorageUtils.getDiskCacheDirPath(context)));
        if (!file.exists()) {
            file.mkdir();
        }
        return file.getPath();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static long getTotalSizeOfDir(c c2) {
        long l2 = 0L;
        if (c2 != null) {
            if (!c2.isDirectory()) {
                return l2;
            }
            File[] arrfile = c2.listFiles();
            if (arrfile == null) {
                return l2;
            }
            int n2 = arrfile.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                long l3;
                c c3 = new c(arrfile[i2].getPath());
                if (c3.isFile()) {
                    l3 = c3.length();
                } else {
                    if (!c3.isDirectory()) continue;
                    l3 = IronSourceStorageUtils.getTotalSizeOfDir(c3);
                }
                l2 += l3;
            }
        }
        return l2;
    }

    public static void initializeCacheDirectory(Context context, e e2) {
        e e3;
        a = e2;
        if (e2 != null && e2.a.optBoolean("deleteCacheDir", false)) {
            IronSourceStorageUtils.deleteCacheDirectories(context);
        }
        if ((e3 = a) != null && e3.a.optBoolean("deleteFilesDir", false)) {
            IronSourceStorageUtils.deleteFilesDirectories(context);
        }
    }

    public static boolean isPathExist(String string, String string2) {
        return new File(string, string2).exists();
    }

    public static boolean isUxt() {
        return b;
    }

    public static String makeDir(String string) {
        File file = new File(string);
        if (!file.exists() && !file.mkdirs()) {
            return null;
        }
        return file.getPath();
    }

    public static String readFile(c c2) {
        String string;
        StringBuilder stringBuilder = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader((Reader)new FileReader((File)c2));
        while ((string = bufferedReader.readLine()) != null) {
            stringBuilder.append(string);
            stringBuilder.append('\n');
        }
        bufferedReader.close();
        return stringBuilder.toString();
    }

    public static boolean renameFile(String string, String string2) {
        return new File(string).renameTo(new File(string2));
    }

    public static int saveFile(byte[] arrby, String string) {
        int n2;
        byte[] arrby2;
        FileOutputStream fileOutputStream = IronSourceFilesBridge.fileOutputStreamCtor((File)new File(string));
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(arrby);
        try {
            arrby2 = new byte[102400];
            n2 = 0;
        }
        catch (Throwable throwable) {
            fileOutputStream.close();
            byteArrayInputStream.close();
            throw throwable;
        }
        do {
            int n3 = byteArrayInputStream.read(arrby2);
            if (n3 == -1) break;
            fileOutputStream.write(arrby2, 0, n3);
            n2 += n3;
        } while (true);
        fileOutputStream.close();
        byteArrayInputStream.close();
        return n2;
    }
}

