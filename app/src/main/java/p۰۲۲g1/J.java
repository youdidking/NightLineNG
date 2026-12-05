package p۰۲۲g1;

import E.C۰۰۹۱k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.C۰۸۷۲n;
import p۰۹۰z2.H;
import p۰۹۰z2.InterfaceC۰۹۱۶e;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class J extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۳۲۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ P f۸۳۲۶i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(P p3, d dVar) {
        super(2, dVar);
        this.f۸۳۲۶i = p3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new J(this.f۸۳۲۶i, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((J) create((InterfaceC۰۹۱۷f) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۳۲۵h;
        n nVar = n.f۶۷۷۲a;
        P p3 = this.f۸۳۲۶i;
        if (i3 != 0) {
            if (i3 == 1) {
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
        }
        Y0.d.T(obj);
        H2.e eVar = p3.f۸۳۵۳o;
        this.f۸۳۲۵h = 1;
        Object objF0 = ((C۰۸۷۲n) eVar.f۳۳۳۴i).f0(this);
        if (objF0 != aVar) {
            objF0 = nVar;
        }
        if (objF0 == aVar) {
            return aVar;
        }
        InterfaceC۰۹۱۶e r7 = H.f(p3.f().f۸۳۸۳c, -1);
        C۰۰۹۱k r3 = new C۰۰۹۱k(5, p3);
        this.f۸۳۲۵h = 2;
        return r7.k(r3, this) == aVar ? aVar : nVar;
    }
}
