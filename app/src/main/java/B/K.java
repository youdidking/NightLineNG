package B;

import A2.C۰۰۰۰a;
import D.C۰۰۵۳a;
import D.C۰۰۶۰h;
import E.L1;
import E.N1;
import H.InterfaceC۰۱۸۲d0;
import java.util.List;
import p۰۴۲m.C۰۶۱۵d;
import p۰۶۲s0.AbstractC۰۷۷۲g;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۹۰z2.C۰۹۲۸q;
import p۰۹۰z2.C۰۹۳۰t;
import p۰۹۰z2.InterfaceC۰۹۱۷f;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC۰۹۱۷f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f۱۹۲h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f۱۹۳i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f۱۹۴j;

    public /* synthetic */ K(Object obj, int i3, Object obj2) {
        this.f۱۹۲h = i3;
        this.f۱۹۴j = obj;
        this.f۱۹۳i = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object a(int i3, c2.d dVar) throws Throwable {
        p۰۹۰z2.N n3;
        if (dVar instanceof p۰۹۰z2.N) {
            n3 = (p۰۹۰z2.N) dVar;
            int i4 = n3.f۱۲۵۱۲j;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                n3.f۱۲۵۱۲j = i4 - Integer.MIN_VALUE;
            } else {
                n3 = new p۰۹۰z2.N(this, dVar);
            }
        } else {
            n3 = new p۰۹۰z2.N(this, dVar);
        }
        Object obj = n3.f۱۲۵۱۰h;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i5 = n3.f۱۲۵۱۲j;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        if (i5 == 0) {
            Y0.d.T(obj);
            if (i3 > 0) {
                p۰۴۵m2.q qVar = (p۰۴۵m2.q) this.f۱۹۴j;
                if (!qVar.f۹۳۰۸h) {
                    qVar.f۹۳۰۸h = true;
                    p۰۹۰z2.J j3 = p۰۹۰z2.J.f۱۲۵۰۳h;
                    n3.f۱۲۵۱۲j = 1;
                    if (((InterfaceC۰۹۱۷f) this.f۱۹۳i).c(j3, n3) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Y0.d.T(obj);
        }
        return nVar;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x022a A[PHI: r1
  0x022a: PHI (r1v19 D.u) = (r1v18 D.u), (r1v24 D.u) binds: [B:117:0x0240, B:112:0x0228] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:11:0x0034  */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    @Override // p۰۹۰z2.InterfaceC۰۹۱۷f
    public final Object c(Object obj, c2.d dVar) throws Throwable {
        D.u uVar;
        F.C c3;
        Object oVar;
        C۰۹۲۸q r8;
        K k2;
        K k3;
        C۰۹۳۰t r3;
        K k4;
        Object obj2 = obj;
        boolean z3 = false;
        Object obj3 = this.f۱۹۳i;
        Y1.n nVar = Y1.n.f۶۷۷۲a;
        Object obj4 = this.f۱۹۴j;
        switch (this.f۱۹۲h) {
            case 0:
                long j3 = ((Z.c) obj2).f۶۷۹۴a;
                C۰۶۱۵d r10 = (C۰۶۱۵d) obj4;
                if (X.d.D(((Z.c) r10.d()).f۶۷۹۴a) && X.d.D(j3) && Z.c.e(((Z.c) r10.d()).f۶۷۹۴a) != Z.c.e(j3)) {
                    AbstractC۰۸۸۳z.r((InterfaceC۰۸۸۲y) obj3, null, 0, new J(r10, j3, null), 3);
                    return nVar;
                }
                Object objE = r10.e(dVar, new Z.c(j3));
                return objE == p۰۱۱d2.a.f۸۰۵۰h ? objE : nVar;
            case 1:
                p۰۵۵q.j jVar = (p۰۵۵q.j) obj2;
                D.v vVar = (D.v) obj4;
                if (jVar instanceof p۰۵۵q.n) {
                    p۰۵۵q.n nVar2 = (p۰۵۵q.n) jVar;
                    C۰۰۵۳a r11 = (C۰۰۵۳a) vVar;
                    D.r rVarA = r11.f۷۴۲o;
                    if (rVarA == null) {
                        rVarA = D.C.a(r11.f۷۴۱n);
                        r11.f۷۴۲o = rVarA;
                        p۰۴۵m2.j.c(rVarA);
                    }
                    D.u uVarA = rVarA.a(r11);
                    uVarA.b(nVar2, r11.f۷۳۷j, r11.f۷۴۵r, r11.f۷۴۶s, ((p۰۰۱a0.u) r11.f۷۳۹l.getValue()).f۶۹۸۴a, ((C۰۰۶۰h) r11.f۷۴۰m.getValue()).f۷۶۶d, r11.f۷۴۷t);
                    r11.f۷۴۳p.setValue(uVarA);
                } else if (jVar instanceof p۰۵۵q.o) {
                    p۰۵۵q.n nVar3 = ((p۰۵۵q.o) jVar).f۱۰۰۱۰a;
                    uVar = (D.u) ((C۰۰۵۳a) vVar).f۷۴۳p.getValue();
                    if (uVar != null) {
                        uVar.d();
                    }
                } else if (jVar instanceof p۰۵۵q.m) {
                    p۰۵۵q.n nVar4 = ((p۰۵۵q.m) jVar).f۱۰۰۰۸a;
                    uVar = (D.u) ((C۰۰۵۳a) vVar).f۷۴۳p.getValue();
                    if (uVar != null) {
                        uVar.d();
                    }
                } else {
                    vVar.f۸۱۰i.d(jVar, (InterfaceC۰۸۸۲y) obj3);
                }
                return nVar;
            case 2:
                p۰۵۵q.j jVar2 = (p۰۵۵q.j) obj2;
                D.y yVar = (D.y) obj4;
                if (!(jVar2 instanceof p۰۵۵q.p)) {
                    D.F f3 = yVar.f۸۲۳z;
                    if (f3 == null) {
                        f3 = new D.F(yVar.f۸۲۲y, yVar.f۸۱۹v);
                        AbstractC۰۷۷۲g.m(yVar);
                        yVar.f۸۲۳z = f3;
                    }
                    f3.d(jVar2, (InterfaceC۰۸۸۲y) obj3);
                } else if (yVar.C) {
                    yVar.K0((p۰۵۵q.p) jVar2);
                } else {
                    yVar.f۸۱۷D.a(jVar2);
                }
                return nVar;
            case 3:
                if (dVar instanceof F.C) {
                    c3 = (F.C) dVar;
                    int i3 = c3.f۱۹۰۵i;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        c3.f۱۹۰۵i = i3 - Integer.MIN_VALUE;
                    } else {
                        c3 = new F.C(this, dVar);
                    }
                } else {
                    c3 = new F.C(this, dVar);
                }
                Object obj5 = c3.f۱۹۰۴h;
                p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
                int i4 = c3.f۱۹۰۵i;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Y0.d.T(obj5);
                    return nVar;
                }
                Y0.d.T(obj5);
                p۰۵۵q.j jVar3 = (p۰۵۵q.j) obj2;
                F.D d3 = (F.D) obj3;
                if (jVar3 instanceof p۰۵۵q.n) {
                    d3.getClass();
                    p۰۵۵q.n nVar5 = new p۰۵۵q.n(Z.c.g(((p۰۵۵q.n) jVar3).f۱۰۰۰۹a, d3.f۱۹۰۷a));
                    d3.f۱۹۰۸b.put(jVar3, nVar5);
                    oVar = nVar5;
                } else if (jVar3 instanceof p۰۵۵q.m) {
                    p۰۵۵q.m mVar = (p۰۵۵q.m) jVar3;
                    p۰۵۵q.n nVar6 = (p۰۵۵q.n) d3.f۱۹۰۸b.remove(mVar.f۱۰۰۰۸a);
                    oVar = mVar;
                    if (nVar6 != null) {
                        oVar = new p۰۵۵q.m(nVar6);
                    }
                } else {
                    boolean z4 = jVar3 instanceof p۰۵۵q.o;
                    oVar = jVar3;
                    if (z4) {
                        p۰۵۵q.o oVar2 = (p۰۵۵q.o) jVar3;
                        p۰۵۵q.n nVar7 = (p۰۵۵q.n) d3.f۱۹۰۸b.remove(oVar2.f۱۰۰۱۰a);
                        oVar = oVar2;
                        if (nVar7 != null) {
                            oVar = new p۰۵۵q.o(nVar7);
                        }
                    }
                }
                c3.f۱۹۰۵i = 1;
                return ((InterfaceC۰۹۱۷f) obj4).c(oVar, c3) == aVar ? aVar : nVar;
            case 4:
                M1.u uVar2 = (M1.u) obj2;
                M1.v vVar2 = uVar2.f۴۵۵۷b;
                List list = M1.s.f۴۵۵۱a;
                ((InterfaceC۰۱۸۲d0) obj3).setValue(vVar2);
                N1 n3 = (N1) obj4;
                n3.getClass();
                Object objA = n3.a(new L1(1, uVar2.f۴۵۵۶a, null, false), dVar);
                return objA == p۰۱۱d2.a.f۸۰۵۰h ? objA : nVar;
            case 5:
                if (dVar instanceof C۰۹۲۸q) {
                    r8 = (C۰۹۲۸q) dVar;
                    int i5 = r8.f۱۲۵۸۴j;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        r8.f۱۲۵۸۴j = i5 - Integer.MIN_VALUE;
                    } else {
                        r8 = new C۰۹۲۸q(this, dVar);
                    }
                } else {
                    r8 = new C۰۹۲۸q(this, dVar);
                }
                Object objInvoke = r8.f۱۲۵۸۳i;
                p۰۱۱d2.a aVar2 = p۰۱۱d2.a.f۸۰۵۰h;
                int i6 = r8.f۱۲۵۸۴j;
                if (i6 == 0) {
                    Y0.d.T(objInvoke);
                    r8.f۱۲۵۸۲h = this;
                    r8.f۱۲۵۸۶l = obj2;
                    r8.f۱۲۵۸۴j = 1;
                    objInvoke = ((p۰۴۱l2.e) obj4).invoke(obj2, r8);
                    if (objInvoke != aVar2) {
                        k2 = this;
                    }
                    return aVar2;
                }
                if (i6 == 1) {
                    obj2 = r8.f۱۲۵۸۶l;
                    k2 = r8.f۱۲۵۸۲h;
                    Y0.d.T(objInvoke);
                } else {
                    if (i6 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k3 = r8.f۱۲۵۸۲h;
                    Y0.d.T(objInvoke);
                }
                k2 = k3;
                z3 = true;
                if (z3) {
                    return nVar;
                }
                throw new C۰۰۰۰a(k2);
                if (((Boolean) objInvoke).booleanValue()) {
                    InterfaceC۰۹۱۷f r4 = (InterfaceC۰۹۱۷f) k2.f۱۹۳i;
                    r8.f۱۲۵۸۲h = k2;
                    r8.f۱۲۵۸۶l = null;
                    r8.f۱۲۵۸۴j = 2;
                    if (r4.c(obj2, r8) != aVar2) {
                        k3 = k2;
                        k2 = k3;
                        z3 = true;
                    }
                    return aVar2;
                }
                if (z3) {
                    return nVar;
                }
                throw new C۰۰۰۰a(k2);
            case p۰۳۳j1.i.STRING_SET_FIELD_NUMBER /* 6 */:
                if (dVar instanceof C۰۹۳۰t) {
                    r3 = (C۰۹۳۰t) dVar;
                    int i7 = r3.f۱۲۵۹۴j;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        r3.f۱۲۵۹۴j = i7 - Integer.MIN_VALUE;
                    } else {
                        r3 = new C۰۹۳۰t(this, dVar);
                    }
                } else {
                    r3 = new C۰۹۳۰t(this, dVar);
                }
                Object objInvoke2 = r3.f۱۲۵۹۳i;
                p۰۱۱d2.a aVar3 = p۰۱۱d2.a.f۸۰۵۰h;
                int i8 = r3.f۱۲۵۹۴j;
                if (i8 == 0) {
                    Y0.d.T(objInvoke2);
                    r3.f۱۲۵۹۲h = this;
                    r3.f۱۲۵۹۶l = obj2;
                    r3.f۱۲۵۹۴j = 1;
                    objInvoke2 = ((p۰۴۱l2.e) obj4).invoke(obj2, r3);
                    if (objInvoke2 == aVar3) {
                        return aVar3;
                    }
                    k4 = this;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = r3.f۱۲۵۹۶l;
                    k4 = r3.f۱۲۵۹۲h;
                    Y0.d.T(objInvoke2);
                }
                if (!((Boolean) objInvoke2).booleanValue()) {
                    return nVar;
                }
                ((p۰۴۵m2.u) k4.f۱۹۳i).f۹۳۱۲h = obj2;
                throw new C۰۰۰۰a(k4);
            default:
                return a(((Number) obj2).intValue(), dVar);
        }
    }
}
