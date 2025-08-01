/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.graphics.Bitmap
 *  android.graphics.Bitmap$CompressFormat
 *  android.graphics.Bitmap$Config
 *  android.graphics.BitmapFactory
 *  android.graphics.Canvas
 *  android.graphics.Paint
 *  android.graphics.Paint$Style
 *  java.io.File
 *  java.io.FileNotFoundException
 *  java.io.FileOutputStream
 *  java.io.OutputStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 */
package com.zj.btsdk;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

public class PrintPic {
    public byte[] bitbuf = null;
    public Bitmap bm = null;
    public Canvas canvas = null;
    public float length = 0.0f;
    public Paint paint = null;
    public int width;

    public void drawImage(float f, float f2, String string2) {
        try {
            Bitmap bitmap = BitmapFactory.decodeFile((String)string2);
            this.canvas.drawBitmap(bitmap, f, f2, null);
            if (this.length < f2 + (float)bitmap.getHeight()) {
                this.length = f2 + (float)bitmap.getHeight();
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public int getLength() {
        return 20 + (int)this.length;
    }

    public void initCanvas(int n) {
        Canvas canvas;
        this.bm = Bitmap.createBitmap((int)n, (int)(n * 10), (Bitmap.Config)Bitmap.Config.ARGB_4444);
        this.canvas = canvas = new Canvas(this.bm);
        canvas.drawColor(-1);
        this.width = n;
        this.bitbuf = new byte[n / 8];
    }

    public void initPaint() {
        Paint paint;
        this.paint = paint = new Paint();
        paint.setAntiAlias(true);
        this.paint.setColor(-16777216);
        this.paint.setStyle(Paint.Style.STROKE);
    }

    public byte[] printDraw() {
        Bitmap bitmap = Bitmap.createBitmap((Bitmap)this.bm, (int)0, (int)0, (int)this.width, (int)this.getLength());
        byte[] arrby = new byte[8 + this.width / 8 * this.getLength()];
        arrby[0] = 29;
        arrby[1] = 118;
        arrby[2] = 48;
        arrby[3] = 0;
        arrby[4] = (byte)(this.width / 8);
        arrby[5] = 0;
        arrby[6] = (byte)(this.getLength() % 256);
        byte by = (byte)(this.getLength() / 256);
        int n = 7;
        arrby[n] = by;
        int n2 = 0;
        block0 : while (n2 < this.getLength()) {
            int n3 = 0;
            do {
                if (n3 >= this.width / 8) {
                    int n4 = 0;
                    do {
                        if (n4 >= this.width / 8) {
                            ++n2;
                            continue block0;
                        }
                        arrby[++n] = this.bitbuf[n4];
                        ++n4;
                    } while (true);
                }
                int n5 = n3 * 8;
                int n6 = bitmap.getPixel(n5 + 0, n2) == -1 ? 0 : 1;
                int n7 = bitmap.getPixel(n5 + 1, n2) == -1 ? 0 : 1;
                int n8 = bitmap.getPixel(n5 + 2, n2) == -1 ? 0 : 1;
                int n9 = bitmap.getPixel(n5 + 3, n2) == -1 ? 0 : 1;
                int n10 = bitmap.getPixel(n5 + 4, n2) == -1 ? 0 : 1;
                int n11 = bitmap.getPixel(n5 + 5, n2) == -1 ? 0 : 1;
                int n12 = bitmap.getPixel(n5 + 6, n2) == -1 ? 0 : 1;
                int n13 = bitmap.getPixel(n5 + 7, n2) == -1 ? 0 : 1;
                int n14 = n13 + (n6 * 128 + n7 * 64 + n8 * 32 + n9 * 16 + n10 * 8 + n11 * 4 + n12 * 2);
                this.bitbuf[n3] = (byte)n14;
                ++n3;
            } while (true);
            break;
        }
        return arrby;
    }

    public void printPng() {
        File file = new File("/mnt/sdcard/0.png");
        Bitmap bitmap = Bitmap.createBitmap((Bitmap)this.bm, (int)0, (int)0, (int)this.width, (int)this.getLength());
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 50, (OutputStream)fileOutputStream);
            return;
        }
        catch (FileNotFoundException fileNotFoundException) {
            fileNotFoundException.printStackTrace();
            return;
        }
    }
}

