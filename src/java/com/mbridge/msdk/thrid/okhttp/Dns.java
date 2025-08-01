/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 *  java.net.InetAddress
 *  java.net.UnknownHostException
 *  java.util.Arrays
 *  java.util.List
 */
package com.mbridge.msdk.thrid.okhttp;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

public interface Dns {
    public static final Dns SYSTEM = new Dns(){

        @Override
        public List<InetAddress> lookup(String string) throws UnknownHostException {
            if (string != null) {
                try {
                    List list = Arrays.asList((Object[])InetAddress.getAllByName((String)string));
                    return list;
                }
                catch (NullPointerException nullPointerException) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Broken system behaviour for dns lookup of ");
                    stringBuilder.append(string);
                    UnknownHostException unknownHostException = new UnknownHostException(stringBuilder.toString());
                    unknownHostException.initCause((Throwable)nullPointerException);
                    throw unknownHostException;
                }
            }
            throw new UnknownHostException("hostname == null");
        }
    };

    public List<InetAddress> lookup(String var1) throws UnknownHostException;

}

