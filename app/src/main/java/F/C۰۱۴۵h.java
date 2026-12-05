package F;

import H.C۰۱۸۱d;
import p۰۴۲m.q0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: F.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۱۴۵h extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۲۰۰۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۲۰۰۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.a f۲۰۰۴j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۲۰۰۵k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۱۴۵h(p۰۴۱l2.a aVar, p۰۴۱l2.e eVar, c2.d dVar) {
        super(2, dVar);
        this.f۲۰۰۴j = aVar;
        this.f۲۰۰۵k = eVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        C۰۱۴۵h r3 = new C۰۱۴۵h(this.f۲۰۰۴j, this.f۲۰۰۵k, dVar);
        r3.f۲۰۰۳i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۱۴۵h) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۲۰۰۲h;
        if (i3 == 0) {
            Y0.d.T(obj);
            InterfaceC۰۸۸۲y r8 = (InterfaceC۰۸۸۲y) this.f۲۰۰۳i;
            p۰۴۵m2.u uVar = new p۰۴۵m2.u();
            q0 q0VarW = C۰۱۸۱d.W(this.f۲۰۰۴j);
            A2.D d3 = new A2.D(uVar, r8, this.f۲۰۰۵k, 1);
            this.f۲۰۰۲h = 1;
            if (q0VarW.k(d3, this) == aVar) {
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
