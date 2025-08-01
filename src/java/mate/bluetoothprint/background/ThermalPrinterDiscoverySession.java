/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.print.PrintAttributes
 *  android.print.PrintAttributes$MediaSize
 *  android.print.PrintAttributes$Resolution
 *  android.print.PrinterCapabilitiesInfo
 *  android.print.PrinterCapabilitiesInfo$Builder
 *  android.print.PrinterId
 *  android.print.PrinterInfo
 *  android.print.PrinterInfo$Builder
 *  android.printservice.PrinterDiscoverySession
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 */
package mate.bluetoothprint.background;

import android.print.PrintAttributes;
import android.print.PrinterCapabilitiesInfo;
import android.print.PrinterId;
import android.print.PrinterInfo;
import android.printservice.PrinterDiscoverySession;
import java.util.ArrayList;
import java.util.List;

class ThermalPrinterDiscoverySession
extends PrinterDiscoverySession {
    private PrinterInfo printerInfo;

    ThermalPrinterDiscoverySession(PrinterInfo printerInfo) {
        PrintAttributes.MediaSize mediaSize = new PrintAttributes.MediaSize("COIL", "Paper Size", 5800, 40000);
        mediaSize.asPortrait();
        PrinterCapabilitiesInfo printerCapabilitiesInfo = new PrinterCapabilitiesInfo.Builder(printerInfo.getId()).addMediaSize(mediaSize, true).addResolution(new PrintAttributes.Resolution("1234", "Thermal Printer", 200, 200), true).setColorModes(1, 1).build();
        this.printerInfo = new PrinterInfo.Builder(printerInfo).setCapabilities(printerCapabilitiesInfo).build();
    }

    public void onDestroy() {
    }

    public void onStartPrinterDiscovery(List<PrinterId> list) {
        ArrayList arrayList = new ArrayList();
        arrayList.add((Object)this.printerInfo);
        this.addPrinters((List)arrayList);
    }

    public void onStartPrinterStateTracking(PrinterId printerId) {
    }

    public void onStopPrinterDiscovery() {
    }

    public void onStopPrinterStateTracking(PrinterId printerId) {
    }

    public void onValidatePrinters(List<PrinterId> list) {
    }
}

