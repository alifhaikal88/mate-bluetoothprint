/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.unity3d.services.core.device.reader.IDeviceInfoDataCompressor
 *  com.unity3d.services.core.device.reader.IDeviceInfoReader
 *  java.io.ByteArrayOutputStream
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Map
 *  java.util.zip.GZIPOutputStream
 *  org.json.JSONObject
 */
package com.unity3d.services.core.device.reader;

import com.unity3d.services.core.device.reader.IDeviceInfoDataCompressor;
import com.unity3d.services.core.device.reader.IDeviceInfoReader;
import com.unity3d.services.core.log.DeviceLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

public class DeviceInfoReaderCompressor
implements IDeviceInfoDataCompressor {
    public final IDeviceInfoReader _deviceInfoReader;

    public DeviceInfoReaderCompressor(IDeviceInfoReader iDeviceInfoReader) {
        this._deviceInfoReader = iDeviceInfoReader;
    }

    public byte[] compressDeviceInfo(Map<String, Object> map) {
        if (map != null) {
            String string = new JSONObject(map).toString();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(string.length());
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream((OutputStream)byteArrayOutputStream);
                gZIPOutputStream.write(string.getBytes());
                gZIPOutputStream.flush();
                gZIPOutputStream.close();
                byteArrayOutputStream.close();
                byte[] arrby = byteArrayOutputStream.toByteArray();
                return arrby;
            }
            catch (IOException iOException) {
                DeviceLog.error("Error occurred while trying to compress device data.");
                return null;
            }
        }
        DeviceLog.error("Invalid DeviceInfoData: Expected non null map provided by reader");
        return null;
    }

    public byte[] getDeviceData() {
        return this.compressDeviceInfo(this.getDeviceInfo());
    }

    public Map<String, Object> getDeviceInfo() {
        return this._deviceInfoReader.getDeviceInfoData();
    }
}

