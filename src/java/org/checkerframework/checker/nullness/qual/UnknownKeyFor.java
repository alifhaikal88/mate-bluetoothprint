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
 *  org.checkerframework.framework.qual.DefaultQualifierInHierarchy
 *  org.checkerframework.framework.qual.InvisibleQualifier
 *  org.checkerframework.framework.qual.LiteralKind
 *  org.checkerframework.framework.qual.QualifierForLiterals
 *  org.checkerframework.framework.qual.SubtypeOf
 *  org.checkerframework.framework.qual.TypeUseLocation
 */
package org.checkerframework.checker.nullness.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import org.checkerframework.framework.qual.InvisibleQualifier;
import org.checkerframework.framework.qual.LiteralKind;
import org.checkerframework.framework.qual.QualifierForLiterals;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.TypeUseLocation;

@Documented
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@DefaultFor(types={"Ljava/lang/Void;"}, value={TypeUseLocation.LOWER_BOUND})
@DefaultQualifierInHierarchy
@InvisibleQualifier
@QualifierForLiterals(value={LiteralKind.NULL})
@SubtypeOf(value={})
public @interface UnknownKeyFor {
}

