/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Strings
 *  java.io.Serializable
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Class
 *  java.lang.Integer
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.util.Arrays
 *  java.util.Date
 *  java.util.GregorianCalendar
 *  java.util.Objects
 *  java.util.TimeZone
 *  java.util.concurrent.TimeUnit
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 */
package com.google.api.client.util;

import com.google.common.base.Strings;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class DateTime
implements Serializable {
    private static final TimeZone GMT = TimeZone.getTimeZone((String)"GMT");
    private static final Pattern RFC3339_PATTERN = Pattern.compile((String)"(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d{1,9})?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?");
    private static final String RFC3339_REGEX = "(\\d{4})-(\\d{2})-(\\d{2})([Tt](\\d{2}):(\\d{2}):(\\d{2})(\\.\\d{1,9})?)?([Zz]|([+-])(\\d{2}):(\\d{2}))?";
    private static final long serialVersionUID = 1L;
    private final boolean dateOnly;
    private final int tzShift;
    private final long value;

    public DateTime(long l2) {
        this(false, l2, null);
    }

    public DateTime(long l2, int n2) {
        this(false, l2, n2);
    }

    public DateTime(String string2) {
        DateTime dateTime = DateTime.parseRfc3339(string2);
        this.dateOnly = dateTime.dateOnly;
        this.value = dateTime.value;
        this.tzShift = dateTime.tzShift;
    }

    public DateTime(Date date) {
        this(date.getTime());
    }

    public DateTime(Date date, TimeZone timeZone) {
        long l2 = date.getTime();
        Integer n2 = timeZone == null ? null : Integer.valueOf((int)(timeZone.getOffset(date.getTime()) / 60000));
        this(false, l2, n2);
    }

    public DateTime(boolean bl, long l2, Integer n2) {
        this.dateOnly = bl;
        this.value = l2;
        int n3 = bl ? 0 : (n2 == null ? TimeZone.getDefault().getOffset(l2) / 60000 : n2);
        this.tzShift = n3;
    }

    private static void appendInt(StringBuilder stringBuilder, int n2, int n3) {
        if (n2 < 0) {
            stringBuilder.append('-');
            n2 = -n2;
        }
        int n4 = n2;
        while (n4 > 0) {
            n4 /= 10;
            --n3;
        }
        for (int i2 = 0; i2 < n3; ++i2) {
            stringBuilder.append('0');
        }
        if (n2 != 0) {
            stringBuilder.append(n2);
        }
    }

    public static DateTime parseRfc3339(String string2) {
        return DateTime.parseRfc3339WithNanoSeconds(string2).toDateTime();
    }

    public static SecondsAndNanos parseRfc3339ToSecondsAndNanos(String string2) {
        return DateTime.parseRfc3339WithNanoSeconds(string2).toSecondsAndNanos();
    }

    private static Rfc3339ParseResult parseRfc3339WithNanoSeconds(String string2) throws NumberFormatException {
        Matcher matcher = RFC3339_PATTERN.matcher((CharSequence)string2);
        if (matcher.matches()) {
            int n2;
            int n3;
            int n4;
            int n5;
            Integer n6;
            int n7 = Integer.parseInt((String)matcher.group(1));
            int n8 = -1 + Integer.parseInt((String)matcher.group(2));
            int n9 = Integer.parseInt((String)matcher.group(3));
            boolean bl = matcher.group(4) != null;
            String string3 = matcher.group(9);
            boolean bl2 = string3 != null;
            if (bl2 && !bl) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Invalid date/time format, cannot specify time zone shift without specifying time: ");
                stringBuilder.append(string2);
                throw new NumberFormatException(stringBuilder.toString());
            }
            if (bl) {
                int n10 = Integer.parseInt((String)matcher.group(5));
                int n11 = Integer.parseInt((String)matcher.group(6));
                int n12 = Integer.parseInt((String)matcher.group(7));
                if (matcher.group(8) != null) {
                    n4 = Integer.parseInt((String)Strings.padEnd((String)matcher.group(8).substring(1), (int)9, (char)'0'));
                    n3 = n11;
                    n2 = n12;
                } else {
                    n3 = n11;
                    n2 = n12;
                    n4 = 0;
                }
                n5 = n10;
            } else {
                n5 = 0;
                n3 = 0;
                n2 = 0;
                n4 = 0;
            }
            GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
            gregorianCalendar.clear();
            gregorianCalendar.set(n7, n8, n9, n5, n3, n2);
            long l2 = gregorianCalendar.getTimeInMillis();
            if (bl && bl2) {
                Integer n13;
                if (Character.toUpperCase((char)string3.charAt(0)) != 'Z') {
                    int n14 = 60 * Integer.parseInt((String)matcher.group(11)) + Integer.parseInt((String)matcher.group(12));
                    if (matcher.group(10).charAt(0) == '-') {
                        n14 = -n14;
                    }
                    l2 -= 60000L * (long)n14;
                    n13 = n14;
                } else {
                    n13 = 0;
                }
                n6 = n13;
            } else {
                n6 = null;
            }
            long l3 = l2 / 1000L;
            Rfc3339ParseResult rfc3339ParseResult = new Rfc3339ParseResult(l3, n4, bl, n6);
            return rfc3339ParseResult;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Invalid date/time format: ");
        stringBuilder.append(string2);
        throw new NumberFormatException(stringBuilder.toString());
    }

    public boolean equals(Object object) {
        if (object == this) {
            return true;
        }
        if (!(object instanceof DateTime)) {
            return false;
        }
        DateTime dateTime = (DateTime)object;
        return this.dateOnly == dateTime.dateOnly && this.value == dateTime.value && this.tzShift == dateTime.tzShift;
    }

    public int getTimeZoneShift() {
        return this.tzShift;
    }

    public long getValue() {
        return this.value;
    }

    public int hashCode() {
        long[] arrl = new long[3];
        arrl[0] = this.value;
        long l2 = this.dateOnly ? 1L : 0L;
        arrl[1] = l2;
        arrl[2] = this.tzShift;
        return Arrays.hashCode((long[])arrl);
    }

    public boolean isDateOnly() {
        return this.dateOnly;
    }

    public String toString() {
        return this.toStringRfc3339();
    }

    public String toStringRfc3339() {
        StringBuilder stringBuilder = new StringBuilder();
        GregorianCalendar gregorianCalendar = new GregorianCalendar(GMT);
        gregorianCalendar.setTimeInMillis(this.value + 60000L * (long)this.tzShift);
        DateTime.appendInt(stringBuilder, gregorianCalendar.get(1), 4);
        stringBuilder.append('-');
        DateTime.appendInt(stringBuilder, 1 + gregorianCalendar.get(2), 2);
        stringBuilder.append('-');
        DateTime.appendInt(stringBuilder, gregorianCalendar.get(5), 2);
        if (!this.dateOnly) {
            int n2;
            stringBuilder.append('T');
            DateTime.appendInt(stringBuilder, gregorianCalendar.get(11), 2);
            stringBuilder.append(':');
            DateTime.appendInt(stringBuilder, gregorianCalendar.get(12), 2);
            stringBuilder.append(':');
            DateTime.appendInt(stringBuilder, gregorianCalendar.get(13), 2);
            if (gregorianCalendar.isSet(14)) {
                stringBuilder.append('.');
                DateTime.appendInt(stringBuilder, gregorianCalendar.get(14), 3);
            }
            if ((n2 = this.tzShift) == 0) {
                stringBuilder.append('Z');
            } else {
                if (n2 > 0) {
                    stringBuilder.append('+');
                } else {
                    stringBuilder.append('-');
                    n2 = -n2;
                }
                int n3 = n2 / 60;
                int n4 = n2 % 60;
                DateTime.appendInt(stringBuilder, n3, 2);
                stringBuilder.append(':');
                DateTime.appendInt(stringBuilder, n4, 2);
            }
        }
        return stringBuilder.toString();
    }

    private static class Rfc3339ParseResult
    implements Serializable {
        private final int nanos;
        private final long seconds;
        private final boolean timeGiven;
        private final Integer tzShift;

        private Rfc3339ParseResult(long l2, int n2, boolean bl, Integer n3) {
            this.seconds = l2;
            this.nanos = n2;
            this.timeGiven = bl;
            this.tzShift = n3;
        }

        private DateTime toDateTime() {
            long l2 = TimeUnit.SECONDS.toMillis(this.seconds);
            long l3 = TimeUnit.NANOSECONDS.toMillis((long)this.nanos);
            return new DateTime(true ^ this.timeGiven, l2 + l3, this.tzShift);
        }

        private SecondsAndNanos toSecondsAndNanos() {
            return new SecondsAndNanos(this.seconds, this.nanos);
        }
    }

    public static final class SecondsAndNanos
    implements Serializable {
        private final int nanos;
        private final long seconds;

        private SecondsAndNanos(long l2, int n2) {
            this.seconds = l2;
            this.nanos = n2;
        }

        public static SecondsAndNanos ofSecondsAndNanos(long l2, int n2) {
            return new SecondsAndNanos(l2, n2);
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (object != null) {
                if (this.getClass() != object.getClass()) {
                    return false;
                }
                SecondsAndNanos secondsAndNanos = (SecondsAndNanos)object;
                return this.seconds == secondsAndNanos.seconds && this.nanos == secondsAndNanos.nanos;
            }
            return false;
        }

        public int getNanos() {
            return this.nanos;
        }

        public long getSeconds() {
            return this.seconds;
        }

        public int hashCode() {
            Object[] arrobject = new Object[]{this.seconds, this.nanos};
            return Objects.hash((Object[])arrobject);
        }

        public String toString() {
            Object[] arrobject = new Object[]{this.seconds, this.nanos};
            return String.format((String)"Seconds: %d, Nanos: %d", (Object[])arrobject);
        }
    }

}

