/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.ElementType
 *  java.lang.annotation.Target
 *  org.checkerframework.framework.qual.PolymorphicQualifier
 */
package org.checkerframework.common.initializedfields.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.PolymorphicQualifier;

@Target(value={ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@PolymorphicQualifier(value="Lorg/checkerframework/common/initializedfields/qual/InitializedFields;")
public @interface PolyInitializedFields {
}

