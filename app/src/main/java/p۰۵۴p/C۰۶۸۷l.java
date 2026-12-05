package p۰۵۴p;

import Y1.n;
import c2.d;
import java.util.concurrent.CancellationException;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۴۱l2.e;
import p۰۴۲m.AbstractC۰۶۱۶e;
import p۰۴۲m.C۰۶۱۲a;
import p۰۴۲m.C۰۶۲۴m;
import p۰۴۲m.C۰۶۲۵n;
import p۰۴۲m.C۰۶۳۲v;
import p۰۴۲m.C۰۶۳۳w;
import p۰۴۲m.m0;
import p۰۴۲m.n0;
import p۰۴۵m2.r;
import p۰۷۸w2.InterfaceC۰۸۸۲y;

/* JADX INFO: renamed from: p.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۸۷l extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public r f۹۸۹۶h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C۰۶۲۴m f۹۸۹۷i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f۹۸۹۸j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f۹۸۹۹k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C۰۶۸۹m f۹۹۰۰l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۶۶۸b0 f۹۹۰۱m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۶۸۷l(float f3, C۰۶۸۹m r3, C۰۷۰۷v0 r4, d dVar) {
        super(2, dVar);
        this.f۹۸۹۹k = f3;
        this.f۹۹۰۰l = r3;
        this.f۹۹۰۱m = r4;
    }

    @Override // p۰۱۵e2.a
    public final d create(Object obj, d dVar) {
        return new C۰۶۸۷l(this.f۹۸۹۹k, this.f۹۹۰۰l, (C۰۷۰۷v0) this.f۹۹۰۱m, dVar);
    }

    @Override // p۰۴۱l2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((C۰۶۸۷l) create((InterfaceC۰۸۸۲y) obj, (d) obj2)).invokeSuspend(n.f۶۷۷۲a);
    }

    @Override // p۰۱۵e2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        float f3;
        C۰۶۲۴m r3;
        r rVar;
        Object obj2 = a.f۸۰۵۰h;
        int i3 = this.f۹۸۹۸j;
        if (i3 == 0) {
            Y0.d.T(obj);
            f3 = this.f۹۸۹۹k;
            if (Math.abs(f3) > 1.0f) {
                r rVar2 = new r();
                rVar2.f۹۳۰۹h = f3;
                r rVar3 = new r();
                m0 m0Var = n0.f۹۱۵۲a;
                C۰۶۲۴m r5 = new C۰۶۲۴m(m0Var, Float.valueOf(0.0f), new C۰۶۲۵n(f3), Long.MIN_VALUE, Long.MIN_VALUE, false);
                try {
                    C۰۶۸۹m r12 = this.f۹۹۰۰l;
                    C۰۶۳۳w r4 = r12.f۹۹۰۵a;
                    C۰۶۱۲a r6 = new C۰۶۱۲a(rVar3, (C۰۷۰۷v0) this.f۹۹۰۱m, rVar2, r12, 2);
                    this.f۹۸۹۶h = rVar2;
                    this.f۹۸۹۷i = r5;
                    this.f۹۸۹۸j = 1;
                    try {
                        Object objC = AbstractC۰۶۱۶e.c(r5, new C۰۶۳۲v(r4, m0Var, r5.f۹۱۴۴i.getValue(), r5.f۹۱۴۵j), Long.MIN_VALUE, r6, this);
                        if (objC != obj2) {
                            objC = n.f۶۷۷۲a;
                        }
                        if (objC == obj2) {
                            return obj2;
                        }
                        rVar = rVar2;
                        f3 = rVar.f۹۳۰۹h;
                    } catch (CancellationException unused) {
                        r3 = r5;
                        rVar = rVar2;
                        rVar.f۹۳۰۹h = ((Number) r3.f۹۱۴۳h.f۹۱۵۰b.i(r3.f۹۱۴۵j)).floatValue();
                    }
                } catch (CancellationException unused2) {
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r3 = this.f۹۸۹۷i;
            rVar = this.f۹۸۹۶h;
            try {
                Y0.d.T(obj);
            } catch (CancellationException unused3) {
                rVar.f۹۳۰۹h = ((Number) r3.f۹۱۴۳h.f۹۱۵۰b.i(r3.f۹۱۴۵j)).floatValue();
            }
            f3 = rVar.f۹۳۰۹h;
        }
        return new Float(f3);
    }
}
