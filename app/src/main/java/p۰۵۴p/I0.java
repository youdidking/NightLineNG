package p۰۵۴p;

import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.h;
import p۰۴۱l2.c;
import p۰۴۱l2.e;
import p۰۴۱l2.f;
import p۰۴۳m0.A;
import p۰۴۳m0.i;
import p۰۴۳m0.r;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: loaded from: classes.dex */
public final class I0 extends h implements e {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۹۶۸۸i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f۹۶۸۹j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۸۸۲y f۹۶۹۰k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ f f۹۶۹۱l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ c f۹۶۹۲m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ C۰۶۶۶a0 f۹۶۹۳n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I0(InterfaceC۰۸۸۲y r3, f fVar, c cVar, C۰۶۶۶a0 r4, d dVar) {
        super(dVar);
        this.f۹۶۹۰k = r3;
        this.f۹۶۹۱l = fVar;
        this.f۹۶۹۲m = cVar;
        this.f۹۶۹۳n = r4;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        I0 i3 = new I0(this.f۹۶۹۰k, this.f۹۶۹۱l, this.f۹۶۹۲m, this.f۹۶۹۳n, dVar);
        i3.f۹۶۸۹j = obj;
        return i3;
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((I0) create((A) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        A a3;
        r rVar;
        c cVar;
        a aVar = a.f۸۰۵۰h;
        int i3 = this.f۹۶۸۸i;
        InterfaceC۰۸۸۲y r3 = this.f۹۶۹۰k;
        C۰۶۶۶a0 r8 = this.f۹۶۹۳n;
        if (i3 != 0) {
            if (i3 == 1) {
                a3 = (A) this.f۹۶۸۹j;
                Y0.d.T(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Y0.d.T(obj);
            }
            rVar = (r) obj;
            if (rVar == null) {
                AbstractC۰۸۸۳z.r(r3, null, 0, new G0(r8, null), 3);
            } else {
                rVar.a();
                AbstractC۰۸۸۳z.r(r3, null, 0, new H0(r8, null), 3);
                cVar = this.f۹۶۹۲m;
                if (cVar != null) {
                    cVar.i(new Z.c(rVar.f۹۲۵۳c));
                }
            }
            return n.f۶۷۷۲a;
        }
        Y0.d.T(obj);
        a3 = (A) this.f۹۶۸۹j;
        AbstractC۰۸۸۳z.r(r3, null, 0, new E0(r8, null), 3);
        this.f۹۶۸۹j = a3;
        this.f۹۶۸۸i = 1;
        obj = Z0.b(a3, (3 & 1) != 0, i.f۹۲۳۹i, this);
        if (obj == aVar) {
            return aVar;
        }
        r rVar2 = (r) obj;
        rVar2.a();
        O o3 = Z0.f۹۸۱۷a;
        f fVar = this.f۹۶۹۱l;
        if (fVar != o3) {
            AbstractC۰۸۸۳z.r(r3, null, 0, new F0(fVar, r8, rVar2, null), 3);
        }
        this.f۹۶۸۹j = null;
        this.f۹۶۸۸i = 2;
        obj = Z0.e(a3, i.f۹۲۳۹i, this);
        if (obj == aVar) {
            return aVar;
        }
        rVar = (r) obj;
        if (rVar == null) {
            AbstractC۰۸۸۳z.r(r3, null, 0, new G0(r8, null), 3);
        } else {
            rVar.a();
            AbstractC۰۸۸۳z.r(r3, null, 0, new H0(r8, null), 3);
            cVar = this.f۹۶۹۲m;
            if (cVar != null) {
                cVar.i(new Z.c(rVar.f۹۲۵۳c));
            }
        }
        return n.f۶۷۷۲a;
    }
}
