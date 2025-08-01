/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.api.client.util.Preconditions
 *  com.google.common.base.Objects
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.api.client.util;

import com.google.api.client.util.Preconditions;

public final class Objects {
    private Objects() {
    }

    public static boolean equal(Object object, Object object2) {
        return com.google.common.base.Objects.equal((Object)object, (Object)object2);
    }

    public static ToStringHelper toStringHelper(Object object) {
        return new ToStringHelper(object.getClass().getSimpleName());
    }

    public static final class ToStringHelper {
        private final String className;
        private ValueHolder holderHead;
        private ValueHolder holderTail;
        private boolean omitNullValues;

        ToStringHelper(String string) {
            ValueHolder valueHolder;
            this.holderHead = valueHolder = new ValueHolder();
            this.holderTail = valueHolder;
            this.className = string;
        }

        private ValueHolder addHolder() {
            ValueHolder valueHolder;
            this.holderTail.next = valueHolder = new ValueHolder();
            this.holderTail = valueHolder;
            return valueHolder;
        }

        private ToStringHelper addHolder(String string, Object object) {
            ValueHolder valueHolder = this.addHolder();
            valueHolder.value = object;
            valueHolder.name = (String)Preconditions.checkNotNull((Object)string);
            return this;
        }

        public ToStringHelper add(String string, Object object) {
            return this.addHolder(string, object);
        }

        public ToStringHelper omitNullValues() {
            this.omitNullValues = true;
            return this;
        }

        public String toString() {
            boolean bl = this.omitNullValues;
            StringBuilder stringBuilder = new StringBuilder(32);
            stringBuilder.append(this.className);
            stringBuilder.append('{');
            ValueHolder valueHolder = this.holderHead.next;
            String string = "";
            while (valueHolder != null) {
                if (!bl || valueHolder.value != null) {
                    stringBuilder.append(string);
                    if (valueHolder.name != null) {
                        stringBuilder.append(valueHolder.name);
                        stringBuilder.append('=');
                    }
                    stringBuilder.append(valueHolder.value);
                    string = ", ";
                }
                valueHolder = valueHolder.next;
            }
            stringBuilder.append('}');
            return stringBuilder.toString();
        }

        private static final class ValueHolder {
            String name;
            ValueHolder next;
            Object value;

            private ValueHolder() {
            }
        }

    }

}

