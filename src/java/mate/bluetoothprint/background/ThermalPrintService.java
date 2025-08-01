/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.os.Handler
 *  android.os.Looper
 *  android.os.Message
 *  android.os.ParcelFileDescriptor
 *  android.print.PrintDocumentInfo
 *  android.print.PrinterId
 *  android.print.PrinterInfo
 *  android.print.PrinterInfo$Builder
 *  android.printservice.PrintDocument
 *  android.printservice.PrintJob
 *  android.printservice.PrintService
 *  android.printservice.PrinterDiscoverySession
 *  com.safedk.android.utils.Logger
 *  java.io.File
 *  java.io.FileDescriptor
 *  java.io.FileInputStream
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.lang.Class
 *  java.lang.ClassNotFoundException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Objects
 *  mate.bluetoothprint.background.ThermalPrinterDiscoverySession
 *  mate.bluetoothprint.helpers.MyHelper
 */
package mate.bluetoothprint.background;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelFileDescriptor;
import android.print.PrintDocumentInfo;
import android.print.PrinterId;
import android.print.PrinterInfo;
import android.printservice.PrintDocument;
import android.printservice.PrintJob;
import android.printservice.PrintService;
import android.printservice.PrinterDiscoverySession;
import com.safedk.android.utils.Logger;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;
import mate.bluetoothprint.background.ThermalPrinterDiscoverySession;
import mate.bluetoothprint.helpers.MyHelper;

public class ThermalPrintService
extends PrintService {
    private static final String LOG_TAG = "ThermalPrintService";
    private Handler mHandler;
    private PrinterInfo mThermalPrinter;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void handleHandleQueuedPrintJob(PrintJob printJob) {
        block9 : {
            int n2;
            if (printJob.isQueued()) {
                printJob.start();
            }
            if ((n2 = printJob.getDocument().getInfo().getContentType()) != 0 && n2 != 1) {
                MyHelper.showLongToast((Context)this, (String)this.getString(2131820913));
            } else {
                void var8_14;
                MyHelper.logOvrwExmptScreens((Context)this);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(MyHelper.getRandomString((int)8));
                stringBuilder.append(".pdf");
                String string2 = stringBuilder.toString();
                File file = new File(this.getExternalFilesDir("Temp"), string2);
                try {
                    int n3;
                    ParcelFileDescriptor parcelFileDescriptor = printJob.getDocument().getData();
                    Objects.requireNonNull((Object)parcelFileDescriptor);
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] arrby = new byte[1024];
                    while ((n3 = fileInputStream.read(arrby)) != -1) {
                        fileOutputStream.write(arrby, 0, n3);
                    }
                    fileInputStream.close();
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    if (MyHelper.isDFMInstalled((Context)this, (String)"dfm_pdf")) {
                        Intent intent = new Intent((Context)this, Class.forName((String)"bprint.dfm_pdf.PDFViewerActivity"));
                        intent.putExtra("selected_file_path", file.getAbsolutePath());
                        intent.putExtra("pdf_viewer_category", 1);
                        intent.setFlags(268435456);
                        ThermalPrintService.safedk_ThermalPrintService_startActivity_8bad217176fda069b6d20eca61e4ebb3(this, intent);
                    } else {
                        MyHelper.requestInstallDFM((Context)this, (String)"dfm_pdf");
                        MyHelper.showLongToast((Context)this, (String)"App is downloading required program. Please try later");
                    }
                    break block9;
                }
                catch (ClassNotFoundException classNotFoundException) {
                }
                catch (IOException iOException) {
                    // empty catch block
                }
                var8_14.printStackTrace();
            }
        }
        printJob.complete();
    }

    public static void safedk_ThermalPrintService_startActivity_8bad217176fda069b6d20eca61e4ebb3(ThermalPrintService thermalPrintService, Intent intent) {
        Logger.d((String)"SafeDK-Special|SafeDK: Call> Lmate/bluetoothprint/background/ThermalPrintService;->startActivity(Landroid/content/Intent;)V");
        if (intent == null) {
            return;
        }
        thermalPrintService.startActivity(intent);
    }

    protected void onConnected() {
        this.mHandler = new PrintHandler(this.getMainLooper());
    }

    public void onCreate() {
        this.mThermalPrinter = new PrinterInfo.Builder(this.generatePrinterId("Printer 1"), "Thermal Printer", 1).build();
    }

    protected PrinterDiscoverySession onCreatePrinterDiscoverySession() {
        return new ThermalPrinterDiscoverySession(this.mThermalPrinter);
    }

    protected void onPrintJobQueued(PrintJob printJob) {
        Message message = this.mHandler.obtainMessage(3, (Object)printJob);
        this.mHandler.sendMessageDelayed(message, 0L);
    }

    protected void onRequestCancelPrintJob(PrintJob printJob) {
        if (this.mHandler.hasMessages(3)) {
            this.mHandler.removeMessages(3);
            if (printJob.isQueued() || printJob.isStarted()) {
                printJob.cancel();
                return;
            }
        } else if (printJob.isQueued() || printJob.isStarted()) {
            printJob.cancel();
        }
    }

    private final class PrintHandler
    extends Handler {
        static final int MSG_HANDLE_PRINT_JOB = 3;

        public PrintHandler(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            if (message.what != 3) {
                return;
            }
            PrintJob printJob = (PrintJob)message.obj;
            ThermalPrintService.this.handleHandleQueuedPrintJob(printJob);
        }
    }

}

