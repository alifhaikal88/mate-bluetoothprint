/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 */
package com.google.thirdparty.publicsuffix;

public final class PublicSuffixType
extends Enum<PublicSuffixType> {
    private static final /* synthetic */ PublicSuffixType[] $VALUES;
    public static final /* enum */ PublicSuffixType PRIVATE = new PublicSuffixType(':', ',');
    public static final /* enum */ PublicSuffixType REGISTRY = new PublicSuffixType('!', '?');
    private final char innerNodeCode;
    private final char leafNodeCode;

    static {
        $VALUES = arrpublicSuffixType = new PublicSuffixType[]{PublicSuffixType.PRIVATE, PublicSuffixType.REGISTRY};
    }

    private PublicSuffixType(char c2, char c3) {
        this.innerNodeCode = c2;
        this.leafNodeCode = c3;
    }

    static PublicSuffixType fromCode(char c2) {
        IllegalArgumentException illegalArgumentException;
        for (PublicSuffixType publicSuffixType : PublicSuffixType.values()) {
            if (publicSuffixType.getInnerNodeCode() != c2) {
                if (publicSuffixType.getLeafNodeCode() != c2) continue;
                return publicSuffixType;
            }
            return publicSuffixType;
        }
        StringBuilder stringBuilder = new StringBuilder(38);
        stringBuilder.append("No enum corresponding to given code: ");
        stringBuilder.append(c2);
        illegalArgumentException = new IllegalArgumentException(stringBuilder.toString());
        throw illegalArgumentException;
    }

    public static PublicSuffixType valueOf(String string2) {
        return (PublicSuffixType)Enum.valueOf(PublicSuffixType.class, (String)string2);
    }

    public static PublicSuffixType[] values() {
        return (PublicSuffixType[])$VALUES.clone();
    }

    char getInnerNodeCode() {
        return this.innerNodeCode;
    }

    char getLeafNodeCode() {
        return this.leafNodeCode;
    }
}

