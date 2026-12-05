package p۰۴۲m;

import B.X;
import H2.e;
import X.k;
import p۰۳۸l.AbstractC۰۵۹۷b;
import p۰۳۸l.I;
import p۰۳۸l.J;
import p۰۳۸l.K;
import p۰۴۱l2.c;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: m.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۶۳۲v implements InterfaceC۰۶۲۰i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f۹۱۸۶a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m0 f۹۱۸۷b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f۹۱۸۸c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f۹۱۸۹d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f۹۱۹۰e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f۹۱۹۱f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f۹۱۹۲g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f۹۱۹۳h;

    public C۰۶۳۲v(C۰۶۳۳w r20, m0 m0Var, Object obj, r rVar) {
        e eVar = new e(r20.f۹۱۹۴a);
        this.f۹۱۸۶a = eVar;
        this.f۹۱۸۷b = m0Var;
        this.f۹۱۸۸c = obj;
        r rVar2 = (r) m0Var.f۹۱۴۹a.i(obj);
        this.f۹۱۸۹d = rVar2;
        this.f۹۱۹۰e = AbstractC۰۶۱۶e.e(rVar);
        if (((r) eVar.f۳۳۳۷l) == null) {
            eVar.f۳۳۳۷l = rVar2.c();
        }
        r rVar3 = (r) eVar.f۳۳۳۷l;
        String str = "targetVector";
        if (rVar3 == null) {
            j.j("targetVector");
            throw null;
        }
        int iB = rVar3.b();
        int i3 = 0;
        while (i3 < iB) {
            r rVar4 = (r) eVar.f۳۳۳۷l;
            if (rVar4 == null) {
                j.j(str);
                throw null;
            }
            float fA = rVar2.a(i3);
            float fA2 = rVar.a(i3);
            J j3 = (J) ((X) eVar.f۳۳۳۵j).f۲۳۱h;
            double dB = j3.b(fA2);
            double d3 = K.f۸۷۶۳a;
            float f3 = j3.f۸۷۶۱a * j3.f۸۷۶۲b;
            rVar4.e((Math.signum(fA2) * ((float) (Math.exp((d3 / (d3 - 1.0d)) * dB) * ((double) f3)))) + fA, i3);
            i3++;
            rVar2 = rVar2;
            str = str;
        }
        String str2 = str;
        r rVar5 = (r) eVar.f۳۳۳۷l;
        if (rVar5 == null) {
            j.j(str2);
            throw null;
        }
        this.f۹۱۹۲g = m0Var.f۹۱۵۰b.i(rVar5);
        e eVar2 = this.f۹۱۸۶a;
        r rVar6 = this.f۹۱۸۹d;
        if (((r) eVar2.f۳۳۳۶k) == null) {
            eVar2.f۳۳۳۶k = rVar6.c();
        }
        r rVar7 = (r) eVar2.f۳۳۳۶k;
        if (rVar7 == null) {
            j.j("velocityVector");
            throw null;
        }
        int iB2 = rVar7.b();
        long jMax = 0;
        for (int i4 = 0; i4 < iB2; i4++) {
            rVar6.getClass();
            jMax = Math.max(jMax, ((long) (Math.exp(((J) ((X) eVar2.f۳۳۳۵j).f۲۳۱h).b(rVar.a(i4)) / (((double) K.f۸۷۶۳a) - 1.0d)) * 1000.0d)) * 1000000);
        }
        this.f۹۱۹۳h = jMax;
        r rVarE = AbstractC۰۶۱۶e.e(this.f۹۱۸۶a.c(jMax, this.f۹۱۸۹d, rVar));
        this.f۹۱۹۱f = rVarE;
        int iB3 = rVarE.b();
        for (int i5 = 0; i5 < iB3; i5++) {
            r rVar8 = this.f۹۱۹۱f;
            float fA3 = rVar8.a(i5);
            this.f۹۱۸۶a.getClass();
            this.f۹۱۸۶a.getClass();
            rVar8.e(k.r(fA3, -0.0f, 0.0f), i5);
        }
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final boolean a() {
        return false;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final Object b(long j3) {
        if (f(j3)) {
            return this.f۹۱۹۲g;
        }
        c cVar = this.f۹۱۸۷b.f۹۱۵۰b;
        e eVar = this.f۹۱۸۶a;
        r rVar = (r) eVar.f۳۳۳۴i;
        r rVar2 = this.f۹۱۸۹d;
        if (rVar == null) {
            eVar.f۳۳۳۴i = rVar2.c();
        }
        r rVar3 = (r) eVar.f۳۳۳۴i;
        String str = "valueVector";
        if (rVar3 == null) {
            j.j("valueVector");
            throw null;
        }
        int iB = rVar3.b();
        int i3 = 0;
        while (i3 < iB) {
            r rVar4 = (r) eVar.f۳۳۳۴i;
            if (rVar4 == null) {
                j.j(str);
                throw null;
            }
            float fA = rVar2.a(i3);
            long j4 = j3 / 1000000;
            I iA = ((J) ((X) eVar.f۳۳۳۵j).f۲۳۱h).a(this.f۹۱۹۰e.a(i3));
            String str2 = str;
            long j5 = iA.f۸۷۶۰c;
            rVar4.e((Math.signum(iA.f۸۷۵۸a) * iA.f۸۷۵۹b * AbstractC۰۵۹۷b.a(j5 > 0 ? j4 / j5 : 1.0f).f۸۷۷۳a) + fA, i3);
            i3++;
            str = str2;
        }
        String str3 = str;
        r rVar5 = (r) eVar.f۳۳۳۴i;
        if (rVar5 != null) {
            return cVar.i(rVar5);
        }
        j.j(str3);
        throw null;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final long c() {
        return this.f۹۱۹۳h;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final m0 d() {
        return this.f۹۱۸۷b;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final Object e() {
        return this.f۹۱۹۲g;
    }

    @Override // p۰۴۲m.InterfaceC۰۶۲۰i
    public final r g(long j3) {
        if (f(j3)) {
            return this.f۹۱۹۱f;
        }
        return this.f۹۱۸۶a.c(j3, this.f۹۱۸۹d, this.f۹۱۹۰e);
    }
}
