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
 *  org.checkerframework.framework.qual.TargetLocations
 *  org.checkerframework.framework.qual.TypeUseLocation
 */
package org.checkerframework.checker.signature.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.TargetLocations;
import org.checkerframework.framework.qual.TypeUseLocation;

@Documented
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@DefaultFor(value={TypeUseLocation.LOWER_BOUND})
@SubtypeOf(value={"Lorg/checkerframework/checker/signature/qual/FieldDescriptorForPrimitive;", "Lorg/checkerframework/checker/signature/qual/PrimitiveType;", "Lorg/checkerframework/checker/signature/qual/CanonicalNameAndBinaryName;", "Lorg/checkerframework/checker/signature/qual/MethodDescriptor;"})
@TargetLocations(value={TypeUseLocation.EXPLICIT_LOWER_BOUND, TypeUseLocation.EXPLICIT_UPPER_BOUND})
public @interface SignatureBottom {
}

