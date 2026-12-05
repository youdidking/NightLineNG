package p۰۴۲m;

import B.e0;
import H.C۰۱۸۱d;
import H.C۰۱۹۹m;
import H.C۰۲۰۷q;
import H.InterfaceC۰۱۸۲d0;
import H.X;
import H.Y0;
import X.d;
import java.util.Map;
import p۰۴۱l2.a;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۵m2.j;
import p۰۸۶y2.f;
import p۰۸۶y2.i;

/* JADX INFO: renamed from: m.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC۰۶۱۹h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final P f۹۱۲۳a = AbstractC۰۶۱۶e.h(0.0f, null, 7);

    static {
        Map map = t0.f۹۱۸۰a;
        d.h(0.5f, 0.5f);
        d.g(0.5f, 0.5f);
    }

    public static final Y0 a(float f3, l0 l0Var, String str, C۰۲۰۷q r12, int i3, int i4) {
        InterfaceC۰۶۲۳l r10;
        if ((i4 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (l0Var == f۹۱۲۳a) {
            r12.Z(1125598679);
            boolean zD = r12.d(0.01f);
            Object objP = r12.P();
            if (zD || objP == C۰۱۹۹m.f۲۷۷۱a) {
                objP = AbstractC۰۶۱۶e.h(0.0f, Float.valueOf(0.01f), 3);
                r12.j0(objP);
            }
            r10 = (P) objP;
        } else {
            r12.Z(1125708605);
            r10 = l0Var;
        }
        r12.r(false);
        return b(Float.valueOf(f3), n0.f۹۱۵۲a, r10, Float.valueOf(0.01f), str2, null, r12, (i3 << 3) & 57344, 0);
    }

    public static final Y0 b(Object obj, m0 m0Var, InterfaceC۰۶۲۳l r9, Float f3, String str, c cVar, C۰۲۰۷q r13, int i3, int i4) {
        Object obj2 = C۰۱۹۹m.f۲۷۷۱a;
        if ((i4 & 8) != 0) {
            f3 = null;
        }
        Object objP = r13.P();
        if (objP == obj2) {
            objP = C۰۱۸۱d.O(null, X.f۲۷۲۶m);
            r13.j0(objP);
        }
        InterfaceC۰۱۸۲d0 r15 = (InterfaceC۰۱۸۲d0) objP;
        Object objP2 = r13.P();
        if (objP2 == obj2) {
            objP2 = new C۰۶۱۵d(obj, m0Var, f3);
            r13.j0(objP2);
        }
        C۰۶۱۵d r3 = (C۰۶۱۵d) objP2;
        InterfaceC۰۱۸۲d0 r5 = C۰۱۸۱d.R(cVar, r13);
        if (f3 != null && (r9 instanceof P)) {
            P p3 = (P) r9;
            if (!j.a(p3.f۸۹۸۵c, f3)) {
                r9 = new P(p3.f۸۹۸۳a, p3.f۸۹۸۴b, f3);
            }
        }
        InterfaceC۰۱۸۲d0 r4 = C۰۱۸۱d.R(r9, r13);
        Object objP3 = r13.P();
        if (objP3 == obj2) {
            objP3 = i.a(-1, 0, 6);
            r13.j0(objP3);
        }
        f fVar = (f) objP3;
        boolean zI = ((((i3 & 14) ^ 6) > 4 && r13.i(obj)) || (6 & i3) == 4) | r13.i(fVar);
        Object objP4 = r13.P();
        if (zI || objP4 == obj2) {
            objP4 = new e0(fVar, 7, obj);
            r13.j0(objP4);
        }
        C۰۱۸۱d.g((a) objP4, r13);
        boolean zI2 = r13.i(fVar) | r13.i(r3) | r13.g(r4) | r13.g(r5);
        Object objP5 = r13.P();
        if (zI2 || objP5 == obj2) {
            objP5 = new C۰۶۱۸g(fVar, r3, r4, r5, null);
            r13.j0(objP5);
        }
        C۰۱۸۱d.e(r13, fVar, (e) objP5);
        Y0 y3 = (Y0) r15.getValue();
        return y3 == null ? r3.f۹۰۶۵c : y3;
    }
}
