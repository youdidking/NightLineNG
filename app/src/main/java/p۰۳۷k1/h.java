package p۰۳۷k1;

import B1.c;
import F2.p;
import F2.q;
import F2.r;
import F2.s;
import Z1.D;
import Z1.n;
import androidx.datastore.preferences.protobuf.AbstractC۰۴۸۴w;
import androidx.datastore.preferences.protobuf.C۰۴۶۹g;
import androidx.datastore.preferences.protobuf.C۰۴۷۳k;
import androidx.datastore.preferences.protobuf.C۰۴۸۶y;
import androidx.datastore.preferences.protobuf.InterfaceC۰۴۸۳v;
import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import p۰۲۲g1.C۰۵۶۲b;
import p۰۳۳j1.e;
import p۰۳۳j1.f;
import p۰۳۳j1.g;
import p۰۳۳j1.i;
import p۰۴۲m.AbstractC۰۶۲۱j;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f۸۷۲۹a = new h();

    public final b a(s sVar) throws C۰۵۶۲b {
        d dVar;
        Object objValueOf;
        try {
            e eVarR = e.r(new r(sVar));
            b bVar = new b(false);
            e[] eVarArr = (e[]) Arrays.copyOf(new e[0], 0);
            j.f(eVarArr, "pairs");
            bVar.b();
            if (eVarArr.length > 0) {
                e eVar = eVarArr[0];
                throw null;
            }
            Map mapP = eVarR.p();
            j.e(mapP, "preferencesProto.preferencesMap");
            for (Map.Entry entry : mapP.entrySet()) {
                String str = (String) entry.getKey();
                i iVar = (i) entry.getValue();
                j.e(str, "name");
                j.e(iVar, "value");
                int iF = iVar.F();
                switch (iF == 0 ? -1 : g.f۸۷۲۸a[AbstractC۰۶۲۱j.c(iF)]) {
                    case -1:
                        throw new C۰۵۶۲b("Value case is null.", null);
                    case 0:
                    default:
                        throw new c();
                    case 1:
                        dVar = new d(str);
                        objValueOf = Boolean.valueOf(iVar.w());
                        break;
                    case 2:
                        dVar = new d(str);
                        objValueOf = Float.valueOf(iVar.A());
                        break;
                    case 3:
                        dVar = new d(str);
                        objValueOf = Double.valueOf(iVar.z());
                        break;
                    case 4:
                        dVar = new d(str);
                        objValueOf = Integer.valueOf(iVar.B());
                        break;
                    case 5:
                        dVar = new d(str);
                        objValueOf = Long.valueOf(iVar.C());
                        break;
                    case i.STRING_SET_FIELD_NUMBER /* 6 */:
                        dVar = new d(str);
                        objValueOf = iVar.D();
                        j.e(objValueOf, "value.string");
                        break;
                    case i.DOUBLE_FIELD_NUMBER /* 7 */:
                        dVar = new d(str);
                        InterfaceC۰۴۸۳v r3 = iVar.E().q();
                        j.e(r3, "value.stringSet.stringsList");
                        objValueOf = n.C0(r3);
                        break;
                    case i.BYTES_FIELD_NUMBER /* 8 */:
                        dVar = new d(str);
                        C۰۴۶۹g r4 = iVar.x();
                        int size = r4.size();
                        if (size == 0) {
                            objValueOf = AbstractC۰۴۸۴w.f۷۴۱۵b;
                        } else {
                            byte[] bArr = new byte[size];
                            r4.i(size, bArr);
                            objValueOf = bArr;
                        }
                        j.e(objValueOf, "value.bytes.toByteArray()");
                        break;
                    case 9:
                        throw new C۰۵۶۲b("Value not set.", null);
                }
                bVar.e(dVar, objValueOf);
            }
            return new b(D.W(bVar.a()), true);
        } catch (C۰۴۸۶y e3) {
            throw new C۰۵۶۲b("Unable to parse preferences proto.", e3);
        }
    }

    public final void b(Object obj, q qVar) throws IOException {
        p۰۳۳j1.h hVarG;
        Map mapA = ((b) obj).a();
        p۰۳۳j1.c cVarQ = e.q();
        for (Map.Entry entry : mapA.entrySet()) {
            d dVar = (d) entry.getKey();
            Object value = entry.getValue();
            String str = dVar.f۸۷۲۴a;
            if (value instanceof Boolean) {
                hVarG = i.G();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                hVarG.c();
                i.t((i) hVarG.f۷۴۱۲i, zBooleanValue);
            } else if (value instanceof Float) {
                hVarG = i.G();
                float fFloatValue = ((Number) value).floatValue();
                hVarG.c();
                i.u((i) hVarG.f۷۴۱۲i, fFloatValue);
            } else if (value instanceof Double) {
                hVarG = i.G();
                double dDoubleValue = ((Number) value).doubleValue();
                hVarG.c();
                i.r((i) hVarG.f۷۴۱۲i, dDoubleValue);
            } else if (value instanceof Integer) {
                hVarG = i.G();
                int iIntValue = ((Number) value).intValue();
                hVarG.c();
                i.v((i) hVarG.f۷۴۱۲i, iIntValue);
            } else if (value instanceof Long) {
                hVarG = i.G();
                long jLongValue = ((Number) value).longValue();
                hVarG.c();
                i.o((i) hVarG.f۷۴۱۲i, jLongValue);
            } else if (value instanceof String) {
                hVarG = i.G();
                hVarG.c();
                i.p((i) hVarG.f۷۴۱۲i, (String) value);
            } else if (value instanceof Set) {
                hVarG = i.G();
                f fVarR = g.r();
                j.d(value, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                fVarR.c();
                g.o((g) fVarR.f۷۴۱۲i, (Set) value);
                hVarG.c();
                i.q((i) hVarG.f۷۴۱۲i, (g) fVarR.a());
            } else {
                if (!(value instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                }
                hVarG = i.G();
                byte[] bArr = (byte[]) value;
                C۰۴۶۹g r4 = C۰۴۶۹g.f۷۳۵۱j;
                C۰۴۶۹g r3 = C۰۴۶۹g.g(bArr, 0, bArr.length);
                hVarG.c();
                i.s((i) hVarG.f۷۴۱۲i, r3);
            }
            i iVar = (i) hVarG.a();
            cVarQ.getClass();
            str.getClass();
            cVarQ.c();
            e.o((e) cVarQ.f۷۴۱۲i).put(str, iVar);
        }
        e eVar = (e) cVarQ.a();
        p pVar = new p(qVar);
        int iB = eVar.b(null);
        Logger logger = C۰۴۷۳k.f۷۳۷۷h;
        if (iB > 4096) {
            iB = 4096;
        }
        C۰۴۷۳k r5 = new C۰۴۷۳k(pVar, iB);
        eVar.c(r5);
        if (r5.f۷۳۸۲f > 0) {
            r5.I();
        }
    }
}
