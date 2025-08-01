/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.bluetooth.BluetoothAdapter
 *  android.bluetooth.BluetoothDevice
 *  android.bluetooth.BluetoothServerSocket
 *  android.bluetooth.BluetoothSocket
 *  android.content.Context
 *  android.os.Handler
 *  android.os.Message
 *  android.util.Log
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.Throwable
 *  java.util.Iterator
 *  java.util.Set
 *  java.util.UUID
 */
package com.zj.btsdk;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothServerSocket;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.Set;
import java.util.UUID;

public class BluetoothService {
    private static final boolean D = true;
    public static final int MESSAGE_CONNECTION_LOST = 5;
    public static final int MESSAGE_DEVICE_NAME = 4;
    public static final int MESSAGE_READ = 2;
    public static final int MESSAGE_STATE_CHANGE = 1;
    public static final int MESSAGE_UNABLE_CONNECT = 6;
    public static final int MESSAGE_WRITE = 3;
    private static final UUID MY_UUID = UUID.fromString((String)"00001101-0000-1000-8000-00805F9B34FB");
    private static final String NAME = "BTPrinter";
    public static final int STATE_CONNECTED = 3;
    public static final int STATE_CONNECTING = 2;
    public static final int STATE_LISTEN = 1;
    public static final int STATE_NONE = 0;
    private static final String TAG = "BluetoothService";
    private AcceptThread mAcceptThread;
    private final BluetoothAdapter mAdapter = BluetoothAdapter.getDefaultAdapter();
    private ConnectThread mConnectThread;
    private ConnectedThread mConnectedThread;
    private final Handler mHandler;
    private int mState = 0;

    public BluetoothService(Context context, Handler handler) {
        this.mHandler = handler;
    }

    static /* synthetic */ void access$3(BluetoothService bluetoothService) {
        bluetoothService.connectionFailed();
    }

    static /* synthetic */ void access$4(BluetoothService bluetoothService, ConnectThread connectThread) {
        bluetoothService.mConnectThread = connectThread;
    }

    private void connectionFailed() {
        this.setState(1);
        Message message = this.mHandler.obtainMessage(6);
        this.mHandler.sendMessage(message);
    }

    private void connectionLost() {
        Message message = this.mHandler.obtainMessage(5);
        this.mHandler.sendMessage(message);
    }

