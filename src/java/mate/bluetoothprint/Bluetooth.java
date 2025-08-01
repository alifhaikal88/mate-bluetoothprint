/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.Application
 *  android.bluetooth.BluetoothAdapter
 *  android.bluetooth.BluetoothDevice
 *  android.content.Context
 *  android.content.Intent
 *  android.content.SharedPreferences
 *  android.os.Handler
 *  android.os.Message
 *  android.util.Log
 *  android.widget.Toast
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package mate.bluetoothprint;

import android.app.Activity;
import android.app.Application;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.widget.Toast;
import com.zj.btsdk.BluetoothService;
import mate.bluetoothprint.DeviceListActivity;
import mate.bluetoothprint.interfaces.PrinterConnection;

public class Bluetooth
extends Application {
    private static final int REQUEST_CONNECT_DEVICE = 6;
    private static final int REQUEST_ENABLE_BT = 4;
    static Activity act;
    private static int actTypeIntentPrinting = 1;
    private static int actTypeNormal;
    static String bluetootMacAddress;
    static boolean bluetoothOn;
    static BluetoothDevice con_dev;
    static Context context;
    private static final Handler mHandler;
    static BluetoothService mService;
    private static SharedPreferences pref;
    static boolean printerConnected;
    static boolean printerConnecting;
    static PrinterConnection printerConnection;

    static {
        mHandler = new Handler(){

            /*
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public void handleMessage(Message message) {
                int n2 = message.what;
                if (n2 != 1) {
                    if (n2 != 5) {
                        if (n2 != 6) {
                            return;
                        }
                        Log.v((String)"BLTH", (String)"unable to connect");
                        Bluetooth.printerConnected = false;
                        Toast.makeText((Context)Bluetooth.context, (CharSequence)Bluetooth.context.getString(2131820633), (int)0).show();
                        Bluetooth.disconnect();
                        if (Bluetooth.printerConnection == null) return;
                        Bluetooth.printerConnection.connected(false);
                        return;
                    }
                    Bluetooth.printerConnected = false;
                    Log.v((String)"BLTH", (String)"connection lost");
                    if (Bluetooth.printerConnection != null) {
                        Bluetooth.printerConnection.connected(false);
                    }
                    Bluetooth.disconnect();
                    return;
                }
                int n3 = message.arg1;
                if (n3 != 0 && n3 != 1) {
                    if (n3 != 2) {
                        if (n3 != 3) {
                            return;
                        }
                        Bluetooth.printerConnected = true;
                        Log.v((String)"BLTH", (String)"connected");
                        Bluetooth.printerConnecting = false;
                        if (Bluetooth.printerConnection == null) return;
                        Bluetooth.printerConnection.connected(true);
                        return;
                    }
                    Log.v((String)"BLTH", (String)"connecting");
                    Bluetooth.printerConnected = false;
                    Bluetooth.printerConnecting = true;
                    return;
                }
                Bluetooth.printerConnected = false;
                Bluetooth.printerConnecting = false;
            }
        };
    }

    public static void connectPrinter(Context context, Activity activity, int n2) {
        Bluetooth.context = context;
        act = activity;
        if (printerConnecting) {
            Context context2 = Bluetooth.context;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(Bluetooth.context.getString(2131821097));
            stringBuilder.append("!!");
            Toast.makeText((Context)context2, (CharSequence)stringBuilder.toString(), (int)1).show();
            return;
        }
        mService = new BluetoothService(Bluetooth.context, mHandler);
        if (!mService.isAvailable()) {
            Context context3 = Bluetooth.context;
            Toast.makeText((Context)context3, (CharSequence)context3.getString(2131820623), (int)1).show();
            return;
        }
        if (mService.isBTopen()) {
            String string2 = bluetootMacAddress;
            if (string2 == null) {
                Bluetooth.pairPrinter(context, activity, n2);
                return;
            }
            try {
                con_dev = mService.getDevByMac(string2);
                mService.connect(con_dev);
                return;
            }
            catch (Exception exception) {
                Bluetooth.pairPrinter(context, activity, n2);
                return;
            }
        }
        if (!mService.isBTopen()) {
            Intent intent = new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE");
            act.startActivityForResult(intent, 4);
        }
    }

    /*
     * Exception decompiling
     */
    public static void disconnect() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.util.ConfusedCFRException: Underrun type stack
        // org.benf.cfr.reader.b.a.c.e.a(StackSim.java:35)
        // org.benf.cfr.reader.b.b.af.a(OperationFactoryPop.java:20)
        // org.benf.cfr.reader.b.b.e.a(JVMInstr.java:315)
        // org.benf.cfr.reader.b.a.a.g.a(Op02WithProcessedDataAndRefs.java:195)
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

    public static boolean getBluetoothStatus() {
        BluetoothAdapter bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        bluetoothOn = bluetoothAdapter == null ? false : bluetoothAdapter.isEnabled();
        return bluetoothOn;
    }

    public static BluetoothService getServiceInstance() {
        return mService;
    }

    public static boolean isPrinterConnected(Context context, Activity activity) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("isPrinterConnected ");
        stringBuilder.append(printerConnected);
        Log.v((String)"BLTH", (String)stringBuilder.toString());
        Bluetooth.context = context;
        act = activity;
        if (printerConnected) {
            if (mService == null) {
                printerConnected = false;
                return false;
            }
            return true;
        }
        return false;
    }

    public static void pairPrinter(Context context, Activity activity, int n2) {
        Bluetooth.context = context;
        act = activity;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("bleu ");
        stringBuilder.append(n2);
        Log.v((String)"Advrt", (String)stringBuilder.toString());
        Intent intent = new Intent(Bluetooth.context, DeviceListActivity.class);
        if (n2 == actTypeIntentPrinting) {
            intent.putExtra("intentprinting", true);
        }
        act.startActivityForResult(intent, 6);
    }

    public static void pairedPrinterAddress(Context context, Activity activity, String string2) {
        Bluetooth.context = context;
        act = activity;
        Log.v((String)"IMGSLT", (String)"pairing start");
        if (string2 != null) {
            Log.v((String)"IMGSLT", (String)"NOT NULL");
            bluetootMacAddress = string2;
            if (mService == null) {
                mService = new BluetoothService(Bluetooth.context, mHandler);
            }
            con_dev = mService.getDevByMac(string2);
            mService.connect(con_dev);
        }
    }

    public static void setBluetoothStatus(boolean bl) {
        bluetoothOn = bl;
    }

    public static void setPrinterConnectionListener(PrinterConnection printerConnection) {
        Bluetooth.printerConnection = printerConnection;
    }

    protected void onDestroy() {
        BluetoothService bluetoothService = mService;
        if (bluetoothService != null) {
            bluetoothService.stop();
        }
        mService = null;
    }

}

