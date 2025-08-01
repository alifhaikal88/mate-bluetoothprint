/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  com.mbridge.msdk.foundation.tools.ab
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.Map
 */
package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.ab;
import java.util.HashMap;
import java.util.Map;

public class u {
    private static final String a = "u";
    private static Map<Character, Character> b;
    private static Map<Character, Character> c;
    private static char[] d;
    private static byte[] e;

    static {
        HashMap hashMap;
        HashMap hashMap2;
        d = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};
        e = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};
        c = hashMap2 = new HashMap();
        Character c2 = Character.valueOf((char)'v');
        Character c3 = Character.valueOf((char)'A');
        hashMap2.put((Object)c2, (Object)c3);
        Map<Character, Character> map = c;
        Character c4 = Character.valueOf((char)'S');
        Character c5 = Character.valueOf((char)'B');
        map.put((Object)c4, (Object)c5);
        Map<Character, Character> map2 = c;
        Character c6 = Character.valueOf((char)'o');
        Character c7 = Character.valueOf((char)'C');
        map2.put((Object)c6, (Object)c7);
        Map<Character, Character> map3 = c;
        Character c8 = Character.valueOf((char)'a');
        Character c9 = Character.valueOf((char)'D');
        map3.put((Object)c8, (Object)c9);
        Map<Character, Character> map4 = c;
        Character c10 = Character.valueOf((char)'j');
        Character c11 = Character.valueOf((char)'E');
        map4.put((Object)c10, (Object)c11);
        Map<Character, Character> map5 = c;
        Character c12 = Character.valueOf((char)'c');
        Character c13 = Character.valueOf((char)'F');
        map5.put((Object)c12, (Object)c13);
        Map<Character, Character> map6 = c;
        Character c14 = Character.valueOf((char)'7');
        Character c15 = Character.valueOf((char)'G');
        map6.put((Object)c14, (Object)c15);
        Map<Character, Character> map7 = c;
        Character c16 = Character.valueOf((char)'d');
        map7.put((Object)c16, (Object)Character.valueOf((char)'H'));
        c.put((Object)Character.valueOf((char)'R'), (Object)Character.valueOf((char)'I'));
        c.put((Object)Character.valueOf((char)'z'), (Object)Character.valueOf((char)'J'));
        c.put((Object)Character.valueOf((char)'p'), (Object)Character.valueOf((char)'K'));
        c.put((Object)Character.valueOf((char)'W'), (Object)Character.valueOf((char)'L'));
        c.put((Object)Character.valueOf((char)'i'), (Object)Character.valueOf((char)'M'));
        c.put((Object)Character.valueOf((char)'f'), (Object)Character.valueOf((char)'N'));
        c.put((Object)c15, (Object)Character.valueOf((char)'O'));
        c.put((Object)Character.valueOf((char)'y'), (Object)Character.valueOf((char)'P'));
        c.put((Object)Character.valueOf((char)'N'), (Object)Character.valueOf((char)'Q'));
        c.put((Object)Character.valueOf((char)'x'), (Object)Character.valueOf((char)'R'));
        c.put((Object)Character.valueOf((char)'Z'), (Object)c4);
        c.put((Object)Character.valueOf((char)'n'), (Object)Character.valueOf((char)'T'));
        c.put((Object)Character.valueOf((char)'V'), (Object)Character.valueOf((char)'U'));
        c.put((Object)Character.valueOf((char)'5'), (Object)Character.valueOf((char)'V'));
        c.put((Object)Character.valueOf((char)'k'), (Object)Character.valueOf((char)'W'));
        c.put((Object)Character.valueOf((char)'+'), (Object)Character.valueOf((char)'X'));
        c.put((Object)c9, (Object)Character.valueOf((char)'Y'));
        c.put((Object)Character.valueOf((char)'H'), (Object)Character.valueOf((char)'Z'));
        c.put((Object)Character.valueOf((char)'L'), (Object)c8);
        c.put((Object)Character.valueOf((char)'Y'), (Object)Character.valueOf((char)'b'));
        c.put((Object)Character.valueOf((char)'h'), (Object)c12);
        c.put((Object)Character.valueOf((char)'J'), (Object)c16);
        c.put((Object)Character.valueOf((char)'4'), (Object)Character.valueOf((char)'e'));
        c.put((Object)Character.valueOf((char)'6'), (Object)Character.valueOf((char)'f'));
        c.put((Object)Character.valueOf((char)'l'), (Object)Character.valueOf((char)'g'));
        c.put((Object)Character.valueOf((char)'t'), (Object)Character.valueOf((char)'h'));
        c.put((Object)Character.valueOf((char)'0'), (Object)Character.valueOf((char)'i'));
        c.put((Object)Character.valueOf((char)'U'), (Object)c10);
        c.put((Object)Character.valueOf((char)'3'), (Object)Character.valueOf((char)'k'));
        c.put((Object)Character.valueOf((char)'Q'), (Object)Character.valueOf((char)'l'));
        c.put((Object)Character.valueOf((char)'r'), (Object)Character.valueOf((char)'m'));
        c.put((Object)Character.valueOf((char)'g'), (Object)Character.valueOf((char)'n'));
        c.put((Object)c11, (Object)c6);
        c.put((Object)Character.valueOf((char)'u'), (Object)Character.valueOf((char)'p'));
        c.put((Object)Character.valueOf((char)'q'), (Object)Character.valueOf((char)'q'));
        c.put((Object)Character.valueOf((char)'8'), (Object)Character.valueOf((char)'r'));
        c.put((Object)Character.valueOf((char)'s'), (Object)Character.valueOf((char)'s'));
        c.put((Object)Character.valueOf((char)'w'), (Object)Character.valueOf((char)'t'));
        c.put((Object)Character.valueOf((char)'/'), (Object)Character.valueOf((char)'u'));
        c.put((Object)Character.valueOf((char)'X'), (Object)c2);
        c.put((Object)Character.valueOf((char)'M'), (Object)Character.valueOf((char)'w'));
        c.put((Object)Character.valueOf((char)'e'), (Object)Character.valueOf((char)'x'));
        c.put((Object)c5, (Object)Character.valueOf((char)'y'));
        c.put((Object)c3, (Object)Character.valueOf((char)'z'));
        c.put((Object)Character.valueOf((char)'T'), (Object)Character.valueOf((char)'0'));
        c.put((Object)Character.valueOf((char)'2'), (Object)Character.valueOf((char)'1'));
        c.put((Object)c13, (Object)Character.valueOf((char)'2'));
        c.put((Object)Character.valueOf((char)'b'), (Object)Character.valueOf((char)'3'));
        c.put((Object)Character.valueOf((char)'9'), (Object)Character.valueOf((char)'4'));
        c.put((Object)Character.valueOf((char)'P'), (Object)Character.valueOf((char)'5'));
        c.put((Object)Character.valueOf((char)'1'), (Object)Character.valueOf((char)'6'));
        c.put((Object)Character.valueOf((char)'O'), (Object)c14);
        c.put((Object)Character.valueOf((char)'I'), (Object)Character.valueOf((char)'8'));
        c.put((Object)Character.valueOf((char)'K'), (Object)Character.valueOf((char)'9'));
        c.put((Object)Character.valueOf((char)'m'), (Object)Character.valueOf((char)'+'));
        c.put((Object)c7, (Object)Character.valueOf((char)'/'));
        b = hashMap = new HashMap();
        hashMap.put((Object)c3, (Object)c2);
        b.put((Object)c5, (Object)c4);
        b.put((Object)c7, (Object)c6);
        b.put((Object)c9, (Object)c8);
        b.put((Object)c11, (Object)c10);
        b.put((Object)c13, (Object)c12);
        b.put((Object)c15, (Object)c14);
        b.put((Object)Character.valueOf((char)'H'), (Object)c16);
        b.put((Object)Character.valueOf((char)'I'), (Object)Character.valueOf((char)'R'));
        b.put((Object)Character.valueOf((char)'J'), (Object)Character.valueOf((char)'z'));
        b.put((Object)Character.valueOf((char)'K'), (Object)Character.valueOf((char)'p'));
        b.put((Object)Character.valueOf((char)'L'), (Object)Character.valueOf((char)'W'));
        b.put((Object)Character.valueOf((char)'M'), (Object)Character.valueOf((char)'i'));
        b.put((Object)Character.valueOf((char)'N'), (Object)Character.valueOf((char)'f'));
        b.put((Object)Character.valueOf((char)'O'), (Object)c15);
        b.put((Object)Character.valueOf((char)'P'), (Object)Character.valueOf((char)'y'));
        b.put((Object)Character.valueOf((char)'Q'), (Object)Character.valueOf((char)'N'));
        b.put((Object)Character.valueOf((char)'R'), (Object)Character.valueOf((char)'x'));
        b.put((Object)c4, (Object)Character.valueOf((char)'Z'));
        b.put((Object)Character.valueOf((char)'T'), (Object)Character.valueOf((char)'n'));
        b.put((Object)Character.valueOf((char)'U'), (Object)Character.valueOf((char)'V'));
        b.put((Object)Character.valueOf((char)'V'), (Object)Character.valueOf((char)'5'));
        b.put((Object)Character.valueOf((char)'W'), (Object)Character.valueOf((char)'k'));
        b.put((Object)Character.valueOf((char)'X'), (Object)Character.valueOf((char)'+'));
        b.put((Object)Character.valueOf((char)'Y'), (Object)c9);
        b.put((Object)Character.valueOf((char)'Z'), (Object)Character.valueOf((char)'H'));
        b.put((Object)c8, (Object)Character.valueOf((char)'L'));
        b.put((Object)Character.valueOf((char)'b'), (Object)Character.valueOf((char)'Y'));
        b.put((Object)c12, (Object)Character.valueOf((char)'h'));
        b.put((Object)c16, (Object)Character.valueOf((char)'J'));
        b.put((Object)Character.valueOf((char)'e'), (Object)Character.valueOf((char)'4'));
        b.put((Object)Character.valueOf((char)'f'), (Object)Character.valueOf((char)'6'));
        b.put((Object)Character.valueOf((char)'g'), (Object)Character.valueOf((char)'l'));
        b.put((Object)Character.valueOf((char)'h'), (Object)Character.valueOf((char)'t'));
        b.put((Object)Character.valueOf((char)'i'), (Object)Character.valueOf((char)'0'));
        b.put((Object)c10, (Object)Character.valueOf((char)'U'));
        b.put((Object)Character.valueOf((char)'k'), (Object)Character.valueOf((char)'3'));
        b.put((Object)Character.valueOf((char)'l'), (Object)Character.valueOf((char)'Q'));
        b.put((Object)Character.valueOf((char)'m'), (Object)Character.valueOf((char)'r'));
        b.put((Object)Character.valueOf((char)'n'), (Object)Character.valueOf((char)'g'));
        b.put((Object)c6, (Object)c11);
        b.put((Object)Character.valueOf((char)'p'), (Object)Character.valueOf((char)'u'));
        b.put((Object)Character.valueOf((char)'q'), (Object)Character.valueOf((char)'q'));
        b.put((Object)Character.valueOf((char)'r'), (Object)Character.valueOf((char)'8'));
        b.put((Object)Character.valueOf((char)'s'), (Object)Character.valueOf((char)'s'));
        b.put((Object)Character.valueOf((char)'t'), (Object)Character.valueOf((char)'w'));
        b.put((Object)Character.valueOf((char)'u'), (Object)Character.valueOf((char)'/'));
        b.put((Object)c2, (Object)Character.valueOf((char)'X'));
        b.put((Object)Character.valueOf((char)'w'), (Object)Character.valueOf((char)'M'));
        b.put((Object)Character.valueOf((char)'x'), (Object)Character.valueOf((char)'e'));
        b.put((Object)Character.valueOf((char)'y'), (Object)c5);
        b.put((Object)Character.valueOf((char)'z'), (Object)c3);
        b.put((Object)Character.valueOf((char)'0'), (Object)Character.valueOf((char)'T'));
        b.put((Object)Character.valueOf((char)'1'), (Object)Character.valueOf((char)'2'));
        b.put((Object)Character.valueOf((char)'2'), (Object)c13);
        b.put((Object)Character.valueOf((char)'3'), (Object)Character.valueOf((char)'b'));
        b.put((Object)Character.valueOf((char)'4'), (Object)Character.valueOf((char)'9'));
        b.put((Object)Character.valueOf((char)'5'), (Object)Character.valueOf((char)'P'));
        b.put((Object)Character.valueOf((char)'6'), (Object)Character.valueOf((char)'1'));
        b.put((Object)c14, (Object)Character.valueOf((char)'O'));
        b.put((Object)Character.valueOf((char)'8'), (Object)Character.valueOf((char)'I'));
        b.put((Object)Character.valueOf((char)'9'), (Object)Character.valueOf((char)'K'));
        b.put((Object)Character.valueOf((char)'+'), (Object)Character.valueOf((char)'m'));
        b.put((Object)Character.valueOf((char)'/'), (Object)c7);
    }

    private u() {
    }

    public static String a(String string) {
        if (TextUtils.isEmpty((CharSequence)string)) {
            return "";
        }
        return ab.b((String)string);
    }

    public static String b(String string) {
        return ab.a((String)string);
    }
}

