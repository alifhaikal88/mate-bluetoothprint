/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.os.Bundle
 *  android.os.Handler
 *  android.os.Message
 *  android.os.SystemClock
 *  com.unity3d.services.core.api.Request
 *  com.unity3d.services.core.cache.CacheEvent
 *  java.io.File
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.io.Serializable
 *  java.lang.Exception
 *  java.lang.IllegalStateException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.lang.Throwable
 *  java.net.MalformedURLException
 *  java.util.Arrays
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 */
package com.unity3d.services.core.cache;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.unity3d.services.core.api.Request;
import com.unity3d.services.core.cache.CacheError;
import com.unity3d.services.core.cache.CacheEvent;
import com.unity3d.services.core.cache.CacheEventSender;
import com.unity3d.services.core.device.Device;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.request.IWebRequestProgressListener;
import com.unity3d.services.core.request.NetworkIOException;
import com.unity3d.services.core.request.WebRequest;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

class CacheThreadHandler
extends Handler {
    private boolean _active = false;
    private boolean _canceled = false;
    private WebRequest _currentRequest = null;

    CacheThreadHandler() {
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    private void downloadFile(String var1_1, String var2_2, int var3_3, int var4_4, final int var5_5, HashMap<String, List<String>> var6_6, boolean var7_7, final CacheEventSender var8_8) {
        block58 : {
            block57 : {
                block56 : {
                    block55 : {
                        block54 : {
                            block53 : {
                                block52 : {
                                    block51 : {
                                        if (this._canceled != false) return;
                                        if (var1_1 == null) return;
                                        if (var2_2 == null) {
                                            return;
                                        }
                                        var9_9 = new File(var2_2);
                                        if (var7_7) {
                                            var10_10 = new StringBuilder();
                                            var10_10.append("Unity Ads cache: resuming download ");
                                            var10_10.append(var1_1);
                                            var10_10.append(" to ");
                                            var10_10.append(var2_2);
                                            var10_10.append(" at ");
                                            var10_10.append(var9_9.length());
                                            var10_10.append(" bytes");
                                            DeviceLog.debug(var10_10.toString());
                                        } else {
                                            var98_11 = new StringBuilder();
                                            var98_11.append("Unity Ads cache: start downloading ");
                                            var98_11.append(var1_1);
                                            var98_11.append(" to ");
                                            var98_11.append(var2_2);
                                            DeviceLog.debug(var98_11.toString());
                                        }
                                        if (!Device.isActiveNetworkConnected()) {
                                            DeviceLog.debug("Unity Ads cache: download cancelled, no internet connection available");
                                            var95_12 = CacheEvent.DOWNLOAD_ERROR;
                                            var96_13 = new Object[]{CacheError.NO_INTERNET, var1_1};
                                            var8_8.sendEvent(var95_12, var96_13);
                                            return;
                                        }
                                        this._active = true;
                                        var18_14 = SystemClock.elapsedRealtime();
                                        var20_15 = null;
                                        var21_16 = new FileOutputStream(var9_9, var7_7);
                                        this._currentRequest = var83_17 = this.getWebRequest(var1_1, var3_3, var4_4, var6_6);
                                        var83_17.setProgressListener(new IWebRequestProgressListener(){
                                            private long lastProgressEventTime = System.currentTimeMillis();

                                            @Override
                                            public void onRequestProgress(String string2, long l2, long l3) {
                                                if (var5_5 > 0 && System.currentTimeMillis() - this.lastProgressEventTime > (long)var5_5) {
                                                    this.lastProgressEventTime = System.currentTimeMillis();
                                                    CacheEventSender cacheEventSender = var8_8;
                                                    CacheEvent cacheEvent = CacheEvent.DOWNLOAD_PROGRESS;
                                                    Object[] arrobject = new Object[]{string2, l2, l3};
                                                    cacheEventSender.sendEvent(cacheEvent, arrobject);
                                                }
                                            }

                                            @Override
                                            public void onRequestStart(String string2, long l2, int n2, Map<String, List<String>> map) {
                                                CacheEventSender cacheEventSender = var8_8;
                                                CacheEvent cacheEvent = CacheEvent.DOWNLOAD_STARTED;
                                                Object[] arrobject = new Object[]{string2, var9_9.length(), l2 + var9_9.length(), n2, Request.getResponseHeadersMap(map)};
                                                cacheEventSender.sendEvent(cacheEvent, arrobject);
                                            }
                                        });
                                        var84_18 = this._currentRequest.makeStreamRequest((OutputStream)var21_16);
                                        this._active = false;
                                        var86_19 = this._currentRequest.getContentLength();
                                        var88_20 = this._currentRequest.isCanceled();
                                        var89_21 = this._currentRequest.getResponseCode();
                                        var90_22 = this._currentRequest.getResponseHeaders();
                                        var23_23 = var21_16;
                                        var27_24 = 1;
                                        var28_25 = 2;
                                        this.postProcessDownload(var18_14, var1_1, var9_9, var84_18, var86_19, var88_20, var89_21, var90_22, var8_8);
                                        this._currentRequest = null;
                                        try {
                                            var23_23.close();
                                            return;
                                        }
                                        catch (Exception var91_26) {
                                            DeviceLog.exception("Error closing stream", var91_26);
                                            var92_27 = CacheEvent.DOWNLOAD_ERROR;
                                            var93_28 = new Object[3];
                                            var93_28[0] = CacheError.FILE_IO_ERROR;
                                            var93_28[var27_24] = var1_1;
                                            var93_28[var28_25] = var91_26.getMessage();
                                            var8_8.sendEvent(var92_27, var93_28);
                                            return;
                                        }
                                        catch (Throwable var82_29) {
                                            var25_32 = var8_8;
                                            var24_33 = "Error closing stream";
                                            var26_34 = 3;
                                            break block51;
                                        }
                                        catch (Exception var74_35) {
                                            var25_32 = var8_8;
                                            var24_33 = "Error closing stream";
                                            var26_34 = 3;
                                            break block52;
                                        }
                                        catch (NetworkIOException var66_39) {
                                            var25_32 = var8_8;
                                            var24_33 = "Error closing stream";
                                            var26_34 = 3;
                                            break block53;
                                        }
                                        catch (IllegalStateException var58_43) {
                                            var25_32 = var8_8;
                                            var24_33 = "Error closing stream";
                                            var26_34 = 3;
                                            break block54;
                                        }
                                        catch (IOException var50_47) {
                                            var25_32 = var8_8;
                                            var24_33 = "Error closing stream";
                                            var26_34 = 3;
                                            break block55;
                                        }
                                        catch (MalformedURLException var42_51) {
                                            var25_32 = var8_8;
                                            var24_33 = "Error closing stream";
                                            var26_34 = 3;
                                            break block56;
                                        }
                                        catch (FileNotFoundException var22_55) {
                                            var25_32 = var8_8;
                                            var24_33 = "Error closing stream";
                                            var26_34 = 3;
                                            break block57;
                                        }
                                        catch (Throwable var82_30) {
                                            var23_23 = var21_16;
                                            var24_33 = "Error closing stream";
                                            var25_32 = var8_8;
                                            var26_34 = 3;
                                            var27_24 = 1;
                                            var28_25 = 2;
                                        }
                                    }
                                    var30_59 = var82_31;
                                    var20_15 = var23_23;
                                    break block58;
                                    catch (Exception var74_36) {
                                        var23_23 = var21_16;
                                        var24_33 = "Error closing stream";
                                        var25_32 = var8_8;
                                        var26_34 = 3;
                                        var27_24 = 1;
                                        var28_25 = 2;
                                    }
                                }
                                var20_15 = var23_23;
                                ** GOTO lbl180
                                catch (NetworkIOException var66_40) {
                                    var23_23 = var21_16;
                                    var24_33 = "Error closing stream";
                                    var25_32 = var8_8;
                                    var26_34 = 3;
                                    var27_24 = 1;
                                    var28_25 = 2;
                                }
                            }
                            var20_15 = var23_23;
                            ** GOTO lbl211
                            catch (IllegalStateException var58_44) {
                                var23_23 = var21_16;
                                var24_33 = "Error closing stream";
                                var25_32 = var8_8;
                                var26_34 = 3;
                                var27_24 = 1;
                                var28_25 = 2;
                            }
                        }
                        var20_15 = var23_23;
                        ** GOTO lbl240
                        catch (IOException var50_48) {
                            var23_23 = var21_16;
                            var24_33 = "Error closing stream";
                            var25_32 = var8_8;
                            var26_34 = 3;
                            var27_24 = 1;
                            var28_25 = 2;
                        }
                    }
                    var20_15 = var23_23;
                    ** GOTO lbl269
                    catch (MalformedURLException var42_52) {
                        var23_23 = var21_16;
                        var24_33 = "Error closing stream";
                        var25_32 = var8_8;
                        var26_34 = 3;
                        var27_24 = 1;
                        var28_25 = 2;
                    }
                }
                var20_15 = var23_23;
                ** GOTO lbl298
                catch (FileNotFoundException var22_56) {
                    var23_23 = var21_16;
                    var24_33 = "Error closing stream";
                    var25_32 = var8_8;
                    var26_34 = 3;
                    var27_24 = 1;
                    var28_25 = 2;
                }
            }
            var20_15 = var23_23;
            ** GOTO lbl327
            catch (Throwable var29_60) {
                block59 : {
                    var24_33 = "Error closing stream";
                    var25_32 = var8_8;
                    var26_34 = 3;
                    var27_24 = 1;
                    var28_25 = 2;
                    break block59;
                    catch (Exception var74_38) {
                        var24_33 = "Error closing stream";
                        var25_32 = var8_8;
                        var26_34 = 3;
                        var27_24 = 1;
                        var28_25 = 2;
                    }
lbl180: // 2 sources:
                    try {
                        DeviceLog.exception("Unknown error", (Exception)var74_37);
                        this._active = false;
                        var75_63 = CacheEvent.DOWNLOAD_ERROR;
                        var76_64 = new Object[var26_34];
                        var76_64[0] = CacheError.UNKNOWN_ERROR;
                        var76_64[var27_24] = var1_1;
                        var76_64[var28_25] = var74_37.getMessage();
                        var25_32.sendEvent(var75_63, var76_64);
                    }
                    catch (Throwable var29_62) {}
                    this._currentRequest = null;
                    if (var20_15 == null) return;
                    try {
                        var20_15.close();
                        return;
                    }
                    catch (Exception var78_65) {
                        DeviceLog.exception(var24_33, var78_65);
                        var79_66 = CacheEvent.DOWNLOAD_ERROR;
                        var80_67 = new Object[var26_34];
                        var80_67[0] = CacheError.FILE_IO_ERROR;
                        var80_67[var27_24] = var1_1;
                        var80_67[var28_25] = var78_65.getMessage();
                        var25_32.sendEvent(var79_66, var80_67);
                        return;
                    }
                    catch (NetworkIOException var66_42) {
                        var24_33 = "Error closing stream";
                        var25_32 = var8_8;
                        var26_34 = 3;
                        var27_24 = 1;
                        var28_25 = 2;
                    }
lbl211: // 3 sources:
                    DeviceLog.exception("Network error", (Exception)var66_41);
                    this._active = false;
                    var67_68 = CacheEvent.DOWNLOAD_ERROR;
                    var68_69 = new Object[var26_34];
                    var68_69[0] = CacheError.NETWORK_ERROR;
                    var68_69[var27_24] = var1_1;
                    var68_69[var28_25] = var66_41.getMessage();
                    var25_32.sendEvent(var67_68, var68_69);
                    this._currentRequest = null;
                    if (var20_15 == null) return;
                    try {
                        var20_15.close();
                        return;
                    }
                    catch (Exception var70_70) {
                        DeviceLog.exception(var24_33, var70_70);
                        var71_71 = CacheEvent.DOWNLOAD_ERROR;
                        var72_72 = new Object[var26_34];
                        var72_72[0] = CacheError.FILE_IO_ERROR;
                        var72_72[var27_24] = var1_1;
                        var72_72[var28_25] = var70_70.getMessage();
                        var25_32.sendEvent(var71_71, var72_72);
                        return;
                    }
                    catch (IllegalStateException var58_46) {
                        var24_33 = "Error closing stream";
                        var25_32 = var8_8;
                        var26_34 = 3;
                        var27_24 = 1;
                        var28_25 = 2;
                    }
lbl240: // 3 sources:
                    DeviceLog.exception("Illegal state", (Exception)var58_45);
                    this._active = false;
                    var59_73 = CacheEvent.DOWNLOAD_ERROR;
                    var60_74 = new Object[var26_34];
                    var60_74[0] = CacheError.ILLEGAL_STATE;
                    var60_74[var27_24] = var1_1;
                    var60_74[var28_25] = var58_45.getMessage();
                    var25_32.sendEvent(var59_73, var60_74);
                    this._currentRequest = null;
                    if (var20_15 == null) return;
                    try {
                        var20_15.close();
                        return;
                    }
                    catch (Exception var62_75) {
                        DeviceLog.exception(var24_33, var62_75);
                        var63_76 = CacheEvent.DOWNLOAD_ERROR;
                        var64_77 = new Object[var26_34];
                        var64_77[0] = CacheError.FILE_IO_ERROR;
                        var64_77[var27_24] = var1_1;
                        var64_77[var28_25] = var62_75.getMessage();
                        var25_32.sendEvent(var63_76, var64_77);
                        return;
                    }
                    catch (IOException var50_50) {
                        var24_33 = "Error closing stream";
                        var25_32 = var8_8;
                        var26_34 = 3;
                        var27_24 = 1;
                        var28_25 = 2;
                    }
lbl269: // 3 sources:
                    DeviceLog.exception("Couldn't request stream", (Exception)var50_49);
                    this._active = false;
                    var51_78 = CacheEvent.DOWNLOAD_ERROR;
                    var52_79 = new Object[var26_34];
                    var52_79[0] = CacheError.FILE_IO_ERROR;
                    var52_79[var27_24] = var1_1;
                    var52_79[var28_25] = var50_49.getMessage();
                    var25_32.sendEvent(var51_78, var52_79);
                    this._currentRequest = null;
                    if (var20_15 == null) return;
                    try {
                        var20_15.close();
                        return;
                    }
                    catch (Exception var54_80) {
                        DeviceLog.exception(var24_33, var54_80);
                        var55_81 = CacheEvent.DOWNLOAD_ERROR;
                        var56_82 = new Object[var26_34];
                        var56_82[0] = CacheError.FILE_IO_ERROR;
                        var56_82[var27_24] = var1_1;
                        var56_82[var28_25] = var54_80.getMessage();
                        var25_32.sendEvent(var55_81, var56_82);
                        return;
                    }
                    catch (MalformedURLException var42_54) {
                        var24_33 = "Error closing stream";
                        var25_32 = var8_8;
                        var26_34 = 3;
                        var27_24 = 1;
                        var28_25 = 2;
                    }
lbl298: // 3 sources:
                    DeviceLog.exception("Malformed URL", (Exception)var42_53);
                    this._active = false;
                    var43_83 = CacheEvent.DOWNLOAD_ERROR;
                    var44_84 = new Object[var26_34];
                    var44_84[0] = CacheError.MALFORMED_URL;
                    var44_84[var27_24] = var1_1;
                    var44_84[var28_25] = var42_53.getMessage();
                    var25_32.sendEvent(var43_83, var44_84);
                    this._currentRequest = null;
                    if (var20_15 == null) return;
                    try {
                        var20_15.close();
                        return;
                    }
                    catch (Exception var46_85) {
                        DeviceLog.exception(var24_33, var46_85);
                        var47_86 = CacheEvent.DOWNLOAD_ERROR;
                        var48_87 = new Object[var26_34];
                        var48_87[0] = CacheError.FILE_IO_ERROR;
                        var48_87[var27_24] = var1_1;
                        var48_87[var28_25] = var46_85.getMessage();
                        var25_32.sendEvent(var47_86, var48_87);
                        return;
                    }
                    catch (FileNotFoundException var22_58) {
                        var24_33 = "Error closing stream";
                        var25_32 = var8_8;
                        var26_34 = 3;
                        var27_24 = 1;
                        var28_25 = 2;
                    }
lbl327: // 3 sources:
                    DeviceLog.exception("Couldn't create target file", (Exception)var22_57);
                    this._active = false;
                    var35_88 = CacheEvent.DOWNLOAD_ERROR;
                    var36_89 = new Object[var26_34];
                    var36_89[0] = CacheError.FILE_IO_ERROR;
                    var36_89[var27_24] = var1_1;
                    var36_89[var28_25] = var22_57.getMessage();
                    var25_32.sendEvent(var35_88, var36_89);
                    this._currentRequest = null;
                    if (var20_15 == null) return;
                    try {
                        var20_15.close();
                        return;
                    }
                    catch (Exception var38_90) {
                        DeviceLog.exception(var24_33, var38_90);
                        var39_91 = CacheEvent.DOWNLOAD_ERROR;
                        var40_92 = new Object[var26_34];
                        var40_92[0] = CacheError.FILE_IO_ERROR;
                        var40_92[var27_24] = var1_1;
                        var40_92[var28_25] = var38_90.getMessage();
                        var25_32.sendEvent(var39_91, var40_92);
                    }
                    return;
                }
                var30_59 = var29_61;
            }
        }
        this._currentRequest = null;
        if (var20_15 == null) throw var30_59;
        try {
            var20_15.close();
            throw var30_59;
        }
        catch (Exception var31_93) {
            DeviceLog.exception(var24_33, var31_93);
            var32_94 = CacheEvent.DOWNLOAD_ERROR;
            var33_95 = new Object[var26_34];
            var33_95[0] = CacheError.FILE_IO_ERROR;
            var33_95[var27_24] = var1_1;
            var33_95[var28_25] = var31_93.getMessage();
            var25_32.sendEvent(var32_94, var33_95);
        }
        throw var30_59;
    }

    private WebRequest getWebRequest(String string2, int n2, int n3, HashMap<String, List<String>> hashMap) throws MalformedURLException {
        HashMap hashMap2 = new HashMap();
        if (hashMap != null) {
            hashMap2.putAll(hashMap);
        }
        WebRequest webRequest = new WebRequest(string2, "GET", (Map<String, List<String>>)hashMap2, n2, n3);
        return webRequest;
    }

    private void postProcessDownload(long l2, String string2, File file, long l3, long l4, boolean bl, int n2, Map<String, List<String>> map, CacheEventSender cacheEventSender) {
        long l5 = SystemClock.elapsedRealtime() - l2;
        if (!file.setReadable(true, false)) {
            DeviceLog.debug("Unity Ads cache: could not set file readable!");
        }
        if (!bl) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Unity Ads cache: File ");
            stringBuilder.append(file.getName());
            stringBuilder.append(" of ");
            stringBuilder.append(l3);
            stringBuilder.append(" bytes downloaded in ");
            stringBuilder.append(l5);
            stringBuilder.append("ms");
            DeviceLog.debug(stringBuilder.toString());
            CacheEvent cacheEvent = CacheEvent.DOWNLOAD_END;
            Object[] arrobject = new Object[]{string2, l3, l4, l5, n2, Request.getResponseHeadersMap(map)};
            cacheEventSender.sendEvent(cacheEvent, arrobject);
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unity Ads cache: downloading of ");
        stringBuilder.append(string2);
        stringBuilder.append(" stopped");
        DeviceLog.debug(stringBuilder.toString());
        CacheEvent cacheEvent = CacheEvent.DOWNLOAD_STOPPED;
        Object[] arrobject = new Object[]{string2, l3, l4, l5, n2, Request.getResponseHeadersMap(map)};
        cacheEventSender.sendEvent(cacheEvent, arrobject);
    }

    public void handleMessage(Message message) {
        HashMap hashMap;
        Bundle bundle = message.getData();
        String string2 = bundle.getString("source");
        bundle.remove("source");
        String string3 = bundle.getString("target");
        bundle.remove("target");
        int n2 = bundle.getInt("connectTimeout");
        bundle.remove("connectTimeout");
        int n3 = bundle.getInt("readTimeout");
        bundle.remove("readTimeout");
        int n4 = bundle.getInt("progressInterval");
        bundle.remove("progressInterval");
        boolean bl = bundle.getBoolean("append", false);
        bundle.remove("append");
        CacheEventSender cacheEventSender = (CacheEventSender)bundle.getSerializable("cacheEventSender");
        bundle.remove("cacheEventSender");
        if (bundle.size() > 0) {
            DeviceLog.debug("There are headers left in data, reading them");
            HashMap hashMap2 = new HashMap();
            for (String string4 : bundle.keySet()) {
                hashMap2.put((Object)string4, (Object)Arrays.asList((Object[])bundle.getStringArray(string4)));
            }
            hashMap = hashMap2;
        } else {
            hashMap = null;
        }
        File file = new File(string3);
        if (bl && !file.exists() || !bl && file.exists()) {
            this._active = false;
            CacheEvent cacheEvent = CacheEvent.DOWNLOAD_ERROR;
            Object[] arrobject = new Object[]{CacheError.FILE_STATE_WRONG, string2, string3, bl, file.exists()};
            cacheEventSender.sendEvent(cacheEvent, arrobject);
            return;
        }
        if (message.what != 1) {
            return;
        }
        this.downloadFile(string2, string3, n2, n3, n4, (HashMap<String, List<String>>)hashMap, bl, cacheEventSender);
    }

    public boolean isActive() {
        return this._active;
    }

    public void setCancelStatus(boolean bl) {
        WebRequest webRequest;
        this._canceled = bl;
        if (bl && (webRequest = this._currentRequest) != null) {
            this._active = false;
            webRequest.cancel();
        }
    }

}

