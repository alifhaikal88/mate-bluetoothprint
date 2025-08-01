/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.IOException
 *  java.lang.String
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.k;

import java.io.IOException;

public class j
extends IOException {
    public final int a;

    public j(int n2) {
        this.a = n2;
    }

    public j(String string, int n2) {
        super(string);
        this.a = n2;
    }

    public j(String string, Throwable throwable, int n2) {
        super(string, throwable);
        this.a = n2;
    }

    public j(Throwable throwable, int n2) {
        super(throwable);
        this.a = n2;
    }

    public static boolean a(IOException iOException) {
        while (iOException != null) {
            if (iOException instanceof j && ((j)iOException).a == 2008) {
                return true;
            }
            iOException = iOException.getCause();
        }
        return false;
    }
}

