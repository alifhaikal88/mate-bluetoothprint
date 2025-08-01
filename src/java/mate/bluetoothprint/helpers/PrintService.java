/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.app.Activity
 *  android.app.PendingIntent
 *  android.content.BroadcastReceiver
 *  android.content.Context
 *  android.content.Intent
 *  android.content.IntentFilter
 *  android.graphics.Bitmap
 *  android.hardware.usb.UsbDevice
 *  android.hardware.usb.UsbManager
 *  android.os.Build
 *  android.os.Build$VERSION
 *  android.os.Parcelable
 *  androidx.multidex.MultiDexApplication
 *  com.zj.btsdk.BluetoothService
 *  java.io.UnsupportedEncodingException
 *  java.lang.InterruptedException
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.RuntimeException
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.util.ArrayList
 *  java.util.Calendar
 *  mate.bluetoothprint.usb.EscPosConnectionException
 */
package mate.bluetoothprint.helpers;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.os.Build;
import android.os.Parcelable;
import androidx.multidex.MultiDexApplication;
import com.zj.btsdk.BluetoothService;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Calendar;
import mate.bluetoothprint.background.PrintImage;
import mate.bluetoothprint.helpers.MyHelper;
import mate.bluetoothprint.usb.DeviceConnection;
import mate.bluetoothprint.usb.EscPosConnectionException;
import mate.bluetoothprint.usb.UsbConnection;
import mate.bluetoothprint.usb.UsbPrintersConnections;

