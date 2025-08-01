/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.os.Environment
 *  java.io.File
 *  java.lang.Object
 *  java.lang.String
 */
package mate.bluetoothprint.imageprocessing.imageloader;

import android.content.Context;
import android.os.Environment;
import java.io.File;

public class FileCache {
    private File cacheDir;

    public FileCache(Context context) {
        this.cacheDir = Environment.getExternalStorageState().equals((Object)"mounted") ? new File(Environment.getExternalStorageDirectory(), "LazyList") : context.getCacheDir();
        if (!this.cacheDir.exists()) {
            this.cacheDir.mkdirs();
        }
    }

    public void clear() {
        File[] arrfile = this.cacheDir.listFiles();
        if (arrfile == null) {
            return;
        }
        int n2 = arrfile.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            arrfile[i2].delete();
        }
    }

    public File getFile(String string2) {
        String string3 = String.valueOf((int)string2.hashCode());
        return new File(this.cacheDir, string3);
    }
}

