/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.RuntimeException
 *  java.lang.Throwable
 */
package com.bykv.vk.openvk.preload.b;

public interface e {
    public <T> T a(Class<T> var1);

    public static final class a
    implements e {
        @Override
        public final <T> T a(Class<T> class_) {
            Object object;
            try {
                object = class_.newInstance();
            }
            catch (Exception exception) {
                throw new RuntimeException((Throwable)exception);
            }
            return (T)object;
        }
    }

}

