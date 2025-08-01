/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.net.Uri
 *  com.applovin.exoplayer2.l.u
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 */
package com.applovin.exoplayer2.l;

import android.net.Uri;
import com.applovin.exoplayer2.l.u;
import java.util.List;
import java.util.Map;

public final class l {
    public static int a(Uri uri) {
        String string = uri.getLastPathSegment();
        if (string == null) {
            return -1;
        }
        if (!string.endsWith(".ac3") && !string.endsWith(".ec3")) {
            if (string.endsWith(".ac4")) {
                return 1;
            }
            if (!string.endsWith(".adts") && !string.endsWith(".aac")) {
                if (string.endsWith(".amr")) {
                    return 3;
                }
                if (string.endsWith(".flac")) {
                    return 4;
                }
                if (string.endsWith(".flv")) {
                    return 5;
                }
                if (!string.startsWith(".mk", string.length() - 4) && !string.endsWith(".webm")) {
                    if (string.endsWith(".mp3")) {
                        return 7;
                    }
                    if (!(string.endsWith(".mp4") || string.startsWith(".m4", string.length() - 4) || string.startsWith(".mp4", string.length() - 5) || string.startsWith(".cmf", string.length() - 5))) {
                        if (!string.startsWith(".og", string.length() - 4) && !string.endsWith(".opus")) {
                            if (!(string.endsWith(".ps") || string.endsWith(".mpeg") || string.endsWith(".mpg") || string.endsWith(".m2p"))) {
                                if (!string.endsWith(".ts") && !string.startsWith(".ts", string.length() - 4)) {
                                    if (!string.endsWith(".wav") && !string.endsWith(".wave")) {
                                        if (!string.endsWith(".vtt") && !string.endsWith(".webvtt")) {
                                            if (!string.endsWith(".jpg") && !string.endsWith(".jpeg")) {
                                                return -1;
                                            }
                                            return 14;
                                        }
                                        return 13;
                                    }
                                    return 12;
                                }
                                return 11;
                            }
                            return 10;
                        }
                        return 9;
                    }
                    return 8;
                }
                return 6;
            }
            return 2;
        }
        return 0;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    public static int a(String var0) {
        block43 : {
            if (var0 == null) {
                return -1;
            }
            var1_1 = u.f((String)var0);
            var1_1.hashCode();
            switch (var1_1.hashCode()) {
                case 2039520277: {
                    if (!var1_1.equals((Object)"video/x-matroska")) break;
                    var3_2 = 23;
                    ** break;
                }
                case 1505118770: {
                    if (!var1_1.equals((Object)"audio/webm")) break;
                    var3_2 = 22;
                    ** break;
                }
                case 1504831518: {
                    if (!var1_1.equals((Object)"audio/mpeg")) break;
                    var3_2 = 21;
                    ** break;
                }
                case 1504619009: {
                    if (!var1_1.equals((Object)"audio/flac")) break;
                    var3_2 = 20;
                    ** break;
                }
                case 1504578661: {
                    if (!var1_1.equals((Object)"audio/eac3")) break;
                    var3_2 = 19;
                    ** break;
                }
                case 1503095341: {
                    if (!var1_1.equals((Object)"audio/3gpp")) break;
                    var3_2 = 18;
                    ** break;
                }
                case 1331848029: {
                    if (!var1_1.equals((Object)"video/mp4")) break;
                    var3_2 = 17;
                    ** break;
                }
                case 187099443: {
                    if (!var1_1.equals((Object)"audio/wav")) break;
                    var3_2 = 16;
                    ** break;
                }
                case 187091926: {
                    if (!var1_1.equals((Object)"audio/ogg")) break;
                    var3_2 = 15;
                    ** break;
                }
                case 187090232: {
                    if (!var1_1.equals((Object)"audio/mp4")) break;
                    var3_2 = 14;
                    ** break;
                }
                case 187078669: {
                    if (!var1_1.equals((Object)"audio/amr")) break;
                    var3_2 = 13;
                    ** break;
                }
                case 187078297: {
                    if (!var1_1.equals((Object)"audio/ac4")) break;
                    var3_2 = 12;
                    ** break;
                }
                case 187078296: {
                    if (!var1_1.equals((Object)"audio/ac3")) break;
                    var3_2 = 11;
                    ** break;
                }
                case 13915911: {
                    if (!var1_1.equals((Object)"video/x-flv")) break;
                    var3_2 = 10;
                    ** break;
                }
                case -43467528: {
                    if (!var1_1.equals((Object)"application/webm")) break;
                    var3_2 = 9;
                    ** break;
                }
                case -387023398: {
                    if (!var1_1.equals((Object)"audio/x-matroska")) break;
                    var3_2 = 8;
                    ** break;
                }
                case -1004728940: {
                    if (!var1_1.equals((Object)"text/vtt")) break;
                    var3_2 = 7;
                    ** break;
                }
                case -1248337486: {
                    if (!var1_1.equals((Object)"application/mp4")) break;
                    var3_2 = 6;
                    ** break;
                }
                case -1487394660: {
                    if (!var1_1.equals((Object)"image/jpeg")) break;
                    var3_2 = 5;
                    ** break;
                }
                case -1606874997: {
                    if (!var1_1.equals((Object)"audio/amr-wb")) break;
                    var3_2 = 4;
                    ** break;
                }
                case -1662095187: {
                    if (!var1_1.equals((Object)"video/webm")) break;
                    var3_2 = 3;
                    ** break;
                }
                case -1662384007: {
                    if (!var1_1.equals((Object)"video/mp2t")) break;
                    var3_2 = 2;
                    ** break;
                }
                case -1662384011: {
                    if (!var1_1.equals((Object)"video/mp2p")) break;
                    var3_2 = 1;
                    ** break;
                }
                case -2123537834: {
                    if (var1_1.equals((Object)"audio/eac3-joc")) break block43;
                }
            }
            var3_2 = -1;
            ** break;
        }
        var3_2 = 0;
lbl104: // 25 sources:
        switch (var3_2) {
            default: {
                return -1;
            }
            case 21: {
                return 7;
            }
            case 20: {
                return 4;
            }
            case 16: {
                return 12;
            }
            case 15: {
                return 9;
            }
            case 12: {
                return 1;
            }
            case 10: {
                return 5;
            }
            case 7: {
                return 13;
            }
            case 6: 
            case 14: 
            case 17: {
                return 8;
            }
            case 5: {
                return 14;
            }
            case 4: 
            case 13: 
            case 18: {
                return 3;
            }
            case 3: 
            case 8: 
            case 9: 
            case 22: 
            case 23: {
                return 6;
            }
            case 2: {
                return 11;
            }
            case 1: {
                return 10;
            }
            case 0: 
            case 11: 
            case 19: 
        }
        return 0;
    }

    public static int a(Map<String, List<String>> map) {
        List list = (List)map.get((Object)"Content-Type");
        String string = list != null && !list.isEmpty() ? (String)list.get(0) : null;
        return l.a(string);
    }
}

