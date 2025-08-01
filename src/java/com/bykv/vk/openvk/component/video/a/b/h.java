/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.FileNotFoundException
 *  java.io.IOException
 *  java.io.RandomAccessFile
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.component.video.a.b;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

class h {
    private final RandomAccessFile a;

    h(File file, String string) throws a {
        try {
            this.a = new RandomAccessFile(file, string);
            return;
        }
        catch (FileNotFoundException fileNotFoundException) {
            throw new a(fileNotFoundException);
        }
    }

    int a(byte[] arrby) throws a {
        try {
            int n2 = this.a.read(arrby);
            return n2;
        }
        catch (IOException iOException) {
            throw new a(iOException);
        }
    }

    void a() {
        com.bykv.vk.openvk.component.video.a.c.a.a(this.a);
    }

    void a(long l2) throws a {
        try {
            this.a.seek(l2);
            return;
        }
        catch (IOException iOException) {
            throw new a(iOException);
        }
    }

    void a(byte[] arrby, int n2, int n3) throws a {
        try {
            this.a.write(arrby, n2, n3);
            return;
        }
        catch (IOException iOException) {
            throw new a(iOException);
        }
    }

    static class a
    extends Exception {
        a(Throwable throwable) {
            super(throwable);
        }
    }

}

