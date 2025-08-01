/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.BitmapFactory
 *  android.graphics.BitmapFactory$Options
 *  android.graphics.Matrix
 *  android.media.ExifInterface
 *  android.os.Handler
 *  android.widget.ImageView
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.OutOfMemoryError
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Collections
 *  java.util.Map
 *  java.util.WeakHashMap
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 *  mate.bluetoothprint.imageprocessing.imageloader.MemoryCache
 */
package mate.bluetoothprint.imageprocessing.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.os.Handler;
import android.widget.ImageView;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import mate.bluetoothprint.imageprocessing.imageloader.FileCache;
import mate.bluetoothprint.imageprocessing.imageloader.MemoryCache;

public class ImageLoader {
    ExecutorService executorService;
    FileCache fileCache;
    Handler handler = new Handler();
    private Map<ImageView, String> imageViews = Collections.synchronizedMap((Map)new WeakHashMap());
    MemoryCache memoryCache = new MemoryCache();
    final int stub_id = 5;

    public ImageLoader(Context context) {
        this.fileCache = new FileCache(context);
        this.executorService = Executors.newFixedThreadPool((int)5);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private Bitmap decodeFile(File file) {
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            int n2 = 1;
            options.inJustDecodeBounds = n2;
            FileInputStream fileInputStream = new FileInputStream(file);
            BitmapFactory.decodeStream((InputStream)fileInputStream, null, (BitmapFactory.Options)options);
            fileInputStream.close();
            int n3 = options.outWidth;
            int n4 = options.outHeight;
            while (n3 / 2 >= 100 && n4 / 2 >= 100) {
                n3 /= 2;
                n4 /= 2;
                n2 *= 2;
            }
            BitmapFactory.Options options2 = new BitmapFactory.Options();
            options2.inSampleSize = n2;
            FileInputStream fileInputStream2 = new FileInputStream(file);
            Bitmap bitmap = BitmapFactory.decodeStream((InputStream)fileInputStream2, null, (BitmapFactory.Options)options2);
            fileInputStream2.close();
            return bitmap;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return null;
        }
        catch (FileNotFoundException fileNotFoundException) {}
        return null;
    }

    private Bitmap flip(Bitmap bitmap, boolean bl, boolean bl2) {
        Matrix matrix = new Matrix();
        float f2 = -1.0f;
        float f3 = bl ? -1.0f : 1.0f;
        if (!bl2) {
            f2 = 1.0f;
        }
        matrix.preScale(f3, f2);
        return Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)bitmap.getWidth(), (int)bitmap.getHeight(), (Matrix)matrix, (boolean)true);
    }

    private Bitmap getBitmap(String string2) {
        File file = new File(string2);
        Bitmap bitmap = this.decodeFile(file);
        if (bitmap != null) {
            return bitmap;
        }
        try {
            Bitmap bitmap2 = this.decodeFile(file);
            return bitmap2;
        }
        catch (Throwable throwable) {
            throwable.printStackTrace();
            if (throwable instanceof OutOfMemoryError) {
                this.memoryCache.clear();
            }
            return null;
        }
    }

    private void queuePhoto(String string2, ImageView imageView) {
        PhotoToLoad photoToLoad = new PhotoToLoad(string2, imageView);
        this.executorService.submit((Runnable)new PhotosLoader(photoToLoad));
    }

    private Bitmap rotate(Bitmap bitmap, float f2) {
        Matrix matrix = new Matrix();
        matrix.postRotate(f2);
        return Bitmap.createBitmap((Bitmap)bitmap, (int)0, (int)0, (int)bitmap.getWidth(), (int)bitmap.getHeight(), (Matrix)matrix, (boolean)true);
    }

    public void DisplayImage(String string2, ImageView imageView) {
        this.imageViews.put((Object)imageView, (Object)string2);
        Bitmap bitmap = this.memoryCache.get(string2);
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
            return;
        }
        this.queuePhoto(string2, imageView);
        imageView.setImageResource(5);
    }

    public void clearCache() {
        this.memoryCache.clear();
        this.fileCache.clear();
    }

    boolean imageViewReused(PhotoToLoad photoToLoad) {
        String string2 = (String)this.imageViews.get((Object)photoToLoad.imageView);
        return string2 == null || !string2.equals((Object)photoToLoad.url);
        {
        }
    }

    public Bitmap modifyOrientation(Bitmap bitmap, String string2) throws IOException {
        int n2 = new ExifInterface(string2).getAttributeInt("Orientation", 1);
        if (n2 != 2) {
            if (n2 != 3) {
                if (n2 != 4) {
                    if (n2 != 6) {
                        if (n2 != 8) {
                            return bitmap;
                        }
                        return this.rotate(bitmap, 270.0f);
                    }
                    return this.rotate(bitmap, 90.0f);
                }
                return this.flip(bitmap, false, true);
            }
            return this.rotate(bitmap, 180.0f);
        }
        return this.flip(bitmap, true, false);
    }

    class BitmapDisplayer
    implements Runnable {
        Bitmap bitmap;
        PhotoToLoad photoToLoad;

        public BitmapDisplayer(Bitmap bitmap, PhotoToLoad photoToLoad) {
            this.bitmap = bitmap;
            this.photoToLoad = photoToLoad;
        }

        public void run() {
            if (ImageLoader.this.imageViewReused(this.photoToLoad)) {
                return;
            }
            if (this.bitmap != null) {
                this.photoToLoad.imageView.setImageBitmap(this.bitmap);
                return;
            }
            this.photoToLoad.imageView.setImageResource(5);
        }
    }

    private class PhotoToLoad {
        public ImageView imageView;
        public String url;

        public PhotoToLoad(String string2, ImageView imageView) {
            this.url = string2;
            this.imageView = imageView;
        }
    }

    class PhotosLoader
    implements Runnable {
        PhotoToLoad photoToLoad;

        PhotosLoader(PhotoToLoad photoToLoad) {
            this.photoToLoad = photoToLoad;
        }

        public void run() {
            try {
                if (ImageLoader.this.imageViewReused(this.photoToLoad)) {
                    return;
                }
                ImageLoader imageLoader = ImageLoader.this;
                Bitmap bitmap = imageLoader.modifyOrientation(imageLoader.getBitmap(this.photoToLoad.url), this.photoToLoad.url);
                ImageLoader.this.memoryCache.put(this.photoToLoad.url, bitmap);
                if (ImageLoader.this.imageViewReused(this.photoToLoad)) {
                    return;
                }
                BitmapDisplayer bitmapDisplayer = new BitmapDisplayer(bitmap, this.photoToLoad);
                ImageLoader.this.handler.post((Runnable)bitmapDisplayer);
                return;
            }
            catch (Throwable throwable) {
                throwable.printStackTrace();
                return;
            }
        }
    }

}

