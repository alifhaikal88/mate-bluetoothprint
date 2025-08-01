/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package com.unity3d.services.core.configuration;

public final class ExperimentAppliedRule
extends Enum<ExperimentAppliedRule> {
    private static final /* synthetic */ ExperimentAppliedRule[] $VALUES;
    public static final /* enum */ ExperimentAppliedRule IMMEDIATE;
    public static final /* enum */ ExperimentAppliedRule NEXT;

    static {
        ExperimentAppliedRule experimentAppliedRule;
        ExperimentAppliedRule experimentAppliedRule2;
        NEXT = experimentAppliedRule = new ExperimentAppliedRule();
        IMMEDIATE = experimentAppliedRule2 = new ExperimentAppliedRule();
        $VALUES = new ExperimentAppliedRule[]{experimentAppliedRule, experimentAppliedRule2};
    }

    public static ExperimentAppliedRule valueOf(String string) {
        return (ExperimentAppliedRule)Enum.valueOf(ExperimentAppliedRule.class, (String)string);
    }

    public static ExperimentAppliedRule[] values() {
        return (ExperimentAppliedRule[])$VALUES.clone();
    }
}

