/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Documented
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.lang.annotation.Target
 *  org.checkerframework.framework.qual.DefaultQualifierInHierarchy
 *  org.checkerframework.framework.qual.InvisibleQualifier
 *  org.checkerframework.framework.qual.SubtypeOf
 */
package org.checkerframework.common.aliasing.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import org.checkerframework.framework.qual.InvisibleQualifier;
import org.checkerframework.framework.qual.SubtypeOf;

@Documented
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={})
@DefaultQualifierInHierarchy
@InvisibleQualifier
@SubtypeOf(value={"Lorg/checkerframework/common/aliasing/qual/LeakedToResult;"})
public @interface MaybeLeaked {
}

