package p۰۹۰z2;

import A2.v;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۲۲g1.C۰۵۷۶p;
import p۰۴۱l2.f;

/* JADX INFO: renamed from: z2.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۲۳l implements InterfaceC۰۹۱۶e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۶e f۱۲۵۶۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f۱۲۵۶۳i;

    public C۰۹۲۳l(C۰۹۲۵n r3, C۰۵۷۶p r4) {
        this.f۱۲۵۶۲h = r3;
        this.f۱۲۵۶۳i = r4;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x007a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p۰۹۰z2.InterfaceC۰۹۱۶e
    public final Object k(InterfaceC۰۹۱۷f r9, d dVar) throws Throwable {
        C۰۹۲۲k r3;
        C۰۹۲۳l r4;
        X x3;
        f fVar;
        v vVar;
        Throwable th;
        v vVar2;
        f fVar2;
        if (dVar instanceof C۰۹۲۲k) {
            r3 = (C۰۹۲۲k) dVar;
            int i3 = r3.f۱۲۵۵۸i;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.f۱۲۵۵۸i = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۹۲۲k(this, dVar);
            }
        } else {
            r3 = new C۰۹۲۲k(this, dVar);
        }
        Object obj = r3.f۱۲۵۵۷h;
        a aVar = a.f۸۰۵۰h;
        int i4 = r3.f۱۲۵۵۸i;
        if (i4 == 0) {
            Y0.d.T(obj);
            try {
                InterfaceC۰۹۱۶e r10 = this.f۱۲۵۶۲h;
                r3.f۱۲۵۶۰k = this;
                r3.f۱۲۵۶۱l = r9;
                r3.f۱۲۵۵۸i = 1;
                if (r10.k(r9, r3) == aVar) {
                    return aVar;
                }
                r4 = this;
                vVar = new v(r9, r3.getContext());
                fVar2 = r4.f۱۲۵۶۳i;
                r3.f۱۲۵۶۰k = vVar;
                r3.f۱۲۵۶۱l = null;
                r3.f۱۲۵۵۸i = 3;
                if (fVar2.f(vVar, null, r3) == aVar) {
                    return aVar;
                }
                vVar2 = vVar;
                vVar2.releaseIntercepted();
                return n.f۶۷۷۲a;
            } catch (Throwable th2) {
                th = th2;
                r4 = this;
                x3 = new X(th);
                fVar = r4.f۱۲۵۶۳i;
                r3.f۱۲۵۶۰k = th;
                r3.f۱۲۵۶۱l = null;
                r3.f۱۲۵۵۸i = 2;
                if (H.d(x3, (C۰۵۷۶p) fVar, th, r3) == aVar) {
                    return aVar;
                }
                throw th;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                Throwable th3 = (Throwable) r3.f۱۲۵۶۰k;
                Y0.d.T(obj);
                throw th3;
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vVar2 = (v) r3.f۱۲۵۶۰k;
            try {
                Y0.d.T(obj);
                vVar2.releaseIntercepted();
                return n.f۶۷۷۲a;
            } catch (Throwable th4) {
                th = th4;
                vVar2.releaseIntercepted();
                throw th;
            }
        }
        r9 = r3.f۱۲۵۶۱l;
        r4 = (C۰۹۲۳l) r3.f۱۲۵۶۰k;
        try {
            Y0.d.T(obj);
            vVar = new v(r9, r3.getContext());
            try {
                fVar2 = r4.f۱۲۵۶۳i;
                r3.f۱۲۵۶۰k = vVar;
                r3.f۱۲۵۶۱l = null;
                r3.f۱۲۵۵۸i = 3;
                if (fVar2.f(vVar, null, r3) == aVar) {
                    return aVar;
                }
                vVar2 = vVar;
                vVar2.releaseIntercepted();
                return n.f۶۷۷۲a;
            } catch (Throwable th5) {
                th = th5;
                vVar2 = vVar;
                vVar2.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
            x3 = new X(th);
            fVar = r4.f۱۲۵۶۳i;
            r3.f۱۲۵۶۰k = th;
            r3.f۱۲۵۶۱l = null;
            r3.f۱۲۵۵۸i = 2;
            if (H.d(x3, (C۰۵۷۶p) fVar, th, r3) == aVar) {
                return aVar;
            }
            throw th;
        }
    }
}
