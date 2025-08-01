/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Documented
 *  java.lang.annotation.ElementType
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.lang.annotation.Target
 */
package org.checkerframework.dataflow.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.METHOD, ElementType.CONSTRUCTOR})
public @interface Pure {

    public static final class Kind
    extends Enum<Kind> {
        private static final /* synthetic */ Kind[] $VALUES;
        public static final /* enum */ Kind DETERMINISTIC;
        public static final /* enum */ Kind SIDE_EFFECT_FREE;

        static {
            Kind kind;
            Kind kind2;
            SIDE_EFFECT_FREE = kind = new Kind();
            DETERMINISTIC = kind2 = new Kind();
            $VALUES = new Kind[]{kind, kind2};
        }

        public static Kind valueOf(String string2) {
            return (Kind)Enum.valueOf(Kind.class, (String)string2);
        }

        public static Kind[] values() {
            return (Kind[])$VALUES.clone();
        }
    }

}

