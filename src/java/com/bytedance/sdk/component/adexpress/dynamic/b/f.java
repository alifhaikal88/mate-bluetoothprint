/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Iterator
 *  java.util.List
 *  org.json.JSONArray
 *  org.json.JSONObject
 */
package com.bytedance.sdk.component.adexpress.dynamic.b;

import com.bytedance.sdk.component.adexpress.dynamic.b.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

public class f {
    private String A;
    private String B;
    private String C;
    private String D;
    private String E;
    private boolean F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private double L;
    private int M;
    private boolean N;
    private int O;
    private boolean P;
    private int Q;
    private String R;
    private boolean S;
    private boolean T;
    private boolean U;
    private boolean V;
    private String W;
    private int X;
    private boolean Y;
    private int Z;
    private float a;
    private boolean aA;
    private JSONObject aB;
    private int aC;
    private int aD;
    private int aE;
    private int aF;
    private int aG;
    private String aH;
    private String aI;
    private int aa;
    private int ab;
    private int ac;
    private int ad;
    private int ae;
    private String af;
    private String ag;
    private boolean ah;
    private int ai;
    private int aj;
    private int ak;
    private List<a> al;
    private int am;
    private int an;
    private int ao;
    private int ap;
    private boolean aq;
    private boolean ar;
    private boolean as;
    private int at;
    private boolean au;
    private double av;
    private JSONObject aw;
    private JSONObject ax;
    private int ay;
    private String az;
    private float b;
    private float c;
    private float d;
    private boolean e;
    private float f;
    private float g;
    private float h;
    private float i;
    private float j;
    private double k;
    private double l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private String r;
    private String s;
    private String t;
    private String u;
    private String v;
    private String w;
    private String x;
    private boolean y;
    private int z;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static f a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        f f2 = new f();
        f2.b(jSONObject.optString("adType", "embeded"));
        f2.o(jSONObject.optString("clickArea", "creative"));
        f2.p(jSONObject.optString("clickTigger", "click"));
        f2.c(jSONObject.optString("fontFamily", "PingFangSC"));
        f2.d(jSONObject.optString("textAlign", "left"));
        f2.e(jSONObject.optString("color", "#999999"));
        f2.f(jSONObject.optString("bgColor", "transparent"));
        f2.g(jSONObject.optString("bgImgUrl", ""));
        f2.h(jSONObject.optString("borderColor", "#000000"));
        f2.i(jSONObject.optString("borderStyle", "solid"));
        f2.j(jSONObject.optString("heightMode", "auto"));
        f2.k(jSONObject.optString("widthMode", "fixed"));
        f2.l(jSONObject.optString("interactText", ""));
        int n2 = 0;
        f2.c(jSONObject.optBoolean("isShowBgControl", false));
        f2.m(jSONObject.optString("interactBgColor", ""));
        JSONObject jSONObject2 = jSONObject.optJSONObject("interactPosition");
        if (jSONObject2 != null) {
            f2.g(jSONObject2.optInt("translateY", 0));
        }
        f2.n(jSONObject.optString("interactType", ""));
        f2.e(jSONObject.optInt("interactSlideDirection", -1));
        f2.q(jSONObject.optString("justifyHorizontal", "space-around"));
        f2.r(jSONObject.optString("justifyVertical", "flex-start"));
        f2.b(jSONObject.optDouble("timingStart"));
        f2.c(jSONObject.optDouble("timingEnd"));
        f2.d((float)jSONObject.optDouble("width", 0.0));
        f2.c((float)jSONObject.optDouble("height", 0.0));
        f2.a((float)jSONObject.optDouble("borderRadius", 0.0));
        f2.b((float)jSONObject.optDouble("borderSize", 0.0));
        f2.b(jSONObject.optBoolean("interactValidate", false));
        f2.i((float)jSONObject.optDouble("fontSize", 0.0));
        f2.e((float)jSONObject.optDouble("paddingBottom", 0.0));
        f2.f((float)jSONObject.optDouble("paddingLeft", 0.0));
        f2.g((float)jSONObject.optDouble("paddingRight", 0.0));
        f2.h((float)jSONObject.optDouble("paddingTop", 0.0));
        f2.d(jSONObject.optBoolean("lineFeed", false));
        f2.h(jSONObject.optInt("lineCount", 0));
        f2.d(jSONObject.optDouble("lineHeight", 1.2));
        f2.m(jSONObject.optInt("letterSpacing", 0));
        f2.e(jSONObject.optBoolean("isDataFixed", false));
        f2.n(jSONObject.optInt("fontWeight"));
        f2.f(jSONObject.optBoolean("lineLimit"));
        f2.o(jSONObject.optInt("position"));
        f2.s(jSONObject.optString("align"));
        f2.g(jSONObject.optBoolean("useLeft"));
        f2.h(jSONObject.optBoolean("useRight"));
        f2.i(jSONObject.optBoolean("useTop"));
        f2.j(jSONObject.optBoolean("useBottom"));
        f2.t(jSONObject.optString("data"));
        f2.k(jSONObject.optInt("marginLeft"));
        f2.l(jSONObject.optInt("marginRight"));
        f2.i(jSONObject.optInt("marginTop"));
        f2.j(jSONObject.optInt("marginBottom"));
        f2.p(jSONObject.optInt("tagMaxCount"));
        f2.k(jSONObject.optBoolean("allowTextFlow"));
        f2.q(jSONObject.optInt("textFlowType"));
        f2.r(jSONObject.optInt("textFlowDuration"));
        f2.s(jSONObject.optInt("left"));
        f2.t(jSONObject.optInt("right"));
        f2.u(jSONObject.optInt("top"));
        f2.v(jSONObject.optInt("bottom"));
        f2.u(jSONObject.optString("alignItems", "flex-start"));
        f2.v(jSONObject.optString("direction", ""));
        f2.a(jSONObject.optBoolean("loop", false));
        f2.w(jSONObject.optInt("zIndex"));
        f2.y(jSONObject.optInt("interactVisibleTime"));
        f2.x(jSONObject.optInt("interactHiddenTime"));
        f2.a(jSONObject.optString("bgGradient"));
        f2.z(jSONObject.optInt("areaType"));
        f2.A(jSONObject.optInt("interactSlideThreshold", 0));
        f2.D(jSONObject.optInt("interactBottomDistance", 0));
        f2.o(jSONObject.optBoolean("openPlayableLandingPage", false));
        f2.b(jSONObject.optJSONObject("video"));
        f2.c(jSONObject.optJSONObject("image"));
        f2.B(jSONObject.optInt("borderShadowExtent"));
        f2.l(jSONObject.optBoolean("bgGauseBlur"));
        f2.C(jSONObject.optInt("bgGauseBlurRadius"));
        f2.m(jSONObject.optBoolean("showTimeProgress", false));
        f2.n(jSONObject.optBoolean("showPlayButton", false));
        f2.a(jSONObject.optDouble("bgColorCg", 0.0));
        f2.f(jSONObject.optInt("bgMaterialCenterCalcColor", 0));
        f2.b(jSONObject.optInt("borderTopLeftRadius", 0));
        f2.a(jSONObject.optInt("borderTopRightRadius", 0));
        f2.d(jSONObject.optInt("borderBottomLeftRadius", 0));
        f2.c(jSONObject.optInt("borderBottomRightRadius", 0));
        f2.d(jSONObject.optJSONObject("interactI18n"));
        f2.w(jSONObject.optString("imageObjectFit"));
        try {
            JSONArray jSONArray = jSONObject.optJSONArray("animations");
            if (jSONArray == null) return f2;
            {
                ArrayList arrayList = new ArrayList();
                while (n2 < jSONArray.length()) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(n2);
                    a a2 = new a();
                    a2.d(jSONObject3.optString("animationType"));
                    a2.a(jSONObject3.optDouble("animationDuration"));
                    a2.b(jSONObject3.optDouble("animationScaleX"));
                    a2.c(jSONObject3.optDouble("animationScaleY"));
                    a2.e(jSONObject3.optString("animationTimeFunction"));
                    a2.d(jSONObject3.optDouble("animationDelay"));
                    a2.f(jSONObject3.optInt("animationIterationCount"));
                    a2.f(jSONObject3.optString("animationDirection"));
                    a2.e(jSONObject3.optDouble("animationInterval"));
                    a2.a(jSONObject3.optInt("animationBorderWidth"));
                    a2.a(jSONObject3.optLong("key"));
                    a2.b(jSONObject3.optInt("animationEffectWidth"));
                    a2.c(jSONObject3.optInt("animationSwing", 1));
                    a2.d(jSONObject3.optInt("animationTranslateX"));
                    a2.e(jSONObject3.optInt("animationTranslateY"));
                    a2.c(jSONObject3.optString("animationRippleBackgroundColor"));
                    a2.b(jSONObject3.optString("animationScaleDirection"));
                    a2.g(jSONObject3.optInt("animationFadeStart"));
                    a2.h(jSONObject3.optInt("animationFadeEnd"));
                    a2.a(jSONObject3.optString("animationRubInDirection"));
                    if (f2.s() > 0.0) {
                        a2.d(a2.n() + f2.s());
                    }
                    arrayList.add((Object)a2);
                    ++n2;
                }
                f2.a((List<a>)arrayList);
                return f2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return f2;
    }

