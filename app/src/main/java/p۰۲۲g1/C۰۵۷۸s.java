package p۰۲۲g1;

import E.C۰۰۹۱k;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.n0;
import p۰۸۶y2.o;
import p۰۹۰z2.C۰۹۲۳l;
import p۰۹۰z2.C۰۹۲۵n;

/* JADX INFO: renamed from: g1.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۷۸s extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۴۴۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۸۴۴۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ P f۸۴۴۲j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۵۷۸s(P p3, d dVar) {
        super(2, dVar);
        this.f۸۴۴۲j = p3;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۵۷۸s r3 = new C۰۵۷۸s(this.f۸۴۴۲j, dVar);
        r3.f۸۴۴۱i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۵۷۸s) create((o) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۸۴۴۰h;
        if (i3 == 0) {
            Y0.d.T(obj);
            o oVar = (o) this.f۸۴۴۱i;
            P p3 = this.f۸۴۴۲j;
            n0 n0VarR = AbstractC۰۸۸۳z.r(oVar, null, 2, new r(p3, null), 1);
            C۰۹۲۳l r3 = new C۰۹۲۳l(new C۰۹۲۵n(new C۰۵۷۵o(n0VarR, null), p3.f۸۳۵۰l), new C۰۵۷۶p(n0VarR, null));
            C۰۰۹۱k r4 = new C۰۰۹۱k(3, oVar);
            this.f۸۴۴۰h = 1;
            if (r3.k(r4, this) == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return n.f۶۷۷۲a;
    }
}
