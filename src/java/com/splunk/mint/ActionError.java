/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.ActivityManager
 *  android.app.ActivityManager$MemoryInfo
 *  android.content.Context
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.text.DecimalFormat
 *  java.util.HashMap
 *  org.json.JSONArray
 *  org.json.JSONException
 *  org.json.JSONObject
 */
package com.splunk.mint;

import android.app.ActivityManager;
import android.content.Context;
import com.splunk.mint.BaseDTO;
import com.splunk.mint.BreadcrumbsLimited;
import com.splunk.mint.DataSaver;
import com.splunk.mint.EnumStateStatus;
import com.splunk.mint.InterfaceDataType;
import com.splunk.mint.NetSender;
import com.splunk.mint.Properties;
import com.splunk.mint.StacktraceHash;
import com.splunk.mint.Utils;
import java.text.DecimalFormat;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

class ActionError
extends BaseDTO
implements InterfaceDataType {
    private JSONArray breadcrumbs;
    private String errorHash;
    private byte gpsStatus;
    private Boolean handled;
    private String klass;
    private String memAppAvailable;
    private String memAppMax;
    private String memAppTotal;
    private String memSysAvailable = null;
    private String memSysLow;
    private String memSysThreshold;
    private String memSysTotal = null;
    private String message;
    private String stacktrace;
    private String where;

    public ActionError(byte by, String string2, byte by2, HashMap<String, Object> hashMap) {
        super(by, hashMap);
        this.stacktrace = string2;
        this.handled = by2 == 0 ? Boolean.valueOf((boolean)true) : Boolean.valueOf((boolean)false);
        HashMap<String, String> hashMap2 = StacktraceHash.manipulateStacktrace(Properties.APP_PACKAGE, string2);
        this.klass = (String)hashMap2.get((Object)"klass");
        this.message = (String)hashMap2.get((Object)"message");
        this.errorHash = (String)hashMap2.get((Object)"errorHash");
        this.where = (String)hashMap2.get((Object)"where");
        this.gpsStatus = Properties.IS_GPS_ON;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Runtime runtime = Runtime.getRuntime();
        if (!this.handled.booleanValue()) {
            HashMap<String, String> hashMap3 = Utils.getMemoryInfo();
            this.memSysTotal = (String)hashMap3.get((Object)"memTotal");
            this.memSysAvailable = (String)hashMap3.get((Object)"memFree");
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        double d2 = memoryInfo.threshold;
        Double.isNaN((double)d2);
        this.memSysThreshold = String.valueOf((Object)decimalFormat.format(d2 / 1048576.0));
        this.memSysLow = String.valueOf((boolean)memoryInfo.lowMemory);
        double d3 = runtime.maxMemory();
        Double.isNaN((double)d3);
        this.memAppMax = String.valueOf((Object)decimalFormat.format(d3 / 1048576.0));
        double d4 = runtime.freeMemory();
        Double.isNaN((double)d4);
        this.memAppAvailable = String.valueOf((Object)decimalFormat.format(d4 / 1048576.0));
        double d5 = runtime.totalMemory();
        Double.isNaN((double)d5);
        this.memAppTotal = String.valueOf((Object)decimalFormat.format(d5 / 1048576.0));
        this.breadcrumbs = Properties.breadcrumbs.getList();
    }

    public ActionError(byte by, String string2, String string3, String string4, String string5, HashMap<String, Object> hashMap, byte by2) {
        super(by, hashMap);
        this.stacktrace = string5;
        this.handled = by2 == 0 ? Boolean.valueOf((boolean)true) : Boolean.valueOf((boolean)false);
        this.klass = string3;
        this.message = string2;
        this.errorHash = StacktraceHash.getMD5ForJavascriptError(string5);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("line: ");
        stringBuilder.append(string4);
        this.where = stringBuilder.toString();
        this.gpsStatus = Properties.IS_GPS_ON;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Runtime runtime = Runtime.getRuntime();
        if (!this.handled.booleanValue()) {
            HashMap<String, String> hashMap2 = Utils.getMemoryInfo();
            this.memSysTotal = (String)hashMap2.get((Object)"memTotal");
            this.memSysAvailable = (String)hashMap2.get((Object)"memFree");
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.##");
        double d2 = memoryInfo.threshold;
        Double.isNaN((double)d2);
        this.memSysThreshold = String.valueOf((Object)decimalFormat.format(d2 / 1048576.0));
        this.memSysLow = String.valueOf((boolean)memoryInfo.lowMemory);
        double d3 = runtime.maxMemory();
        Double.isNaN((double)d3);
        this.memAppMax = String.valueOf((Object)decimalFormat.format(d3 / 1048576.0));
        double d4 = runtime.freeMemory();
        Double.isNaN((double)d4);
        this.memAppAvailable = String.valueOf((Object)decimalFormat.format(d4 / 1048576.0));
        double d5 = runtime.totalMemory();
        Double.isNaN((double)d5);
        this.memAppTotal = String.valueOf((Object)decimalFormat.format(d5 / 1048576.0));
        this.breadcrumbs = Properties.breadcrumbs.getList();
    }

    protected final String getErrorHash() {
        return this.errorHash;
    }

    @Override
    public void save() {
        DataSaver.save(this.toJsonLine());
    }

    @Override
    public void send(Context context, boolean bl) {
        NetSender.send(this.toJsonLine(), bl);
    }

    @Override
    public void send(boolean bl) {
        NetSender.send(this.toJsonLine(), bl);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String toJsonLine() {
        JSONObject jSONObject = this.getBasicDataFixtureJson();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", (Object)this.stacktrace);
            jSONObject.put("stacktrace", (Object)jSONObject2);
            jSONObject.put("threadCrashed", (Object)"0");
            jSONObject.put("handled", (Object)this.handled);
            jSONObject.put("klass", (Object)this.klass);
            jSONObject.put("message", (Object)this.message);
            jSONObject.put("errorHash", (Object)this.errorHash);
            jSONObject.put("where", (Object)this.where);
            jSONObject.put("rooted", Properties.HAS_ROOT);
            jSONObject.put("gpsStatus", (Object)EnumStateStatus.getStringFromStatus(this.gpsStatus));
            jSONObject.put("breadcrumbs", (Object)this.breadcrumbs);
            jSONObject.put("memSysLow", (Object)this.memSysLow);
            if (!this.handled.booleanValue()) {
                jSONObject.put("memSysTotal", (Object)this.memSysTotal);
                jSONObject.put("memSysAvailable", (Object)this.memSysAvailable);
            }
            jSONObject.put("memSysThreshold", (Object)this.memSysThreshold);
            jSONObject.put("memAppMax", (Object)this.memAppMax);
            jSONObject.put("memAppAvailable", (Object)this.memAppAvailable);
            jSONObject.put("memAppTotal", (Object)this.memAppTotal);
            boolean bl = Properties.SEND_LOG;
            if (bl) {
                jSONObject.put("log", (Object)Utils.readLogs());
            } else {
                jSONObject.put("log", (Object)"NA");
            }
        }
        catch (JSONException jSONException) {
            jSONException.printStackTrace();
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(jSONObject.toString());
        stringBuilder.append(Properties.getSeparator((byte)0));
        return stringBuilder.toString();
    }
}

