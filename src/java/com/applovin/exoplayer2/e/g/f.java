/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.applovin.exoplayer2.g.e.e
 *  com.applovin.exoplayer2.g.f.a
 *  com.applovin.exoplayer2.l.q
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Throwable
 */
package com.applovin.exoplayer2.e.g;

import com.applovin.exoplayer2.e.g.a;
import com.applovin.exoplayer2.e.r;
import com.applovin.exoplayer2.g.a;
import com.applovin.exoplayer2.g.e.e;
import com.applovin.exoplayer2.g.e.h;
import com.applovin.exoplayer2.g.e.i;
import com.applovin.exoplayer2.g.e.l;
import com.applovin.exoplayer2.l.q;
import com.applovin.exoplayer2.l.y;
import com.applovin.exoplayer2.v;

final class f {
    static final String[] a = new String[]{"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    public static a.a a(y var0) {
        block60 : {
            block55 : {
                block58 : {
                    block59 : {
                        block57 : {
                            block56 : {
                                var1_1 = var0.c() + var0.q();
                                var2_2 = var0.q();
                                var3_3 = 255 & var2_2 >> 24;
                                if (var3_3 == 169 || var3_3 == 253) break block56;
                                if (var2_2 == 1735291493) {
                                    var35_4 = f.b(var0);
                                    var0.d(var1_1);
                                    return var35_4;
                                }
                                if (var2_2 == 1684632427) {
                                    var34_5 = f.b(var2_2, "TPOS", var0);
                                    var0.d(var1_1);
                                    return var34_5;
                                }
                                if (var2_2 == 1953655662) {
                                    var33_6 = f.b(var2_2, "TRCK", var0);
                                    var0.d(var1_1);
                                    return var33_6;
                                }
                                if (var2_2 == 1953329263) {
                                    var32_7 = f.a(var2_2, "TBPM", var0, true, false);
                                    var0.d(var1_1);
                                    return var32_7;
                                }
                                if (var2_2 == 1668311404) {
                                    var31_8 = f.a(var2_2, "TCMP", var0, true, true);
                                    var0.d(var1_1);
                                    return var31_8;
                                }
                                if (var2_2 == 1668249202) {
                                    var30_9 = f.c(var0);
                                    var0.d(var1_1);
                                    return var30_9;
                                }
                                if (var2_2 == 1631670868) {
                                    var29_10 = f.a(var2_2, "TPE2", var0);
                                    var0.d(var1_1);
                                    return var29_10;
                                }
                                if (var2_2 == 1936682605) {
                                    var28_11 = f.a(var2_2, "TSOT", var0);
                                    var0.d(var1_1);
                                    return var28_11;
                                }
                                if (var2_2 == 1936679276) {
                                    var27_12 = f.a(var2_2, "TSO2", var0);
                                    var0.d(var1_1);
                                    return var27_12;
                                }
                                if (var2_2 == 1936679282) {
                                    var26_13 = f.a(var2_2, "TSOA", var0);
                                    var0.d(var1_1);
                                    return var26_13;
                                }
                                if (var2_2 == 1936679265) {
                                    var25_14 = f.a(var2_2, "TSOP", var0);
                                    var0.d(var1_1);
                                    return var25_14;
                                }
                                if (var2_2 == 1936679791) {
                                    var24_15 = f.a(var2_2, "TSOC", var0);
                                    var0.d(var1_1);
                                    return var24_15;
                                }
                                if (var2_2 == 1920233063) {
                                    var23_16 = f.a(var2_2, "ITUNESADVISORY", var0, false, false);
                                    var0.d(var1_1);
                                    return var23_16;
                                }
                                if (var2_2 == 1885823344) {
                                    var22_17 = f.a(var2_2, "ITUNESGAPLESS", var0, false, true);
                                    var0.d(var1_1);
                                    return var22_17;
                                }
                                if (var2_2 == 1936683886) {
                                    var21_18 = f.a(var2_2, "TVSHOWSORT", var0);
                                    var0.d(var1_1);
                                    return var21_18;
                                }
                                if (var2_2 == 1953919848) {
                                    var20_19 = f.a(var2_2, "TVSHOW", var0);
                                    var0.d(var1_1);
                                    return var20_19;
                                }
                                if (var2_2 == 757935405) {
                                    var19_20 = f.a(var0, var1_1);
                                    var0.d(var1_1);
                                    return var19_20;
                                }
                                break block57;
                            }
                            var4_21 = 16777215 & var2_2;
                            if (var4_21 == 6516084) {
                                var18_22 = f.a(var2_2, var0);
                                var0.d(var1_1);
                                return var18_22;
                            }
                            if (var4_21 == 7233901 || var4_21 == 7631467) break block58;
                            if (var4_21 != 6516589 && var4_21 != 7828084) {
                                if (var4_21 == 6578553) {
                                    var17_24 = f.a(var2_2, "TDRC", var0);
                                    var0.d(var1_1);
                                    return var17_24;
                                }
                                if (var4_21 == 4280916) {
                                    var16_25 = f.a(var2_2, "TPE1", var0);
                                    var0.d(var1_1);
                                    return var16_25;
                                }
                                if (var4_21 == 7630703) {
                                    var15_26 = f.a(var2_2, "TSSE", var0);
                                    var0.d(var1_1);
                                    return var15_26;
                                }
                                if (var4_21 == 6384738) {
                                    var14_27 = f.a(var2_2, "TALB", var0);
                                    var0.d(var1_1);
                                    return var14_27;
                                }
                                if (var4_21 == 7108978) {
                                    var13_28 = f.a(var2_2, "USLT", var0);
                                    var0.d(var1_1);
                                    return var13_28;
                                }
                                if (var4_21 == 6776174) {
                                    var12_29 = f.a(var2_2, "TCON", var0);
                                    var0.d(var1_1);
                                    return var12_29;
                                }
                                if (var4_21 == 6779504) {
                                    var11_30 = f.a(var2_2, "TIT1", var0);
                                    var0.d(var1_1);
                                    return var11_30;
                                } else {
                                    ** GOTO lbl136
                                }
                            }
                            break block59;
                        }
                        try {
                            var8_31 = new StringBuilder();
                            var8_31.append("Skipped unknown metadata entry: ");
                            var8_31.append(a.c(var2_2));
                            q.a((String)"MetadataUtil", (String)var8_31.toString());
                        }
                        catch (Throwable var6_23) {}
                        var0.d(var1_1);
                        return null;
                    }
                    var7_32 = f.a(var2_2, "TCOM", var0);
                    var0.d(var1_1);
                    return var7_32;
                }
                var5_33 = f.a(var2_2, "TIT2", var0);
                break block55;
                break block60;
            }
            var0.d(var1_1);
            return var5_33;
        }
        var0.d(var1_1);
        throw var6_23;
    }

