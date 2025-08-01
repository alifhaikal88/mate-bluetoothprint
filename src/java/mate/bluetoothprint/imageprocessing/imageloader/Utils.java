/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.InputStream
 *  java.io.OutputStream
 *  java.lang.Exception
 *  java.lang.Object
 */
package mate.bluetoothprint.imageprocessing.imageloader;

import java.io.InputStream;
import java.io.OutputStream;

public class Utils {
    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void CopyStream(InputStream inputStream, OutputStream outputStream) {
        try {
            byte[] arrby = new byte[1024];
            do {
                int n;
                if ((n = inputStream.read(arrby, 0, 1024)) == -1) {
                    return;
                }
                outputStream.write(arrby, 0, n);
            } while (true);
        }
        catch (Exception exception) {
            return;
        }
    }
}

