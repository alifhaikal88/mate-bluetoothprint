/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.media.MediaMetadataRetriever
 *  android.util.Base64
 *  android.util.SparseArray
 *  com.unity3d.services.core.api.Request
 *  com.unity3d.services.core.cache.CacheDirectory
 *  com.unity3d.services.core.cache.CacheError
 *  com.unity3d.services.core.cache.CacheThread
 *  com.unity3d.services.core.device.Device
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.properties.ClientProperties
 *  com.unity3d.services.core.properties.SdkProperties
 *  com.unity3d.services.core.webview.bridge.IEventSender
 *  com.unity3d.services.core.webview.bridge.SharedInstances
 *  com.unity3d.services.core.webview.bridge.WebViewCallback
 *  com.unity3d.services.core.webview.bridge.WebViewExposed
 *  java.io.File
 *  java.io.FilenameFilter
 *  java.io.IOException
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Enum
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.ByteBuffer
 *  java.nio.CharBuffer
 *  java.nio.charset.Charset
 *  java.util.HashMap
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.unity3d.services.core.api;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.util.Base64;
import android.util.SparseArray;
import com.unity3d.services.core.api.Request;
import com.unity3d.services.core.cache.CacheDirectory;
import com.unity3d.services.core.cache.CacheDirectoryType;
import com.unity3d.services.core.cache.CacheError;
import com.unity3d.services.core.cache.CacheThread;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.properties.ClientProperties;
import com.unity3d.services.core.properties.SdkProperties;
import com.unity3d.services.core.request.WebRequestError;
import com.unity3d.services.core.webview.bridge.IEventSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import com.unity3d.services.core.webview.bridge.WebViewCallback;
import com.unity3d.services.core.webview.bridge.WebViewExposed;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Cache {
    @WebViewExposed
    public static void deleteFile(String string, WebViewCallback webViewCallback) {
        if (new File(Cache.fileIdToFilename(string)).delete()) {
            webViewCallback.invoke(new Object[0]);
            return;
        }
        webViewCallback.error((Enum)CacheError.FILE_IO_ERROR, new Object[0]);
    }

    @WebViewExposed
    public static void download(String string, String string2, JSONArray jSONArray, Boolean bl, WebViewCallback webViewCallback) {
        HashMap hashMap;
        if (CacheThread.isActive()) {
            webViewCallback.error((Enum)CacheError.FILE_ALREADY_CACHING, new Object[0]);
            return;
        }
        if (!Device.isActiveNetworkConnected()) {
            webViewCallback.error((Enum)CacheError.NO_INTERNET, new Object[0]);
            return;
        }
        try {
            hashMap = Request.getHeadersMap((JSONArray)jSONArray);
        }
        catch (Exception exception) {
            DeviceLog.exception("Error mapping headers for the request", exception);
            webViewCallback.error((Enum)WebRequestError.MAPPING_HEADERS_FAILED, new Object[]{string, string2});
            return;
        }
        CacheThread.download((String)string, (String)Cache.fileIdToFilename(string2), (HashMap)hashMap, (boolean)bl, (IEventSender)SharedInstances.INSTANCE.getWebViewEventSender());
        webViewCallback.invoke(new Object[0]);
    }

    private static String fileIdToFilename(String string) {
        if (SdkProperties.getCacheDirectory() == null) {
            return "";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object)SdkProperties.getCacheDirectory());
        stringBuilder.append("/");
        stringBuilder.append(SdkProperties.getCacheFilePrefix());
        stringBuilder.append(string);
        return stringBuilder.toString();
    }

    @WebViewExposed
    public static void getCacheDirectoryExists(WebViewCallback webViewCallback) {
        File file = SdkProperties.getCacheDirectory();
        if (file == null) {
            webViewCallback.error((Enum)CacheError.CACHE_DIRECTORY_NULL, new Object[0]);
            return;
        }
        Object[] arrobject = new Object[]{file.exists()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getCacheDirectoryType(WebViewCallback webViewCallback) {
        CacheDirectory cacheDirectory = SdkProperties.getCacheDirectoryObject();
        if (cacheDirectory != null && cacheDirectory.getCacheDirectory(ClientProperties.getApplicationContext()) != null) {
            if (!cacheDirectory.getCacheDirectory(ClientProperties.getApplicationContext()).exists()) {
                webViewCallback.error((Enum)CacheError.CACHE_DIRECTORY_DOESNT_EXIST, new Object[0]);
                return;
            }
            CacheDirectoryType cacheDirectoryType = cacheDirectory.getType();
            if (cacheDirectoryType == null) {
                webViewCallback.error((Enum)CacheError.CACHE_DIRECTORY_TYPE_NULL, new Object[0]);
                return;
            }
            Object[] arrobject = new Object[]{cacheDirectoryType.name()};
            webViewCallback.invoke(arrobject);
            return;
        }
        webViewCallback.error((Enum)CacheError.CACHE_DIRECTORY_NULL, new Object[0]);
    }

    @WebViewExposed
    public static void getFileContent(String string, String string2, WebViewCallback webViewCallback) {
        String string3;
        block9 : {
            String string4;
            block8 : {
                byte[] arrby;
                block7 : {
                    block6 : {
                        string3 = Cache.fileIdToFilename(string);
                        File file = new File(string3);
                        if (!file.exists()) {
                            webViewCallback.error((Enum)CacheError.FILE_NOT_FOUND, new Object[]{string, string3});
                            return;
                        }
                        try {
                            arrby = Utilities.readFileBytes((File)file);
                            if (string2 != null) break block6;
                        }
                        catch (IOException iOException) {
                            CacheError cacheError = CacheError.FILE_IO_ERROR;
                            Object[] arrobject = new Object[3];
                            arrobject[0] = string;
                            arrobject[1] = string3;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(iOException.getMessage());
                            stringBuilder.append(", ");
                            stringBuilder.append(iOException.getClass().getName());
                            arrobject[2] = stringBuilder.toString();
                            webViewCallback.error((Enum)cacheError, arrobject);
                            return;
                        }
                        webViewCallback.error((Enum)CacheError.UNSUPPORTED_ENCODING, new Object[]{string, string3, string2});
                        return;
                    }
                    if (!string2.equals((Object)"UTF-8")) break block7;
                    ByteBuffer byteBuffer = ByteBuffer.wrap((byte[])arrby);
                    string4 = Charset.forName((String)"UTF-8").decode(byteBuffer).toString();
                    break block8;
                }
                if (!string2.equals((Object)"Base64")) break block9;
                string4 = Base64.encodeToString((byte[])arrby, (int)2);
            }
            webViewCallback.invoke(new Object[]{string4});
            return;
        }
        webViewCallback.error((Enum)CacheError.UNSUPPORTED_ENCODING, new Object[]{string, string3, string2});
    }

    @WebViewExposed
    public static void getFileInfo(String string, WebViewCallback webViewCallback) {
        try {
            webViewCallback.invoke(new Object[]{Cache.getFileJson(string)});
            return;
        }
        catch (JSONException jSONException) {
            DeviceLog.exception("Error creating JSON", (Exception)((Object)jSONException));
            webViewCallback.error((Enum)CacheError.JSON_ERROR, new Object[0]);
            return;
        }
    }

    private static JSONObject getFileJson(String string) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("id", (Object)string);
        File file = new File(Cache.fileIdToFilename(string));
        if (file.exists()) {
            jSONObject.put("found", true);
            jSONObject.put("size", file.length());
            jSONObject.put("mtime", file.lastModified());
            return jSONObject;
        }
        jSONObject.put("found", false);
        return jSONObject;
    }

    @WebViewExposed
    public static void getFilePath(String string, WebViewCallback webViewCallback) {
        if (new File(Cache.fileIdToFilename(string)).exists()) {
            Object[] arrobject = new Object[]{Cache.fileIdToFilename(string)};
            webViewCallback.invoke(arrobject);
            return;
        }
        webViewCallback.error((Enum)CacheError.FILE_NOT_FOUND, new Object[0]);
    }

    @WebViewExposed
    public static void getFiles(WebViewCallback webViewCallback) {
        File file = SdkProperties.getCacheDirectory();
        if (file == null) {
            return;
        }
        DeviceLog.debug("Unity Ads cache: checking app directory for Unity Ads cached files");
        File[] arrfile = file.listFiles(new FilenameFilter(){

            public boolean accept(File file, String string) {
                return string.startsWith(SdkProperties.getCacheFilePrefix());
            }
        });
        if (arrfile == null || arrfile.length == 0) {
            Object[] arrobject = new Object[]{new JSONArray()};
            webViewCallback.invoke(arrobject);
        }
        JSONArray jSONArray = new JSONArray();
        int n = arrfile.length;
        for (int i = 0; i < n; ++i) {
            File file2 = arrfile[i];
            String string = file2.getName().substring(SdkProperties.getCacheFilePrefix().length());
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unity Ads cache: found ");
            stringBuilder.append(string);
            stringBuilder.append(", ");
            stringBuilder.append(file2.length());
            stringBuilder.append(" bytes");
            DeviceLog.debug(stringBuilder.toString());
            jSONArray.put((Object)Cache.getFileJson(string));
        }
        try {
            webViewCallback.invoke(new Object[]{jSONArray});
            return;
        }
        catch (JSONException jSONException) {
            DeviceLog.exception("Error creating JSON", (Exception)((Object)jSONException));
            webViewCallback.error((Enum)CacheError.JSON_ERROR, new Object[0]);
            return;
        }
    }

    @WebViewExposed
    public static void getFreeSpace(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getFreeSpace((File)SdkProperties.getCacheDirectory())};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getHash(String string, WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Utilities.Sha256((String)string)};
        webViewCallback.invoke(arrobject);
    }

    private static SparseArray<String> getMetaData(String string, JSONArray jSONArray) throws JSONException, IOException, RuntimeException {
        IOException iOException;
        File file = new File(string);
        SparseArray sparseArray = new SparseArray();
        if (file.exists()) {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            for (int i = 0; i < jSONArray.length(); ++i) {
                int n = jSONArray.getInt(i);
                String string2 = mediaMetadataRetriever.extractMetadata(n);
                if (string2 == null) continue;
                sparseArray.put(n, (Object)string2);
            }
            return sparseArray;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("File: ");
        stringBuilder.append(file.getAbsolutePath());
        stringBuilder.append(" doesn't exist");
        iOException = new IOException(stringBuilder.toString());
        throw iOException;
    }

    @WebViewExposed
    public static void getMetaData(String string, JSONArray jSONArray, WebViewCallback webViewCallback) {
        SparseArray<String> sparseArray;
        String string2 = Cache.fileIdToFilename(string);
        try {
            sparseArray = Cache.getMetaData(string2, jSONArray);
        }
        catch (IOException iOException) {
            CacheError cacheError = CacheError.FILE_IO_ERROR;
            Object[] arrobject = new Object[]{iOException.getMessage()};
            webViewCallback.error((Enum)cacheError, arrobject);
            return;
        }
        catch (RuntimeException runtimeException) {
            CacheError cacheError = CacheError.INVALID_ARGUMENT;
            Object[] arrobject = new Object[]{runtimeException.getMessage()};
            webViewCallback.error((Enum)cacheError, arrobject);
            return;
        }
        catch (JSONException jSONException) {
            CacheError cacheError = CacheError.JSON_ERROR;
            Object[] arrobject = new Object[]{jSONException.getMessage()};
            webViewCallback.error((Enum)cacheError, arrobject);
            return;
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i = 0; i < sparseArray.size(); ++i) {
            JSONArray jSONArray3 = new JSONArray();
            jSONArray3.put(sparseArray.keyAt(i));
            jSONArray3.put(sparseArray.valueAt(i));
            jSONArray2.put((Object)jSONArray3);
        }
        webViewCallback.invoke(new Object[]{jSONArray2});
        return;
    }

    @WebViewExposed
    public static void getProgressInterval(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{CacheThread.getProgressInterval()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getTimeouts(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{CacheThread.getConnectTimeout(), CacheThread.getReadTimeout()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void getTotalSpace(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{Device.getTotalSpace((File)SdkProperties.getCacheDirectory())};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void isCaching(WebViewCallback webViewCallback) {
        Object[] arrobject = new Object[]{CacheThread.isActive()};
        webViewCallback.invoke(arrobject);
    }

    @WebViewExposed
    public static void recreateCacheDirectory(WebViewCallback webViewCallback) {
        if (SdkProperties.getCacheDirectory().exists()) {
            webViewCallback.error((Enum)CacheError.CACHE_DIRECTORY_EXISTS, new Object[0]);
            return;
        }
        SdkProperties.setCacheDirectory(null);
        if (SdkProperties.getCacheDirectory() == null) {
            webViewCallback.error((Enum)CacheError.CACHE_DIRECTORY_NULL, new Object[0]);
            return;
        }
        webViewCallback.invoke(new Object[0]);
    }

    /*
     * Exception decompiling
     */
    @WebViewExposed
    public static void setFileContent(String var0, String var1, String var2, WebViewCallback var3) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl139 : ILOAD : trying to set 1 previously set to 0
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

    @WebViewExposed
    public static void setProgressInterval(Integer n, WebViewCallback webViewCallback) {
        CacheThread.setProgressInterval((int)n);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void setTimeouts(Integer n, Integer n2, WebViewCallback webViewCallback) {
        CacheThread.setConnectTimeout((int)n);
        CacheThread.setReadTimeout((int)n2);
        webViewCallback.invoke(new Object[0]);
    }

    @WebViewExposed
    public static void stop(WebViewCallback webViewCallback) {
        if (!CacheThread.isActive()) {
            webViewCallback.error((Enum)CacheError.NOT_CACHING, new Object[0]);
            return;
        }
        CacheThread.cancel();
        webViewCallback.invoke(new Object[0]);
    }

}

