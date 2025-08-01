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
 */
package org.checkerframework.common.value.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.InvisibleQualifier;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.TargetLocations;
import org.checkerframework.framework.qual.TypeUseLocation;

@Documented
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@InvisibleQualifier
@SubtypeOf(value={"Lorg/checkerframework/common/value/qual/ArrayLen;", "Lorg/checkerframework/common/value/qual/BoolVal;", "Lorg/checkerframework/common/value/qual/DoubleVal;", "Lorg/checkerframework/common/value/qual/IntVal;", "Lorg/checkerframework/common/value/qual/StringVal;", "Lorg/checkerframework/common/value/qual/MatchesRegex;", "Lorg/checkerframework/common/value/qual/ArrayLenRange;", "Lorg/checkerframework/common/value/qual/IntRange;", "Lorg/checkerframework/common/value/qual/IntRangeFromPositive;", "Lorg/checkerframework/common/value/qual/IntRangeFromGTENegativeOne;", "Lorg/checkerframework/common/value/qual/IntRangeFromNonNegative;"})
@TargetLocations(value={TypeUseLocation.EXPLICIT_LOWER_BOUND, TypeUseLocation.EXPLICIT_UPPER_BOUND})
public @interface BottomVal {
}

