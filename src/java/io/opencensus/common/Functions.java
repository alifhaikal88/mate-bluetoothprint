/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.opencensus.common.Function
 *  java.lang.AssertionError
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Void
 *  javax.annotation.Nullable
 */
package io.opencensus.common;

import io.opencensus.common.Function;
import javax.annotation.Nullable;

public final class Functions {
    private static final Function<Object, Void> RETURN_NULL = new Function<Object, Void>(){

        @Nullable
        public Void apply(Object object) {
            return null;
        }
    };
    private static final Function<Object, String> RETURN_TO_STRING;
    private static final Function<Object, Void> THROW_ASSERTION_ERROR;
    private static final Function<Object, Void> THROW_ILLEGAL_ARGUMENT_EXCEPTION;

    static {
        THROW_ILLEGAL_ARGUMENT_EXCEPTION = new Function<Object, Void>(){

            public Void apply(Object object) {
                throw new IllegalArgumentException();
            }
        };
        THROW_ASSERTION_ERROR = new Function<Object, Void>(){

            public Void apply(Object object) {
                throw new AssertionError();
            }
        };
        RETURN_TO_STRING = new Function<Object, String>(){

            public String apply(Object object) {
                if (object == null) {
                    return null;
                }
                return object.toString();
            }
        };
    }

    private Functions() {
    }

    public static <T> Function<Object, T> returnConstant(T t) {
        return new Function<Object, T>(){

            public T apply(Object object) {
                return (T)Object.this;
            }
        };
    }

    public static <T> Function<Object, T> returnNull() {
        return RETURN_NULL;
    }

    public static Function<Object, String> returnToString() {
        return RETURN_TO_STRING;
    }

    public static <T> Function<Object, T> throwAssertionError() {
        return THROW_ASSERTION_ERROR;
    }

    public static <T> Function<Object, T> throwIllegalArgumentException() {
        return THROW_ILLEGAL_ARGUMENT_EXCEPTION;
    }

}

