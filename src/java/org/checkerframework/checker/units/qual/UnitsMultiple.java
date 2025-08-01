/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Documented
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 */
package org.checkerframework.checker.units.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.checkerframework.checker.units.qual.Prefix;

@Documented
@Retention(value=RetentionPolicy.RUNTIME)
public @interface UnitsMultiple {
    public Prefix prefix() default Prefix.one;

    public Class<? extends Annotation> quantity();
}

