/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.hardware.usb.UsbDevice
 *  android.hardware.usb.UsbManager
 *  java.lang.Object
 *  java.lang.System
 *  mate.bluetoothprint.usb.UsbDeviceHelper
 */
package mate.bluetoothprint.usb;

import android.content.Context;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import mate.bluetoothprint.usb.UsbConnection;
import mate.bluetoothprint.usb.UsbConnections;
import mate.bluetoothprint.usb.UsbDeviceHelper;

public class UsbPrintersConnections
extends UsbConnections {
    public UsbPrintersConnections(Context context) {
        super(context);
    }

    public static UsbConnection selectFirstConnected(Context context) {
        UsbConnection[] arrusbConnection = new UsbPrintersConnections(context).getList();
        if (arrusbConnection != null && arrusbConnection.length != 0) {
            return arrusbConnection[0];
        }
        return null;
    }

    @Override
    public UsbConnection[] getList() {
        UsbConnection[] arrusbConnection = super.getList();
        if (arrusbConnection == null) {
            return null;
        }
        UsbConnection[] arrusbConnection2 = new UsbConnection[arrusbConnection.length];
        int n = arrusbConnection.length;
        int n2 = 0;
        for (int i = 0; i < n; ++i) {
            UsbDevice usbDevice = arrusbConnection[i].getDevice();
            int n3 = usbDevice.getDeviceClass();
            if (n3 == 0 && UsbDeviceHelper.findPrinterInterface((UsbDevice)usbDevice) != null) {
                n3 = 7;
            }
            if (n3 != 7) continue;
            int n4 = n2 + 1;
            arrusbConnection2[n2] = new UsbConnection(this.usbManager, usbDevice);
            n2 = n4;
        }
        UsbConnection[] arrusbConnection3 = new UsbConnection[n2];
        System.arraycopy((Object)arrusbConnection2, (int)0, (Object)arrusbConnection3, (int)0, (int)n2);
        return arrusbConnection3;
    }
}

