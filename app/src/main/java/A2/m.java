package A2;

import B.Z;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;
import p۰۷۹x.L;
import p۰۷۹x.O;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class m implements InterfaceC۰۹۱۷f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۳۴h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۱۳۵i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۳۶j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f۱۳۷k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f۱۳۸l;

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, int i3) {
        this.f۱۳۴h = i3;
        this.f۱۳۵i = obj;
        this.f۱۳۶j = obj2;
        this.f۱۳۷k = obj3;
        this.f۱۳۸l = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0085  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00af  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cb  */
    @Override // p۰۹۰z2.InterfaceC۰۹۱۷f
    public final Object c(Object obj, c2.d dVar) throws Throwable {
        l lVar;
        m mVar;
        int i3;
        int i4;
        int i5;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        p۰۴۶n.A a3;
        switch (this.f۱۳۴h) {
            case 0:
                if (dVar instanceof l) {
                    lVar = (l) dVar;
                    int i6 = lVar.f۱۳۳l;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        lVar.f۱۳۳l = i6 - Integer.MIN_VALUE;
                    } else {
                        lVar = new l(this, dVar);
                    }
                } else {
                    lVar = new l(this, dVar);
                }
                Object obj2 = lVar.f۱۳۱j;
                p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
                int i7 = lVar.f۱۳۳l;
                if (i7 == 0) {
                    Y0.d.T(obj2);
                    X x3 = (X) ((p۰۴۵m2.u) this.f۱۳۵i).f۹۳۱۲h;
                    if (x3 != null) {
                        x3.b(new p("Child of the scoped flow was cancelled", 0));
                        lVar.f۱۲۹h = this;
                        lVar.f۱۳۰i = obj;
                        lVar.getClass();
                        lVar.f۱۳۳l = 1;
                        if (x3.e(lVar) == aVar) {
                            return aVar;
                        }
                    }
                    mVar = this;
                } else {
                    if (i7 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = lVar.f۱۳۰i;
                    mVar = lVar.f۱۲۹h;
                    Y0.d.T(obj2);
                }
                ((p۰۴۵m2.u) mVar.f۱۳۵i).f۹۳۱۲h = AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) mVar.f۱۳۶j, null, 4, new k((o) mVar.f۱۳۷k, (InterfaceC۰۹۱۷f) mVar.f۱۳۸l, obj, null), 1);
                return Y1.n.f۶۷۷۲a;
            case 1:
                p۰۵۵q.j jVar = (p۰۵۵q.j) obj;
                boolean z7 = jVar instanceof p۰۵۵q.n;
                p۰۴۵m2.s sVar = (p۰۴۵m2.s) this.f۱۳۷k;
                p۰۴۵m2.s sVar2 = (p۰۴۵m2.s) this.f۱۳۶j;
                p۰۴۵m2.s sVar3 = (p۰۴۵m2.s) this.f۱۳۵i;
                boolean z8 = true;
                if (!z7) {
                    if ((jVar instanceof p۰۵۵q.o) || (jVar instanceof p۰۵۵q.m)) {
                        i5 = sVar3.f۹۳۱۰h - 1;
                    } else {
                        if (jVar instanceof p۰۵۵q.h) {
                            i4 = sVar2.f۹۳۱۰h + 1;
                        } else if (jVar instanceof p۰۵۵q.i) {
                            i4 = sVar2.f۹۳۱۰h - 1;
                        } else {
                            if (jVar instanceof p۰۵۵q.d) {
                                i3 = sVar.f۹۳۱۰h + 1;
                            } else if (jVar instanceof p۰۵۵q.e) {
                                i3 = sVar.f۹۳۱۰h - 1;
                            }
                            sVar.f۹۳۱۰h = i3;
                        }
                        sVar2.f۹۳۱۰h = i4;
                    }
                    z3 = false;
                    if (sVar3.f۹۳۱۰h > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (sVar2.f۹۳۱۰h > 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (sVar.f۹۳۱۰h > 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    a3 = (p۰۴۶n.A) this.f۱۳۸l;
                    if (a3.f۹۳۱۵v != z4) {
                        a3.f۹۳۱۵v = z4;
                        z3 = true;
                    }
                    if (a3.f۹۳۱۶w != z5) {
                        a3.f۹۳۱۶w = z5;
                        z3 = true;
                    }
                    if (a3.f۹۳۱۷x != z6) {
                        a3.f۹۳۱۷x = z6;
                    } else {
                        z8 = z3;
                    }
                    if (z8) {
                        AbstractC۰۷۷۲g.m(a3);
                    }
                    return Y1.n.f۶۷۷۲a;
                }
                i5 = sVar3.f۹۳۱۰h + 1;
                sVar3.f۹۳۱۰h = i5;
                z3 = false;
                if (sVar3.f۹۳۱۰h > 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (sVar2.f۹۳۱۰h > 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (sVar.f۹۳۱۰h > 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a3 = (p۰۴۶n.A) this.f۱۳۸l;
                if (a3.f۹۳۱۵v != z4) {
                    a3.f۹۳۱۵v = z4;
                    z3 = true;
                }
                if (a3.f۹۳۱۶w != z5) {
                    a3.f۹۳۱۶w = z5;
                    z3 = true;
                }
                if (a3.f۹۳۱۷x != z6) {
                    a3.f۹۳۱۷x = z6;
                } else {
                    z8 = z3;
                }
                if (z8) {
                    AbstractC۰۷۷۲g.m(a3);
                }
                return Y1.n.f۶۷۷۲a;
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                O o3 = (O) this.f۱۳۵i;
                if (zBooleanValue && o3.b()) {
                    Z z9 = (Z) this.f۱۳۷k;
                    L.j((H0.B) this.f۱۳۶j, o3, z9.l(), (H0.m) this.f۱۳۸l, z9.f۲۳۵b);
                } else {
                    L.g(o3);
                }
                return Y1.n.f۶۷۷۲a;
        }
    }
}
