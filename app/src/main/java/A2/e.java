package A2;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.F;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.H;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۱h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۱۲i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۷f f۱۱۳j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g f۱۱۴k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC۰۹۱۷f r3, g gVar, c2.d dVar) {
        super(2, dVar);
        this.f۱۱۳j = r3;
        this.f۱۱۴k = gVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        e eVar = new e(this.f۱۱۳j, this.f۱۱۴k, dVar);
        eVar.f۱۱۲i = obj;
        return eVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((e) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۱۱h;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r9 = (InterfaceC۰۸۸۲y) this.f۱۱۲i;
            g gVar = this.f۱۱۴k;
            int i4 = gVar.f۱۱۹i;
            if (i4 == -3) {
                i4 = -2;
            }
            p۰۴۱l2.e fVar = new f(gVar, null);
            p۰۸۶y2.b bVarA = p۰۸۶y2.i.a(i4, gVar.f۱۲۰j, 4);
            c2.i iVarH = AbstractC۰۸۸۳z.h(r9.l(), gVar.f۱۱۸h, true);
            D2.d dVar = F.f۱۱۶۷۶a;
            if (iVarH != dVar && iVarH.O(c2.e.f۷۹۱۶h) == null) {
                iVarH = iVarH.k(dVar);
            }
            p۰۸۶y2.n nVar2 = new p۰۸۶y2.n(iVarH, bVarA);
            nVar2.h0(3, nVar2, fVar);
            this.f۱۱۱h = 1;
            Object objI = H.i(this.f۱۱۳j, nVar2, true, this);
            if (objI != aVar) {
                objI = nVar;
            }
            if (objI == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }
}
