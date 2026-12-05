package p۰۹۰z2;

import A2.C۰۰۰۰a;
import A2.D;
import A2.r;
import A2.v;
import B.K;
import Y1.n;
import c2.d;
import p۰۱۱d2.a;
import p۰۱۵e2.i;
import p۰۲۲g1.C۰۵۷۵o;
import p۰۴۱l2.e;
import p۰۴۵m2.q;

/* JADX INFO: renamed from: z2.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۹۲۵n implements InterfaceC۰۹۱۶e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۲۵۷۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ InterfaceC۰۹۱۶e f۱۲۵۷۱i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f۱۲۵۷۲j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C۰۹۲۵n(r rVar, i iVar, int i3) {
        this.f۱۲۵۷۰h = i3;
        this.f۱۲۵۷۱i = rVar;
        this.f۱۲۵۷۲j = (e) iVar;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p۰۹۰z2.InterfaceC۰۹۱۶e
    public final Object k(InterfaceC۰۹۱۷f r8, d dVar) throws Throwable {
        C۰۹۲۴m r3;
        Throwable th;
        v vVar;
        C۰۹۲۵n r4;
        InterfaceC۰۹۱۷f r5;
        InterfaceC۰۹۱۶e r9;
        C۰۹۲۷p r6;
        K k2;
        switch (this.f۱۲۵۷۰h) {
            case 0:
                if (dVar instanceof C۰۹۲۴m) {
                    r3 = (C۰۹۲۴m) dVar;
                    int i3 = r3.f۱۲۵۶۵i;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        r3.f۱۲۵۶۵i = i3 - Integer.MIN_VALUE;
                    } else {
                        r3 = new C۰۹۲۴m(this, dVar);
                    }
                } else {
                    r3 = new C۰۹۲۴m(this, dVar);
                }
                Object obj = r3.f۱۲۵۶۴h;
                a aVar = a.f۸۰۵۰h;
                int i4 = r3.f۱۲۵۶۵i;
                if (i4 == 0) {
                    Y0.d.T(obj);
                    v vVar2 = new v(r8, r3.getContext());
                    try {
                        e eVar = this.f۱۲۵۷۲j;
                        r3.f۱۲۵۶۷k = this;
                        r3.f۱۲۵۶۸l = r8;
                        r3.f۱۲۵۶۹m = vVar2;
                        r3.f۱۲۵۶۵i = 1;
                        if (eVar.invoke(vVar2, r3) == aVar) {
                            return aVar;
                        }
                        r4 = this;
                        r5 = r8;
                        vVar = vVar2;
                        vVar.releaseIntercepted();
                        r9 = r4.f۱۲۵۷۱i;
                        r3.f۱۲۵۶۷k = null;
                        r3.f۱۲۵۶۸l = null;
                        r3.f۱۲۵۶۹m = null;
                        r3.f۱۲۵۶۵i = 2;
                        if (r9.k(r5, r3) == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        vVar = vVar2;
                        vVar.releaseIntercepted();
                        throw th;
                    }
                } else if (i4 == 1) {
                    vVar = r3.f۱۲۵۶۹m;
                    r5 = r3.f۱۲۵۶۸l;
                    r4 = r3.f۱۲۵۶۷k;
                    try {
                        Y0.d.T(obj);
                        vVar.releaseIntercepted();
                        r9 = r4.f۱۲۵۷۱i;
                        r3.f۱۲۵۶۷k = null;
                        r3.f۱۲۵۶۸l = null;
                        r3.f۱۲۵۶۹m = null;
                        r3.f۱۲۵۶۵i = 2;
                        if (r9.k(r5, r3) == aVar) {
                            return aVar;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        vVar.releaseIntercepted();
                        throw th;
                    }
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Y0.d.T(obj);
                }
                return n.f۶۷۷۲a;
            case 1:
                Object objK = this.f۱۲۵۷۱i.k(new D(new q(), r8, this.f۱۲۵۷۲j, 4), dVar);
                return objK == a.f۸۰۵۰h ? objK : n.f۶۷۷۲a;
            default:
                if (dVar instanceof C۰۹۲۷p) {
                    r6 = (C۰۹۲۷p) dVar;
                    int i5 = r6.f۱۲۵۷۹i;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        r6.f۱۲۵۷۹i = i5 - Integer.MIN_VALUE;
                    } else {
                        r6 = new C۰۹۲۷p(this, dVar);
                    }
                } else {
                    r6 = new C۰۹۲۷p(this, dVar);
                }
                Object obj2 = r6.f۱۲۵۷۸h;
                a aVar2 = a.f۸۰۵۰h;
                int i6 = r6.f۱۲۵۷۹i;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k2 = r6.f۱۲۵۸۱k;
                    try {
                        Y0.d.T(obj2);
                    } catch (C۰۰۰۰a e3) {
                        e = e3;
                        if (e.f۱۰۴h != k2) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    Y0.d.T(obj2);
                    InterfaceC۰۹۱۶e r10 = this.f۱۲۵۷۱i;
                    K k3 = new K(this.f۱۲۵۷۲j, 5, r8);
                    try {
                        r6.f۱۲۵۸۱k = k3;
                        r6.f۱۲۵۷۹i = 1;
                        if (r10.k(k3, r6) == aVar2) {
                            return aVar2;
                        }
                    } catch (C۰۰۰۰a e4) {
                        e = e4;
                        k2 = k3;
                        if (e.f۱۰۴h != k2) {
                            throw e;
                        }
                    }
                }
                return n.f۶۷۷۲a;
        }
    }

    public C۰۹۲۵n(C۰۵۷۵o r3, InterfaceC۰۹۱۶e r4) {
        this.f۱۲۵۷۰h = 0;
        this.f۱۲۵۷۲j = r3;
        this.f۱۲۵۷۱i = r4;
    }
}
