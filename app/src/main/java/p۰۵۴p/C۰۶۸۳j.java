package p۰۵۴p;

import Y1.n;
import c2.d;
import java.util.concurrent.CancellationException;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۶n.Z;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;

/* JADX INFO: renamed from: p.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۸۳j extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۹۸۷۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f۹۸۷۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C۰۶۸۵k f۹۸۷۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ d1 f۹۸۷۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۷۱d f۹۸۸۰l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۸۳j(C۰۶۸۵k r3, d1 d1Var, InterfaceC۰۶۷۱d r4, d dVar) {
        super(2, dVar);
        this.f۹۸۷۸j = r3;
        this.f۹۸۷۹k = d1Var;
        this.f۹۸۸۰l = r4;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        C۰۶۸۳j r3 = new C۰۶۸۳j(this.f۹۸۷۸j, this.f۹۸۷۹k, this.f۹۸۸۰l, dVar);
        r3.f۹۸۷۷i = obj;
        return r3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۸۳j) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۸۷۶h;
        C۰۶۸۵k r8 = this.f۹۸۷۸j;
        try {
            try {
                if (i3 == 0) {
                    Y0.d.T(obj);
                    X xK = AbstractC۰۸۸۳z.k(((InterfaceC۰۸۸۲y) this.f۹۸۷۷i).l());
                    r8.f۹۸۸۵D = true;
                    A0 a1 = r8.f۹۸۸۷v;
                    Z z3 = Z.f۹۳۸۵h;
                    C۰۶۸۱i r12 = new C۰۶۸۱i(this.f۹۸۷۹k, r8, this.f۹۸۸۰l, xK, null);
                    this.f۹۸۷۶h = 1;
                    if (a1.e(z3, r12, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Y0.d.T(obj);
                }
                r8.f۹۸۹۰y.e();
                r8.f۹۸۸۵D = false;
                r8.f۹۸۹۰y.b(null);
                r8.f۹۸۸۴B = false;
                return n.f۶۷۷۲a;
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            r8.f۹۸۸۵D = false;
            r8.f۹۸۹۰y.b(null);
            r8.f۹۸۸۴B = false;
            throw th;
        }
    }
}
