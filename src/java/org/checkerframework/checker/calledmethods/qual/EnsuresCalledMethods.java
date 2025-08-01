/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.ElementType
 *  java.lang.annotation.Target
 *  org.checkerframework.framework.qual.PostconditionAnnotation
 *  org.checkerframework.framework.qual.QualifierArgument
 */
package org.checkerframework.checker.calledmethods.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.PostconditionAnnotation;
import org.checkerframework.framework.qual.QualifierArgument;

@Target(value={ElementType.METHOD, ElementType.CONSTRUCTOR})
@PostconditionAnnotation(qualifier="Lorg/checkerframework/checker/calledmethods/qual/CalledMethods;")
public @interface EnsuresCalledMethods {
    @QualifierArgument(value="value")
    public String[] methods();

    public String[] value();
}

