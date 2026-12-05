package I1;

import B0.C۰۰۳۴f;
import H.InterfaceC۰۱۸۲d0;
import O1.C۰۳۵۵f;
import O1.C۰۳۷۱j;
import O1.C۰۳۸۳m;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p۰۶۵t0.C۰۸۲۲h;
import p۰۶۵t0.InterfaceC۰۸۱۹f0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class N1 implements p۰۴۱l2.c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۳۵۴۸h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۴۹i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۵۰j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۳۵۵۱k;

    public /* synthetic */ N1(Object obj, Object obj2, Object obj3, int i3) {
        this.f۳۵۴۸h = i3;
        this.f۳۵۴۹i = obj;
        this.f۳۵۵۰j = obj2;
        this.f۳۵۵۱k = obj3;
    }

    /* JADX WARN: Code duplicated, block: B:99:0x0305  */
    @Override // p۰۴۱l2.c
    public final Object i(Object obj) throws JSONException, IOException {
        JSONObject jSONObjectOptJSONObject;
        String strP;
        Integer numW;
        String str;
        String str2;
        String str3;
        String str4;
        int i3 = 2;
        String strE = null;
        num = null;
        Integer num = null;
        strE = null;
        int i4 = 1;
        switch (this.f۳۵۴۸h) {
            case 0:
                C۰۲۶۰c1 r3 = (C۰۲۶۰c1) obj;
                String string = p۰۷۱u2.g.d0((String) this.f۳۵۵۰j).toString();
                Y1.g gVarC = P1.c();
                String str5 = (String) gVarC.f۶۷۶۱h;
                JSONObject jSONObjectPut = A.k.n("key", (String) gVarC.f۶۷۶۲i, "install_id", "").put("warp_enabled", true);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'+00:00'", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                String str6 = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
                p۰۴۵m2.j.e(str6, "format(...)");
                try {
                    JSONObject jSONObject = new JSONObject((String) r3.a(new E1.r(r3, i4, jSONObjectPut.put("tos", str6).put("type", "Android").put("locale", "en_US"))));
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("config");
                    if (jSONObjectOptJSONObject2 == null) {
                        throw new IOException("WARP registration failed (invalid response)");
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("peers");
                    if (jSONArrayOptJSONArray == null || (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) == null) {
                        throw new IOException("WARP registration failed (invalid response)");
                    }
                    String strOptString = jSONObjectOptJSONObject.optString("public_key");
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("endpoint");
                    String strOptString2 = jSONObjectOptJSONObject3 != null ? jSONObjectOptJSONObject3.optString("host") : null;
                    if (strOptString2 == null) {
                        strOptString2 = "";
                    }
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("interface");
                    JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject4 != null ? jSONObjectOptJSONObject4.optJSONObject("addresses") : null;
                    String strOptString3 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("v4") : null;
                    if (strOptString3 == null) {
                        strOptString3 = "";
                    }
                    String strOptString4 = jSONObjectOptJSONObject5 != null ? jSONObjectOptJSONObject5.optString("v6") : null;
                    String str7 = strOptString4 != null ? strOptString4 : "";
                    p۰۴۵m2.j.c(strOptString);
                    if (p۰۷۱u2.g.H(strOptString) || p۰۷۱u2.g.H(strOptString2) || p۰۷۱u2.g.H(strOptString3)) {
                        throw new IOException("WARP registration failed (incomplete response)");
                    }
                    int I3 = p۰۷۱u2.g.I(strOptString2, ':');
                    if (I3 > 0) {
                        String strSubstring = strOptString2.substring(0, I3);
                        p۰۴۵m2.j.e(strSubstring, "substring(...)");
                        strP = p۰۷۱u2.g.P(strSubstring);
                    } else {
                        strP = strOptString2;
                    }
                    if (I3 > 0) {
                        String strSubstring2 = strOptString2.substring(I3 + 1);
                        p۰۴۵m2.j.e(strSubstring2, "substring(...)");
                        numW = p۰۷۱u2.n.w(strSubstring2);
                    } else {
                        numW = null;
                    }
                    if (numW == null) {
                        throw new IOException("WARP registration failed (invalid endpoint)");
                    }
                    int iIntValue = numW.intValue();
                    StringBuilder sb = new StringBuilder();
                    sb.append(strOptString3);
                    sb.append("/32");
                    if (!p۰۷۱u2.g.H(str7)) {
                        sb.append(", ");
                        sb.append(str7);
                        sb.append("/128");
                    }
                    String string2 = sb.toString();
                    p۰۴۵m2.j.e(string2, "toString(...)");
                    if (string.length() > 0) {
                        String strOptString5 = jSONObject.optString("id");
                        String strOptString6 = jSONObject.optString("token");
                        p۰۴۵m2.j.c(strOptString5);
                        if (p۰۷۱u2.g.H(strOptString5)) {
                            strE = "WARP+ licence failed (incomplete response)";
                        } else {
                            p۰۴۵m2.j.c(strOptString6);
                            if (p۰۷۱u2.g.H(strOptString6)) {
                                strE = "WARP+ licence failed (incomplete response)";
                            } else {
                                try {
                                    int iIntValue2 = ((Number) r3.a(new K1(r3, strOptString5, strOptString6, string, 0))).intValue();
                                    if (200 > iIntValue2 || iIntValue2 >= 300) {
                                        strE = A.k.e(iIntValue2, "WARP+ licence failed (HTTP ", ")");
                                    }
                                } catch (Throwable unused) {
                                    strE = "WARP+ licence failed (network error)";
                                }
                            }
                        }
                    }
                    String string3 = UUID.randomUUID().toString();
                    p۰۴۵m2.j.e(string3, "toString(...)");
                    C۰۲۵۲a r5 = (C۰۲۵۲a) this.f۳۵۵۱k;
                    boolean z3 = r5 != null;
                    int i5 = r5 != null ? r5.f۳۶۵۲a : 4;
                    int i6 = r5 != null ? r5.f۳۶۵۳b : 40;
                    int i7 = r5 != null ? r5.f۳۶۵۴c : 70;
                    int i8 = r5 != null ? r5.f۳۶۵۵d : 0;
                    int i9 = r5 != null ? r5.f۳۶۵۶e : 0;
                    if (r5 == null || (str = r5.f۳۶۵۷f) == null) {
                        str = "1";
                    }
                    String str8 = str;
                    if (r5 == null || (str2 = r5.f۳۶۵۸g) == null) {
                        str2 = "2";
                    }
                    String str9 = str2;
                    if (r5 == null || (str3 = r5.f۳۶۵۹h) == null) {
                        str3 = "3";
                    }
                    String str10 = str3;
                    if (r5 == null || (str4 = r5.f۳۶۶۰i) == null) {
                        str4 = "4";
                    }
                    C۰۲۹۰m1 r4 = new C۰۲۹۰m1(string3, (String) this.f۳۵۴۹i, "WIREGUARD", strP, iIntValue, "", "udp", "", null, null, "none", null, null, null, null, null, null, null, null, false, 0, null, null, null, null, null, null, str5, strOptString, string2, "", z3, i5, i6, i7, i8, i9, str8, str9, str10, str4, null, 0, null, null, null, null, null, null, false, null, null, false, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, 1280, null, 134216448, -512, 3071);
                    p۰۴۱l2.c cVar = E.f۳۴۳۵a;
                    E.a(r4);
                    return new L1(r4, strE);
                } catch (Exception unused2) {
                    throw new IOException("WARP registration failed (invalid response)");
                }
            case 1:
                p۰۶۱s.g gVar = (p۰۶۱s.g) obj;
                p۰۴۵m2.j.f(gVar, "$this$DeskPage");
                p۰۶۱s.g.a(gVar, "header", new P.a(105964829, new C۰۳۵۵f((p۰۴۱l2.a) this.f۳۵۴۹i, i3), true), 2);
                InterfaceC۰۱۸۲d0 r6 = (InterfaceC۰۱۸۲d0) ((H.Y0) this.f۳۵۵۱k);
                p۰۶۱s.g.a(gVar, "defaults", new P.a(-1170967468, new C۰۳۸۳m((InterfaceC۰۱۸۲d0) this.f۳۵۵۰j, r6, i4), true), 2);
                p۰۶۱s.g.a(gVar, "sp1", O1.V.f۵۲۳۷a, 2);
                p۰۶۱s.g.a(gVar, "features", new P.a(232901718, new C۰۳۷۱j(9, r6), true), 2);
                p۰۶۱s.g.a(gVar, "sp2", O1.V.f۵۲۳۸b, 2);
                p۰۶۱s.g.a(gVar, "core", new P.a(1636770904, new C۰۳۷۱j(11, r6), true), 2);
                p۰۶۱s.g.a(gVar, "sp3", O1.V.f۵۲۳۹c, 2);
                p۰۶۱s.g.a(gVar, "dns", new P.a(-1254327206, new C۰۳۷۱j(12, r6), true), 2);
                p۰۶۱s.g.a(gVar, "sp4", O1.V.f۵۲۴۰d, 2);
                p۰۶۱s.g.a(gVar, "hev", new P.a(149541980, new C۰۳۷۱j(14, r6), true), 2);
                return Y1.n.f۶۷۷۲a;
            case 2:
                String str11 = (String) obj;
                p۰۴۵m2.j.f(str11, "newText");
                ((InterfaceC۰۱۸۲d0) this.f۳۵۵۰j).setValue(str11);
                Integer numW2 = p۰۷۱u2.n.w(str11);
                if (numW2 != null) {
                    int iIntValue3 = numW2.intValue();
                    p۰۶۰r2.d dVar = (p۰۶۰r2.d) this.f۳۵۵۱k;
                    int i10 = dVar.f۱۰۳۰۱h;
                    if (iIntValue3 <= dVar.f۱۰۳۰۲i && i10 <= iIntValue3) {
                        num = numW2;
                    }
                    if (num != null) {
                        ((p۰۴۱l2.c) this.f۳۵۴۹i).i(num);
                    }
                }
                return Y1.n.f۶۷۷۲a;
            case 3:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                List list = (List) this.f۳۵۴۹i;
                J1.y yVar = (J1.y) this.f۳۵۵۰j;
                ArrayList arrayListR0 = zBooleanValue ? Z1.n.r0(list, yVar) : Z1.n.p0(list, yVar);
                F2.n nVar = J1.y.f۴۲۳۶i;
                p۰۱۹f2.b bVar = J1.y.f۴۲۳۸k;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : bVar) {
                    if (arrayListR0.contains((J1.y) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                nVar.getClass();
                String strS = F2.n.s(arrayList);
                ((InterfaceC۰۱۸۲d0) this.f۳۵۵۱k).setValue(strS != null ? strS : "");
                return Y1.n.f۶۷۷۲a;
            default:
                C۰۲۹۰m1 r7 = (C۰۲۹۰m1) obj;
                p۰۴۵m2.j.f(r7, "server");
                String strS2 = C1.s(r7);
                if (strS2.length() > 0) {
                    ((C۰۸۲۲h) ((InterfaceC۰۸۱۹f0) this.f۳۵۵۱k)).b(new C۰۰۳۴f(strS2, null, 6));
                    p۰۹۰z2.G g3 = M1.w.f۴۵۶۲a;
                    M1.w.b((String) this.f۳۵۴۹i);
                } else {
                    p۰۹۰z2.G g4 = M1.w.f۴۵۶۲a;
                    M1.w.c((String) this.f۳۵۵۰j);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }

    public /* synthetic */ N1(InterfaceC۰۸۱۹f0 r3, String str, String str2) {
        this.f۳۵۴۸h = 4;
        this.f۳۵۵۱k = r3;
        this.f۳۵۴۹i = str;
        this.f۳۵۵۰j = str2;
    }
}
