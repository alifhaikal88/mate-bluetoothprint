/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.collect.Queues
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Deque
 */
package com.google.thirdparty.publicsuffix;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Queues;
import com.google.thirdparty.publicsuffix.PublicSuffixType;
import java.util.Deque;

final class TrieParser {
    private static final Joiner PREFIX_JOINER = Joiner.on((String)"");

    TrieParser() {
    }

    private static int doParseTrieToBuilder(Deque<CharSequence> deque, CharSequence charSequence, int n2, ImmutableMap.Builder<String, PublicSuffixType> builder) {
        String string2;
        int n3;
        int n4 = charSequence.length();
        char c2 = '\u0000';
        for (n3 = n2; n3 < n4 && (c2 = charSequence.charAt(n3)) != '&' && c2 != '?' && c2 != '!' && c2 != ':' && c2 != ','; ++n3) {
        }
        deque.push((Object)TrieParser.reverse(charSequence.subSequence(n2, n3)));
        if ((c2 == '!' || c2 == '?' || c2 == ':' || c2 == ',') && (string2 = PREFIX_JOINER.join(deque)).length() > 0) {
            builder.put((Object)string2, (Object)PublicSuffixType.fromCode(c2));
        }
        int n5 = n3 + 1;
        if (c2 != '?' && c2 != ',') {
            while (n5 < n4) {
                if (charSequence.charAt(n5 += TrieParser.doParseTrieToBuilder(deque, charSequence, n5, builder)) != '?' && charSequence.charAt(n5) != ',') continue;
                ++n5;
                break;
            }
        }
        deque.pop();
        return n5 - n2;
    }

    static ImmutableMap<String, PublicSuffixType> parseTrie(CharSequence charSequence) {
        ImmutableMap.Builder builder = ImmutableMap.builder();
        int n2 = charSequence.length();
        for (int j = 0; j < n2; j += TrieParser.doParseTrieToBuilder((Deque<CharSequence>)Queues.newArrayDeque(), (CharSequence)charSequence, (int)j, (ImmutableMap.Builder<String, PublicSuffixType>)builder)) {
        }
        return builder.buildOrThrow();
    }

    private static CharSequence reverse(CharSequence charSequence) {
        return new StringBuilder(charSequence).reverse();
    }
}