public class PrintService
extends MultiDexApplication {
    private static final String ACTION_USB_PERMISSION = "mate.bluetootprint.USB_PERMISSION";
    private static BluetoothService bluetoothService;
    Activity activity;
    ArrayList<BytesListing> bytesList = new ArrayList();
    int connectionType = 0;
    Context context;
    long listId = -1L;
    String mToday = "";
    int typeBitmapFirstSection = 2;
    int typeBitmapNextSection = 3;
    int typeDefault = 0;
    int typeSendMessage = 1;
    private final BroadcastReceiver usbReceiver = new BroadcastReceiver(){

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        public void onReceive(Context context, Intent intent) {
            if (!PrintService.ACTION_USB_PERMISSION.equals((Object)intent.getAction())) {
                return;
            }
            Context context2 = context;
            synchronized (context2) {
                UsbManager usbManager = (UsbManager)context.getSystemService("usb");
                UsbDevice usbDevice = (UsbDevice)intent.getParcelableExtra("device");
                int n = 0;
                if (intent.getBooleanExtra("permission", false) && usbManager != null && usbDevice != null) {
                    byte[] arrby = new byte[]{27, 33, 0};
                    UsbConnection usbConnection = new UsbConnection(usbManager, usbDevice);
                    try {
                        usbConnection.connect();
                        n = 0;
                    }
                    catch (EscPosConnectionException escPosConnectionException) {
                        escPosConnectionException.printStackTrace();
                    }
                    while (n < PrintService.this.bytesList.size()) {
                        block23 : {
                            byte[] arrby2 = ((BytesListing)PrintService.this.bytesList.get((int)n)).bytes;
                            int n2 = ((BytesListing)PrintService.this.bytesList.get((int)n)).type;
                            String string = MyHelper.getValue(((BytesListing)PrintService.this.bytesList.get((int)n)).message);
                            String string2 = MyHelper.getValue(((BytesListing)PrintService.this.bytesList.get((int)n)).charSet);
                            if (string2.trim().length() == 0) {
                                string2 = "cp437";
                            }
                            if (n2 == PrintService.this.typeDefault) {
                                usbConnection.write(arrby2);
                            } else {
                                int n3;
                                int n4 = PrintService.this.typeSendMessage;
                                if (n2 == n4) {
                                    try {
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append(string);
                                        stringBuilder.append("\n");
                                        usbConnection.write(stringBuilder.toString().getBytes(string2));
                                    }
                                    catch (UnsupportedEncodingException unsupportedEncodingException) {
                                        unsupportedEncodingException.printStackTrace();
                                    }
                                } else if ((n2 == PrintService.this.typeBitmapFirstSection || n2 == (n3 = PrintService.this.typeBitmapNextSection)) && arrby2 != null) {
                                    void var17_15;
                                    try {
                                        usbConnection.write(arrby);
                                        if (n2 == PrintService.this.typeBitmapFirstSection) {
                                            usbConnection.write("\n".getBytes());
                                        }
                                        usbConnection.write(arrby2);
                                        usbConnection.send();
                                        Thread.sleep((long)200L);
                                        break block23;
                                    }
                                    catch (EscPosConnectionException escPosConnectionException) {
                                    }
                                    catch (InterruptedException interruptedException) {
                                        // empty catch block
                                    }
                                    var17_15.printStackTrace();
                                }
                            }
                        }
                        ++n;
                    }
                    try {
                        usbConnection.write(arrby);
                        usbConnection.send();
                    }
                    catch (RuntimeException runtimeException) {
                        MyHelper.showShortToast(context, runtimeException.getMessage());
                    }
                    catch (EscPosConnectionException escPosConnectionException) {
                        escPosConnectionException.printStackTrace();
                    }
                    PrintService.this.bytesList.clear();
                    PrintService.this.addPrintCount();
                }
                return;
            }
        }
    };

    public PrintService(Activity activity, Context context, int n, long l) {
        this.context = context;
        this.activity = activity;
        this.connectionType = n;
        this.listId = l;
        Calendar calendar = Calendar.getInstance();
        int n2 = calendar.get(5);
        int n3 = 1 + calendar.get(2);
        int n4 = calendar.get(1);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n4);
        stringBuilder.append("-");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n3));
        stringBuilder.append("-");
        stringBuilder.append(MyHelper.getTwoDigitsNo(n2));
        this.mToday = stringBuilder.toString();
    }

    private void startUSBPrinting() {
        UsbConnection usbConnection = UsbPrintersConnections.selectFirstConnected(this.context);
        UsbManager usbManager = (UsbManager)this.context.getSystemService("usb");
        if (usbConnection != null && usbManager != null) {
            PendingIntent pendingIntent = Build.VERSION.SDK_INT >= 31 ? PendingIntent.getBroadcast((Context)this.context, (int)0, (Intent)new Intent(ACTION_USB_PERMISSION), (int)33554432) : PendingIntent.getBroadcast((Context)this.context, (int)0, (Intent)new Intent(ACTION_USB_PERMISSION), (int)0);
            IntentFilter intentFilter = new IntentFilter(ACTION_USB_PERMISSION);
            this.activity.registerReceiver(this.usbReceiver, intentFilter);
            usbManager.requestPermission(usbConnection.getDevice(), pendingIntent);
            return;
        }
        this.activity.runOnUiThread(new Runnable(){

            public void run() {
                String string = PrintService.this.context.getString(2131821424);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string);
                stringBuilder.append("<br /><br />");
                String string2 = stringBuilder.toString();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(string2);
                stringBuilder2.append("<i>");
                stringBuilder2.append(PrintService.this.context.getString(2131820741));
                stringBuilder2.append("</i>");
                String string3 = stringBuilder2.toString();
                MyHelper.showDialog((Context)PrintService.this.activity, PrintService.this.context.getString(2131820866), string3);
            }
        });
    }

    public void addPrintCount() {
        new Thread(new Runnable(){

            /*
             * Exception decompiling
             */
            public void run() {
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
        }).start();
    }

    public void sendMessage(String string, String string2) {
        if (string.length() > 1 && string.endsWith("\n")) {
            String string3 = string.substring(0, string.length() - 1);
            ArrayList<BytesListing> arrayList = this.bytesList;
            BytesListing bytesListing = new BytesListing(null, this.typeSendMessage, string3, string2);
            arrayList.add((Object)bytesListing);
            ArrayList<BytesListing> arrayList2 = this.bytesList;
            BytesListing bytesListing2 = new BytesListing(null, this.typeSendMessage, " ", string2);
            arrayList2.add((Object)bytesListing2);
            return;
        }
        ArrayList<BytesListing> arrayList = this.bytesList;
        BytesListing bytesListing = new BytesListing(null, this.typeSendMessage, string, string2);
        arrayList.add((Object)bytesListing);
    }

    public void sendPrint(final boolean bl) {
        new Thread(new Runnable(){

            public void run() {
                if (PrintService.this.connectionType == 0 && bluetoothService != null) {
                    for (int i = 0; i < PrintService.this.bytesList.size(); ++i) {
                        int n = ((BytesListing)PrintService.this.bytesList.get((int)i)).type;
                        byte[] arrby = ((BytesListing)PrintService.this.bytesList.get((int)i)).bytes;
                        String string = MyHelper.getValue(((BytesListing)PrintService.this.bytesList.get((int)i)).message);
                        String string2 = MyHelper.getValue(((BytesListing)PrintService.this.bytesList.get((int)i)).charSet);
                        if (string2.trim().length() == 0) {
                            string2 = "cp437";
                        }
                        if (n == PrintService.this.typeSendMessage) {
                            bluetoothService.sendMessage(string, string2);
                            continue;
                        }
                        if (arrby == null) continue;
                        bluetoothService.write(arrby);
                    }
                    PrintService.this.bytesList.clear();
                    if (bl) {
                        PrintService.this.addPrintCount();
                        return;
                    }
                } else if (PrintService.this.connectionType == 1) {
                    PrintService.this.startUSBPrinting();
                }
            }
        }).start();
    }

    public void setBluetoothServiceInstance(BluetoothService bluetoothService) {
        PrintService.bluetoothService = bluetoothService;
    }

    public void setNewLineForUSB() {
        if (this.connectionType == 1) {
            ArrayList<BytesListing> arrayList = this.bytesList;
            BytesListing bytesListing = new BytesListing("\n ".getBytes(), this.typeDefault, "", "");
            arrayList.add((Object)bytesListing);
        }
    }

    public void write(byte[] arrby) {
        ArrayList<BytesListing> arrayList = this.bytesList;
        BytesListing bytesListing = new BytesListing(arrby, this.typeDefault, "", "");
        arrayList.add((Object)bytesListing);
    }

    public void writeBitmap(Bitmap bitmap) {
        if (bitmap != null) {
            int n = this.connectionType;
            if (n == 0) {
                PrintImage printImage = new PrintImage(bitmap);
                printImage.PrepareImage(PrintImage.dither.floyd_steinberg, 128);
                ArrayList<BytesListing> arrayList = this.bytesList;
                BytesListing bytesListing = new BytesListing(printImage.getPrintImageData(), this.typeDefault, "", "");
                arrayList.add((Object)bytesListing);
                return;
            }
            if (n == 1) {
                int n2 = bitmap.getWidth();
                int n3 = bitmap.getHeight();
                float f = (float)65536 / (float)n2;
                int n4 = Math.round((float)f);
                if ((float)n4 > f) {
                    --n4;
                }
                ArrayList arrayList = new ArrayList();
                int n5 = 0;
                do {
                    if (n3 >= n4) {
                        arrayList.add((Object)Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)(n5 * n4), (int)n2, (int)n4));
                        n3 -= n4;
                        ++n5;
                    } else {
                        arrayList.add((Object)Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)(n5 * n4), (int)n2, (int)n3));
                        n3 = 0;
                    }
                } while (n3 > 0);
                for (int i = 0; i < arrayList.size(); ++i) {
                    int n6 = this.typeBitmapFirstSection;
                    if (i > 0) {
                        n6 = this.typeBitmapNextSection;
                    }
                    int n7 = n6;
                    PrintImage printImage = new PrintImage((Bitmap)arrayList.get(i));
                    printImage.PrepareImage(PrintImage.dither.floyd_steinberg, 128);
                    ArrayList<BytesListing> arrayList2 = this.bytesList;
                    BytesListing bytesListing = new BytesListing(printImage.getPrintImageData(), n7, "", "");
                    arrayList2.add((Object)bytesListing);
                }
            }
        }
    }

    private class BytesListing {
        byte[] bytes;
        String charSet;
        String message;
        int type;

        private BytesListing(byte[] arrby, int n, String string, String string2) {
            this.bytes = arrby;
            this.type = n;
            this.message = string;
            this.charSet = string2;
        }
    }

}

