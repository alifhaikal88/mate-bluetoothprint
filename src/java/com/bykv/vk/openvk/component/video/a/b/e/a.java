/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.InputStream
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 */
package com.bykv.vk.openvk.component.video.a.b.e;

import com.bykv.vk.openvk.component.video.a.b.e.e;
import com.bykv.vk.openvk.component.video.a.b.i;
import java.io.InputStream;
import java.util.List;

public abstract class a {
    List<i.b> a;
    e b;

    public abstract int a();

    protected i.b a(String string2) {
        if (string2 == null) {
            return null;
        }
        List<i.b> list = this.a;
        if (list != null && list.size() > 0) {
            for (i.b b2 : this.a) {
                if (!string2.equals((Object)b2.a)) continue;
                return b2;
            }
        }
        return null;
    }

    protected String a(int n2) {
        switch (n2) {
            default: {
                switch (n2) {
                    default: {
                        switch (n2) {
                            default: {
                                switch (n2) {
                                    default: {
                                        return "";
                                    }
                                    case 505: {
                                        return "HTTP Version Not Supported";
                                    }
                                    case 504: {
                                        return "Gateway Timeout";
                                    }
                                    case 503: {
                                        return "Service Unavailable";
                                    }
                                    case 502: {
                                        return "Bad Gateway";
                                    }
                                    case 501: {
                                        return "Not Implemented";
                                    }
                                    case 500: 
                                }
                                return "Internal Server Error";
                            }
                            case 415: {
                                return "Unsupported Media Type";
                            }
                            case 414: {
                                return "Request-URI Too Large";
                            }
                            case 413: {
                                return "Request Entity Too Large";
                            }
                            case 412: {
                                return "Precondition Failed";
                            }
                            case 411: {
                                return "Length Required";
                            }
                            case 410: {
                                return "Gone";
                            }
                            case 409: {
                                return "Conflict";
                            }
                            case 408: {
                                return "Request Time-Out";
                            }
                            case 407: {
                                return "Proxy Authentication Required";
                            }
                            case 406: {
                                return "Not Acceptable";
                            }
                            case 405: {
                                return "Method Not Allowed";
                            }
                            case 404: {
                                return "Not Found";
                            }
                            case 403: {
                                return "Forbidden";
                            }
                            case 402: {
                                return "Payment Required";
                            }
                            case 401: {
                                return "Unauthorized";
                            }
                            case 400: 
                        }
                        return "Bad Request";
                    }
                    case 305: {
                        return "Use Proxy";
                    }
                    case 304: {
                        return "Not Modified";
                    }
                    case 303: {
                        return "See Other";
                    }
                    case 302: {
                        return "Temporary Redirect";
                    }
                    case 301: {
                        return "Moved Permanently";
                    }
                    case 300: 
                }
                return "Multiple Choices";
            }
            case 206: {
                return "Partial Content";
            }
            case 205: {
                return "Reset Content";
            }
            case 204: {
                return "No Content";
            }
            case 203: {
                return "Non-Authoritative";
            }
            case 202: {
                return "Accepted";
            }
            case 201: {
                return "Created";
            }
            case 200: 
        }
        return "OK";
    }

    public abstract String a(String var1, String var2);

    public abstract boolean b();

    public abstract List<i.b> c();

    public abstract InputStream d();

    public abstract String e();

    public abstract String f();

    public e g() {
        return this.b;
    }
}

