/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.lang.annotation.Documented
 *  java.lang.annotation.ElementType
 *  java.lang.annotation.Repeatable
 *  java.lang.annotation.Retention
 *  java.lang.annotation.RetentionPolicy
 *  java.lang.annotation.Target
 *  org.checkerframework.framework.qual.ConditionalPostconditionAnnotation
 *  org.checkerframework.framework.qual.InheritedAnnotation
 *  org.checkerframework.framework.qual.JavaExpression
 *  org.checkerframework.framework.qual.QualifierArgument
 */
package org.checkerframework.checker.index.qual;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.ConditionalPostconditionAnnotation;
import org.checkerframework.framework.qual.InheritedAnnotation;
import org.checkerframework.framework.qual.JavaExpression;
import org.checkerframework.framework.qual.QualifierArgument;

@Documented
@Repeatable(value="Lorg/checkerframework/checker/index/qual/EnsuresLTLengthOfIf$List;")
@Retention(value=RetentionPolicy.RUNTIME)
@Target(value={ElementType.METHOD, ElementType.CONSTRUCTOR})
@ConditionalPostconditionAnnotation(qualifier="Lorg/checkerframework/checker/index/qual/LTLengthOf;")
@InheritedAnnotation
public @interface EnsuresLTLengthOfIf {
    public String[] expression();

    @JavaExpression
    @QualifierArgument(value="offset")
    public String[] offset() default {};

    public boolean result();

    @JavaExpression
    @QualifierArgument(value="value")
    public String[] targetValue();

    @Documented
    @Retention(value=RetentionPolicy.RUNTIME)
    @Target(value={ElementType.METHOD, ElementType.CONSTRUCTOR})
    @ConditionalPostconditionAnnotation(qualifier="Lorg/checkerframework/checker/index/qual/LTLengthOf;")
    @InheritedAnnotation
    public static @interface List {
        public EnsuresLTLengthOfIf[] value();
    }

}

