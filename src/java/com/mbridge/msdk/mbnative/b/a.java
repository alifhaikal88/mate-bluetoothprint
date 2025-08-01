/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.PrintWriter
 *  java.io.StringWriter
 *  java.io.Writer
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.mbnative.b;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

public final class a {
    public static String a(Exception exception) {
        if (exception != null) {
            StringWriter stringWriter = new StringWriter();
            exception.printStackTrace(new PrintWriter((Writer)stringWriter));
            return stringWriter.toString();
        }
        return "";
    }
}

