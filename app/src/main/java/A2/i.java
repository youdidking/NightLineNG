package A2;

import B2.AbstractC۰۰۴۱a;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۹۰z2.InterfaceC۰۹۱۶e;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends g {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final InterfaceC۰۹۱۶e f۱۲۴k;

    public i(int i3, int i4, c2.i iVar, InterfaceC۰۹۱۶e r4) {
        super(iVar, i3, i4);
        this.f۱۲۴k = r4;
    }

    @Override // A2.g
    public final Object a(p۰۸۶y2.o oVar, c2.d dVar) {
        Object objF = f(new z(oVar), dVar);
        return objF == p۰۱۱d2.a.f۸۰۵۰h ? objF : Y1.n.f۶۷۷۲a;
    }

    public abstract Object f(InterfaceC۰۹۱۷f r3, c2.d dVar);

    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // A2.g, p۰۹۰z2.InterfaceC۰۹۱۶e
    public final Object k(InterfaceC۰۹۱۷f r6, c2.d dVar) throws Throwable {
        Object objK;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (this.f۱۱۹i == -3) {
            c2.i context = dVar.getContext();
            Boolean bool = Boolean.FALSE;
            p۰۷۸w2.r rVar = p۰۷۸w2.r.f۱۱۷۴۹k;
            c2.i iVar = this.f۱۱۸h;
            c2.i iVarK = !((Boolean) iVar.G(bool, rVar)).booleanValue() ? context.k(iVar) : AbstractC۰۸۸۳z.h(context, iVar, false);
            if (p۰۴۵m2.j.a(iVarK, context)) {
                objK = f(r6, dVar);
                if (objK != p۰۱۱d2.a.f۸۰۵۰h) {
                    return nVar;
                }
            } else {
                c2.e eVar = c2.e.f۷۹۱۶h;
                if (p۰۴۵m2.j.a(iVarK.O(eVar), context.O(eVar))) {
                    c2.i context2 = dVar.getContext();
                    if (!(r6 instanceof z ? true : r6 instanceof t)) {
                        r6 = new D(r6, context2);
                    }
                    objK = AbstractC۰۰۰۲c.a(iVarK, r6, AbstractC۰۰۴۱a.k(iVarK), new h(this, null), dVar);
                    p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
                    if (objK != aVar) {
                        objK = nVar;
                    }
                    if (objK != aVar) {
                        return nVar;
                    }
                } else {
                    objK = super.k(r6, dVar);
                    if (objK != p۰۱۱d2.a.f۸۰۵۰h) {
                        return nVar;
                    }
                }
            }
        } else {
            objK = super.k(r6, dVar);
            if (objK != p۰۱۱d2.a.f۸۰۵۰h) {
                return nVar;
            }
        }
        return objK;
    }

    @Override // A2.g
    public final String toString() {
        return this.f۱۲۴k + " -> " + super.toString();
    }
}
