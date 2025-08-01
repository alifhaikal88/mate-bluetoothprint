/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.hardware.usb.UsbDevice
 *  android.hardware.usb.UsbDeviceConnection
 *  android.hardware.usb.UsbEndpoint
 *  android.hardware.usb.UsbInterface
 *  android.hardware.usb.UsbManager
 *  android.hardware.usb.UsbRequest
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.String
 *  java.nio.ByteBuffer
 */
package mate.bluetoothprint.usb;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import android.hardware.usb.UsbRequest;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import mate.bluetoothprint.usb.UsbDeviceHelper;

public class UsbOutputStream
extends OutputStream {
    private UsbDeviceConnection usbConnection;
    private UsbEndpoint usbEndpoint;
    private UsbInterface usbInterface;

    public UsbOutputStream(UsbManager usbManager, UsbDevice usbDevice) throws IOException {
        UsbInterface usbInterface = this.usbInterface = UsbDeviceHelper.findPrinterInterface(usbDevice);
        if (usbInterface != null) {
            this.usbEndpoint = UsbDeviceHelper.findEndpointIn(usbInterface);
            if (this.usbEndpoint != null) {
                this.usbConnection = usbManager.openDevice(usbDevice);
                if (this.usbConnection != null) {
                    return;
                }
                throw new IOException("Unable to open USB connection.");
            }
            throw new IOException("Unable to find USB endpoint.");
        }
        throw new IOException("Unable to find USB interface.");
    }

    public void close() throws IOException {
        UsbDeviceConnection usbDeviceConnection = this.usbConnection;
        if (usbDeviceConnection != null) {
            usbDeviceConnection.close();
            this.usbInterface = null;
            this.usbEndpoint = null;
            this.usbConnection = null;
        }
    }

    public void flush() throws IOException {
    }

    public void write(int n) throws IOException {
        byte[] arrby = new byte[]{(byte)n};
        this.write(arrby);
    }

    public void write(byte[] arrby) throws IOException {
        this.write(arrby, 0, arrby.length);
    }

    public void write(byte[] arrby, int n, int n2) throws IOException {
        UsbDeviceConnection usbDeviceConnection;
        UsbInterface usbInterface = this.usbInterface;
        if (usbInterface != null && this.usbEndpoint != null && (usbDeviceConnection = this.usbConnection) != null) {
            if (usbDeviceConnection.claimInterface(usbInterface, true)) {
                ByteBuffer byteBuffer = ByteBuffer.wrap((byte[])arrby);
                UsbRequest usbRequest = new UsbRequest();
                try {
                    usbRequest.initialize(this.usbConnection, this.usbEndpoint);
                    if (usbRequest.queue(byteBuffer, arrby.length)) {
                        this.usbConnection.requestWait();
                        return;
                    }
                    throw new IOException("Error queueing USB request.");
                }
                finally {
                    usbRequest.close();
                }
            }
            throw new IOException("Error during claim USB interface.");
        }
        throw new IOException("Unable to connect to USB device.");
    }
}

