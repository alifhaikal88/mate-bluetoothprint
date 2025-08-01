/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.content.res.Configuration
 *  android.content.res.Resources
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.view.Display
 *  android.view.Display$HdrCapabilities
 *  android.view.WindowManager
 *  com.unity3d.services.core.configuration.ExperimentsReader
 *  com.unity3d.services.core.configuration.IExperiments
 *  com.unity3d.services.core.misc.Utilities
 *  com.unity3d.services.core.request.metrics.SDKMetricsSender
 *  java.lang.Class
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.concurrent.atomic.AtomicBoolean
 */
package com.unity3d.services.core.device.reader;

import android.app.Activity;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.Display;
import android.view.WindowManager;
import com.unity3d.services.core.configuration.ExperimentsReader;
import com.unity3d.services.core.configuration.IExperiments;
import com.unity3d.services.core.device.reader.IHdrInfoReader;
import com.unity3d.services.core.misc.Utilities;
import com.unity3d.services.core.request.metrics.Metric;
import com.unity3d.services.core.request.metrics.SDKMetricsSender;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class HdrInfoReader
implements IHdrInfoReader {
    private static final AtomicBoolean _hdrMetricsCaptured = new AtomicBoolean(false);
    private static volatile HdrInfoReader _instance;
    private final SDKMetricsSender _sdkMetricsSender = (SDKMetricsSender)Utilities.getService(SDKMetricsSender.class);

    private HdrInfoReader() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static HdrInfoReader getInstance() {
        if (_instance != null) return _instance;
        Class<HdrInfoReader> class_ = HdrInfoReader.class;
        synchronized (HdrInfoReader.class) {
            if (_instance != null) return _instance;
            _instance = new HdrInfoReader();
            // ** MonitorExit[var1] (shouldn't be in output)
            return _instance;
        }
    }

    @Override
    public void captureHDRCapabilityMetrics(Activity activity, ExperimentsReader experimentsReader) {
        if (activity == null) {
            return;
        }
        if (!experimentsReader.getCurrentlyActiveExperiments().isCaptureHDRCapabilitiesEnabled()) {
            return;
        }
        AtomicBoolean atomicBoolean = _hdrMetricsCaptured;
        int n = 0;
        if (atomicBoolean.compareAndSet(false, true)) {
            int n2;
            int n3;
            int n4;
            int n5;
            ArrayList arrayList = new ArrayList(5);
            if (Build.VERSION.SDK_INT >= 24) {
                Display.HdrCapabilities hdrCapabilities = ((WindowManager)activity.getSystemService("window")).getDefaultDisplay().getHdrCapabilities();
                int[] arrn = hdrCapabilities.getSupportedHdrTypes();
                int n6 = arrn.length;
                int n7 = 0;
                n3 = 0;
                n5 = 0;
                n4 = 0;
                for (int i = 0; i < n6; ++i) {
                    int n8 = arrn[i];
                    if (n8 != 1) {
                        if (n8 != 2) {
                            if (n8 != 3) {
                                if (n8 != 4) continue;
                                n5 = 1;
                                continue;
                            }
                            n4 = 1;
                            continue;
                        }
                        n3 = 1;
                        continue;
                    }
                    n7 = 1;
                }
                long l = Math.round((float)hdrCapabilities.getDesiredMaxAverageLuminance());
                long l2 = Math.round((float)hdrCapabilities.getDesiredMaxLuminance());
                long l3 = Math.round((float)hdrCapabilities.getDesiredMinLuminance());
                arrayList.add((Object)new Metric("native_device_hdr_lum_max_average", l));
                arrayList.add((Object)new Metric("native_device_hdr_lum_max", l2));
                arrayList.add((Object)new Metric("native_device_hdr_lum_min", l3));
                if (Build.VERSION.SDK_INT >= 26) {
                    n2 = activity.getResources().getConfiguration().isScreenHdr() ? 1 : 0;
                    n = n7;
                } else {
                    n = n7;
                    n2 = 0;
                }
            } else {
                n2 = 0;
                n3 = 0;
                n5 = 0;
                n4 = 0;
            }
            arrayList.add((Object)new Metric("native_device_hdr_dolby_vision", n));
            arrayList.add((Object)new Metric("native_device_hdr_hdr10", n3));
            arrayList.add((Object)new Metric("native_device_hdr_hdr10_plus", n5));
            arrayList.add((Object)new Metric("native_device_hdr_hlg", n4));
            arrayList.add((Object)new Metric("native_device_hdr_screen_hdr", n2));
            this._sdkMetricsSender.sendMetrics((List)arrayList);
        }
    }
}

