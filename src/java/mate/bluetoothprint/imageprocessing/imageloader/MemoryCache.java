/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.util.Log
 *  java.lang.Double
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 */
package mate.bluetoothprint.imageprocessing.imageloader;

import android.graphics.Bitmap;
import android.util.Log;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

public class MemoryCache {
    private static final String TAG = "MemoryCache";
    private Map<String, Bitmap> cache = Collections.synchronizedMap((Map)new LinkedHashMap(10, 1.5f, true));
    private long limit = 1000000L;
    private long size = 0L;

    public MemoryCache() {
        this.setLimit(Runtime.getRuntime().maxMemory() / 4L);
    }

    private void checkSize() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("cache size=");
        stringBuilder.append(this.size);
        stringBuilder.append(" length=");
        stringBuilder.append(this.cache.size());
        Log.i((String)TAG, (String)stringBuilder.toString());
        if (this.size > this.limit) {
            Iterator iterator = this.cache.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry entry = (Map.Entry)iterator.next();
                this.size -= this.getSizeInBytes((Bitmap)entry.getValue());
                iterator.remove();
                if (this.size > this.limit) continue;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Clean cache. New size ");
            stringBuilder2.append(this.cache.size());
            Log.i((String)TAG, (String)stringBuilder2.toString());
        }
    }

    public void clear() {
        try {
            this.cache.clear();
            this.size = 0L;
            return;
        }
        catch (NullPointerException nullPointerException) {
            nullPointerException.printStackTrace();
            return;
        }
    }

    public Bitmap get(String string2) {
        block3 : {
            try {
                if (this.cache.containsKey((Object)string2)) break block3;
                return null;
            }
            catch (NullPointerException nullPointerException) {
                nullPointerException.printStackTrace();
                return null;
            }
        }
        Bitmap bitmap = (Bitmap)this.cache.get((Object)string2);
        return bitmap;
    }

    long getSizeInBytes(Bitmap bitmap) {
        if (bitmap == null) {
            return 0L;
        }
        return bitmap.getRowBytes() * bitmap.getHeight();
    }

    public void put(String string2, Bitmap bitmap) {
        try {
            if (this.cache.containsKey((Object)string2)) {
                this.size -= this.getSizeInBytes((Bitmap)this.cache.get((Object)string2));
            }
            this.cache.put((Object)string2, (Object)bitmap);
            this.size += this.getSizeInBytes(bitmap);
            this.checkSize();
            return;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            return;
        }
    }

    public void setLimit(long l) {
        this.limit = l;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemoryCache will use up to ");
        double d2 = this.limit;
        Double.isNaN((double)d2);
        stringBuilder.append(d2 / 1024.0 / 1024.0);
        stringBuilder.append("MB");
        Log.i((String)TAG, (String)stringBuilder.toString());
    }
}