    private static e a(int n2, y y2) {
        int n3 = y2.q();
        if (y2.q() == 1684108385) {
            y2.e(8);
            String string = y2.g(n3 - 16);
            return new e("und", string, string);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to parse comment attribute: ");
        stringBuilder.append(a.c(n2));
        q.c((String)"MetadataUtil", (String)stringBuilder.toString());
        return null;
    }

    private static h a(int n2, String string, y y2, boolean bl, boolean bl2) {
        int n3 = f.d(y2);
        if (bl2) {
            n3 = Math.min((int)1, (int)n3);
        }
        if (n3 >= 0) {
            if (bl) {
                return new l(string, null, Integer.toString((int)n3));
            }
            return new e("und", string, Integer.toString((int)n3));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to parse uint8 attribute: ");
        stringBuilder.append(a.c(n2));
        q.c((String)"MetadataUtil", (String)stringBuilder.toString());
        return null;
    }

    private static h a(y y2, int n2) {
        String string = null;
        String string2 = null;
        int n3 = -1;
        int n4 = -1;
        while (y2.c() < n2) {
            int n5 = y2.c();
            int n6 = y2.q();
            int n7 = y2.q();
            y2.e(4);
            if (n7 == 1835360622) {
                string = y2.g(n6 - 12);
                continue;
            }
            if (n7 == 1851878757) {
                string2 = y2.g(n6 - 12);
                continue;
            }
            if (n7 == 1684108385) {
                n3 = n5;
                n4 = n6;
            }
            y2.e(n6 - 12);
        }
        if (string != null && string2 != null) {
            if (n3 == -1) {
                return null;
            }
            y2.d(n3);
            y2.e(16);
            return new i(string, string2, y2.g(n4 - 16));
        }
        return null;
    }

    private static l a(int n2, String string, y y2) {
        int n3 = y2.q();
        if (y2.q() == 1684108385) {
            y2.e(8);
            return new l(string, null, y2.g(n3 - 16));
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to parse text attribute: ");
        stringBuilder.append(a.c(n2));
        q.c((String)"MetadataUtil", (String)stringBuilder.toString());
        return null;
    }

    public static com.applovin.exoplayer2.g.f.a a(y y2, int n2, String string) {
        int n3;
        while ((n3 = y2.c()) < n2) {
            int n4 = y2.q();
            if (y2.q() == 1684108385) {
                int n5 = y2.q();
                int n6 = y2.q();
                int n7 = n4 - 16;
                byte[] arrby = new byte[n7];
                y2.a(arrby, 0, n7);
                return new com.applovin.exoplayer2.g.f.a(string, arrby, n6, n5);
            }
            y2.d(n3 + n4);
        }
        return null;
    }

    public static void a(int n2, r r2, v.a a2) {
        if (n2 == 1 && r2.a()) {
            a2.n(r2.a).o(r2.b);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static /* varargs */ void a(int var0, com.applovin.exoplayer2.g.a var1_1, com.applovin.exoplayer2.g.a var2_2, v.a var3_3, com.applovin.exoplayer2.g.a ... var4_4) {
        block6 : {
            block5 : {
                var5_5 = 0;
                var6_6 = new com.applovin.exoplayer2.g.a(new a.a[0]);
                if (var0 != 1) break block5;
                if (var1_1 == null) ** GOTO lbl-1000
                break block6;
            }
            if (var0 == 2 && var2_2 != null) {
                for (var9_7 = 0; var9_7 < var2_2.a(); ++var9_7) {
                    var10_8 = var2_2.a(var9_7);
                    if (!(var10_8 instanceof com.applovin.exoplayer2.g.f.a)) continue;
                    var11_9 = (com.applovin.exoplayer2.g.f.a)var10_8;
                    if (!"com.android.capture.fps".equals((Object)var11_9.a)) continue;
                    var1_1 = new com.applovin.exoplayer2.g.a(new a.a[]{var11_9});
                    break;
                }
            } else lbl-1000: // 3 sources:
            {
                var1_1 = var6_6;
            }
        }
        var7_10 = var4_4.length;
        do {
            if (var5_5 >= var7_10) {
                if (var1_1.a() <= 0) return;
                var3_3.a(var1_1);
                return;
            }
            var1_1 = var1_1.a(var4_4[var5_5]);
            ++var5_5;
        } while (true);
    }

    private static l b(int n2, String string, y y2) {
        int n3 = y2.q();
        if (y2.q() == 1684108385 && n3 >= 22) {
            y2.e(10);
            int n4 = y2.i();
            if (n4 > 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("");
                stringBuilder.append(n4);
                String string2 = stringBuilder.toString();
                int n5 = y2.i();
                if (n5 > 0) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(string2);
                    stringBuilder2.append("/");
                    stringBuilder2.append(n5);
                    string2 = stringBuilder2.toString();
                }
                return new l(string, null, string2);
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to parse index/count attribute: ");
        stringBuilder.append(a.c(n2));
        q.c((String)"MetadataUtil", (String)stringBuilder.toString());
        return null;
    }

    private static l b(y y2) {
        String[] arrstring;
        int n2 = f.d(y2);
        String string = n2 > 0 && n2 <= (arrstring = a).length ? arrstring[n2 - 1] : null;
        if (string != null) {
            return new l("TCON", null, string);
        }
        q.c((String)"MetadataUtil", (String)"Failed to parse standard genre code");
        return null;
    }

    private static com.applovin.exoplayer2.g.e.a c(y y2) {
        int n2 = y2.q();
        if (y2.q() == 1684108385) {
            int n3 = a.b(y2.q());
            String string = n3 == 13 ? "image/jpeg" : (n3 == 14 ? "image/png" : null);
            if (string == null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unrecognized cover art flags: ");
                stringBuilder.append(n3);
                q.c((String)"MetadataUtil", (String)stringBuilder.toString());
                return null;
            }
            y2.e(4);
            int n4 = n2 - 16;
            byte[] arrby = new byte[n4];
            y2.a(arrby, 0, n4);
            return new com.applovin.exoplayer2.g.e.a(string, null, 3, arrby);
        }
        q.c((String)"MetadataUtil", (String)"Failed to parse cover art attribute");
        return null;
    }

    private static int d(y y2) {
        y2.e(4);
        if (y2.q() == 1684108385) {
            y2.e(8);
            return y2.h();
        }
        q.c((String)"MetadataUtil", (String)"Failed to parse uint8 attribute value");
        return -1;
    }
}

