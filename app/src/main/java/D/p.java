package D;

import H.C۰۱۸۱d;
import H.C۰۱۹۸l0;
import H.X;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.C۰۶۱۵d;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۲n;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Z.c f۷۸۳a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f۷۸۴b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f۷۸۵c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f۷۸۶d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z.c f۷۸۷e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C۰۶۱۵d f۷۸۸f = AbstractC۰۶۱۶e.a(0.0f);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C۰۶۱۵d f۷۸۹g = AbstractC۰۶۱۶e.a(0.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C۰۶۱۵d f۷۹۰h = AbstractC۰۶۱۶e.a(0.0f);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C۰۸۷۲n f۷۹۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C۰۱۹۸l0 f۷۹۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C۰۱۹۸l0 f۷۹۳k;

    public p(Z.c cVar, float f3, boolean z3) {
        this.f۷۸۳a = cVar;
        this.f۷۸۴b = f3;
        this.f۷۸۵c = z3;
        C۰۸۷۲n r3 = new C۰۸۷۲n(true);
        r3.R(null);
        this.f۷۹۱i = r3;
        Boolean bool = Boolean.FALSE;
        X x3 = X.f۲۷۲۶m;
        this.f۷۹۲j = C۰۱۸۱d.O(bool, x3);
        this.f۷۹۳k = C۰۱۸۱d.O(bool, x3);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0083  */
    /* JADX WARN: Code duplicated, block: B:33:0x0086 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(c2.d dVar) throws Throwable {
        i iVar;
        p pVar;
        Object objE;
        if (dVar instanceof i) {
            iVar = (i) dVar;
            int i3 = iVar.f۷۷۰k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                iVar.f۷۷۰k = i3 - Integer.MIN_VALUE;
            } else {
                iVar = new i(this, dVar);
            }
        } else {
            iVar = new i(this, dVar);
        }
        Object obj = iVar.f۷۶۸i;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = iVar.f۷۷۰k;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i4 != 0) {
            if (i4 == 1) {
                pVar = iVar.f۷۶۷h;
                Y0.d.T(obj);
            } else if (i4 == 2) {
                pVar = iVar.f۷۶۷h;
                Y0.d.T(obj);
                iVar.f۷۶۷h = null;
                iVar.f۷۷۰k = 3;
                pVar.getClass();
                objE = AbstractC۰۸۸۳z.e(new o(pVar, null), iVar);
                if (objE != aVar) {
                    objE = nVar;
                }
                if (objE == aVar) {
                    return aVar;
                }
            } else {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            return nVar;
        }
        Y0.d.T(obj);
        iVar.f۷۶۷h = this;
        iVar.f۷۷۰k = 1;
        Object objE2 = AbstractC۰۸۸۳z.e(new m(this, null), iVar);
        if (objE2 != aVar) {
            objE2 = nVar;
        }
        if (objE2 == aVar) {
            return aVar;
        }
        pVar = this;
        pVar.f۷۹۲j.setValue(Boolean.TRUE);
        iVar.f۷۶۷h = pVar;
        iVar.f۷۷۰k = 2;
        if (pVar.f۷۹۱i.f0(iVar) == aVar) {
            return aVar;
        }
        iVar.f۷۶۷h = null;
        iVar.f۷۷۰k = 3;
        pVar.getClass();
        objE = AbstractC۰۸۸۳z.e(new o(pVar, null), iVar);
        if (objE != aVar) {
            objE = nVar;
        }
        if (objE == aVar) {
            return aVar;
        }
        return nVar;
    }
}
