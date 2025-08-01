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
 *  org.checkerframework.framework.qual.LiteralKind
 *  org.checkerframework.framework.qual.QualifierForLiterals
 *  org.checkerframework.framework.qual.SubtypeOf
 */
package org.checkerframework.checker.signedness.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.LiteralKind;
import org.checkerframework.framework.qual.QualifierForLiterals;
import org.checkerframework.framework.qual.SubtypeOf;

@Documented
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@QualifierForLiterals(value={LiteralKind.INT, LiteralKind.LONG, LiteralKind.CHAR})
@SubtypeOf(value={"Lorg/checkerframework/checker/signedness/qual/Unsigned;", "Lorg/checkerframework/checker/signedness/qual/Signed;"})
public @interface SignednessGlb {
}

