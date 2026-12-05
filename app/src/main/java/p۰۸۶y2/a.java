package p۰۸۶y2;

import B2.q;
import B2.v;
import B2.w;
import B2.x;
import X.k;
import c2.d;
import c2.i;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p۰۴۱l2.c;
import p۰۴۵m2.j;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۶۵g;
import p۰۷۸w2.w0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements w0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f۱۲۲۱۴h = d.f۱۲۲۴۴p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C۰۸۶۵g f۱۲۲۱۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ b f۱۲۲۱۶j;

    public a(b bVar) {
        this.f۱۲۲۱۶j = bVar;
    }

    public final Object a(d dVar) throws Throwable {
        j jVar;
        Boolean bool;
        j jVar2;
        int i3 = 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f۱۲۲۲۲o;
        b bVar = this.f۱۲۲۱۶j;
        j jVar3 = (j) atomicReferenceFieldUpdater.get(bVar);
        while (true) {
            bVar.getClass();
            boolean z3 = true;
            if (bVar.v(b.f۱۲۲۱۷j.get(bVar), true)) {
                this.f۱۲۲۱۴h = d.f۱۲۲۴۰l;
                Throwable thQ = bVar.q();
                if (thQ == null) {
                    return Boolean.FALSE;
                }
                int i4 = w.f۶۳۷a;
                throw thQ;
            }
            long andIncrement = b.f۱۲۲۱۸k.getAndIncrement(bVar);
            long j3 = d.f۱۲۲۳۰b;
            long j4 = andIncrement / j3;
            int i5 = (int) (andIncrement % j3);
            if (jVar3.f۶۳۶j != j4) {
                j jVarP = bVar.p(j4, jVar3);
                if (jVarP == null) {
                    continue;
                } else {
                    jVar = jVarP;
                }
            } else {
                jVar = jVar3;
            }
            Object objD = bVar.D(jVar, i5, andIncrement, null);
            x xVar = d.f۱۲۲۴۱m;
            if (objD == xVar) {
                throw new IllegalStateException("unreachable".toString());
            }
            x xVar2 = d.f۱۲۲۴۳o;
            if (objD != xVar2) {
                if (objD != d.f۱۲۲۴۲n) {
                    jVar.a();
                    this.f۱۲۲۱۴h = objD;
                    return Boolean.TRUE;
                }
                b bVar2 = this.f۱۲۲۱۶j;
                C۰۸۶۵g r11 = AbstractC۰۸۸۳z.l(k.C(dVar));
                try {
                    this.f۱۲۲۱۵i = r11;
                    v vVar = jVar;
                    Object objD2 = bVar2.D(jVar, i5, andIncrement, this);
                    if (objD2 != xVar) {
                        q qVar = null;
                        i iVar = r11.f۱۱۷۲۸l;
                        c cVar = bVar2.f۱۲۲۲۷i;
                        if (objD2 == xVar2) {
                            if (andIncrement < bVar2.t()) {
                                vVar.a();
                            }
                            j jVar4 = (j) b.f۱۲۲۲۲o.get(bVar2);
                            while (true) {
                                if (bVar2.v(b.f۱۲۲۱۷j.get(bVar2), z3)) {
                                    C۰۸۶۵g r3 = this.f۱۲۲۱۵i;
                                    j.c(r3);
                                    this.f۱۲۲۱۵i = null;
                                    this.f۱۲۲۱۴h = d.f۱۲۲۴۰l;
                                    Throwable thQ2 = bVar.q();
                                    r3.resumeWith(thQ2 == null ? Boolean.FALSE : Y0.d.s(thQ2));
                                    break;
                                }
                                long andIncrement2 = b.f۱۲۲۱۸k.getAndIncrement(bVar2);
                                long j5 = d.f۱۲۲۳۰b;
                                long j6 = andIncrement2 / j5;
                                int i6 = (int) (andIncrement2 % j5);
                                if (jVar4.f۶۳۶j != j6) {
                                    j jVarP2 = bVar2.p(j6, jVar4);
                                    if (jVarP2 != null) {
                                        jVar2 = jVarP2;
                                    }
                                } else {
                                    jVar2 = jVar4;
                                }
                                c cVar2 = cVar;
                                Object objD3 = bVar2.D(jVar2, i6, andIncrement2, this);
                                if (objD3 == d.f۱۲۲۴۱m) {
                                    b(jVar2, i6);
                                    break;
                                }
                                if (objD3 == d.f۱۲۲۴۳o) {
                                    if (andIncrement2 < bVar2.t()) {
                                        jVar2.a();
                                    }
                                    jVar4 = jVar2;
                                    cVar = cVar2;
                                    z3 = true;
                                } else {
                                    if (objD3 == d.f۱۲۲۴۲n) {
                                        throw new IllegalStateException("unexpected".toString());
                                    }
                                    jVar2.a();
                                    this.f۱۲۲۱۴h = objD3;
                                    this.f۱۲۲۱۵i = null;
                                    bool = Boolean.TRUE;
                                    if (cVar2 != null) {
                                        qVar = new q(cVar2, objD3, iVar, i3);
                                    }
                                }
                            }
                        } else {
                            vVar.a();
                            this.f۱۲۲۱۴h = objD2;
                            this.f۱۲۲۱۵i = null;
                            bool = Boolean.TRUE;
                            if (cVar != null) {
                                qVar = new q(cVar, objD2, iVar, i3);
                            }
                        }
                        r11.B(bool, qVar);
                        break;
                    }
                    b(vVar, i5);
                    Object objS = r11.s();
                    p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
                    return objS;
                } catch (Throwable th) {
                    r11.A();
                    throw th;
                }
            }
            if (andIncrement < bVar.t()) {
                jVar.a();
            }
            jVar3 = jVar;
        }
    }

    @Override // p۰۷۸w2.w0
    public final void b(v vVar, int i3) {
        C۰۸۶۵g r3 = this.f۱۲۲۱۵i;
        if (r3 != null) {
            r3.b(vVar, i3);
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.f۱۲۲۱۴h;
        x xVar = d.f۱۲۲۴۴p;
        if (obj == xVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked".toString());
        }
        this.f۱۲۲۱۴h = xVar;
        if (obj != d.f۱۲۲۴۰l) {
            return obj;
        }
        Throwable thR = this.f۱۲۲۱۶j.r();
        int i3 = w.f۶۳۷a;
        throw thR;
    }
}
