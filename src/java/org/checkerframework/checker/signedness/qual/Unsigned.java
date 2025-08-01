/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Documented
 *  java.lang.annotation.ElementType
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.lang.annotation.Target
 *  org.checkerframework.framework.qual.DefaultFor
 *  org.checkerframework.framework.qual.SubtypeOf
 *  org.checkerframework.framework.qual.TypeKind
 *  org.checkerframework.framework.qual.UpperBoundFor
 */
package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.TypeKind;
import org.checkerframework.framework.qual.UpperBoundFor;

@Documented
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@DefaultFor(typeKinds={TypeKind.CHAR}, types={"Ljava/lang/Character;"})
@SubtypeOf(value={"Lorg/checkerframework/checker/signedness/qual/UnknownSignedness;"})
@UpperBoundFor(typeKinds={TypeKind.CHAR}, types={"Ljava/lang/Character;"})
public @interface Unsigned {
}

