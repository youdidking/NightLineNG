package B;

import H.C۰۱۸۱d;
import H.Y0;
import p۰۴۲m.C۰۶۱۵d;
import p۰۴۲m.q0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class L extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۹۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۱۹۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۹۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۶۱۵d f۱۹۸k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L(Y0 y3, C۰۶۱۵d r3, c2.d dVar) {
        super(2, dVar);
        this.f۱۹۷j = y3;
        this.f۱۹۸k = r3;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        L l3 = new L(this.f۱۹۷j, this.f۱۹۸k, dVar);
        l3.f۱۹۶i = obj;
        return l3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((L) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۱۹۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r7 = (InterfaceC۰۸۸۲y) this.f۱۹۶i;
            q0 q0VarW = C۰۱۸۱d.W(new H(this.f۱۹۷j, 1));
            K k2 = new K(this.f۱۹۸k, 0, r7);
            this.f۱۹۵h = 1;
            if (q0VarW.k(k2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return Y1.n.f۶۷۷۲a;
    }
}
