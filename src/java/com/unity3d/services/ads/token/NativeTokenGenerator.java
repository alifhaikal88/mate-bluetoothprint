/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.util.Base64
 *  com.unity3d.services.ads.token.INativeTokenGenerator
 *  com.unity3d.services.ads.token.INativeTokenGeneratorListener
 *  com.unity3d.services.core.device.reader.IDeviceInfoReader
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.concurrent.ExecutorService
 */
package com.unity3d.services.ads.token;

import android.util.Base64;
import com.unity3d.services.ads.token.INativeTokenGenerator;
import com.unity3d.services.ads.token.INativeTokenGeneratorListener;
import com.unity3d.services.core.device.reader.DeviceInfoReaderCompressor;
import com.unity3d.services.core.device.reader.IDeviceInfoReader;
import com.unity3d.services.core.device.reader.builder.DeviceInfoReaderBuilder;
import com.unity3d.services.core.log.DeviceLog;
import java.util.concurrent.ExecutorService;

public class NativeTokenGenerator
implements INativeTokenGenerator {
    private static final String DEFAULT_NATIVE_TOKEN_PREFIX = "1:";
    private DeviceInfoReaderBuilder _deviceInfoReaderBuilder;
    private ExecutorService _executorService;
    private String _prependStr;

    public NativeTokenGenerator(ExecutorService executorService, DeviceInfoReaderBuilder deviceInfoReaderBuilder) {
        this(executorService, deviceInfoReaderBuilder, DEFAULT_NATIVE_TOKEN_PREFIX);
    }

    public NativeTokenGenerator(ExecutorService executorService, DeviceInfoReaderBuilder deviceInfoReaderBuilder, String string) {
        this._executorService = executorService;
        this._deviceInfoReaderBuilder = deviceInfoReaderBuilder;
        this._prependStr = string;
    }

    public void generateToken(final INativeTokenGeneratorListener iNativeTokenGeneratorListener) {
        this._executorService.execute(new Runnable(){

            public void run() {
                try {
                    String string = Base64.encodeToString((byte[])new DeviceInfoReaderCompressor(NativeTokenGenerator.this._deviceInfoReaderBuilder.build()).getDeviceData(), (int)2);
                    if (NativeTokenGenerator.this._prependStr != null && !NativeTokenGenerator.this._prependStr.isEmpty()) {
                        StringBuilder stringBuilder = new StringBuilder(NativeTokenGenerator.this._prependStr.length() + string.length());
                        stringBuilder.append(NativeTokenGenerator.this._prependStr);
                        stringBuilder.append(string);
                        iNativeTokenGeneratorListener.onReady(stringBuilder.toString());
                        return;
                    }
                    iNativeTokenGeneratorListener.onReady(string);
                    return;
                }
                catch (Exception exception) {
                    DeviceLog.exception("Unity Ads failed to generate token.", exception);
                    iNativeTokenGeneratorListener.onReady(null);
                    return;
                }
            }
        });
    }

}

