/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.hardware.usb.UsbDevice
 *  android.hardware.usb.UsbEndpoint
 *  android.hardware.usb.UsbInterface
 *  java.lang.Object
 */
package mate.bluetoothprint.usb;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;

public class UsbDeviceHelper {
    public static UsbEndpoint findEndpointIn(UsbInterface usbInterface) {
        if (usbInterface != null) {
            int n = usbInterface.getEndpointCount();
            for (int i = 0; i < n; ++i) {
                UsbEndpoint usbEndpoint = usbInterface.getEndpoint(i);
                if (usbEndpoint.getType() != 2 || usbEndpoint.getDirection() != 0) continue;
                return usbEndpoint;
            }
        }
        return null;
    }

    public static UsbInterface findPrinterInterface(UsbDevice usbDevice) {
        if (usbDevice == null) {
            return null;
        }
        int n = usbDevice.getInterfaceCount();
        for (int i = 0; i < n; ++i) {
            UsbInterface usbInterface = usbDevice.getInterface(i);
            if (usbInterface.getInterfaceClass() != 7) continue;
            return usbInterface;
        }
        return usbDevice.getInterface(0);
    }
}

