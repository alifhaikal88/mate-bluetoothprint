/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.concurrent.TimeUnit
 */
package com.unity3d.services.core.request.metrics;

import com.unity3d.services.core.request.metrics.Metric;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

public class ScarMetric {
    private static final String ASYNC_PREFIX = "async";
    private static final String HB_SIGNALS_FETCH_FAILURE = "native_hb_signals_%s_fetch_failure";
    private static final String HB_SIGNALS_FETCH_START = "native_hb_signals_%s_fetch_start";
    private static final String HB_SIGNALS_FETCH_SUCCESS = "native_hb_signals_%s_fetch_success";
    private static final String HB_SIGNALS_UPLOAD_FAILURE = "native_hb_signals_%s_upload_failure";
    private static final String HB_SIGNALS_UPLOAD_START = "native_hb_signals_%s_upload_start";
    private static final String HB_SIGNALS_UPLOAD_SUCCESS = "native_hb_signals_%s_upload_success";
    private static final String REASON = "reason";
    private static final String SYNC_PREFIX = "sync";
    private static long _fetchStartTime;
    private static long _uploadStartTime;

    private static long getTotalFetchTime() {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - _fetchStartTime);
    }

    private static long getTotalUploadTime() {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - _uploadStartTime);
    }

    public static Metric hbSignalsFetchFailure(boolean bl, String string) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)REASON, (Object)string);
        Object[] arrobject = new Object[1];
        String string2 = bl ? ASYNC_PREFIX : SYNC_PREFIX;
        arrobject[0] = string2;
        return new Metric(String.format((String)HB_SIGNALS_FETCH_FAILURE, (Object[])arrobject), ScarMetric.getTotalFetchTime(), (Map<String, String>)hashMap);
    }

    public static Metric hbSignalsFetchStart(boolean bl) {
        _fetchStartTime = System.nanoTime();
        Object[] arrobject = new Object[1];
        String string = bl ? ASYNC_PREFIX : SYNC_PREFIX;
        arrobject[0] = string;
        return new Metric(String.format((String)HB_SIGNALS_FETCH_START, (Object[])arrobject), null);
    }

    public static Metric hbSignalsFetchSuccess(boolean bl) {
        Object[] arrobject = new Object[1];
        String string = bl ? ASYNC_PREFIX : SYNC_PREFIX;
        arrobject[0] = string;
        return new Metric(String.format((String)HB_SIGNALS_FETCH_SUCCESS, (Object[])arrobject), ScarMetric.getTotalFetchTime());
    }

    public static Metric hbSignalsUploadFailure(boolean bl, String string) {
        HashMap hashMap = new HashMap();
        hashMap.put((Object)REASON, (Object)string);
        Object[] arrobject = new Object[1];
        String string2 = bl ? ASYNC_PREFIX : SYNC_PREFIX;
        arrobject[0] = string2;
        return new Metric(String.format((String)HB_SIGNALS_UPLOAD_FAILURE, (Object[])arrobject), ScarMetric.getTotalUploadTime(), (Map<String, String>)hashMap);
    }

    public static Metric hbSignalsUploadStart(boolean bl) {
        _uploadStartTime = System.nanoTime();
        Object[] arrobject = new Object[1];
        String string = bl ? ASYNC_PREFIX : SYNC_PREFIX;
        arrobject[0] = string;
        return new Metric(String.format((String)HB_SIGNALS_UPLOAD_START, (Object[])arrobject), null);
    }

    public static Metric hbSignalsUploadSuccess(boolean bl) {
        Object[] arrobject = new Object[1];
        String string = bl ? ASYNC_PREFIX : SYNC_PREFIX;
        arrobject[0] = string;
        return new Metric(String.format((String)HB_SIGNALS_UPLOAD_SUCCESS, (Object[])arrobject), ScarMetric.getTotalUploadTime());
    }
}

