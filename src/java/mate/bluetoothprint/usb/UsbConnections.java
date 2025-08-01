/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.hardware.usb.UsbDevice
 *  android.hardware.usb.UsbManager
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.HashMap
 */
package mate.bluetoothprint.usb;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import java.util.Collection;
import java.util.HashMap;
import mate.bluetoothprint.usb.UsbConnection;

public class UsbConnections {
    protected UsbManager usbManager;

    public UsbConnections(Context context) {
        this.usbManager = (UsbManager)context.getSystemService("usb");
    }

    public UsbConnection[] getList() {
        UsbManager usbManager = this.usbManager;
        if (usbManager == null) {
            return null;
        }
        Collection collection = usbManager.getDeviceList().values();
        UsbConnection[] arrusbConnection = new UsbConnection[collection.size()];
        if (collection.size() > 0) {
            int n = 0;
            for (UsbDevice usbDevice : collection) {
                int n2 = n + 1;
                arrusbConnection[n] = new UsbConnection(this.usbManager, usbDevice);
                n = n2;
            }
        }
        return arrusbConnection;
    }
}

