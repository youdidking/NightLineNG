package androidx.room;

import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.InterfaceC۰۸۶۴f;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class v extends p۰۱۵e2.i implements p۰۴۱l2.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۷۶۰۵h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۷۶۰۶i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ u f۷۶۰۷j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۶۴f f۷۶۰۸k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ p۰۴۱l2.e f۷۶۰۹l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(u uVar, C۰۸۶۵g r3, x xVar, c2.d dVar) {
        super(2, dVar);
        this.f۷۶۰۷j = uVar;
        this.f۷۶۰۸k = r3;
        this.f۷۶۰۹l = xVar;
    }

    @Override // p۰۱۵e2.a
    public final c2.d create(Object obj, c2.d dVar) {
        v vVar = new v(this.f۷۶۰۷j, (C۰۸۶۵g) this.f۷۶۰۸k, (x) this.f۷۶۰۹l, dVar);
        vVar.f۷۶۰۶i = obj;
        return vVar;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((v) create((InterfaceC۰۸۸۲y) obj, (c2.d) obj2)).invokeSuspend(Y1.n.f۶۷۷۲a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        c2.d dVar;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i3 = this.f۷۶۰۵h;
        if (i3 == 0) {
            Y0.d.T(obj);
            c2.g gVarO = ((InterfaceC۰۸۸۲y) this.f۷۶۰۶i).l().O(c2.e.f۷۹۱۶h);
            p۰۴۵m2.j.c(gVarO);
            c2.f fVar = (c2.f) gVarO;
            D d3 = new D(fVar);
            c2.i iVarK = X.k.I((c2.a) fVar, d3).k(new B2.A(Integer.valueOf(System.identityHashCode(d3)), this.f۷۶۰۷j.getSuspendingTransactionId()));
            InterfaceC۰۸۶۴f r3 = this.f۷۶۰۸k;
            this.f۷۶۰۶i = r3;
            this.f۷۶۰۵h = 1;
            obj = AbstractC۰۸۸۳z.z(iVarK, this.f۷۶۰۹l, this);
            if (obj == aVar) {
                return aVar;
            }
            dVar = r3;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar = (c2.d) this.f۷۶۰۶i;
            Y0.d.T(obj);
        }
        dVar.resumeWith(obj);
        return Y1.n.f۶۷۷۲a;
    }
}
