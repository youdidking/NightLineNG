package p۰۷۹x;

import B.H;
import B.Z;
import H.C۰۱۸۱d;
import H.InterfaceC۰۱۸۲d0;
import H.Y0;
import H0.B;
import H0.m;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۲m.q0;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: x.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۸۹۳j extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۱۱۹۹۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ O f۱۱۹۹۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Y0 f۱۱۹۹۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ B f۱۱۹۹۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Z f۱۱۹۹۸l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m f۱۱۹۹۹m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۸۹۳j(O o3, InterfaceC۰۱۸۲d0 r3, B b3, Z z3, m mVar, d dVar) {
        super(2, dVar);
        this.f۱۱۹۹۵i = o3;
        this.f۱۱۹۹۶j = r3;
        this.f۱۱۹۹۷k = b3;
        this.f۱۱۹۹۸l = z3;
        this.f۱۱۹۹۹m = mVar;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        B b3 = this.f۱۱۹۹۷k;
        return new C۰۸۹۳j(this.f۱۱۹۹۵i, (InterfaceC۰۱۸۲d0) this.f۱۱۹۹۶j, b3, this.f۱۱۹۹۸l, this.f۱۱۹۹۹m, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۸۹۳j) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۱۱۹۹۴h;
        O o3 = this.f۱۱۹۹۵i;
        try {
            if (i3 == 0) {
                Y0.d.T(obj);
                q0 q0VarW = C۰۱۸۱d.W(new H((InterfaceC۰۱۸۲d0) this.f۱۱۹۹۶j, 9));
                A2.m mVar = new A2.m(o3, this.f۱۱۹۹۷k, this.f۱۱۹۹۸l, this.f۱۱۹۹۹m, 2);
                this.f۱۱۹۹۴h = 1;
                if (q0VarW.k(mVar, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            L.g(o3);
            return n.f۶۷۷۲a;
        } catch (Throwable th) {
            L.g(o3);
            throw th;
        }
    }
}