    private void a(f f2, JSONObject jSONObject) {
        if (f2 != null) {
            if (jSONObject == null) {
                return;
            }
            Iterator iterator = jSONObject.keys();
            block132 : while (iterator.hasNext()) {
                String string = (String)iterator.next();
                string.hashCode();
                int n2 = -1;
                switch (string.hashCode()) {
                    default: {
                        break;
                    }
                    case 2111078717: {
                        if (!string.equals((Object)"letterSpacing")) break;
                        n2 = 63;
                        break;
                    }
                    case 1970934485: {
                        if (!string.equals((Object)"marginLeft")) break;
                        n2 = 62;
                        break;
                    }
                    case 1824903757: {
                        if (!string.equals((Object)"borderSize")) break;
                        n2 = 61;
                        break;
                    }
                    case 1761274325: {
                        if (!string.equals((Object)"textFlowType")) break;
                        n2 = 60;
                        break;
                    }
                    case 1490178922: {
                        if (!string.equals((Object)"heightMode")) break;
                        n2 = 59;
                        break;
                    }
                    case 1360828714: {
                        if (!string.equals((Object)"clickTigger")) break;
                        n2 = 58;
                        break;
                    }
                    case 1349188574: {
                        if (!string.equals((Object)"borderRadius")) break;
                        n2 = 57;
                        break;
                    }
                    case 1332055696: {
                        if (!string.equals((Object)"interactType")) break;
                        n2 = 56;
                        break;
                    }
                    case 1332036739: {
                        if (!string.equals((Object)"interactText")) break;
                        n2 = 55;
                        break;
                    }
                    case 1188229042: {
                        if (!string.equals((Object)"lineFeed")) break;
                        n2 = 54;
                        break;
                    }
                    case 1122368895: {
                        if (!string.equals((Object)"interactPosition")) break;
                        n2 = 53;
                        break;
                    }
                    case 1110826708: {
                        if (!string.equals((Object)"justifyHorizontal")) break;
                        n2 = 52;
                        break;
                    }
                    case 975087886: {
                        if (!string.equals((Object)"marginRight")) break;
                        n2 = 51;
                        break;
                    }
                    case 791643104: {
                        if (!string.equals((Object)"isDataFixed")) break;
                        n2 = 50;
                        break;
                    }
                    case 747804969: {
                        if (!string.equals((Object)"position")) break;
                        n2 = 49;
                        break;
                    }
                    case 737768677: {
                        if (!string.equals((Object)"borderStyle")) break;
                        n2 = 48;
                        break;
                    }
                    case 722830999: {
                        if (!string.equals((Object)"borderColor")) break;
                        n2 = 47;
                        break;
                    }
                    case 713848971: {
                        if (!string.equals((Object)"paddingRight")) break;
                        n2 = 46;
                        break;
                    }
                    case 439444041: {
                        if (!string.equals((Object)"interactVisibleTime")) break;
                        n2 = 45;
                        break;
                    }
                    case 428975654: {
                        if (!string.equals((Object)"justifyVertical")) break;
                        n2 = 44;
                        break;
                    }
                    case 365601008: {
                        if (!string.equals((Object)"fontSize")) break;
                        n2 = 43;
                        break;
                    }
                    case 247204452: {
                        if (!string.equals((Object)"allowTextFlow")) break;
                        n2 = 42;
                        break;
                    }
                    case 202355100: {
                        if (!string.equals((Object)"paddingBottom")) break;
                        n2 = 41;
                        break;
                    }
                    case 164611121: {
                        if (!string.equals((Object)"timingEnd")) break;
                        n2 = 40;
                        break;
                    }
                    case 113126854: {
                        if (!string.equals((Object)"width")) break;
                        n2 = 39;
                        break;
                    }
                    case 108511772: {
                        if (!string.equals((Object)"right")) break;
                        n2 = 38;
                        break;
                    }
                    case 94842723: {
                        if (!string.equals((Object)"color")) break;
                        n2 = 37;
                        break;
                    }
                    case 92903173: {
                        if (!string.equals((Object)"align")) break;
                        n2 = 36;
                        break;
                    }
                    case 90130308: {
                        if (!string.equals((Object)"paddingTop")) break;
                        n2 = 35;
                        break;
                    }
                    case 3327652: {
                        if (!string.equals((Object)"loop")) break;
                        n2 = 34;
                        break;
                    }
                    case 3317767: {
                        if (!string.equals((Object)"left")) break;
                        n2 = 33;
                        break;
                    }
                    case 3076010: {
                        if (!string.equals((Object)"data")) break;
                        n2 = 32;
                        break;
                    }
                    case 115029: {
                        if (!string.equals((Object)"top")) break;
                        n2 = 31;
                        break;
                    }
                    case -51738487: {
                        if (!string.equals((Object)"widthMode")) break;
                        n2 = 30;
                        break;
                    }
                    case -148259282: {
                        if (!string.equals((Object)"useLeft")) break;
                        n2 = 29;
                        break;
                    }
                    case -204859874: {
                        if (!string.equals((Object)"bgColor")) break;
                        n2 = 28;
                        break;
                    }
                    case -289173127: {
                        if (!string.equals((Object)"marginBottom")) break;
                        n2 = 27;
                        break;
                    }
                    case -295409451: {
                        if (!string.equals((Object)"useRight")) break;
                        n2 = 26;
                        break;
                    }
                    case -321658193: {
                        if (!string.equals((Object)"textFlowDuration")) break;
                        n2 = 25;
                        break;
                    }
                    case -515807685: {
                        if (!string.equals((Object)"lineHeight")) break;
                        n2 = 24;
                        break;
                    }
                    case -709393864: {
                        if (!string.equals((Object)"timingStart")) break;
                        n2 = 23;
                        break;
                    }
                    case -731417480: {
                        if (!string.equals((Object)"zIndex")) break;
                        n2 = 22;
                        break;
                    }
                    case -734428249: {
                        if (!string.equals((Object)"fontWeight")) break;
                        n2 = 21;
                        break;
                    }
                    case -836058546: {
                        if (!string.equals((Object)"useTop")) break;
                        n2 = 20;
                        break;
                    }
                    case -848877971: {
                        if (!string.equals((Object)"interactHiddenTime")) break;
                        n2 = 19;
                        break;
                    }
                    case -912366651: {
                        if (!string.equals((Object)"tagMaxCount")) break;
                        n2 = 18;
                        break;
                    }
                    case -962590849: {
                        if (!string.equals((Object)"direction")) break;
                        n2 = 17;
                        break;
                    }
                    case -1019884910: {
                        if (!string.equals((Object)"useBottom")) break;
                        n2 = 16;
                        break;
                    }
                    case -1044792121: {
                        if (!string.equals((Object)"marginTop")) break;
                        n2 = 15;
                        break;
                    }
                    case -1046708884: {
                        if (!string.equals((Object)"interactValidate")) break;
                        n2 = 14;
                        break;
                    }
                    case -1063257157: {
                        if (!string.equals((Object)"alignItems")) break;
                        n2 = 13;
                        break;
                    }
                    case -1065511464: {
                        if (!string.equals((Object)"textAlign")) break;
                        n2 = 12;
                        break;
                    }
                    case -1221029593: {
                        if (!string.equals((Object)"height")) break;
                        n2 = 11;
                        break;
                    }
                    case -1224696685: {
                        if (!string.equals((Object)"fontFamily")) break;
                        n2 = 10;
                        break;
                    }
                    case -1383228885: {
                        if (!string.equals((Object)"bottom")) break;
                        n2 = 9;
                        break;
                    }
                    case -1422965251: {
                        if (!string.equals((Object)"adType")) break;
                        n2 = 8;
                        break;
                    }
                    case -1501175880: {
                        if (!string.equals((Object)"paddingLeft")) break;
                        n2 = 7;
                        break;
                    }
                    case -1578250488: {
                        if (!string.equals((Object)"interactBgColor")) break;
                        n2 = 6;
                        break;
                    }
                    case -1813937113: {
                        if (!string.equals((Object)"lineLimit")) break;
                        n2 = 5;
                        break;
                    }
                    case -1821293778: {
                        if (!string.equals((Object)"openPlayableLandingPage")) break;
                        n2 = 4;
                        break;
                    }
                    case -1822062213: {
                        if (!string.equals((Object)"lineCount")) break;
                        n2 = 3;
                        break;
                    }
                    case -1885934767: {
                        if (!string.equals((Object)"bgImgUrl")) break;
                        n2 = 2;
                        break;
                    }
                    case -1965619659: {
                        if (!string.equals((Object)"clickArea")) break;
                        n2 = 1;
                        break;
                    }
                    case -2067713583: {
                        if (!string.equals((Object)"isShowBgControl")) break;
                        n2 = 0;
                    }
                }
                switch (n2) {
                    default: {
                        continue block132;
                    }
                    case 63: {
                        f2.m(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 62: {
                        f2.k(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 61: {
                        f2.b((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 60: {
                        f2.q(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 59: {
                        f2.j(jSONObject.optString(string));
                        continue block132;
                    }
                    case 58: {
                        f2.p(jSONObject.optString(string));
                        continue block132;
                    }
                    case 57: {
                        f2.a((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 56: {
                        f2.n(jSONObject.optString(string));
                        continue block132;
                    }
                    case 55: {
                        f2.l(jSONObject.optString(string));
                        continue block132;
                    }
                    case 54: {
                        f2.d(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 53: {
                        JSONObject jSONObject2 = jSONObject.optJSONObject(string);
                        if (jSONObject2 == null) continue block132;
                        f2.g(jSONObject2.optInt("translateY", 0));
                        continue block132;
                    }
                    case 52: {
                        f2.q(jSONObject.optString(string));
                        continue block132;
                    }
                    case 51: {
                        f2.l(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 50: {
                        f2.e(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 49: {
                        f2.o(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 48: {
                        f2.i(jSONObject.optString(string));
                        continue block132;
                    }
                    case 47: {
                        f2.h(jSONObject.optString(string));
                        continue block132;
                    }
                    case 46: {
                        f2.g((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 45: {
                        f2.y(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 44: {
                        f2.r(jSONObject.optString(string));
                        continue block132;
                    }
                    case 43: {
                        f2.i((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 42: {
                        f2.k(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 41: {
                        f2.e((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 40: {
                        f2.c(jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 39: {
                        f2.d((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 38: {
                        f2.t(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 37: {
                        f2.e(jSONObject.optString(string));
                        continue block132;
                    }
                    case 36: {
                        f2.s(jSONObject.optString(string));
                        continue block132;
                    }
                    case 35: {
                        f2.h((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 34: {
                        f2.a(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 33: {
                        f2.s(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 32: {
                        f2.t(jSONObject.optString(string));
                        continue block132;
                    }
                    case 31: {
                        f2.u(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 30: {
                        f2.k(jSONObject.optString(string));
                        continue block132;
                    }
                    case 29: {
                        f2.g(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 28: {
                        f2.f(jSONObject.optString(string));
                        continue block132;
                    }
                    case 27: {
                        f2.j(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 26: {
                        f2.h(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 25: {
                        f2.r(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 24: {
                        f2.d(jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 23: {
                        f2.b(jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 22: {
                        f2.w(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 21: {
                        f2.n(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 20: {
                        f2.i(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 19: {
                        f2.x(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 18: {
                        f2.p(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 17: {
                        f2.v(jSONObject.optString(string));
                        continue block132;
                    }
                    case 16: {
                        f2.j(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 15: {
                        f2.i(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 14: {
                        f2.b(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 13: {
                        f2.u(jSONObject.optString(string));
                        continue block132;
                    }
                    case 12: {
                        f2.d(jSONObject.optString(string));
                        continue block132;
                    }
                    case 11: {
                        f2.c((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 10: {
                        f2.c(jSONObject.optString(string));
                        continue block132;
                    }
                    case 9: {
                        f2.v(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 8: {
                        f2.b(jSONObject.optString(string));
                        continue block132;
                    }
                    case 7: {
                        f2.f((float)jSONObject.optDouble(string));
                        continue block132;
                    }
                    case 6: {
                        f2.m(jSONObject.optString(string));
                        continue block132;
                    }
                    case 5: {
                        f2.f(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 4: {
                        f2.o(jSONObject.optBoolean(string));
                        continue block132;
                    }
                    case 3: {
                        f2.h(jSONObject.optInt(string));
                        continue block132;
                    }
                    case 2: {
                        f2.g(jSONObject.optString(string));
                        continue block132;
                    }
                    case 1: {
                        f2.o(jSONObject.optString(string));
                        continue block132;
                    }
                    case 0: 
                }
                f2.c(jSONObject.optBoolean(string, false));
            }
        }
    }

    public String A() {
        return this.v;
    }

    public void A(int n2) {
        this.an = n2;
    }

    public String B() {
        return this.w;
    }

    public void B(int n2) {
        this.ao = n2;
    }

    public String C() {
        return this.x;
    }

    public void C(int n2) {
        this.ap = n2;
    }

    public void D(int n2) {
        this.at = n2;
    }

    public boolean D() {
        return this.y;
    }

    public int E() {
        return this.z;
    }

    public String F() {
        return this.A;
    }

    public String G() {
        return this.B;
    }

    public String H() {
        return this.C;
    }

    public String I() {
        return this.D;
    }

    public String J() {
        return this.E;
    }

    public boolean K() {
        return this.F;
    }

    public int L() {
        return this.G;
    }

    public int M() {
        return this.H;
    }

    public int N() {
        return this.I;
    }

    public int O() {
        return this.J;
    }

    public int P() {
        return this.K;
    }

    public double Q() {
        return this.L;
    }

    public int R() {
        return this.M;
    }

    public boolean S() {
        return this.N;
    }

    public int T() {
        return this.O;
    }

    public boolean U() {
        return this.P;
    }

    public int V() {
        return this.Q;
    }

    public String W() {
        return this.R;
    }

    public boolean X() {
        return this.S;
    }

    public boolean Y() {
        return this.T;
    }

    public boolean Z() {
        return this.U;
    }

    public void a(double d2) {
        this.av = d2;
    }

    public void a(float f2) {
        this.a = f2;
    }

    public void a(int n2) {
        this.aD = n2;
    }

    public void a(String string) {
        this.aI = string;
    }

    public void a(List<a> list) {
        this.al = list;
    }

    public void a(boolean bl) {
        this.ah = bl;
    }

    public boolean a() {
        return this.ah;
    }

    public int aA() {
        return this.at;
    }

    public String aB() {
        return this.az;
    }

    public boolean aC() {
        return this.au;
    }

    public void aD() {
        this.a(this, this.aw);
    }

    public void aE() {
        this.a(this, this.ax);
    }

    public boolean aa() {
        return this.V;
    }

    public String ab() {
        return this.W;
    }

    public int ac() {
        return this.X;
    }

    public boolean ad() {
        return this.Y;
    }

    public int ae() {
        return this.Z;
    }

    public int af() {
        return this.aa;
    }

    public int ag() {
        return this.ab;
    }

    public int ah() {
        return this.ac;
    }

    public int ai() {
        return this.ad;
    }

    public int aj() {
        return this.ae;
    }

    public String ak() {
        return this.af;
    }

    public String al() {
        return this.ag;
    }

    public int am() {
        return this.ai;
    }

    public int an() {
        return this.aj;
    }

    public int ao() {
        return this.ak;
    }

    public boolean ap() {
        return this.aA;
    }

    public String aq() {
        return this.aH;
    }

    public List<a> ar() {
        return this.al;
    }

    public int as() {
        List<a> list = this.al;
        if (list != null) {
            for (a a2 : list) {
                if (!"translate".equals((Object)a2.i()) || a2.g() >= 0) continue;
                return -a2.g();
            }
        }
        return 0;
    }

    public int at() {
        return this.am;
    }

    public int au() {
        return this.an;
    }

    public int av() {
        return this.ao;
    }

    public boolean aw() {
        return this.aq;
    }

    public int ax() {
        return this.ap;
    }

    public boolean ay() {
        return this.ar;
    }

    public boolean az() {
        return this.as;
    }

    public int b() {
        return this.aD;
    }

    public void b(double d2) {
        this.k = d2;
    }

    public void b(float f2) {
        this.b = f2;
    }

    public void b(int n2) {
        this.aE = n2;
    }

    public void b(String string) {
        this.m = string;
    }

    public void b(JSONObject jSONObject) {
        this.aw = jSONObject;
    }

    public void b(boolean bl) {
        this.e = bl;
    }

    public int c() {
        return this.aE;
    }

    public void c(double d2) {
        this.l = d2;
    }

    public void c(float f2) {
        this.c = f2;
    }

    public void c(int n2) {
        this.aF = n2;
    }

    public void c(String string) {
        this.n = string;
    }

    public void c(JSONObject jSONObject) {
        this.ax = jSONObject;
    }

    public void c(boolean bl) {
        this.y = bl;
    }

    public int d() {
        return this.aF;
    }

    public void d(double d2) {
        this.L = d2;
    }

    public void d(float f2) {
        this.d = f2;
    }

    public void d(int n2) {
        this.aG = n2;
    }

    public void d(String string) {
        this.o = string;
    }

    public void d(JSONObject jSONObject) {
        this.aB = jSONObject;
    }

    public void d(boolean bl) {
        this.F = bl;
    }

    public int e() {
        return this.aG;
    }

    public void e(float f2) {
        this.f = f2;
    }

    public void e(int n2) {
        this.ay = n2;
    }

    public void e(String string) {
        this.p = string;
    }

    public void e(boolean bl) {
        this.N = bl;
    }

    public JSONObject f() {
        return this.aB;
    }

    public void f(float f2) {
        this.g = f2;
    }

    public void f(int n2) {
        this.aC = n2;
    }

    public void f(String string) {
        this.q = string;
    }

    public void f(boolean bl) {
        this.P = bl;
    }

    public int g() {
        return this.ay;
    }

    public void g(float f2) {
        this.h = f2;
    }

    public void g(int n2) {
        this.z = n2;
    }

    public void g(String string) {
        this.r = string;
    }

    public void g(boolean bl) {
        this.S = bl;
    }

    public double h() {
        return this.av;
    }

    public void h(float f2) {
        this.i = f2;
    }

    public void h(int n2) {
        this.G = n2;
    }

    public void h(String string) {
        this.s = string;
    }

    public void h(boolean bl) {
        this.T = bl;
    }

    public int i() {
        return this.aC;
    }

    public void i(float f2) {
        this.j = f2;
    }

    public void i(int n2) {
        this.H = n2;
    }

    public void i(String string) {
        this.t = string;
    }

    public void i(boolean bl) {
        this.U = bl;
    }

    public String j() {
        return this.aI;
    }

    public void j(int n2) {
        this.I = n2;
    }

    public void j(String string) {
        this.u = string;
    }

    public void j(boolean bl) {
        this.V = bl;
    }

    public float k() {
        return this.a;
    }

    public void k(int n2) {
        this.J = n2;
    }

    public void k(String string) {
        this.v = string;
    }

    public void k(boolean bl) {
        this.Y = bl;
    }

    public float l() {
        return this.b;
    }

    public void l(int n2) {
        this.K = n2;
    }

    public void l(String string) {
        this.w = string;
    }

    public void l(boolean bl) {
        this.aq = bl;
    }

    public void m(int n2) {
        this.M = n2;
    }

    public void m(String string) {
        this.x = string;
    }

    public void m(boolean bl) {
        this.ar = bl;
    }

    public boolean m() {
        return this.e;
    }

    public float n() {
        return this.f;
    }

    public void n(int n2) {
        this.O = n2;
    }

    public void n(String string) {
        this.A = string;
    }

    public void n(boolean bl) {
        this.as = bl;
    }

    public float o() {
        return this.g;
    }

    public void o(int n2) {
        this.Q = n2;
    }

    public void o(String string) {
        this.B = string;
    }

    public void o(boolean bl) {
        this.au = bl;
    }

    public float p() {
        return this.h;
    }

    public void p(int n2) {
        this.X = n2;
    }

    public void p(String string) {
        this.C = string;
    }

    public float q() {
        return this.i;
    }

    public void q(int n2) {
        this.Z = n2;
    }

    public void q(String string) {
        this.D = string;
    }

    public float r() {
        return this.j;
    }

    public void r(int n2) {
        this.aa = n2;
    }

    public void r(String string) {
        this.E = string;
    }

    public double s() {
        return this.k;
    }

    public void s(int n2) {
        this.ab = n2;
    }

    public void s(String string) {
        this.R = string;
    }

    public double t() {
        return this.l;
    }

    public void t(int n2) {
        this.ac = n2;
    }

    public void t(String string) {
        this.W = string;
    }

    public String u() {
        return this.o;
    }

    public void u(int n2) {
        this.ad = n2;
    }

    public void u(String string) {
        this.af = string;
    }

    public String v() {
        return this.p;
    }

    public void v(int n2) {
        this.ae = n2;
    }

    public void v(String string) {
        this.ag = string;
    }

    public String w() {
        return this.q;
    }

    public void w(int n2) {
        this.ai = n2;
    }

    public void w(String string) {
        this.aH = string;
    }

    public String x() {
        return this.r;
    }

    public void x(int n2) {
        this.aj = n2;
    }

    public String y() {
        return this.s;
    }

    public void y(int n2) {
        this.ak = n2;
    }

    public String z() {
        return this.u;
    }

    public void z(int n2) {
        this.am = n2;
    }
}

