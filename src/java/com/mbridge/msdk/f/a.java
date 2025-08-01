/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.text.TextUtils
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.f;

import android.text.TextUtils;

public final class a {
    public static int a(int n2, String string) {
        int n3;
        block89 : {
            int n4;
            block88 : {
                int n5;
                block87 : {
                    int n6;
                    block86 : {
                        int n7;
                        block85 : {
                            int n8;
                            block84 : {
                                int n9;
                                block83 : {
                                    int n10;
                                    block82 : {
                                        int n11;
                                        block81 : {
                                            int n12;
                                            block80 : {
                                                int n13;
                                                block79 : {
                                                    block78 : {
                                                        int n14;
                                                        block90 : {
                                                            block43 : {
                                                                block59 : {
                                                                    block74 : {
                                                                        block77 : {
                                                                            block76 : {
                                                                                block75 : {
                                                                                    block73 : {
                                                                                        block72 : {
                                                                                            block71 : {
                                                                                                block70 : {
                                                                                                    block69 : {
                                                                                                        block68 : {
                                                                                                            block67 : {
                                                                                                                block66 : {
                                                                                                                    block65 : {
                                                                                                                        block64 : {
                                                                                                                            block63 : {
                                                                                                                                block62 : {
                                                                                                                                    block61 : {
                                                                                                                                        block60 : {
                                                                                                                                            block58 : {
                                                                                                                                                block57 : {
                                                                                                                                                    block56 : {
                                                                                                                                                        block55 : {
                                                                                                                                                            block54 : {
                                                                                                                                                                block53 : {
                                                                                                                                                                    block52 : {
                                                                                                                                                                        block51 : {
                                                                                                                                                                            block50 : {
                                                                                                                                                                                block49 : {
                                                                                                                                                                                    block48 : {
                                                                                                                                                                                        block47 : {
                                                                                                                                                                                            block46 : {
                                                                                                                                                                                                block45 : {
                                                                                                                                                                                                    block44 : {
                                                                                                                                                                                                        block42 : {
                                                                                                                                                                                                            block41 : {
                                                                                                                                                                                                                block40 : {
                                                                                                                                                                                                                    block39 : {
                                                                                                                                                                                                                        if (!TextUtils.isEmpty((CharSequence)string)) break block39;
                                                                                                                                                                                                                        return n2;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    if (string.startsWith("errorCode: ") && string.length() > 16) {
                                                                                                                                                                                                                        return Integer.parseInt((String)string.substring(11, 15));
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    if (!string.equals((Object)"do not have sorceList")) break block40;
                                                                                                                                                                                                                    n13 = n2 + 600;
                                                                                                                                                                                                                    break block79;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                if (!string.equals((Object)"Network error,UnknownHostException")) break block41;
                                                                                                                                                                                                                n12 = n2 + 600;
                                                                                                                                                                                                                break block80;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            if (!string.equals((Object)"v3 is timeout")) break block42;
                                                                                                                                                                                                            n11 = n2 + 600;
                                                                                                                                                                                                            break block81;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        if (string.equals((Object)"Current unit is loading!") || string.equals((Object)"current unit is loading")) break block43;
                                                                                                                                                                                                        if (!string.equals((Object)"Network error,I/O exception response null")) break block44;
                                                                                                                                                                                                        n10 = n2 + 600;
                                                                                                                                                                                                        break block82;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    if (!string.equals((Object)"Network error,ConnectException")) break block45;
                                                                                                                                                                                                    n9 = n2 + 600;
                                                                                                                                                                                                    break block83;
                                                                                                                                                                                                }
                                                                                                                                                                                                if (!string.equals((Object)"Network error,socket timeout exception")) break block46;
                                                                                                                                                                                                n8 = n2 + 600;
                                                                                                                                                                                                break block84;
                                                                                                                                                                                            }
                                                                                                                                                                                            if (!string.equals((Object)"Network error,disconnected network exception")) break block47;
                                                                                                                                                                                            n7 = n2 + 600;
                                                                                                                                                                                            break block85;
                                                                                                                                                                                        }
                                                                                                                                                                                        if (!string.equals((Object)"Network error,timeout exception")) break block48;
                                                                                                                                                                                        n6 = n2 + 600;
                                                                                                                                                                                        break block86;
                                                                                                                                                                                    }
                                                                                                                                                                                    if (!string.startsWith("Network error,please check state code")) break block49;
                                                                                                                                                                                    n5 = n2 + 600;
                                                                                                                                                                                    break block87;
                                                                                                                                                                                }
                                                                                                                                                                                if (!string.equals((Object)"Network error,I/O exception contents null")) break block50;
                                                                                                                                                                                n4 = n2 + 600;
                                                                                                                                                                                break block88;
                                                                                                                                                                            }
                                                                                                                                                                            if (!string.equals((Object)"Network unknown error")) break block51;
                                                                                                                                                                            n3 = n2 + 600;
                                                                                                                                                                            break block89;
                                                                                                                                                                        }
                                                                                                                                                                        if (!string.equals((Object)"Network error,I/O exception")) break block52;
                                                                                                                                                                        return 13 + (n2 + 600);
                                                                                                                                                                    }
                                                                                                                                                                    if (!string.equals((Object)"web env is not support")) break block53;
                                                                                                                                                                    return 14 + (n2 + 600);
                                                                                                                                                                }
                                                                                                                                                                if (!string.equals((Object)"Network error,unknown")) break block54;
                                                                                                                                                                return 15 + (n2 + 600);
                                                                                                                                                            }
                                                                                                                                                            if (!string.equals((Object)"Network error\uff0csslp exception")) break block55;
                                                                                                                                                            return 16 + (n2 + 600);
                                                                                                                                                        }
                                                                                                                                                        if (!string.startsWith("Cast exception, return data")) break block56;
                                                                                                                                                        return 17 + (n2 + 600);
                                                                                                                                                    }
                                                                                                                                                    if (!string.equals((Object)"REQUEST_TIMEOUT")) break block57;
                                                                                                                                                    n13 = n2 + 700;
                                                                                                                                                    break block79;
                                                                                                                                                }
                                                                                                                                                if (!string.startsWith("The server returns an exception")) break block58;
                                                                                                                                                n12 = n2 + 700;
                                                                                                                                                break block80;
                                                                                                                                            }
                                                                                                                                            if (string.equals((Object)"APP ALREADY INSTALLED") || string.equals((Object)"Need show campaign list is NULL!")) break block59;
                                                                                                                                            if (!string.startsWith("load no ad")) break block60;
                                                                                                                                            n14 = n2 + 700;
                                                                                                                                            break block90;
                                                                                                                                        }
                                                                                                                                        if (!string.equals((Object)"EXCEPTION_UNIT_NOT_FOUND_IN_APP")) break block61;
                                                                                                                                        n10 = n2 + 700;
                                                                                                                                        break block82;
                                                                                                                                    }
                                                                                                                                    if (!string.equals((Object)"EXCEPTION_UNIT_BIDDING_TYPE_ERROR")) break block62;
                                                                                                                                    n9 = n2 + 700;
                                                                                                                                    break block83;
                                                                                                                                }
                                                                                                                                if (!string.equals((Object)"No video campaign")) break block63;
                                                                                                                                n8 = n2 + 700;
                                                                                                                                break block84;
                                                                                                                            }
                                                                                                                            if (!string.equals((Object)"EXCEPTION_RETURN_EMPTY")) break block64;
                                                                                                                            n7 = n2 + 700;
                                                                                                                            break block85;
                                                                                                                        }
                                                                                                                        if (!string.equals((Object)"EXCEPTION_APP_PLATFORM_ERROR")) break block65;
                                                                                                                        n6 = n2 + 700;
                                                                                                                        break block86;
                                                                                                                    }
                                                                                                                    if (!string.equals((Object)"EXCEPTION_SERVICE_REQUEST_OS_VERSION_REQUIRED")) break block66;
                                                                                                                    n5 = n2 + 700;
                                                                                                                    break block87;
                                                                                                                }
                                                                                                                if (!string.equals((Object)"banner res load failed")) break block67;
                                                                                                                n13 = n2 + 800;
                                                                                                                break block79;
                                                                                                            }
                                                                                                            if (!string.equals((Object)"resource load timeout is tpl: false")) break block68;
                                                                                                            n12 = n2 + 800;
                                                                                                            break block80;
                                                                                                        }
                                                                                                        if (!string.startsWith("resource download failed")) break block69;
                                                                                                        n11 = n2 + 800;
                                                                                                        break block81;
                                                                                                    }
                                                                                                    if (!string.equals((Object)"temp preload success but isReady false")) break block70;
                                                                                                    n14 = n2 + 800;
                                                                                                    break block90;
                                                                                                }
                                                                                                if (!string.equals((Object)"temp resource download failed")) break block71;
                                                                                                n10 = n2 + 800;
                                                                                                break block82;
                                                                                            }
                                                                                            if (!string.equals((Object)"tpl temp resource download failed")) break block72;
                                                                                            n9 = n2 + 800;
                                                                                            break block83;
                                                                                        }
                                                                                        if (!string.equals((Object)"resource load timeout is tpl: true")) break block73;
                                                                                        n8 = n2 + 800;
                                                                                        break block84;
                                                                                    }
                                                                                    if (string.startsWith("https://") || string.startsWith("http://")) break block74;
                                                                                    if (!string.equals((Object)"mraid resource write fail")) break block75;
                                                                                    n6 = n2 + 800;
                                                                                    break block86;
                                                                                }
                                                                                if (!string.startsWith("data save failed:")) break block76;
                                                                                n5 = n2 + 800;
                                                                                break block87;
                                                                            }
                                                                            if (!string.equals((Object)"resource load timeout")) break block77;
                                                                            n4 = n2 + 800;
                                                                            break block88;
                                                                        }
                                                                        try {
                                                                            boolean bl = string.startsWith("tpl temp preload failed");
                                                                            if (!bl) break block78;
                                                                        }
                                                                        catch (Exception exception) {
                                                                            exception.printStackTrace();
                                                                        }
                                                                        n3 = n2 + 800;
                                                                        break block89;
                                                                    }
                                                                    n7 = n2 + 800;
                                                                    break block85;
                                                                }
                                                                n11 = n2 + 700;
                                                                break block81;
                                                            }
                                                            n14 = n2 + 600;
                                                        }
                                                        return n14 + 4;
                                                    }
                                                    return n2;
                                                }
                                                return n13 + 1;
                                            }
                                            return n12 + 2;
                                        }
                                        return n11 + 3;
                                    }
                                    return n10 + 5;
                                }
                                return n9 + 6;
                            }
                            return n8 + 7;
                        }
                        return n7 + 8;
                    }
                    return n6 + 9;
                }
                return n5 + 10;
            }
            return n4 + 11;
        }
        return n3 + 12;
    }
}

