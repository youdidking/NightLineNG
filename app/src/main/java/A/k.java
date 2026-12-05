package A;

import H.C۰۱۸۱d;
import H.C۰۲۰۷q;
import I1.L;
import androidx.datastore.preferences.protobuf.C۰۴۷۳k;
import io.nekohasekai.libbox.Libbox;
import org.json.JSONObject;
import p۰۵۸r.AbstractC۰۷۴۵e;
import p۰۶۲s0.C۰۷۷۴i;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class k {
    public static int a(int i3, int i4, int i5, int i6) {
        return C۰۴۷۳k.F(i3) + i4 + i5 + i6;
    }

    public static int b(int i3, int i4, String str) {
        return (str.hashCode() + i3) * i4;
    }

    public static Object c(int i3, C۰۲۰۷q r3, boolean z3) {
        r3.r(z3);
        r3.Z(i3);
        return r3.P();
    }

    public static String d(int i3, String str) {
        return str + i3;
    }

    public static String e(int i3, String str, String str2) {
        return str + i3 + str2;
    }

    public static String f(T.n nVar, float f3, C۰۲۰۷q r3, int i3, C۰۲۰۷q r4) {
        AbstractC۰۷۴۵e.a(r3, androidx.compose.foundation.layout.c.e(nVar, f3));
        return p۰۶۸u.k.l(i3, r4);
    }

    public static String g(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String h(String str, String str2, JSONObject jSONObject, String str3, String str4) {
        p۰۴۵m2.j.e(str, str2);
        String strOptString = jSONObject.optString(str3);
        p۰۴۵m2.j.e(strOptString, str4);
        return strOptString;
    }

    public static String i(StringBuilder sb, float f3, char c3) {
        sb.append(f3);
        sb.append(c3);
        return sb.toString();
    }

    public static String j(StringBuilder sb, int i3, char c3) {
        sb.append(i3);
        sb.append(c3);
        return sb.toString();
    }

    public static String k(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder l(int i3, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i3);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder m(String str, String str2) {
        p۰۴۵m2.j.e(str, str2);
        return new StringBuilder();
    }

    public static JSONObject n(String str, String str2, String str3, String str4) {
        return new JSONObject().put(str, str2).put(str3, str4);
    }

    public static void o(int i3, int i4, int i5, int i6, int i7) {
        X.k.d(i3);
        X.k.d(i4);
        X.k.d(i5);
        X.k.d(i6);
        X.k.d(i7);
    }

    public static void p(int i3, C۰۲۰۷q r3, int i4, C۰۷۷۴i r4) {
        r3.j0(Integer.valueOf(i3));
        r3.c(Integer.valueOf(i4), r4);
    }

    public static void q(String str, String str2, L l3, String str3) {
        l3.b(str3, str + str2);
    }

    public static void r(StringBuilder sb, int i3, String str, String str2, String str3) {
        sb.append(i3);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void s(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static String t(T.n nVar, float f3, C۰۲۰۷q r3, int i3, C۰۲۰۷q r4) {
        AbstractC۰۷۴۵e.a(r3, androidx.compose.foundation.layout.c.e(nVar, f3));
        return p۰۶۸u.k.l(i3, r4);
    }

    public static void u(StringBuilder sb, int i3, String str, String str2, String str3) {
        sb.append(i3);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        C۰۱۸۱d.Y(sb.toString());
        throw null;
    }

    public static /* synthetic */ String v(int i3) {
        if (i3 == 1) {
            return "BLANK_LINE";
        }
        if (i3 != 2) {
            return i3 != 3 ? "null" : "IN_LINE";
        }
        return "BLOCK";
    }

    public static /* synthetic */ String w(int i3) {
        switch (i3) {
            case 1:
                return "Alias";
            case 2:
                return "Anchor";
            case 3:
                return "BlockEnd";
            case 4:
                return "BlockEntry";
            case 5:
                return "BlockMappingStart";
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                return "BlockSequenceStart";
            case p۰۳۳j1.i.DOUBLE_FIELD_NUMBER /* 7 */:
                return "Directive";
            case p۰۳۳j1.i.BYTES_FIELD_NUMBER /* 8 */:
                return "DocumentEnd";
            case 9:
                return "DocumentStart";
            case 10:
                return "FlowEntry";
            case 11:
                return "FlowMappingEnd";
            case 12:
                return "FlowMappingStart";
            case 13:
                return "FlowSequenceEnd";
            case 14:
                return "FlowSequenceStart";
            case 15:
                return "Key";
            case 16:
                return "Scalar";
            case 17:
                return "StreamEnd";
            case 18:
                return "StreamStart";
            case 19:
                return "Tag";
            case Libbox.NetworkQualityDefaultMaxRuntimeSeconds /* 20 */:
                return "Value";
            case 21:
                return "Whitespace";
            case 22:
                return "Comment";
            case 23:
                return "Error";
            default:
                return "null";
        }
    }
}
