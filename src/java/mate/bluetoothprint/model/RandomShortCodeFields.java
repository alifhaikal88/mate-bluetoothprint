/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Random
 */
package mate.bluetoothprint.model;

import java.io.Serializable;
import java.util.Random;

public class RandomShortCodeFields
implements Serializable {
    public String code;
    public int includeCapitalLetters;
    public int includeNumbers;
    public int includeSmallLetters;
    public int length;
    public String value;

    public RandomShortCodeFields(String string2, int n, int n2, int n3, int n4) {
        this.code = string2;
        this.length = n;
        this.includeCapitalLetters = n2;
        this.includeSmallLetters = n3;
        this.includeNumbers = n4;
        this.value = this.setValue();
    }

    public String getValue() {
        return this.value;
    }

    public String setValue() {
        int n = this.includeCapitalLetters;
        String string2 = "";
        if (n == 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("QWERTYUIOPASDFGHJKLZXCVBNM");
            string2 = stringBuilder.toString();
        }
        if (this.includeSmallLetters == 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("qwertyuiopasdfghjklzxcvbnm");
            string2 = stringBuilder.toString();
        }
        if (this.includeNumbers == 1) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append("0123456789");
            string2 = stringBuilder.toString();
        }
        if (string2.trim().length() == 0) {
            string2 = "QWERTYUIOPASDFGHJKLZXCVBNMqwertyuiopasdfghjklzxcvbnm0123456789";
        }
        Random random = new Random();
        StringBuilder stringBuilder = new StringBuilder(this.length);
        for (int i = 0; i < this.length; ++i) {
            stringBuilder.append(string2.charAt(random.nextInt(string2.length())));
        }
        return stringBuilder.toString();
    }
}

