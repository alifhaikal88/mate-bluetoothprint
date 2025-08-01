/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.hardware.usb.UsbDevice
 *  android.hardware.usb.UsbManager
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.String
 *  mate.bluetoothprint.usb.EscPosConnectionException
 *  mate.bluetoothprint.usb.UsbOutputStream
 */
package mate.bluetoothprint.usb;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import java.io.IOException;
import java.io.OutputStream;
import mate.bluetoothprint.usb.DeviceConnection;
import mate.bluetoothprint.usb.EscPosConnectionException;
import mate.bluetoothprint.usb.UsbOutputStream;

public class UsbConnection
extends DeviceConnection {
    private UsbDevice usbDevice;
    private UsbManager usbManager;

    public UsbConnection(UsbManager usbManager, UsbDevice usbDevice) {
        this.usbManager = usbManager;
        this.usbDevice = usbDevice;
    }

    @Override
    public UsbConnection connect() throws EscPosConnectionException {
        if (this.isConnected()) {
            return this;
        }
        try {
            this.stream = new UsbOutputStream(this.usbManager, this.usbDevice);
            this.data = new byte[0];
            return this;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            this.stream = null;
            throw new EscPosConnectionException("Unable to connect to USB device.");
        }
    }

    @Override
    public UsbConnection disconnect() {
        this.data = new byte[0];
        if (this.isConnected()) {
            try {
                this.stream.close();
            }
            catch (IOException iOException) {
                iOException.printStackTrace();
            }
            this.stream = null;
        }
        return this;
    }

    public UsbDevice getDevice() {
        return this.usbDevice;
    }

    @Override
    public void send() throws EscPosConnectionException {
        this.send(0);
    }

    @Override
    public void send(int n) throws EscPosConnectionException {
        try {
            this.stream.write(this.data);
            this.data = new byte[0];
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            throw new EscPosConnectionException(iOException.getMessage());
        }
    }
}