    private void setState(int n2) {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            this.mState = n2;
            this.mHandler.obtainMessage(1, n2, -1).sendToTarget();
            return;
        }
    }

    public boolean cancelDiscovery() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            boolean bl = this.mAdapter.cancelDiscovery();
            return bl;
        }
    }

    public void connect(BluetoothDevice bluetoothDevice) {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            StringBuilder stringBuilder = new StringBuilder("connect to: ");
            stringBuilder.append((Object)bluetoothDevice);
            Log.d((String)TAG, (String)stringBuilder.toString());
            if (this.mState == 2 && this.mConnectThread != null) {
                this.mConnectThread.cancel();
                this.mConnectThread = null;
            }
            if (this.mConnectedThread != null) {
                this.mConnectedThread.cancel();
                this.mConnectedThread = null;
            }
            this.mConnectThread = new ConnectThread(bluetoothDevice);
            this.mConnectThread.start();
            this.setState(2);
            return;
        }
    }

    public void connected(BluetoothSocket bluetoothSocket, BluetoothDevice bluetoothDevice) {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            Log.d((String)TAG, (String)"connected");
            if (this.mConnectThread != null) {
                this.mConnectThread.cancel();
                this.mConnectThread = null;
            }
            if (this.mConnectedThread != null) {
                this.mConnectedThread.cancel();
                this.mConnectedThread = null;
            }
            if (this.mAcceptThread != null) {
                this.mAcceptThread.cancel();
                this.mAcceptThread = null;
            }
            this.mConnectedThread = new ConnectedThread(bluetoothSocket);
            this.mConnectedThread.start();
            Message message = this.mHandler.obtainMessage(4);
            this.mHandler.sendMessage(message);
            this.setState(3);
            return;
        }
    }

    public BluetoothDevice getDevByMac(String string2) {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            BluetoothDevice bluetoothDevice = this.mAdapter.getRemoteDevice(string2);
            return bluetoothDevice;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BluetoothDevice getDevByName(String string2) {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            int n2;
            BluetoothDevice bluetoothDevice;
            Set<BluetoothDevice> set = this.getPairedDev();
            int n3 = set.size();
            BluetoothDevice bluetoothDevice2 = null;
            if (n3 <= 0) return bluetoothDevice2;
            Iterator iterator = set.iterator();
            do {
                if (iterator.hasNext()) continue;
                bluetoothDevice2 = null;
                return bluetoothDevice2;
            } while ((n2 = (bluetoothDevice = (BluetoothDevice)iterator.next()).getName().indexOf(string2)) == -1);
            bluetoothDevice2 = bluetoothDevice;
            return bluetoothDevice2;
        }
    }

    public Set<BluetoothDevice> getPairedDev() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            Set set = this.mAdapter.getBondedDevices();
            return set;
        }
    }

    public int getState() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            int n2 = this.mState;
            return n2;
        }
    }

    public boolean isAvailable() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            block3 : {
                BluetoothAdapter bluetoothAdapter = this.mAdapter;
                if (bluetoothAdapter != null) break block3;
                return false;
            }
            return true;
        }
    }

    public boolean isBTopen() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            block3 : {
                boolean bl = this.mAdapter.isEnabled();
                if (bl) break block3;
                return false;
            }
            return true;
        }
    }

    public boolean isDiscovering() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            boolean bl = this.mAdapter.isDiscovering();
            return bl;
        }
    }

    /*
     * Exception decompiling
     */
    public void sendMessage(String var1, String var2) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl18 : ALOAD_0 : trying to set 1 previously set to 0
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
        // java.lang.Thread.run(Thread.java:929)
        throw new IllegalStateException("Decompilation failed");
    }

    public void start() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            Log.d((String)TAG, (String)"start");
            if (this.mConnectThread != null) {
                this.mConnectThread.cancel();
                this.mConnectThread = null;
            }
            if (this.mConnectedThread != null) {
                this.mConnectedThread.cancel();
                this.mConnectedThread = null;
            }
            if (this.mAcceptThread == null) {
                this.mAcceptThread = new AcceptThread();
                this.mAcceptThread.start();
            }
            this.setState(1);
            return;
        }
    }

    public boolean startDiscovery() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            boolean bl = this.mAdapter.startDiscovery();
            return bl;
        }
    }

    public void stop() {
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            Log.d((String)TAG, (String)"stop");
            this.setState(0);
            if (this.mConnectThread != null) {
                this.mConnectThread.cancel();
                this.mConnectThread = null;
            }
            if (this.mConnectedThread != null) {
                this.mConnectedThread.cancel();
                this.mConnectedThread = null;
            }
            if (this.mAcceptThread != null) {
                this.mAcceptThread.cancel();
                this.mAcceptThread = null;
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void write(byte[] arrby) {
        ConnectedThread connectedThread;
        BluetoothService bluetoothService = this;
        synchronized (bluetoothService) {
            if (this.mState != 3) {
                return;
            }
            connectedThread = this.mConnectedThread;
        }
        connectedThread.write(arrby);
    }

    private class AcceptThread
    extends Thread {
        private final BluetoothServerSocket mmServerSocket;

        public AcceptThread() {
            BluetoothServerSocket bluetoothServerSocket;
            try {
                bluetoothServerSocket = BluetoothService.this.mAdapter.listenUsingRfcommWithServiceRecord(BluetoothService.NAME, MY_UUID);
            }
            catch (IOException iOException) {
                Log.e((String)BluetoothService.TAG, (String)"listen() failed", (Throwable)iOException);
                bluetoothServerSocket = null;
            }
            this.mmServerSocket = bluetoothServerSocket;
        }

        public void cancel() {
            StringBuilder stringBuilder = new StringBuilder("cancel ");
            stringBuilder.append((Object)this);
            Log.d((String)BluetoothService.TAG, (String)stringBuilder.toString());
            try {
                this.mmServerSocket.close();
                return;
            }
            catch (IOException iOException) {
                Log.e((String)BluetoothService.TAG, (String)"close() of server failed", (Throwable)iOException);
                return;
            }
        }

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Converted monitor instructions to comments
         * Lifted jumps to return sites
         */
        public void run() {
            StringBuilder stringBuilder = new StringBuilder("BEGIN mAcceptThread");
            stringBuilder.append((Object)this);
            Log.d((String)BluetoothService.TAG, (String)stringBuilder.toString());
            this.setName("AcceptThread");
            while (BluetoothService.this.mState != 3) {
                block9 : {
                    BluetoothSocket bluetoothSocket;
                    block7 : {
                        block8 : {
                            BluetoothService bluetoothService;
                            Log.d((String)"AcceptThread\u7ebf\u7a0b\u8fd0\u884c", (String)"\u6b63\u5728\u8fd0\u884c......");
                            bluetoothSocket = this.mmServerSocket.accept();
                            if (bluetoothSocket == null) continue;
                            BluetoothService bluetoothService2 = bluetoothService = BluetoothService.this;
                            // MONITORENTER : bluetoothService2
                            int n2 = BluetoothService.this.mState;
                            if (n2 == 0) break block7;
                            if (n2 == 1 || n2 == 2) break block8;
                            if (n2 == 3) break block7;
                            break block9;
                        }
                        BluetoothService.this.connected(bluetoothSocket, bluetoothSocket.getRemoteDevice());
                        break block9;
                    }
                    try {
                        bluetoothSocket.close();
                    }
                    catch (IOException iOException) {
                        Log.e((String)BluetoothService.TAG, (String)"Could not close unwanted socket", (Throwable)iOException);
                    }
                }
                // MONITOREXIT : bluetoothService2
                continue;
                catch (IOException iOException) {
                    Log.e((String)BluetoothService.TAG, (String)"accept() failed", (Throwable)iOException);
                    break;
                }
            }
            Log.i((String)BluetoothService.TAG, (String)"END mAcceptThread");
        }
    }

    private class ConnectThread
    extends Thread {
        private final BluetoothDevice mmDevice;
        private final BluetoothSocket mmSocket;

        public ConnectThread(BluetoothDevice bluetoothDevice) {
            BluetoothSocket bluetoothSocket;
            this.mmDevice = bluetoothDevice;
            try {
                bluetoothSocket = bluetoothDevice.createRfcommSocketToServiceRecord(MY_UUID);
            }
            catch (IOException iOException) {
                Log.e((String)BluetoothService.TAG, (String)"create() failed", (Throwable)iOException);
                bluetoothSocket = null;
            }
            this.mmSocket = bluetoothSocket;
        }

        public void cancel() {
            try {
                this.mmSocket.close();
                return;
            }
            catch (IOException iOException) {
                Log.e((String)BluetoothService.TAG, (String)"close() of connect socket failed", (Throwable)iOException);
                return;
            }
        }

        /*
         * Exception decompiling
         */
        public void run() {
            // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
            // org.benf.cfr.reader.util.ConfusedCFRException: Invalid stack depths @ lbl55 : ALOAD_0 : trying to set 0 previously set to 1
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:203)
            // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:1489)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:308)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
            // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
            // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
            // org.benf.cfr.reader.entities.g.p(Method.java:396)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
            // org.benf.cfr.reader.entities.d.c(ClassFile.java:773)
            // org.benf.cfr.reader.entities.d.e(ClassFile.java:870)
            // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
            // org.benf.cfr.reader.b.a(Driver.java:128)
            // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
            // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
            // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
            // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
            // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1167)
            // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:641)
            // java.lang.Thread.run(Thread.java:929)
            throw new IllegalStateException("Decompilation failed");
        }
    }

    private class ConnectedThread
    extends Thread {
        private final InputStream mmInStream;
        private final OutputStream mmOutStream;
        private final BluetoothSocket mmSocket;

        /*
         * Loose catch block
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         * Lifted jumps to return sites
         */
        public ConnectedThread(BluetoothSocket bluetoothSocket) {
            InputStream inputStream;
            OutputStream outputStream;
            block4 : {
                void var5_7;
                block5 : {
                    Log.d((String)BluetoothService.TAG, (String)"create ConnectedThread");
                    this.mmSocket = bluetoothSocket;
                    outputStream = null;
                    inputStream = bluetoothSocket.getInputStream();
                    try {
                        outputStream = bluetoothSocket.getOutputStream();
                        break block4;
                    }
                    catch (IOException iOException) {
                        break block5;
                    }
                    catch (IOException iOException) {
                        inputStream = null;
                    }
                }
                Log.e((String)BluetoothService.TAG, (String)"temp sockets not created", (Throwable)var5_7);
            }
            this.mmInStream = inputStream;
            this.mmOutStream = outputStream;
        }

        public void cancel() {
            try {
                this.mmSocket.close();
                return;
            }
            catch (IOException iOException) {
                Log.e((String)BluetoothService.TAG, (String)"close() of connect socket failed", (Throwable)iOException);
                return;
            }
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void run() {
            Log.d((String)"ConnectedThread\u7ebf\u7a0b\u8fd0\u884c", (String)"\u6b63\u5728\u8fd0\u884c......");
            Log.i((String)BluetoothService.TAG, (String)"BEGIN mConnectedThread");
            try {
                do {
                    byte[] arrby;
                    int n2;
                    if ((n2 = this.mmInStream.read(arrby = new byte[256])) <= 0) {
                        Log.e((String)BluetoothService.TAG, (String)"disconnected");
                        BluetoothService.this.connectionLost();
                        if (BluetoothService.this.mState == 0) return;
                        Log.e((String)BluetoothService.TAG, (String)"disconnected");
                        BluetoothService.this.start();
                        return;
                    }
                    BluetoothService.this.mHandler.obtainMessage(2, n2, -1, (Object)arrby).sendToTarget();
                } while (true);
            }
            catch (IOException iOException) {
                Log.e((String)BluetoothService.TAG, (String)"disconnected", (Throwable)iOException);
                BluetoothService.this.connectionLost();
                if (BluetoothService.this.mState == 0) return;
                BluetoothService.this.start();
            }
        }

        public void write(byte[] arrby) {
            try {
                this.mmOutStream.write(arrby);
                BluetoothService.this.mHandler.obtainMessage(3, -1, -1, (Object)arrby).sendToTarget();
                return;
            }
            catch (IOException iOException) {
                Log.e((String)BluetoothService.TAG, (String)"Exception during write", (Throwable)iOException);
                return;
            }
        }
    }

}

