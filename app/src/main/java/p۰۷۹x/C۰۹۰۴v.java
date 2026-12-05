package p۰۷۹x;

import B.Y;
import B.Z;
import B.e0;
import B0.C۰۰۳۴f;
import B0.I;
import E.C1;
import H0.A;
import H0.H;
import H0.l;
import H0.m;
import H0.t;
import Y.o;
import Y1.n;
import p۰۴۱l2.c;
import p۰۴۵m2.k;
import p۰۵۰o.h;
import p۰۶۳s2.e;
import p۰۶۵t0.C۰۸۳۷o0;
import p۰۸۸z0.a;
import p۰۸۸z0.i;
import p۰۸۸z0.j;
import p۰۸۸z0.q;
import p۰۸۸z0.s;

/* JADX INFO: renamed from: x.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۰۴v extends k implements c {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ H f۱۲۱۱۴i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ A f۱۲۱۱۵j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۱۱۶k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۱۱۷l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f۱۲۱۱۸m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ m f۱۲۱۱۹n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ O f۱۲۱۲۰o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ t f۱۲۱۲۱p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Z f۱۲۱۲۲q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ o f۱۲۱۲۳r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C۰۹۰۴v(H h3, A a3, boolean z3, boolean z4, boolean z5, m mVar, O o3, t tVar, Z z6, o oVar) {
        super(1);
        this.f۱۲۱۱۴i = h3;
        this.f۱۲۱۱۵j = a3;
        this.f۱۲۱۱۶k = z3;
        this.f۱۲۱۱۷l = z4;
        this.f۱۲۱۱۸m = z5;
        this.f۱۲۱۱۹n = mVar;
        this.f۱۲۱۲۰o = o3;
        this.f۱۲۱۲۱p = tVar;
        this.f۱۲۱۲۲q = z6;
        this.f۱۲۱۲۳r = oVar;
    }

    @Override // p۰۴۱l2.c
    public final Object i(Object obj) {
        j jVar = (j) obj;
        C۰۰۳۴f r3 = this.f۱۲۱۱۴i.f۲۹۴۸a;
        e[] eVarArr = s.f۱۲۴۴۹a;
        p۰۸۸z0.t tVar = q.f۱۲۴۴۵x;
        e[] eVarArr2 = s.f۱۲۴۴۹a;
        e eVar = eVarArr2[16];
        tVar.a(jVar, r3);
        A a3 = this.f۱۲۱۱۵j;
        long j3 = a3.f۲۹۲۰b;
        p۰۸۸z0.t tVar2 = q.f۱۲۴۴۶y;
        e eVar2 = eVarArr2[17];
        tVar2.a(jVar, new I(j3));
        n nVar = n.f۶۷۷۲a;
        boolean z3 = this.f۱۲۱۱۶k;
        if (!z3) {
            jVar.c(q.f۱۲۴۳۰i, nVar);
        }
        boolean z4 = this.f۱۲۱۱۷l;
        if (z4) {
            jVar.c(q.C, nVar);
        }
        boolean z5 = this.f۱۲۱۱۸m;
        boolean z6 = z3 && !z5;
        p۰۸۸z0.t tVar3 = q.f۱۲۴۲۰F;
        e eVar3 = eVarArr2[23];
        tVar3.a(jVar, Boolean.valueOf(z6));
        O o3 = this.f۱۲۱۲۰o;
        s.c(jVar, new C۰۹۰۰q(o3, 2));
        if (z6) {
            jVar.c(i.f۱۲۳۷۱i, new a(null, new C۰۹۰۰q(o3, jVar)));
            jVar.c(i.f۱۲۳۷۵m, new a(null, new C1(this.f۱۲۱۱۸m, this.f۱۲۱۱۶k, this.f۱۲۱۲۰o, jVar, this.f۱۲۱۱۵j)));
        }
        jVar.c(i.f۱۲۳۷۰h, new a(null, new h(this.f۱۲۱۲۱p, this.f۱۲۱۱۶k, this.f۱۲۱۱۵j, this.f۱۲۱۲۲q, this.f۱۲۱۲۰o, 1)));
        m mVar = this.f۱۲۱۱۹n;
        int i3 = mVar.f۲۹۹۳e;
        e0 e0Var = new e0(o3, 17, mVar);
        jVar.c(q.f۱۲۴۴۷z, new l(i3));
        jVar.c(i.f۱۲۳۷۶n, new a(null, e0Var));
        jVar.c(i.f۱۲۳۶۴b, new a(null, new C۰۸۳۷o0(o3, this.f۱۲۱۲۳r, z5)));
        Z z7 = this.f۱۲۱۲۲q;
        jVar.c(i.f۱۲۳۶۵c, new a(null, new Y(z7, 5)));
        if (!I.b(a3.f۲۹۲۰b) && !z4) {
            jVar.c(i.f۱۲۳۷۷o, new a(null, new Y(z7, 6)));
            if (z3 && !z5) {
                jVar.c(i.f۱۲۳۷۸p, new a(null, new Y(z7, 7)));
            }
        }
        if (z3 && !z5) {
            jVar.c(i.f۱۲۳۷۹q, new a(null, new Y(z7, 4)));
        }
        return nVar;
    }
}
