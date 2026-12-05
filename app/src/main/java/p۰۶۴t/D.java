package p۰۶۴t;

import B.f0;
import T.p;
import p۰۴۱l2.a;
import p۰۵۴p.X;
import p۰۶۱s.d;
import p۰۶۲s0.o0;
import p۰۶۳s2.c;
import p۰۶۳s2.e;
import p۰۸۸z0.b;
import p۰۸۸z0.h;
import p۰۸۸z0.i;
import p۰۸۸z0.j;
import p۰۸۸z0.q;
import p۰۸۸z0.s;
import p۰۸۸z0.t;

/* JADX INFO: loaded from: classes.dex */
public final class D extends p implements o0 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final B f۱۰۹۰۵A = new B(this, 0);

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public B f۱۰۹۰۶B;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public a f۱۰۹۰۷u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public d f۱۰۹۰۸v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public X f۱۰۹۰۹w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f۱۰۹۱۰x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f۱۰۹۱۱y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public h f۱۰۹۱۲z;

    public D(c cVar, d dVar, X x3, boolean z3, boolean z4) {
        this.f۱۰۹۰۷u = cVar;
        this.f۱۰۹۰۸v = dVar;
        this.f۱۰۹۰۹w = x3;
        this.f۱۰۹۱۰x = z3;
        this.f۱۰۹۱۱y = z4;
        I0();
    }

    public final void I0() {
        this.f۱۰۹۱۲z = new h(new A(this, 1), new A(this, 2), this.f۱۰۹۱۱y);
        this.f۱۰۹۰۶B = this.f۱۰۹۱۰x ? new B(this, 1) : null;
    }

    @Override // p۰۶۲s0.o0
    public final void k(j jVar) {
        s.f(jVar);
        jVar.c(q.f۱۲۴۱۹E, this.f۱۰۹۰۵A);
        if (this.f۱۰۹۰۹w == X.f۹۷۹۵h) {
            h hVar = this.f۱۰۹۱۲z;
            if (hVar == null) {
                p۰۴۵m2.j.j("scrollAxisRange");
                throw null;
            }
            t tVar = q.f۱۲۴۳۷p;
            e eVar = s.f۱۲۴۴۹a[11];
            tVar.a(jVar, hVar);
        } else {
            h hVar2 = this.f۱۰۹۱۲z;
            if (hVar2 == null) {
                p۰۴۵m2.j.j("scrollAxisRange");
                throw null;
            }
            t tVar2 = q.f۱۲۴۳۶o;
            e eVar2 = s.f۱۲۴۴۹a[10];
            tVar2.a(jVar, hVar2);
        }
        B b3 = this.f۱۰۹۰۶B;
        if (b3 != null) {
            jVar.c(i.f۱۲۳۶۸f, new p۰۸۸z0.a(null, b3));
        }
        jVar.c(i.f۱۲۳۶۲A, new p۰۸۸z0.a(null, new f0(new A(this, 0), 5)));
        b bVar = this.f۱۰۹۰۸v.f۱۰۳۲۷b ? new b(-1, 1) : new b(1, -1);
        t tVar3 = q.f۱۲۴۲۷f;
        e eVar3 = s.f۱۲۴۴۹a[20];
        tVar3.a(jVar, bVar);
    }

    @Override // T.p
    public final boolean x0() {
        return false;
    }
}
