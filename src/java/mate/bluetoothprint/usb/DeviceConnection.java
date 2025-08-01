/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.io.OutputStream
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Thread
 *  mate.bluetoothprint.usb.EscPosConnectionException
 */
package mate.bluetoothprint.usb;

import java.io.IOException;
import java.io.OutputStream;
import mate.bluetoothprint.usb.EscPosConnectionException;

public abstract class DeviceConnection {
    protected byte[] data = new byte[0];
    protected OutputStream stream = null;

    public abstract DeviceConnection connect() throws EscPosConnectionException;

    public abstract DeviceConnection disconnect();

    public boolean isConnected() {
        return this.stream != null;
    }

    public void send() throws EscPosConnectionException {
        this.send(2000);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void send(int n) throws EscPosConnectionException {
        void var2_5;
        if (!this.isConnected()) throw new EscPosConnectionException("Unable to send data to device.");
        this.stream.write(this.data);
        this.stream.flush();
        int n2 = n + this.data.length / 16;
        this.data = new byte[0];
        if (n2 <= 0) return;
        try {
            Thread.sleep((long)n2);
            return;
        }
        catch (InterruptedException interruptedException) {
        }
        catch (IOException iOException) {
            // empty catch block
        }
        var2_5.printStackTrace();
        throw new EscPosConnectionException(var2_5.getMessage());
    }

    public void write(byte[] arrby) {
        int n = arrby.length;
        byte[] arrby2 = this.data;
        byte[] arrby3 = new byte[n + arrby2.length];
        System.arraycopy((Object)arrby2, (int)0, (Object)arrby3, (int)0, (int)arrby2.length);
        System.arraycopy((Object)arrby, (int)0, (Object)arrby3, (int)this.data.length, (int)arrby.length);
        this.data = arrby3;
    }
}

